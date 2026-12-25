package com.coui.component.responsiveui.layoutgrid;

import android.content.Context;
import android.util.Log;
import com.android.systemui.R;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.coui.component.responsiveui.window.WindowSizeClass;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LayoutGridSystem implements ILayoutGrid {
    public static final Companion Companion = new Companion(null);
    public static final boolean DEBUG;
    private static final String TAG = "LayoutGridSystem";
    public int gutterPixel;
    public LayoutGrid layoutGrid;
    public int layoutGridWidthPixel;
    private final int[] marginPixel = new int[MarginType.values().length];
    private MarginType selectedMargin = MarginType.MARGIN_LARGE;
    private IColumnsWidthCalculator columnsWidthCalculator = new AccumulationCalculator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        DEBUG = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable(TAG, 3);
    }

    public LayoutGridSystem(Context context, WindowSizeClass windowSizeClass, int i) {
        rebuild(context, windowSizeClass, i);
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int[][] allColumnWidth() {
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            layoutGrid = null;
        }
        return layoutGrid.getColumnsWidth();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int[] allMargin() {
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            layoutGrid = null;
        }
        return layoutGrid.getMargin();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public ILayoutGrid chooseMargin(MarginType marginType) {
        this.selectedMargin = marginType;
        return this;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int columnCount() {
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            layoutGrid = null;
        }
        return layoutGrid.getColumnCount();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int[] columnWidth() {
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            layoutGrid = null;
        }
        return layoutGrid.getColumnsWidth()[this.selectedMargin.ordinal()];
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int gutter() {
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            layoutGrid = null;
        }
        return layoutGrid.getGutter();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int layoutGridWindowWidth() {
        return this.layoutGridWidthPixel;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int margin() {
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            layoutGrid = null;
        }
        return layoutGrid.getMargin()[this.selectedMargin.ordinal()];
    }

    public final void rebuild(Context context, WindowSizeClass windowSizeClass, int i) {
        MarginType[] marginTypeArrValues = MarginType.values();
        int length = marginTypeArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            MarginType marginType = marginTypeArrValues[i2];
            int[] iArr = this.marginPixel;
            int iOrdinal = marginType.ordinal();
            WindowTotalSizeClass windowTotalSizeClass = windowSizeClass.getWindowTotalSizeClass();
            iArr[iOrdinal] = Intrinsics.areEqual(windowTotalSizeClass, WindowTotalSizeClass.Compact) ? context.getResources().getDimensionPixelSize(marginType.resId()[0]) : Intrinsics.areEqual(windowTotalSizeClass, WindowTotalSizeClass.Expanded) ? context.getResources().getDimensionPixelSize(marginType.resId()[2]) : context.getResources().getDimensionPixelSize(marginType.resId()[1]);
            i2++;
        }
        this.gutterPixel = Intrinsics.areEqual(windowSizeClass.getWindowTotalSizeClass(), WindowTotalSizeClass.Expanded) ? context.getResources().getDimensionPixelSize(R.dimen.layout_grid_gutter_expanded) : context.getResources().getDimensionPixelSize(R.dimen.layout_grid_gutter);
        this.layoutGridWidthPixel = i;
        WindowTotalSizeClass windowTotalSizeClass2 = windowSizeClass.getWindowTotalSizeClass();
        IColumnsWidthCalculator iColumnsWidthCalculator = this.columnsWidthCalculator;
        int i3 = Intrinsics.areEqual(windowTotalSizeClass2, WindowTotalSizeClass.Compact) ? 4 : Intrinsics.areEqual(windowTotalSizeClass2, WindowTotalSizeClass.MediumLandScape) ? true : Intrinsics.areEqual(windowTotalSizeClass2, WindowTotalSizeClass.MediumPortrait) ? true : Intrinsics.areEqual(windowTotalSizeClass2, WindowTotalSizeClass.MediumSquare) ? true : Intrinsics.areEqual(windowTotalSizeClass2, WindowTotalSizeClass.ExpandedLandPortrait) ? true : Intrinsics.areEqual(windowTotalSizeClass2, WindowTotalSizeClass.ExpandedPortrait) ? 8 : 12;
        MarginType[] marginTypeArrValues2 = MarginType.values();
        int length2 = marginTypeArrValues2.length;
        int[][] iArr2 = new int[length2][];
        for (int i4 = 0; i4 < length2; i4++) {
            iArr2[i4] = new int[i3];
        }
        for (MarginType marginType2 : marginTypeArrValues2) {
            iArr2[marginType2.ordinal()] = iColumnsWidthCalculator.calculate(this.layoutGridWidthPixel, this.marginPixel[marginType2.ordinal()], this.gutterPixel, i3);
        }
        LayoutGrid layoutGrid = new LayoutGrid(i3, iArr2, this.gutterPixel, this.marginPixel);
        if (DEBUG) {
            Log.d(TAG, "[calculateLayoutGrid] widthSizeClass: " + windowTotalSizeClass2 + ", layoutGridWindowWidth: " + this.layoutGridWidthPixel + ", " + layoutGrid);
        }
        this.layoutGrid = layoutGrid;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("layout-grid width = ");
        sb.append(this.layoutGridWidthPixel);
        sb.append(", current margin = ");
        sb.append(margin());
        sb.append(", all margin = ");
        sb.append(allMargin());
        sb.append(", ");
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            layoutGrid = null;
        }
        sb.append(layoutGrid);
        return sb.toString();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int width(int i, int i2) {
        int i3 = i > i2 ? i2 : i;
        if (i < i2) {
            i = i2;
        }
        if (i3 < 0) {
            Path$$ExternalSyntheticBUOutline0.m("column index must not be negative");
            return 0;
        }
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            layoutGrid = null;
        }
        int columnCount = layoutGrid.getColumnCount();
        LayoutGrid layoutGrid2 = this.layoutGrid;
        if (i >= columnCount) {
            StringBuilder sb = new StringBuilder("column index must be less than ");
            sb.append((layoutGrid2 != null ? layoutGrid2 : null).getColumnCount());
            throw new IllegalArgumentException(sb.toString());
        }
        int i4 = i - i3;
        if (layoutGrid2 == null) {
            layoutGrid2 = null;
        }
        int gutter = i4 * layoutGrid2.getGutter();
        if (i3 <= i) {
            while (true) {
                LayoutGrid layoutGrid3 = this.layoutGrid;
                if (layoutGrid3 == null) {
                    layoutGrid3 = null;
                }
                gutter += layoutGrid3.getColumnsWidth()[this.selectedMargin.ordinal()][i3];
                if (i3 == i) {
                    break;
                }
                i3++;
            }
        }
        return gutter;
    }
}
