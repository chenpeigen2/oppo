package com.oplus.glcomponent.gl.program;

import android.opengl.GLES20;
import com.oplus.glcomponent.gl.utils.Disposable;
import com.oplus.glcomponent.gl.utils.ShaderHelper;
import com.oplus.glcomponent.math.Vector2;
import com.oplus.glcomponent.math.Vector3;
import com.oplus.glcomponent.utils.Debugger;
import java.nio.Buffer;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ShaderProgram implements Disposable {
    public static final String BINORMAL_ATTRIBUTE = "a_binormal";
    public static final String BONEWEIGHT_ATTRIBUTE = "a_boneWeight";
    public static final String COLOR_ATTRIBUTE = "a_color";
    public static final Companion Companion = new Companion(null);
    public static final String NORMAL_ATTRIBUTE = "a_normal";
    public static final String POSITION_ATTRIBUTE = "a_position";
    private static final String TAG = "ShaderProgram";
    public static final String TANGENT_ATTRIBUTE = "a_tangent";
    public static final String TEXCOORD_ATTRIBUTE = "a_texCoord0";
    private final HashMap<String, Integer> attributes;
    private final int program;
    private final HashMap<String, Integer> uniforms;

    public ShaderProgram(int i) {
        this.program = i;
        this.attributes = new HashMap<>();
        this.uniforms = new HashMap<>();
        if (i == -1) {
            dispose();
        } else {
            fetchAttributes();
            fetchUniforms();
        }
    }

    private final void fetchAttributes() {
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(this.program, 35721, iArr, 0);
        int i = iArr[0];
        if (i > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                iArr[0] = 1;
                String strGlGetActiveAttrib = GLES20.glGetActiveAttrib(this.program, i2, iArr, 0, new int[]{0}, 0);
                this.attributes.put(strGlGetActiveAttrib, Integer.valueOf(GLES20.glGetAttribLocation(this.program, strGlGetActiveAttrib)));
                if (i3 >= i) {
                    break;
                } else {
                    i2 = i3;
                }
            }
        }
        Debugger debugger = Debugger.INSTANCE;
        if (debugger.isDevelopMode()) {
            debugger.i(Intrinsics.stringPlus(this.attributes, "fetchAttributes: "));
        }
    }

    private final int fetchUniformLocation(String str) {
        if (this.uniforms.get(str) == null) {
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.program, str);
            if (iGlGetUniformLocation != -1) {
                this.uniforms.put(str, Integer.valueOf(iGlGetUniformLocation));
            }
            return iGlGetUniformLocation;
        }
        Integer num = this.uniforms.get(str);
        if (num == null) {
            num = -1;
        }
        return num.intValue();
    }

    private final void fetchUniforms() {
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(this.program, 35718, iArr, 0);
        int i = iArr[0];
        if (i > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                iArr[0] = 1;
                String strGlGetActiveUniform = GLES20.glGetActiveUniform(this.program, i2, iArr, 0, new int[]{0}, 0);
                this.uniforms.put(strGlGetActiveUniform, Integer.valueOf(GLES20.glGetUniformLocation(this.program, strGlGetActiveUniform)));
                if (i3 >= i) {
                    break;
                } else {
                    i2 = i3;
                }
            }
        }
        Debugger debugger = Debugger.INSTANCE;
        if (debugger.isDevelopMode()) {
            debugger.i(Intrinsics.stringPlus(this.uniforms, "fetchUniforms: "));
        }
    }

    public final void begin() {
        GLES20.glUseProgram(this.program);
    }

    public void disableVertexAttribute(String str) {
        int attributeLocation = getAttributeLocation(str);
        if (attributeLocation == -1) {
            return;
        }
        GLES20.glDisableVertexAttribArray(attributeLocation);
    }

    @Override // com.oplus.glcomponent.gl.utils.Disposable
    public final void dispose() {
        GLES20.glUseProgram(0);
        GLES20.glDeleteProgram(this.program);
    }

    public void enableVertexAttribute(int i) {
        GLES20.glEnableVertexAttribArray(i);
    }

    public final void end() {
        GLES20.glUseProgram(0);
    }

    public final int getAttributeLocation(String str) {
        return this.attributes.getOrDefault(str, -1).intValue();
    }

    public final int getProgram() {
        return this.program;
    }

    public final void setUniform1fv(String str, float[] fArr, int i, int i2) {
        int iFetchUniformLocation = fetchUniformLocation(str);
        if (iFetchUniformLocation != -1) {
            GLES20.glUniform1fv(iFetchUniformLocation, i2, fArr, i);
        } else {
            Debugger.INSTANCE.e(TAG, "setUniform1fv location = -1");
        }
    }

    public final void setUniformMatrix(String str, float[] fArr) {
        Integer num = this.uniforms.get(str);
        if (num == null) {
            return;
        }
        GLES20.glUniformMatrix4fv(num.intValue(), fArr.length / 16, false, fArr, 0);
    }

    public final void setUniformf(String str, Vector3 vector3) {
        Integer num = this.uniforms.get(str);
        if (num == null) {
            return;
        }
        GLES20.glUniform3f(num.intValue(), vector3.getX(), vector3.getY(), vector3.getZ());
    }

    public final void setUniformi(String str, int i) {
        Integer num = this.uniforms.get(str);
        if (num == null) {
            return;
        }
        GLES20.glUniform1i(num.intValue(), i);
    }

    public void setVertexAttribute(int i, int i2, int i3, boolean z, int i4, Buffer buffer) {
        GLES20.glVertexAttribPointer(i, i2, i3, z, i4, buffer);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public void setVertexAttribute(int i, int i2, int i3, boolean z, int i4, int i5) {
        GLES20.glVertexAttribPointer(i, i2, i3, z, i4, i5);
    }

    public void disableVertexAttribute(int i) {
        GLES20.glDisableVertexAttribArray(i);
    }

    public final void setUniformf(String str, float f, float f2) {
        Integer num = this.uniforms.get(str);
        if (num == null) {
            return;
        }
        GLES20.glUniform2f(num.intValue(), f, f2);
    }

    public ShaderProgram(int i, int i2) {
        this(ShaderHelper.INSTANCE.buildProgram(i, i2));
    }

    public final void setUniformf(String str, Vector2 vector2) {
        Integer num = this.uniforms.get(str);
        if (num == null) {
            return;
        }
        GLES20.glUniform2f(num.intValue(), vector2.x, vector2.y);
    }

    public ShaderProgram(String str, String str2) {
        this(ShaderHelper.INSTANCE.buildProgram(str, str2));
    }

    public final void setUniformf(String str, float f) {
        Integer num = this.uniforms.get(str);
        if (num == null) {
            return;
        }
        GLES20.glUniform1f(num.intValue(), f);
    }

    public final void setUniformf(String str, float f, float f2, float f3) {
        Integer num = this.uniforms.get(str);
        if (num == null) {
            return;
        }
        GLES20.glUniform3f(num.intValue(), f, f2, f3);
    }

    public final void setUniformf(String str, float f, float f2, float f3, float f4) {
        Integer num = this.uniforms.get(str);
        if (num == null) {
            return;
        }
        GLES20.glUniform4f(num.intValue(), f, f2, f3, f4);
    }
}
