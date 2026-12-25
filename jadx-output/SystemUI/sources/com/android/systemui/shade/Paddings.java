package com.android.systemui.shade;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Paddings {
    public final int containerPadding;
    public final int notificationsMargin;
    public final int qsContainerPadding;

    public Paddings(int i, int i2, int i3) {
        this.containerPadding = i;
        this.notificationsMargin = i2;
        this.qsContainerPadding = i3;
    }

    public final Paddings copy(int i, int i2, int i3) {
        return new Paddings(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Paddings)) {
            return false;
        }
        Paddings paddings = (Paddings) obj;
        return this.containerPadding == paddings.containerPadding && this.notificationsMargin == paddings.notificationsMargin && this.qsContainerPadding == paddings.qsContainerPadding;
    }

    public final int getContainerPadding() {
        return this.containerPadding;
    }

    public final int getNotificationsMargin() {
        return this.notificationsMargin;
    }

    public final int getQsContainerPadding() {
        return this.qsContainerPadding;
    }

    public final int hashCode() {
        return Integer.hashCode(this.qsContainerPadding) + MonoSpline$$ExternalSyntheticOutline0.m(this.notificationsMargin, Integer.hashCode(this.containerPadding) * 31, 31);
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.qsContainerPadding, ")", FloatList$$ExternalSyntheticOutline0.m("Paddings(containerPadding=", this.containerPadding, this.notificationsMargin, ", notificationsMargin=", ", qsContainerPadding="));
    }
}
