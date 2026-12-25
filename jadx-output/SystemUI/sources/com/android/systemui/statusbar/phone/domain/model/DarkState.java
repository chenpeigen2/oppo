package com.android.systemui.statusbar.phone.domain.model;

import android.graphics.Rect;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DarkState {
    private final Collection<Rect> areas;
    public final float darkIntensity;
    public final int tint;

    public DarkState(Collection<Rect> collection, int i, float f) {
        this.areas = collection;
        this.tint = i;
        this.darkIntensity = f;
    }

    public final Collection<Rect> component1() {
        return this.areas;
    }

    public final DarkState copy(Collection<Rect> collection, int i, float f) {
        return new DarkState(collection, i, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DarkState)) {
            return false;
        }
        DarkState darkState = (DarkState) obj;
        return Intrinsics.areEqual(this.areas, darkState.areas) && this.tint == darkState.tint && Float.compare(this.darkIntensity, darkState.darkIntensity) == 0;
    }

    public final Collection<Rect> getAreas() {
        return this.areas;
    }

    public final float getDarkIntensity() {
        return this.darkIntensity;
    }

    public final int getTint() {
        return this.tint;
    }

    public final int hashCode() {
        return Float.hashCode(this.darkIntensity) + MonoSpline$$ExternalSyntheticOutline0.m(this.tint, this.areas.hashCode() * 31, 31);
    }

    public String toString() {
        Collection<Rect> collection = this.areas;
        StringBuilder sb = new StringBuilder("DarkState(areas=");
        sb.append(collection);
        sb.append(", tint=");
        sb.append(this.tint);
        sb.append(", darkIntensity=");
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.darkIntensity, ")", sb);
    }
}
