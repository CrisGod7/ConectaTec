package com.conectatec.ui.common.componentes;

import android.view.View;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.conectatec.R;

// Ajusta rellenos a las barras del sistema para el modo de borde a borde.
public final class Margenes {

    private Margenes() {}

    // Suma la altura de la barra de estado al relleno superior de la vista
    public static void bajoBarraEstado(View vista) {
        final int arriba = vista.getPaddingTop();
        ViewCompat.setOnApplyWindowInsetsListener(vista, (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(v.getPaddingLeft(), arriba + barras.top, v.getPaddingRight(), v.getPaddingBottom());
            return insets;
        });
        ViewCompat.requestApplyInsets(vista);
    }

    // Deja espacio al final de una lista para que la barra de navegación no tape el último elemento (UX-A1)
    public static void sobreNavegacion(View lista) {
        final int base = lista.getResources().getDimensionPixelSize(R.dimen.espacio_bajo_nav);
        ViewCompat.setOnApplyWindowInsetsListener(lista, (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), base + barras.bottom);
            return insets;
        });
        ViewCompat.requestApplyInsets(lista);
    }

    // Suma la barra de gestos del sistema al relleno inferior (pantallas sin barra de navegación)
    public static void sobreBarraSistema(View vista) {
        final int abajo = vista.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(vista, (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.ime());
            v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), abajo + barras.bottom);
            return insets;
        });
        ViewCompat.requestApplyInsets(vista);
    }
}
