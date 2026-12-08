package com.conectatec.ui.auth.registro;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.conectatec.R;
import com.conectatec.data.SessionManager;
import com.conectatec.databinding.FragmentRegistroVerificandoBinding;
import com.conectatec.databinding.ItemPasoVerificacionBinding;
import com.conectatec.ui.common.Sesion;
import com.conectatec.ui.common.ThemePreferenceManager;
import com.conectatec.ui.common.componentes.Avatar;
import com.conectatec.ui.common.componentes.Margenes;

import java.util.Locale;

// AUT-05 Verificando identidad: muestra el avance mientras el servidor crea la cuenta y revisa la foto (UX-C1).
public class RegistroVerificandoFragment extends Fragment {

    private static final long DURACION_ESCANEO_MS = 1400;

    private FragmentRegistroVerificandoBinding binding;
    private RegistroViewModel viewModel;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private ObjectAnimator escaneo;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentRegistroVerificandoBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(RegistroViewModel.class);
        Margenes.bajoBarraEstado(binding.raizVerificando);
        PasosRegistro.mostrar(binding.pasos, 3);

        // No se puede salir mientras se crea la cuenta
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(),
                new OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {}
                });

        mostrarFoto();
        binding.paso1.tvPasoVerificacion.setText(R.string.aut_paso_datos);
        binding.paso2.tvPasoVerificacion.setText(R.string.aut_paso_foto);
        binding.paso3.tvPasoVerificacion.setText(R.string.aut_paso_ia);
        registrar();
    }

    private void mostrarFoto() {
        binding.marcoFoto.setClipToOutline(true);
        Avatar.aplicar(binding.tvIniciales, viewModel.getNombre() == null ? "" : viewModel.getNombre());
        if (viewModel.getFotoUri() != null) {
            binding.ivFoto.setImageURI(viewModel.getFotoUri());
            binding.ivFoto.setVisibility(View.VISIBLE);
        }

        // Con Reducir animaciones el escaneo se reemplaza por un indicador circular (UX-E3)
        if (ThemePreferenceManager.animacionesReducidas(requireContext())) {
            binding.lineaEscaneo.setVisibility(View.GONE);
            binding.progresoFoto.setVisibility(View.VISIBLE);
            return;
        }
        float recorrido = getResources().getDimension(R.dimen.avatar_registro);
        escaneo = ObjectAnimator.ofFloat(binding.lineaEscaneo, View.TRANSLATION_Y, 0f, recorrido);
        escaneo.setDuration(DURACION_ESCANEO_MS);
        escaneo.setInterpolator(new LinearInterpolator());
        escaneo.setRepeatCount(ValueAnimator.INFINITE);
        escaneo.setRepeatMode(ValueAnimator.REVERSE);
        escaneo.start();
    }

    // TODO: llamar a AuthService.registrar(nombre, correo, contrasena, foto) y avanzar los pasos con sus respuestas.
    // Mientras no hay servidor se simula: un correo que empieza con «rechazo» devuelve la foto rechazada.
    private void registrar() {
        estado(binding.paso1, Estado.EN_CURSO);
        handler.postDelayed(() -> {
            estado(binding.paso1, Estado.HECHO);
            estado(binding.paso2, Estado.EN_CURSO);
        }, 900);
        handler.postDelayed(() -> {
            estado(binding.paso2, Estado.HECHO);
            estado(binding.paso3, Estado.EN_CURSO);
        }, 1800);
        handler.postDelayed(this::terminar, 3200);
    }

    private void terminar() {
        String correo = viewModel.getCorreo() == null ? "" : viewModel.getCorreo();
        if (correo.toLowerCase(Locale.ROOT).startsWith("rechazo")) {
            viewModel.setMotivoRechazo(R.string.aut_motivo_sin_rostro);
            Navigation.findNavController(requireView()).navigate(R.id.action_verificando_to_fallido);
            return;
        }
        estado(binding.paso3, Estado.HECHO);
        // La cuenta queda pendiente: al reabrir la app, el Splash lleva a Esperando aprobación
        SessionManager sesion = Sesion.manager(requireContext());
        sesion.guardarSesion("jwt-de-prueba", "PENDIENTE", viewModel.getNombre());
        sesion.guardarCorreo(correo);
        Navigation.findNavController(requireView()).navigate(R.id.action_verificando_to_exitoso);
    }

    private enum Estado { EN_CURSO, HECHO }

    private void estado(ItemPasoVerificacionBinding paso, Estado estado) {
        if (binding == null) return;
        paso.pendiente.setVisibility(View.GONE);
        paso.enCurso.setVisibility(estado == Estado.EN_CURSO ? View.VISIBLE : View.GONE);
        paso.hecho.setVisibility(estado == Estado.HECHO ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        handler.removeCallbacksAndMessages(null);
        if (escaneo != null) escaneo.cancel();
        binding = null;
    }
}
