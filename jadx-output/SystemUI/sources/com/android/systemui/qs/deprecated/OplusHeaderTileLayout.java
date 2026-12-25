package com.android.systemui.qs.deprecated;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.QSTileView;
import com.android.systemui.qs.QSEvent;
import com.android.systemui.qs.deprecated.QSPanelControllerBase;
import com.android.systemui.qs.logging.QSLogger;
import com.oplus.systemui.qs.helper.OplusQSTileSizeHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusHeaderTileLayout extends TileLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusHeaderTileLayout";
    public int mPaddingAdjust;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusHeaderTileLayout(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 1;
        setLayoutParams(layoutParams);
        this.mPaddingAdjust = getResources().getDimensionPixelSize(R.dimen.op_qs_quick_tile_padding);
    }

    @Override // com.android.systemui.qs.deprecated.TileLayout
    public void addTileView(QSPanelControllerBase.TileRecord tileRecord) {
        addView(tileRecord.tileView, getChildCount(), new ViewGroup.LayoutParams(this.mCellWidth, this.mCellHeight));
    }

    @Override // com.android.systemui.qs.deprecated.TileLayout
    public final int getColumnStart(int i) {
        if (this.mColumns == 1) {
            return getPaddingStart() + this.mCellMarginHorizontal;
        }
        return ((this.mCellWidth + this.mCellMarginHorizontal) * i) + getPaddingStart() + this.mPaddingAdjust;
    }

    public final int getMPaddingAdjust() {
        return this.mPaddingAdjust;
    }

    @Override // com.android.systemui.qs.deprecated.TileLayout, com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public int getNumVisibleTiles() {
        return Math.min(this.mRecords.size(), this.mColumns);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        updateResources();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusHeaderTileLayout-->".concat(configuration.orientation + " mCellWidth=" + this.mCellWidth + " mCellHeight=" + this.mCellHeight));
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        updateResources();
    }

    @Override // com.android.systemui.qs.deprecated.TileLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ArrayList arrayList;
        int size = this.mRecords.size();
        int i5 = 0;
        if (size == 0) {
            this.mColumns = 0;
        } else {
            this.mPaddingAdjust = getResources().getDimensionPixelSize(R.dimen.op_qs_quick_tile_padding);
            int measuredWidth = ((getMeasuredWidth() - getPaddingStart()) - getPaddingEnd()) - (this.mPaddingAdjust * 2);
            int i6 = this.mCellWidth;
            int i7 = measuredWidth - (size * i6);
            if (i7 > 0) {
                int i8 = size - 1;
                if (1 >= i8) {
                    i8 = 1;
                }
                this.mCellMarginHorizontal = i7 / i8;
                this.mColumns = size;
            } else {
                if (i6 == 0) {
                    size = 1;
                } else {
                    int i9 = measuredWidth / i6;
                    if (size > i9) {
                        size = i9;
                    }
                }
                this.mColumns = size;
                this.mCellMarginHorizontal = (size == 1 || size == 0) ? (measuredWidth - i6) / 2 : (measuredWidth - (i6 * size)) / (size - 1);
            }
        }
        int size2 = this.mRecords.size();
        int i10 = 0;
        while (true) {
            arrayList = this.mRecords;
            int i11 = 8;
            if (i10 >= size2) {
                break;
            }
            QSTileView qSTileView = ((QSPanelControllerBase.TileRecord) arrayList.get(i10)).tileView;
            if (i10 < this.mColumns) {
                i11 = 0;
            }
            qSTileView.setVisibility(i11);
            i10++;
        }
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = this.mRecords;
            int size3 = arrayList2.size();
            View viewUpdateAccessibilityOrder = this;
            while (i5 < size3) {
                Object obj = arrayList2.get(i5);
                i5++;
                QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) obj;
                if (tileRecord.tileView.getVisibility() != 8) {
                    viewUpdateAccessibilityOrder = tileRecord.tileView.updateAccessibilityOrder(viewUpdateAccessibilityOrder);
                }
            }
            ((QSPanelControllerBase.TileRecord) OpaqueKey$$ExternalSyntheticOutline0.m(this.mRecords, 1)).tileView.setAccessibilityTraversalBefore(R.id.expand_indicator);
        }
        layoutTileRecords(this.mColumns, true);
    }

    @Override // com.android.systemui.qs.deprecated.TileLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Iterator it = this.mRecords.iterator();
        while (it.hasNext()) {
            QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) it.next();
            if (tileRecord.tileView.getVisibility() != 8) {
                tileRecord.tileView.measure(View.MeasureSpec.makeMeasureSpec(this.mCellWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mCellHeight, 1073741824));
            }
        }
        int i3 = this.mCellHeight;
        if (i3 < 0) {
            i3 = 0;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override // com.android.systemui.qs.deprecated.TileLayout, com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public void setListening(boolean z, UiEventLogger uiEventLogger) {
        boolean z2 = !this.mListening && z;
        super.setListening(z, uiEventLogger);
        if (!z2 || uiEventLogger == null) {
            return;
        }
        int numVisibleTiles = getNumVisibleTiles();
        for (int i = 0; i < numVisibleTiles; i++) {
            QSTile qSTile = ((QSPanelControllerBase.TileRecord) this.mRecords.get(i)).tile;
            uiEventLogger.logWithInstanceId(QSEvent.QQS_TILE_VISIBLE, 0, qSTile.getMetricsSpec(), qSTile.getInstanceId());
        }
    }

    @Override // com.android.systemui.qs.deprecated.TileLayout, com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public /* bridge */ /* synthetic */ void setLogger(QSLogger qSLogger) {
        super.setLogger(qSLogger);
    }

    public final void setMPaddingAdjust(int i) {
        this.mPaddingAdjust = i;
    }

    @Override // com.android.systemui.qs.deprecated.TileLayout, com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final boolean updateResources() {
        int qsTileSize = OplusQSTileSizeHelper.getQsTileSize(((ViewGroup) this).mContext, 1);
        this.mCellWidth = qsTileSize;
        this.mCellHeight = qsTileSize;
        return false;
    }
}
