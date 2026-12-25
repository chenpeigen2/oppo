package com.oplus.flashback.manager.panel;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.flashback.manager.DisplayConfigurationManager;
import com.oplus.flashback.settings.utils.SettingsUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashViewItemDecoration extends RecyclerView.ItemDecoration {
    public FlashViewsWindowManager mManager;
    public int mSpace;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        if (recyclerView.getChildAdapterPosition(view) != 0) {
            if (DisplayConfigurationManager.isPortrait()) {
                rect.setEmpty();
                rect.top = this.mSpace;
                return;
            }
            if (DisplayConfigurationManager.isLandscape$3()) {
                rect.setEmpty();
                boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
                boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
                boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(view.getContext());
                if ((zIsFoldDevice || zIsTabletDevice) && (!zIsFoldDevice || zIsFoldExpandMode)) {
                    rect.setEmpty();
                    rect.top = this.mSpace;
                    return;
                }
                boolean z = this.mManager.getPanelState() == 10000;
                int i = this.mSpace;
                if (z) {
                    rect.right = i;
                } else {
                    rect.left = i;
                }
            }
        }
    }

    public void setSpace(int i) {
        this.mSpace = i;
    }
}
