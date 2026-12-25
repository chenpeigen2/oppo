package com.coui.component.responsiveui.layoutgrid;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.collections.ArraysKt__ArraysJVMKt;
import kotlin.collections.ArraysKt__ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class LayoutGrid {
    public int columnCount;
    private int[][] columnsWidth;
    public int gutter;
    private int[] margin;

    public LayoutGrid(int i, int[][] iArr, int i2, int[] iArr2) {
        this.columnCount = i;
        this.columnsWidth = iArr;
        this.gutter = i2;
        this.margin = iArr2;
    }

    public static /* synthetic */ LayoutGrid copy$default(LayoutGrid layoutGrid, int i, int[][] iArr, int i2, int[] iArr2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = layoutGrid.columnCount;
        }
        if ((i3 & 2) != 0) {
            iArr = layoutGrid.columnsWidth;
        }
        if ((i3 & 4) != 0) {
            i2 = layoutGrid.gutter;
        }
        if ((i3 & 8) != 0) {
            iArr2 = layoutGrid.margin;
        }
        return layoutGrid.copy(i, iArr, i2, iArr2);
    }

    public final int component1() {
        return this.columnCount;
    }

    public final int[][] component2() {
        return this.columnsWidth;
    }

    public final int component3() {
        return this.gutter;
    }

    public final int[] component4() {
        return this.margin;
    }

    public final LayoutGrid copy(int i, int[][] iArr, int i2, int[] iArr2) {
        return new LayoutGrid(i, iArr, i2, iArr2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!LayoutGrid.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        LayoutGrid layoutGrid = (LayoutGrid) obj;
        return this.columnCount == layoutGrid.columnCount && ArraysKt__ArraysKt.contentDeepEquals(this.columnsWidth, layoutGrid.columnsWidth) && this.gutter == layoutGrid.gutter && Arrays.equals(this.margin, layoutGrid.margin);
    }

    public final int getColumnCount() {
        return this.columnCount;
    }

    public final int[][] getColumnsWidth() {
        return this.columnsWidth;
    }

    public final int getGutter() {
        return this.gutter;
    }

    public final int[] getMargin() {
        return this.margin;
    }

    public int hashCode() {
        return Arrays.hashCode(this.margin) + ((((ArraysKt__ArraysJVMKt.contentDeepHashCode(this.columnsWidth) + (this.columnCount * 31)) * 31) + this.gutter) * 31);
    }

    public final void setColumnCount(int i) {
        this.columnCount = i;
    }

    public final void setColumnsWidth(int[][] iArr) {
        this.columnsWidth = iArr;
    }

    public final void setGutter(int i) {
        this.gutter = i;
    }

    public final void setMargin(int[] iArr) {
        this.margin = iArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(SurfaceContainer$$ExternalSyntheticOutline0.m(this.columnCount, ", ", new StringBuilder("[LayoutGrid] columnCount = ")));
        stringBuffer.append("gutter = " + this.gutter + ", ");
        stringBuffer.append("margins = " + ArraysKt___ArraysJvmKt.asList(this.margin) + ", ");
        stringBuffer.append("columnWidth = [");
        for (int[] iArr : this.columnsWidth) {
            stringBuffer.append(ArraysKt___ArraysJvmKt.asList(iArr).toString());
            stringBuffer.append(", ");
        }
        stringBuffer.delete(StringsKt__StringsKt.getLastIndex(stringBuffer) - 1, StringsKt__StringsKt.getLastIndex(stringBuffer) + 1);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
