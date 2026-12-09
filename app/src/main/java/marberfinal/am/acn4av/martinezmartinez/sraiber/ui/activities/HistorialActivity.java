package marberfinal.am.acn4av.martinezmartinez.sraiber.ui.activities;

import marberfinal.am.acn4av.martinezmartinez.sraiber.Navegacion;

public class HistorialActivity extends HomeActivity {
    @Override protected void onCreate(android.os.Bundle state) {
        if (!getIntent().hasExtra("seccion")) getIntent().putExtra("seccion", Navegacion.HISTORIAL);
        super.onCreate(state);
    }
}
