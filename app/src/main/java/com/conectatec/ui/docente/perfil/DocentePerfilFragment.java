package com.conectatec.ui.docente.perfil;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.conectatec.R;
import com.conectatec.databinding.FragmentDocentePerfilBinding;
import com.conectatec.ui.common.EntradaAnimator;
import com.conectatec.ui.auth.LoginActivity;
import com.conectatec.ui.common.Sesion;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class DocentePerfilFragment extends Fragment {

    private FragmentDocentePerfilBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentDocentePerfilBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setupListeners();
        EntradaAnimator.animar(
            binding.cardHeroPerfilDocente,
            binding.cardInfoCuentaDocente,
            binding.cardConfigDocente,
            binding.btnCerrarSesionDocente
        );
    }

    private void setupListeners() {
        binding.rowNotificacionesDocente.setOnClickListener(v -> { /* placeholder */ });
        binding.rowTemaDocente.setOnClickListener(v ->
                Navigation.findNavController(requireView())
                        .navigate(R.id.action_docente_perfil_to_ajustes));
        binding.rowIdiomaDocente.setOnClickListener(v -> { /* placeholder */ });
        binding.btnCerrarSesionDocente.setOnClickListener(v -> cerrarSesion());
    }

    private void cerrarSesion() {
        Sesion.cerrar(requireActivity());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
