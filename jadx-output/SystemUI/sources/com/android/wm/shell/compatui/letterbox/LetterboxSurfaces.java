package com.android.wm.shell.compatui.letterbox;

import android.view.SurfaceControl;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxSurfaces implements Iterable<SurfaceControl>, KMappedMarker {
    private SurfaceControl bottomSurface;
    private SurfaceControl leftSurface;
    private SurfaceControl rightSurface;
    private SurfaceControl topSurface;

    public /* synthetic */ LetterboxSurfaces(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, SurfaceControl surfaceControl4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : surfaceControl, (i & 2) != 0 ? null : surfaceControl2, (i & 4) != 0 ? null : surfaceControl3, (i & 8) != 0 ? null : surfaceControl4);
    }

    public static /* synthetic */ LetterboxSurfaces copy$default(LetterboxSurfaces letterboxSurfaces, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, SurfaceControl surfaceControl4, int i, Object obj) {
        if ((i & 1) != 0) {
            surfaceControl = letterboxSurfaces.leftSurface;
        }
        if ((i & 2) != 0) {
            surfaceControl2 = letterboxSurfaces.topSurface;
        }
        if ((i & 4) != 0) {
            surfaceControl3 = letterboxSurfaces.rightSurface;
        }
        if ((i & 8) != 0) {
            surfaceControl4 = letterboxSurfaces.bottomSurface;
        }
        return letterboxSurfaces.copy(surfaceControl, surfaceControl2, surfaceControl3, surfaceControl4);
    }

    public final SurfaceControl component1() {
        return this.leftSurface;
    }

    public final SurfaceControl component2() {
        return this.topSurface;
    }

    public final SurfaceControl component3() {
        return this.rightSurface;
    }

    public final SurfaceControl component4() {
        return this.bottomSurface;
    }

    public final LetterboxSurfaces copy(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, SurfaceControl surfaceControl4) {
        return new LetterboxSurfaces(surfaceControl, surfaceControl2, surfaceControl3, surfaceControl4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LetterboxSurfaces)) {
            return false;
        }
        LetterboxSurfaces letterboxSurfaces = (LetterboxSurfaces) obj;
        return Intrinsics.areEqual(this.leftSurface, letterboxSurfaces.leftSurface) && Intrinsics.areEqual(this.topSurface, letterboxSurfaces.topSurface) && Intrinsics.areEqual(this.rightSurface, letterboxSurfaces.rightSurface) && Intrinsics.areEqual(this.bottomSurface, letterboxSurfaces.bottomSurface);
    }

    public final SurfaceControl getBottomSurface() {
        return this.bottomSurface;
    }

    public final SurfaceControl getLeftSurface() {
        return this.leftSurface;
    }

    public final SurfaceControl getRightSurface() {
        return this.rightSurface;
    }

    public final SurfaceControl getTopSurface() {
        return this.topSurface;
    }

    public int hashCode() {
        SurfaceControl surfaceControl = this.leftSurface;
        int iHashCode = (surfaceControl == null ? 0 : surfaceControl.hashCode()) * 31;
        SurfaceControl surfaceControl2 = this.topSurface;
        int iHashCode2 = (iHashCode + (surfaceControl2 == null ? 0 : surfaceControl2.hashCode())) * 31;
        SurfaceControl surfaceControl3 = this.rightSurface;
        int iHashCode3 = (iHashCode2 + (surfaceControl3 == null ? 0 : surfaceControl3.hashCode())) * 31;
        SurfaceControl surfaceControl4 = this.bottomSurface;
        return iHashCode3 + (surfaceControl4 != null ? surfaceControl4.hashCode() : 0);
    }

    @Override // java.lang.Iterable
    public Iterator<SurfaceControl> iterator() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new SurfaceControl[]{this.leftSurface, this.topSurface, this.rightSurface, this.bottomSurface}).iterator();
    }

    public final void setBottomSurface(SurfaceControl surfaceControl) {
        this.bottomSurface = surfaceControl;
    }

    public final void setLeftSurface(SurfaceControl surfaceControl) {
        this.leftSurface = surfaceControl;
    }

    public final void setRightSurface(SurfaceControl surfaceControl) {
        this.rightSurface = surfaceControl;
    }

    public final void setTopSurface(SurfaceControl surfaceControl) {
        this.topSurface = surfaceControl;
    }

    public String toString() {
        return "LetterboxSurfaces(leftSurface=" + this.leftSurface + ", topSurface=" + this.topSurface + ", rightSurface=" + this.rightSurface + ", bottomSurface=" + this.bottomSurface + ")";
    }

    public LetterboxSurfaces(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, SurfaceControl surfaceControl4) {
        this.leftSurface = surfaceControl;
        this.topSurface = surfaceControl2;
        this.rightSurface = surfaceControl3;
        this.bottomSurface = surfaceControl4;
    }

    public LetterboxSurfaces() {
        this(null, null, null, null, 15, null);
    }
}
