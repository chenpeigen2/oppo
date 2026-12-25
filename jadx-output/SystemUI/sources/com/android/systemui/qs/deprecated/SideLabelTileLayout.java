package com.android.systemui.qs.deprecated;

import android.content.Context;
import android.util.AttributeSet;
import com.android.systemui.DependencyEx;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.logging.QSLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class SideLabelTileLayout extends TileLayout {
    public SideLabelTileLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.systemui.qs.deprecated.TileLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getSuperPowerSaveRepository().getInSuperPowerSaveMode()) {
            int size = this.mRecords.size();
            if (size == 0) {
                this.mColumns = 4;
            } else {
                int measuredWidth = (((getMeasuredWidth() - getPaddingStart()) - getPaddingEnd()) - (this.mSidePadding * 2)) - (this.mCellWidth * size);
                if (measuredWidth > 0) {
                    int i5 = size - 1;
                    if (1 >= i5) {
                        i5 = 1;
                    }
                    this.mCellMarginHorizontal = measuredWidth / i5;
                    this.mColumns = size;
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.android.systemui.qs.deprecated.TileLayout, com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public /* bridge */ /* synthetic */ void setLogger(QSLogger qSLogger) {
        super.setLogger(qSLogger);
    }
}
