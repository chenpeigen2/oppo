package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.Path;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DrawTransform {
    /* renamed from: clipPath-mtrdD-E */
    void mo3237clipPathmtrdDE(Path path, int i);

    /* renamed from: getCenter-F1C5BW0 */
    default long mo3239getCenterF1C5BW0() {
        CanvasDrawScopeKt$asDrawTransform$1 canvasDrawScopeKt$asDrawTransform$1 = (CanvasDrawScopeKt$asDrawTransform$1) this;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (canvasDrawScopeKt$asDrawTransform$1.mo3240getSizeNHjbRc() >> 32)) / 2.0f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (canvasDrawScopeKt$asDrawTransform$1.mo3240getSizeNHjbRc() & 4294967295L)) / 2.0f;
        return (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
    }

    /* renamed from: getSize-NH-jbRc */
    long mo3240getSizeNHjbRc();

    /* renamed from: transform-58bKbWc */
    void mo3243transform58bKbWc(float[] fArr);
}
