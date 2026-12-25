package com.android.systemui.qs.deprecated;

import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.FontSizeUtils;
import com.android.systemui.R;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.QSTileView;
import com.android.systemui.qs.deprecated.QSPanel;
import com.android.systemui.qs.deprecated.QSPanelControllerBase;
import com.android.systemui.qs.logging.QSLogger;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class TileLayout extends ViewGroup implements QSPanel.QSTileLayout {
    public int mCellHeight;
    public int mCellMarginHorizontal;
    public int mCellMarginVertical;
    public int mCellWidth;
    public int mColumns;
    public int mEstimatedCellHeight;
    public final boolean mLessRows;
    public boolean mListening;
    public int mMaxAllowedRows;
    public int mMaxColumns;
    public int mMinRows;
    public final ArrayList mRecords;
    public int mResourceCellHeight;
    public final int mResourceCellHeightResId;
    public int mResourceColumns;
    public int mRows;
    public int mSidePadding;
    public float mSquishinessFraction;
    public final TextView mTempTextView;

    public TileLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mResourceCellHeightResId = R.dimen.qs_tile_height;
        this.mRows = 1;
        this.mRecords = new ArrayList();
        this.mMaxAllowedRows = 3;
        this.mMinRows = 1;
        this.mMaxColumns = 100;
        this.mSquishinessFraction = 1.0f;
        this.mLessRows = Settings.System.getInt(context.getContentResolver(), "qs_less_rows", 0) != 0;
        this.mTempTextView = new TextView(context);
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final void addTile(QSPanelControllerBase.TileRecord tileRecord) {
        this.mRecords.add(tileRecord);
        tileRecord.tile.setListening(this, this.mListening);
        addTileView(tileRecord);
    }

    public void addTileView(QSPanelControllerBase.TileRecord tileRecord) {
        addView(tileRecord.tileView);
    }

    public int getCellHeight() {
        return Math.max(this.mResourceCellHeight, this.mEstimatedCellHeight);
    }

    public int getColumnStart(int i) {
        return (i * this.mCellWidth) + getPaddingStart() + this.mSidePadding;
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public int getMaxColumns() {
        return this.mMaxColumns;
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public int getMinRows() {
        return this.mMinRows;
    }

    public int getNumVisibleTiles() {
        return this.mRecords.size();
    }

    public float getSquishinessFraction() {
        return this.mSquishinessFraction;
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public int getTilesHeight() {
        return getPaddingBottom();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void layoutTileRecords(int i, boolean z) {
        boolean z2 = getLayoutDirection() == 1;
        int iMin = Math.min(i, this.mRows * this.mColumns);
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < iMin) {
            if (i3 == this.mColumns) {
                i4++;
                i3 = 0;
            }
            QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) this.mRecords.get(i2);
            int i5 = (int) (((this.mCellHeight * ((this.mSquishinessFraction * 0.9f) + 0.1f)) + this.mCellMarginVertical) * i4);
            int columnStart = getColumnStart(z2 ? (this.mColumns - i3) - 1 : i3);
            int i6 = this.mCellWidth + columnStart;
            QSTileView qSTileView = tileRecord.tileView;
            int measuredHeight = qSTileView.getMeasuredHeight() + i5;
            if (z) {
                qSTileView.layout(columnStart, i5, i6, measuredHeight);
            } else {
                qSTileView.setLeftTopRightBottom(columnStart, i5, i6, measuredHeight);
            }
            qSTileView.setPosition(i2);
            i2++;
            i3++;
        }
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final boolean needUpdateResources() {
        int i = this.mMaxAllowedRows;
        int iMax = Math.max(1, getResources().getInteger(R.integer.quick_settings_max_rows));
        if (this.mLessRows) {
            iMax = Math.max(this.mMinRows, iMax - 1);
        }
        return i != iMax;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        updateResources();
    }

    public final void onInitializeAccessibilityNodeInfoInternal(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfoInternal(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(new AccessibilityNodeInfo.CollectionInfo(this.mRecords.size(), 1, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        layoutTileRecords(this.mRecords.size(), true);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = this.mRecords.size();
        int size2 = View.MeasureSpec.getSize(i);
        int paddingStart = (size2 - getPaddingStart()) - getPaddingEnd();
        if (View.MeasureSpec.getMode(i2) == 0) {
            this.mRows = ((size + r11) - 1) / this.mColumns;
        }
        this.mCellWidth = (paddingStart - (this.mSidePadding * 2)) / this.mColumns;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getCellHeight(), 1073741824);
        ArrayList arrayList = this.mRecords;
        int size3 = arrayList.size();
        View viewUpdateAccessibilityOrder = this;
        int i3 = 0;
        while (i3 < size3) {
            Object obj = arrayList.get(i3);
            i3++;
            QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) obj;
            QSTileView qSTileView = tileRecord.tileView;
            QSTileView qSTileView2 = tileRecord.tileView;
            if (qSTileView.getVisibility() != 8) {
                qSTileView2.measure(View.MeasureSpec.makeMeasureSpec(this.mCellWidth, 1073741824), iMakeMeasureSpec);
                viewUpdateAccessibilityOrder = qSTileView2.updateAccessibilityOrder(viewUpdateAccessibilityOrder);
                this.mCellHeight = qSTileView2.getMeasuredHeight();
            }
        }
        int i4 = this.mCellHeight;
        int i5 = this.mCellMarginVertical;
        int i6 = ((i4 + i5) * this.mRows) - i5;
        setMeasuredDimension(size2, i6 >= 0 ? i6 : 0);
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((QSPanelControllerBase.TileRecord) obj).tile.setListening(this, false);
        }
        this.mRecords.clear();
        super.removeAllViews();
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final void removeTile(QSPanelControllerBase.TileRecord tileRecord) {
        this.mRecords.remove(tileRecord);
        tileRecord.tile.setListening(this, false);
        removeView(tileRecord.tileView);
    }

    public void setListening(boolean z, UiEventLogger uiEventLogger) {
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((QSPanelControllerBase.TileRecord) obj).tile.setListening(this, this.mListening);
        }
    }

    public /* bridge */ /* synthetic */ void setLogger(QSLogger qSLogger) {
        super.setLogger(qSLogger);
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public boolean setMaxColumns(int i) {
        this.mMaxColumns = i;
        return updateColumns();
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public boolean setMinRows(int i) {
        if (this.mMinRows == i) {
            return false;
        }
        this.mMinRows = i;
        updateResources();
        return true;
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public void setSquishinessFraction(float f) {
        if (Float.compare(this.mSquishinessFraction, f) == 0) {
            return;
        }
        this.mSquishinessFraction = f;
        layoutTileRecords(this.mRecords.size(), false);
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final void updateColor() {
        QSTile qSTile;
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) obj;
            QSTileView qSTileView = tileRecord.tileView;
            if (qSTileView != null && (qSTile = tileRecord.tile) != null) {
                qSTileView.onQsColorStateChanged(qSTile.getState());
            }
        }
    }

    public final boolean updateColumns() {
        int i = this.mColumns;
        this.mColumns = Math.min(this.mResourceColumns, this.mMaxColumns);
        LogUtil.i(LogUtil.TAG_QS, "TileLayout", "mResourceColumns: " + this.mResourceColumns + " mMaxColumns: " + this.mMaxColumns + " mColumns: " + this.mColumns);
        QsStatisticUtil.getTileInfoData().setQsTilesColumns(this.mColumns);
        return i != this.mColumns;
    }

    public boolean updateResources() throws Resources.NotFoundException {
        Resources resources = getResources();
        int integer = resources.getInteger(R.integer.quick_settings_num_columns);
        this.mResourceColumns = Math.max(4, integer);
        StringBuilder sb = new StringBuilder("updateResources, res= ");
        sb.append(resources);
        sb.append(" columns=");
        sb.append(integer);
        sb.append(" mResourceColumns=");
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mResourceColumns, LogUtil.TAG_QS, "TileLayout", sb);
        this.mResourceCellHeight = resources.getDimensionPixelSize(this.mResourceCellHeightResId);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.qs_tile_margin_horizontal);
        this.mCellMarginHorizontal = dimensionPixelSize;
        this.mSidePadding = dimensionPixelSize / 2;
        this.mCellMarginVertical = resources.getDimensionPixelSize(R.dimen.qs_tile_margin_vertical);
        int iMax = Math.max(1, resources.getInteger(R.integer.quick_settings_max_rows));
        if (this.mLessRows) {
            iMax = Math.max(this.mMinRows, iMax - 1);
        }
        this.mMaxAllowedRows = iMax;
        this.mTempTextView.dispatchConfigurationChanged(((ViewGroup) this).mContext.getResources().getConfiguration());
        FontSizeUtils.updateFontSize(this.mTempTextView, R.dimen.qs_tile_text_size);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.mTempTextView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        this.mEstimatedCellHeight = (((ViewGroup) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_tile_padding) * 2) + (this.mTempTextView.getMeasuredHeight() * 2);
        if (!updateColumns()) {
            return false;
        }
        requestLayout();
        return true;
    }

    public void setListening(boolean z) {
        setListening(z, null);
    }

    public TileLayout(Context context) {
        this(context, null);
    }
}
