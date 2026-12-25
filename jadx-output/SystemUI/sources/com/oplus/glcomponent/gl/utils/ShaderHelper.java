package com.oplus.glcomponent.gl.utils;

import android.opengl.GLES20;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.glcomponent.utils.Debugger;
import com.oplus.glcomponent.utils.FileUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ShaderHelper {
    public static final ShaderHelper INSTANCE = new ShaderHelper();

    private ShaderHelper() {
    }

    private final int compileFragmentShader(String str) {
        return compileShader(35632, str);
    }

    private final int compileShader(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        if (iGlCreateShader == 0) {
            Debugger.INSTANCE.e("can not create shader object");
            return 0;
        }
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Debugger debugger = Debugger.INSTANCE;
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "shader compile error, shader type : ", ", msg : \n ");
        sbM.append((Object) GLES20.glGetShaderInfoLog(iGlCreateShader));
        debugger.e(sbM.toString());
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    private final int compileVertexShader(String str) {
        return compileShader(35633, str);
    }

    private final int linkProgram(int i, int i2) {
        int iGlCreateProgram = GLES20.glCreateProgram();
        if (iGlCreateProgram == 0) {
            Debugger.INSTANCE.e("can not create program");
            return -1;
        }
        GLES20.glAttachShader(iGlCreateProgram, i);
        GLES20.glAttachShader(iGlCreateProgram, i2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateProgram;
        }
        Debugger.INSTANCE.e(Intrinsics.stringPlus(GLES20.glGetProgramInfoLog(iGlCreateProgram), "link program error : "));
        GLES20.glDeleteProgram(iGlCreateProgram);
        return -1;
    }

    private final boolean validateProgram(int i) {
        GLES20.glValidateProgram(i);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(i, 35715, iArr, 0);
        return iArr[0] != 0;
    }

    public final int buildProgram(int i, int i2) {
        FileUtil fileUtil = FileUtil.INSTANCE;
        return createProgram(fileUtil.readTextFromResources(i), fileUtil.readTextFromResources(i2));
    }

    public final int createProgram(String str, String str2) {
        int iCompileVertexShader = compileVertexShader(str);
        int iCompileFragmentShader = compileFragmentShader(str2);
        int iLinkProgram = linkProgram(iCompileVertexShader, iCompileFragmentShader);
        Debugger debugger = Debugger.INSTANCE;
        if (debugger.isDevelopMode() && !validateProgram(iLinkProgram)) {
            debugger.e("validate program error");
            return -1;
        }
        GLES20.glDeleteShader(iCompileVertexShader);
        GLES20.glDeleteShader(iCompileFragmentShader);
        return iLinkProgram;
    }

    public final int buildProgram(String str, String str2) {
        FileUtil fileUtil = FileUtil.INSTANCE;
        return createProgram(fileUtil.readTextFromAssets(str), fileUtil.readTextFromAssets(str2));
    }
}
