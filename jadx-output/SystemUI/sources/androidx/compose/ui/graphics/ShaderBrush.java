package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ShaderBrush extends Brush {
    public long createdSize = Size.Companion.m2878getUnspecifiedNHjbRc();
    private TransformShader internalTransformShader;
    private float[] transform;

    @Override // androidx.compose.ui.graphics.Brush
    /* renamed from: applyTo-Pq9zytI */
    public final void mo2971applyToPq9zytI(long j, Paint paint, float f) {
        TransformShader transformShader = this.internalTransformShader;
        if (transformShader == null || !Size.m2872equalsimpl0(this.createdSize, j)) {
            if (Size.m2874isEmptyimpl(j)) {
                this.internalTransformShader = null;
                this.createdSize = Size.Companion.m2878getUnspecifiedNHjbRc();
                transformShader = null;
            } else {
                transformShader = this.internalTransformShader;
                if (transformShader == null) {
                    transformShader = new TransformShader();
                    this.internalTransformShader = transformShader;
                }
                float[] fArr = this.transform;
                if (fArr != null) {
                    transformShader.m3185transformQ8lPUPs(fArr);
                }
                transformShader.setShader(mo2987createShaderuvyYCjk(j));
                this.internalTransformShader = transformShader;
                this.createdSize = j;
            }
        }
        long jMo2906getColor0d7_KjU = paint.mo2906getColor0d7_KjU();
        Color.Companion companion = Color.Companion;
        if (!ULong.m10838equalsimpl0(jMo2906getColor0d7_KjU, companion.m3018getBlack0d7_KjU())) {
            paint.mo2912setColor8_81llA(companion.m3018getBlack0d7_KjU());
        }
        if (!Intrinsics.areEqual(paint.getShader(), transformShader != null ? transformShader.getShader() : null)) {
            paint.setShader(transformShader != null ? transformShader.getShader() : null);
        }
        if (paint.getAlpha() == f) {
            return;
        }
        paint.setAlpha(f);
    }

    /* renamed from: createShader-uvyYCjk */
    public abstract Shader mo2987createShaderuvyYCjk(long j);

    /* renamed from: getTransform-3i98HWw, reason: not valid java name */
    public final float[] m3136getTransform3i98HWw() {
        return this.transform;
    }

    /* renamed from: setTransform-Q8lPUPs, reason: not valid java name */
    public final void m3137setTransformQ8lPUPs(float[] fArr) {
        this.transform = fArr;
        TransformShader transformShader = this.internalTransformShader;
        if (transformShader != null) {
            transformShader.m3185transformQ8lPUPs(fArr);
        }
    }
}
