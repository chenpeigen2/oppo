package com.coui.appcompat.seekbar.shader;

import android.graphics.RuntimeShader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface BaseShaderInterface {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class DefaultImpls {
        public static boolean isSupported(BaseShaderInterface baseShaderInterface) {
            return true;
        }
    }

    RuntimeShader getRuntimeShader();
}
