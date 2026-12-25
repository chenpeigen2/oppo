package androidx.compose.ui.graphics;

import android.graphics.Shader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransformShader {
    private android.graphics.Matrix aMatrix;
    private Shader shader;

    public final Shader getShader() {
        return this.shader;
    }

    public final void setShader(Shader shader) {
        android.graphics.Matrix matrix = this.aMatrix;
        if (matrix != null && shader != null) {
            shader.setLocalMatrix(matrix);
        }
        this.shader = shader;
    }

    /* renamed from: transform-Q8lPUPs, reason: not valid java name */
    public final void m3185transformQ8lPUPs(float[] fArr) {
        android.graphics.Matrix matrix;
        if (fArr == null) {
            matrix = null;
            this.aMatrix = null;
        } else {
            android.graphics.Matrix matrix2 = this.aMatrix;
            if (matrix2 == null) {
                matrix2 = new android.graphics.Matrix();
                this.aMatrix = matrix2;
            }
            AndroidMatrixConversions_androidKt.m2903setFromEL8BTi8(matrix2, fArr);
            matrix = matrix2;
        }
        Shader shader = this.shader;
        if (shader != null) {
            shader.setLocalMatrix(matrix);
        }
    }
}
