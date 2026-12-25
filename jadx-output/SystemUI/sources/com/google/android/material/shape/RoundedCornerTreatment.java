package com.google.android.material.shape;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RoundedCornerTreatment extends CornerTreatment {
    @Override // com.google.android.material.shape.CornerTreatment
    public final void getCornerPath(ShapePath shapePath, float f, float f2) {
        float f3 = f2 * f;
        shapePath.reset(0.0f, f3, 180.0f, 90.0f);
        float f4 = f3 * 2.0f;
        shapePath.addArc(0.0f, 0.0f, f4, f4, 180.0f, 90.0f);
    }
}
