package com.conectatec.ui.common.componentes;

import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TextView;

import com.conectatec.R;

import java.util.Locale;

// Avatar sin foto: iniciales en blanco sobre círculo primario, texto al 40 % del diámetro (UX-C2).
public final class Avatar {

    private Avatar() {}

    // Nombre y primer apellido: "Luis Miguel Ramírez" → LR, "Ian Jeffrey González Rosas" → IG
    public static String iniciales(String nombre) {
        if (nombre == null) return "";
        // Los títulos como «Prof.» o «Ing.» no cuentan como nombre
        String[] partes = nombre.trim().replaceAll("^(\\p{L}+\\.\\s+)+", "").split("\\s+");
        if (partes.length == 0 || partes[0].isEmpty()) return "";
        String primera = partes[0].substring(0, 1);
        if (partes.length == 1) return primera.toUpperCase(Locale.ROOT);
        int apellido = partes.length >= 4 ? partes.length - 2 : partes.length - 1;
        return (primera + partes[apellido].charAt(0)).toUpperCase(Locale.ROOT);
    }

    public static void aplicar(TextView avatar, String nombre) {
        avatar.setText(iniciales(nombre));
        avatar.setContentDescription(avatar.getContext().getString(R.string.cd_foto_de, nombre));
        ViewGroup.LayoutParams lp = avatar.getLayoutParams();
        if (lp != null && lp.width > 0) {
            avatar.setTextSize(TypedValue.COMPLEX_UNIT_PX, lp.width * 0.4f);
        }
    }
}
