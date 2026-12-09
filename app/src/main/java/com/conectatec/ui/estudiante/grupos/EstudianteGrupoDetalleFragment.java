package com.conectatec.ui.estudiante.grupos;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.conectatec.R;
import com.conectatec.data.model.GrupoEstudiante;
import com.conectatec.data.model.TareaEstudiante;
import com.conectatec.data.repository.EstudianteRepository;
import com.conectatec.databinding.FragmentEstudianteGrupoDetalleBinding;
import com.conectatec.databinding.ItemTareaBinding;
import com.conectatec.ui.common.CargaViewModel;
import com.conectatec.ui.common.UiState;
import com.conectatec.ui.common.componentes.AdaptadorSimple;
import com.conectatec.ui.common.componentes.Encabezado;
import com.conectatec.ui.common.componentes.EstadoVacio;
import com.conectatec.ui.common.componentes.FilasDatos;
import com.conectatec.ui.common.componentes.Margenes;
import com.conectatec.ui.estudiante.TareaAlumno;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

// EST-03 Detalle del grupo: datos del grupo y sus tareas (UX-A3, UX-B13).
@AndroidEntryPoint
public class EstudianteGrupoDetalleFragment extends Fragment {

    @Inject EstudianteRepository repositorio;

    private FragmentEstudianteGrupoDetalleBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentEstudianteGrupoDetalleBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @SuppressWarnings("unchecked")
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        int grupoId = getArguments() == null ? 0 : getArguments().getInt("grupoId");
        Encabezado.interno(binding.encabezado, "", getString(R.string.nav_grupos),
                v -> Navigation.findNavController(v).navigateUp());
        Margenes.sobreNavegacion(binding.scrollGrupo);

        AdaptadorSimple<TareaEstudiante, ItemTareaBinding> adaptador = new AdaptadorSimple<>(ItemTareaBinding::inflate,
                (b, t, pos, total) -> {
                    TareaAlumno.enlazar(b, t, t.nombreBloque);
                    b.tarjetaTarea.setOnClickListener(v -> {
                        Bundle args = new Bundle();
                        args.putInt("tareaId", t.id);
                        Navigation.findNavController(v).navigate(R.id.action_estudiante_grupo_detalle_to_tarea_detalle, args);
                    });
                });
        binding.listaTareas.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.listaTareas.setAdapter(adaptador);

        CargaViewModel<GrupoEstudiante> grupoVm = new ViewModelProvider(this).get("grupo", CargaViewModel.class);
        grupoVm.getEstado().observe(getViewLifecycleOwner(), s -> {
            if (s instanceof UiState.Success) mostrarGrupo(((UiState.Success<GrupoEstudiante>) s).data);
        });
        grupoVm.cargar(() -> repositorio.getGrupoDetalle(grupoId));

        CargaViewModel<List<TareaEstudiante>> tareasVm = new ViewModelProvider(this).get("tareas", CargaViewModel.class);
        tareasVm.getEstado().observe(getViewLifecycleOwner(), s -> {
            if (!(s instanceof UiState.Success)) return;
            List<TareaEstudiante> tareas = ((UiState.Success<List<TareaEstudiante>>) s).data;
            adaptador.setDatos(tareas);
            if (tareas.isEmpty()) {
                EstadoVacio.mostrar(binding.estadoVacio, R.drawable.ic_empty_tareas, getString(R.string.vacio_tareas),
                        null, null, null);
            } else {
                EstadoVacio.ocultar(binding.estadoVacio);
            }
        });
        tareasVm.cargar(() -> repositorio.getTareasPorGrupo(grupoId));
    }

    private void mostrarGrupo(GrupoEstudiante g) {
        if (binding == null) return;
        Encabezado.interno(binding.encabezado, g.nombre, getString(R.string.nav_grupos),
                v -> Navigation.findNavController(v).navigateUp());
        binding.tvMateria.setText(g.materia);
        binding.contenedorDatos.removeViews(1, binding.contenedorDatos.getChildCount() - 1);
        FilasDatos.agregar(binding.contenedorDatos, getString(R.string.adm_docente), "Prof. " + g.docente);
        FilasDatos.agregar(binding.contenedorDatos, getString(R.string.est_te_uniste_el), g.fechaUnion);
        FilasDatos.agregar(binding.contenedorDatos, getString(R.string.est_companeros),
                getString(R.string.est_n_inscritos, g.totalAlumnos));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
