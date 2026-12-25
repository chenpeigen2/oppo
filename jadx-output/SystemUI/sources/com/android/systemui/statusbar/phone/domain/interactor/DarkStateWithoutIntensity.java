package com.android.systemui.statusbar.phone.domain.interactor;

import android.graphics.Rect;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DarkStateWithoutIntensity {
    private final Collection<Rect> darkIconAreas;
    public final boolean isDarkTheme;

    public DarkStateWithoutIntensity(Collection<Rect> collection, boolean z) {
        this.darkIconAreas = collection;
        this.isDarkTheme = z;
    }

    public final Collection<Rect> component1() {
        return this.darkIconAreas;
    }

    public final DarkStateWithoutIntensity copy(Collection<Rect> collection, boolean z) {
        return new DarkStateWithoutIntensity(collection, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DarkStateWithoutIntensity)) {
            return false;
        }
        DarkStateWithoutIntensity darkStateWithoutIntensity = (DarkStateWithoutIntensity) obj;
        return Intrinsics.areEqual(this.darkIconAreas, darkStateWithoutIntensity.darkIconAreas) && this.isDarkTheme == darkStateWithoutIntensity.isDarkTheme;
    }

    public final Collection<Rect> getDarkIconAreas() {
        return this.darkIconAreas;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isDarkTheme) + (this.darkIconAreas.hashCode() * 31);
    }

    public String toString() {
        return "DarkStateWithoutIntensity(darkIconAreas=" + this.darkIconAreas + ", isDarkTheme=" + this.isDarkTheme + ")";
    }
}
