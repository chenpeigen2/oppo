package com.android.compose.layout;

import android.graphics.Point;
import androidx.compose.ui.unit.IntSize;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContainerPlacement {
    private final Point offset;
    public final long size;

    public ContainerPlacement(long j, Point point) {
        this.size = j;
        this.offset = point;
    }

    public final Point component2() {
        return this.offset;
    }

    /* renamed from: copy-viCIZxY, reason: not valid java name */
    public final ContainerPlacement m4967copyviCIZxY(long j, Point point) {
        return new ContainerPlacement(j, point);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContainerPlacement)) {
            return false;
        }
        ContainerPlacement containerPlacement = (ContainerPlacement) obj;
        return IntSize.m4575equalsimpl0(this.size, containerPlacement.size) && Intrinsics.areEqual(this.offset, containerPlacement.offset);
    }

    public final Point getOffset() {
        return this.offset;
    }

    /* renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m4968getSizeYbymL2g() {
        return this.size;
    }

    public final int hashCode() {
        return this.offset.hashCode() + (Long.hashCode(this.size) * 31);
    }

    public String toString() {
        return "ContainerPlacement(size=" + IntSize.m4576toStringimpl(this.size) + ", offset=" + this.offset + ")";
    }
}
