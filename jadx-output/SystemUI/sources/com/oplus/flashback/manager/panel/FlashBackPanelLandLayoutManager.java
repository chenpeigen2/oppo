package com.oplus.flashback.manager.panel;

import android.widget.LinearLayout;
import com.oplus.flashback.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashBackPanelLandLayoutManager {
    public LinearLayout mPanelArrowLayoutLand;
    public LinearLayout mPanelArrowLayoutLandLeft;
    public int mPanelState;

    public LinearLayout getPanelArrowLayoutLand() {
        int i = this.mPanelState;
        if (i == 0) {
            LogUtils.d("FlashBackPanelLandLayoutManager", " return null because current state is null");
        } else {
            if (i == 10000) {
                return this.mPanelArrowLayoutLandLeft;
            }
            if (i == 10001) {
                return this.mPanelArrowLayoutLand;
            }
        }
        return this.mPanelArrowLayoutLand;
    }

    public int getPanelState() {
        return this.mPanelState;
    }
}
