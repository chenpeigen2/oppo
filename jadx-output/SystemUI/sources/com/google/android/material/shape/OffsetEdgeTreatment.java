package com.google.android.material.shape;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OffsetEdgeTreatment extends EdgeTreatment {
    public float offset;
    public MarkerEdgeTreatment other;

    @Override // com.google.android.material.shape.EdgeTreatment
    public final boolean forceIntersection() {
        return true;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public final void getEdgePath(float f, float f2, float f3, ShapePath shapePath) {
        this.other.getEdgePath(f, f2 - this.offset, f3, shapePath);
    }
}
