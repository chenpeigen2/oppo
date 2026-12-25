package com.oplusos.systemui.common.model;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import java.io.Serializable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Loc implements Serializable {
    public static final Companion Companion = new Companion();
    private static final long serialVersionUID = 1;
    private final int pageIndex;
    private final int startCol;
    private final int startRow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public Loc(int i, int i2, int i3) {
        this.pageIndex = i;
        this.startCol = i2;
        this.startRow = i3;
    }

    public final Loc copy(int i, int i2, int i3) {
        return new Loc(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Loc)) {
            return false;
        }
        Loc loc = (Loc) obj;
        return this.pageIndex == loc.pageIndex && this.startCol == loc.startCol && this.startRow == loc.startRow;
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final int getStartCol() {
        return this.startCol;
    }

    public final int getStartRow() {
        return this.startRow;
    }

    public final int hashCode() {
        return Integer.hashCode(this.startRow) + MonoSpline$$ExternalSyntheticOutline0.m(this.startCol, Integer.hashCode(this.pageIndex) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Loc(pageIndex=");
        sb.append(this.pageIndex);
        sb.append(", startCol=");
        sb.append(this.startCol);
        sb.append(", startRow=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.startRow, ')');
    }
}
