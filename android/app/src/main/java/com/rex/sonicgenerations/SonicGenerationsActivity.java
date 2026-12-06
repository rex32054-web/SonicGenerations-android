package com.rex.sonicgenerations;

import org.libsdl.app.SDLActivity;

public class SonicGenerationsActivity extends SDLActivity {

    @Override
    protected String[] getLibraries() {
        return new String[] {
            "SDL3",
            "sonicgenerations"
        };
    }
}