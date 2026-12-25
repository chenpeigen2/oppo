package com.oplus.systemui.plugins.qs;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.plugins.qs.widget.SpaceAllocator;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CellAreaConfig {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CellAreaConfig";
    public int aEditHeight;
    public int aMainHeight;
    public int aWidthLand;
    public SpaceAllocator.DynamicZone aZone;
    public int bottonZoneWidthLand;
    public int buttonZoneHeight;
    public int buttonZoneHeightNormal;
    public SpaceAllocator.DynamicZone c1Zone;
    public SpaceAllocator.DynamicZone c2Zone;
    public SpaceAllocator.DynamicZone c3Zone;
    public SpaceAllocator.DynamicZone c4Zone;
    public SpaceAllocator.DynamicZone c5Zone;
    private final CellAreaProvider cellAreaProvider;
    private final Context context;
    public int editABottomBorderMargin;
    public int editALeftBorderMargin;
    public int editATopBorderMargin;
    public int fHeight;
    public int gHeight;
    public int height;
    public int holeBottom;
    private Rect holeRect;
    public int indicatorHeight;
    public boolean isCenterHole;
    public boolean isEditMode;
    public boolean isLeftHole;
    public boolean isRightHole;
    public int mediumScreenMaxHeight;
    public int minMargin;
    public int personalBottomMinHeight;
    private OplusSeparateQSPlugin.IStub proxy;
    public int shortScreenMaxHeight;
    public int shortScreenMaxHeightWhenEdit;
    private final SpaceAllocator spaceAllocator = new SpaceAllocator();
    public int statusBarHeight;
    public int statusBarRealHeight;
    public int width;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public CellAreaConfig(Context context, CellAreaProvider cellAreaProvider) {
        this.context = context;
        this.cellAreaProvider = cellAreaProvider;
    }

    public final void bindStub(OplusSeparateQSPlugin.IStub iStub) {
        this.proxy = iStub;
    }

    public final void dump(PrintWriter printWriter, String[] strArr) {
        int aHeight = getAHeight();
        int bHeight = getBHeight();
        int i = this.statusBarHeight;
        int i2 = this.buttonZoneHeight;
        int i3 = this.editATopBorderMargin;
        int i4 = this.editABottomBorderMargin;
        int c1Height = getC1Height();
        int c2Height = getC2Height();
        int c3Height = getC3Height();
        int c4Height = getC4Height();
        int c5Height = getC5Height();
        int i5 = this.indicatorHeight;
        int i6 = this.gHeight;
        int i7 = this.minMargin;
        int i8 = this.width;
        int i9 = this.height;
        Resources resources = this.context.getResources();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("CellAreaConfig aHeight=", aHeight, bHeight, ", bHeight=", ", statusBarHeight=");
        RectList$$ExternalSyntheticOutline0.m(i, i2, ", buttonZoneHeight=", ", editATopBorderMargin=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i3, i4, ", editABottomBorderMargin=", ", c1Height=", sbM);
        RectList$$ExternalSyntheticOutline0.m(c1Height, c2Height, ", c2Height=", ", c3Height=", sbM);
        RectList$$ExternalSyntheticOutline0.m(c3Height, c4Height, ", c4Height=", ", c5Height=", sbM);
        RectList$$ExternalSyntheticOutline0.m(c5Height, i5, ", indicatorHeight=", ", gHeight=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i6, i7, ", minMargin=", ", width=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i8, i9, ", height=", " resource = ", sbM);
        sbM.append(resources);
        printWriter.println(sbM.toString());
        this.spaceAllocator.dump(printWriter, strArr);
    }

    public final int getACurH(boolean z, boolean z2) {
        int rotation = this.context.getDisplay().getRotation();
        if (z2) {
            return 0;
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet() && this.isCenterHole && rotation == 0) {
            return CellCalculatorManager.Companion.lockDpi(this.context, R.dimen.qs_panel_top_margin_center_hole_tablet) + this.holeBottom;
        }
        if (this.height >= this.shortScreenMaxHeight) {
            return CellCalculatorManager.Companion.lockDpi(this.context, R.dimen.qs_panel_status_bar_margin_top_max);
        }
        int i = this.holeBottom;
        if (i > 0 && !z) {
            return CellCalculatorManager.Companion.lockDpi(this.context, R.dimen.qs_panel_status_bar_margin_top_fixed) + i;
        }
        Context context = this.context;
        return z ? CellCalculatorManager.Companion.lockDpi(context, R.dimen.qs_panel_status_bar_margin_top_fixed) : CellCalculatorManager.Companion.lockDpi(context, R.dimen.qs_panel_status_bar_margin_top_max);
    }

    public final int getAEditHeight() {
        return this.aEditHeight;
    }

    public final int getAHeight() {
        SpaceAllocator.DynamicZone dynamicZone = this.aZone;
        if (dynamicZone == null) {
            dynamicZone = null;
        }
        return dynamicZone.getCurH();
    }

    public final int getAMainHeight() {
        return this.aMainHeight;
    }

    public final int getAPersonalHeight() {
        return this.editATopBorderMargin + this.editABottomBorderMargin + CellCalculatorManager.Companion.getInstance(this.context).cellZoneHeight(false, true, true);
    }

    public final int getAWidthLand() {
        int i = this.aWidthLand;
        if (i != 0) {
            return i;
        }
        if (!((Boolean) CellAreaConfig$$ExternalSyntheticOutline0.m(OplusQSSpecialModeProvider.Companion)).booleanValue()) {
            return this.aWidthLand;
        }
        int aCurH = getACurH(false, false);
        if (aCurH != 0) {
            this.aWidthLand = aCurH;
        }
        return this.aWidthLand;
    }

    public final int getBHeight() {
        int i = this.statusBarHeight + this.buttonZoneHeight;
        SpaceAllocator.DynamicZone dynamicZone = this.c5Zone;
        if (dynamicZone == null) {
            dynamicZone = null;
        }
        return dynamicZone.getCurH() + i;
    }

    public final int getBOtherHeight() {
        return CellCalculatorManager.Companion.getInstance(this.context).cellZoneHeight(false, false, true);
    }

    public final int getBottomHeight() {
        return getC1Height() + this.gHeight;
    }

    public final int getBottonZoneWidthLand() {
        return this.bottonZoneWidthLand;
    }

    public final int getButtonZoneHeight() {
        return this.buttonZoneHeight;
    }

    public final int getButtonZoneHeightNormal() {
        return this.buttonZoneHeightNormal;
    }

    public final int getC1Height() {
        SpaceAllocator.DynamicZone dynamicZone = this.c1Zone;
        if (dynamicZone == null) {
            dynamicZone = null;
        }
        return dynamicZone.getCurH();
    }

    public final int getC2Height() {
        SpaceAllocator.DynamicZone dynamicZone = this.c2Zone;
        if (dynamicZone == null) {
            dynamicZone = null;
        }
        return dynamicZone.getCurH();
    }

    public final int getC3Height() {
        SpaceAllocator.DynamicZone dynamicZone = this.c3Zone;
        if (dynamicZone == null) {
            dynamicZone = null;
        }
        return dynamicZone.getCurH();
    }

    public final int getC4Height() {
        SpaceAllocator.DynamicZone dynamicZone = this.c4Zone;
        if (dynamicZone == null) {
            dynamicZone = null;
        }
        return dynamicZone.getCurH();
    }

    public final int getC5Height() {
        SpaceAllocator.DynamicZone dynamicZone = this.c5Zone;
        if (dynamicZone == null) {
            dynamicZone = null;
        }
        return dynamicZone.getCurH();
    }

    public final int getEditABottomBorderMargin() {
        return this.editABottomBorderMargin;
    }

    public final int getEditALeftBorderMargin() {
        return this.editALeftBorderMargin;
    }

    public final int getEditATopBorderMargin() {
        return this.editATopBorderMargin;
    }

    public final int getFHeight() {
        return this.fHeight;
    }

    public final int getGHeight() {
        return this.gHeight;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getHoleBottom() {
        return this.holeBottom;
    }

    public final int getIndicatorHeight() {
        return this.indicatorHeight;
    }

    public final int getMinMargin() {
        return this.minMargin;
    }

    public final int getPersonalBottomMinHeight() {
        return this.personalBottomMinHeight;
    }

    public final int getStatusBarHeight() {
        return this.statusBarHeight;
    }

    public final int getStatusBarRealHeight() {
        return this.statusBarRealHeight;
    }

    public final int getWidth() {
        return this.width;
    }

    public final Point personalCellPortLoc(int i, int i2) {
        CellCalculatorManager.Companion companion = CellCalculatorManager.Companion;
        SpanSize spanSize = companion.getInstance(this.context).getGridInfo(false, true).get(0);
        CellCalculatorManager.CellSize cellSize = companion.getInstance(this.context).getCellSize(true);
        if (i2 < 0 || i2 > spanSize.getRowSpan() - 1 || i < 0 || i > spanSize.getColSpan() - 1) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, i, "personalCellPortLoc()-> wrong param row=", ", col="), null, 8);
            return new Point(0, 0);
        }
        int c2Height = getC2Height() + getC5Height() + getAHeight() + this.statusBarHeight + this.buttonZoneHeight + this.editATopBorderMargin;
        return new Point((cellSize.getCellWidth() * i) + this.minMargin, (cellSize.getCellHeight() * i2) + c2Height);
    }

    public final void setAWidthLand(int i) {
        this.aWidthLand = i;
    }

    public final void setBottonZoneWidthLand(int i) {
        this.bottonZoneWidthLand = i;
    }

    public final void setEditMode(boolean z) {
        this.isEditMode = z;
    }

    public final void setPersonalBottomMinHeight(int i) {
        this.personalBottomMinHeight = i;
    }

    public final void setStatusBarRealHeight(int i) {
        this.statusBarRealHeight = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void update() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.CellAreaConfig.update():void");
    }
}
