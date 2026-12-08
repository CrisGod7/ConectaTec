package com.conectatec.ui.common.componentes;

import android.text.TextUtils;
import android.view.View;

import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;

import com.conectatec.R;
import com.conectatec.databinding.LayoutEncabezadoBinding;

// Configura el encabezado común de pantalla (UX-B16, UX-A3).
public final class Encabezado {

    private Encabezado() {}

    // Pantalla principal de una pestaña: título de 22sp sin botón de volver
    public static void principal(LayoutEncabezadoBinding b, CharSequence titulo,
                                 @Nullable CharSequence subtitulo) {
        b.btnVolver.setVisibility(View.GONE);
        b.tvTitulo.setTextAppearance(R.style.TextAppearance_ConectaTec_TituloPrincipal);
        b.tvTitulo.setMaxLines(2);
        b.tvTitulo.setText(titulo);
        subtitulo(b, subtitulo);
        Margenes.bajoBarraEstado(b.raizEncabezado);
    }

    // Pantalla interna: volver, título de 20sp en una línea y el nivel anterior como subtítulo
    public static void interno(LayoutEncabezadoBinding b, CharSequence titulo,
                               @Nullable CharSequence subtitulo, View.OnClickListener alVolver) {
        b.btnVolver.setVisibility(View.VISIBLE);
        b.btnVolver.setOnClickListener(alVolver);
        b.tvTitulo.setTextAppearance(R.style.TextAppearance_ConectaTec_TituloInterno);
        b.tvTitulo.setMaxLines(1);
        b.tvTitulo.setText(titulo);
        subtitulo(b, subtitulo);
        Margenes.bajoBarraEstado(b.raizEncabezado);
    }

    public static void subtitulo(LayoutEncabezadoBinding b, @Nullable CharSequence subtitulo) {
        b.tvSubtitulo.setText(subtitulo);
        b.tvSubtitulo.setVisibility(TextUtils.isEmpty(subtitulo) ? View.GONE : View.VISIBLE);
    }

    // Botón de ícono de 48 dp a la derecha; con más de una acción usar ic_mas_opciones
    public static void accion(LayoutEncabezadoBinding b, @DrawableRes int icono, CharSequence descripcion,
                              View.OnClickListener alTocar) {
        b.btnAccion.setIconResource(icono);
        b.btnAccion.setContentDescription(descripcion);
        b.btnAccion.setOnClickListener(alTocar);
        b.btnAccion.setVisibility(View.VISIBLE);
    }

    // Avatar con iniciales a la derecha (Inicio de cada rol)
    public static void avatar(LayoutEncabezadoBinding b, String nombre,
                              @Nullable View.OnClickListener alTocar) {
        Avatar.aplicar(b.tvAvatar, nombre);
        b.tvAvatar.setVisibility(View.VISIBLE);
        if (alTocar != null) b.tvAvatar.setOnClickListener(alTocar);
    }
}
