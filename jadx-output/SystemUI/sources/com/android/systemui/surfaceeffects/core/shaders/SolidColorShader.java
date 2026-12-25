package com.android.systemui.surfaceeffects.core.shaders;

import android.graphics.RuntimeShader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SolidColorShader extends RuntimeShader {
    private static final Companion Companion = new Companion();
    private static final String SHADER = "\n                layout(color) uniform vec4 in_color;\n                vec4 main(vec2 p) {\n                    return in_color;\n                }\n            ";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }
}
