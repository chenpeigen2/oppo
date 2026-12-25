package androidx.graphics.shapes;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DistanceVertex {
    public final float distance;
    private final ProgressableFeature f1;
    private final ProgressableFeature f2;

    public DistanceVertex(float f, ProgressableFeature progressableFeature, ProgressableFeature progressableFeature2) {
        this.distance = f;
        this.f1 = progressableFeature;
        this.f2 = progressableFeature2;
    }

    public final ProgressableFeature component2() {
        return this.f1;
    }

    public final ProgressableFeature component3() {
        return this.f2;
    }

    public final DistanceVertex copy(float f, ProgressableFeature progressableFeature, ProgressableFeature progressableFeature2) {
        return new DistanceVertex(f, progressableFeature, progressableFeature2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DistanceVertex)) {
            return false;
        }
        DistanceVertex distanceVertex = (DistanceVertex) obj;
        return Float.compare(this.distance, distanceVertex.distance) == 0 && Intrinsics.areEqual(this.f1, distanceVertex.f1) && Intrinsics.areEqual(this.f2, distanceVertex.f2);
    }

    public final float getDistance() {
        return this.distance;
    }

    public final ProgressableFeature getF1() {
        return this.f1;
    }

    public final ProgressableFeature getF2() {
        return this.f2;
    }

    public final int hashCode() {
        return this.f2.hashCode() + ((this.f1.hashCode() + (Float.hashCode(this.distance) * 31)) * 31);
    }

    public String toString() {
        return "DistanceVertex(distance=" + this.distance + ", f1=" + this.f1 + ", f2=" + this.f2 + ')';
    }
}
