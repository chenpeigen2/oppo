package com.android.wm.shell.common.split;

import android.content.res.Resources;
import com.android.wm.shell.R;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.SplitToggleHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class DividerRoundedCornerExt {
    private final boolean mEnable = SplitToggleHelper.getInstance().mHasColorSplitFeature;

    public int getDividerBackground(Resources resources) {
        return this.mEnable ? resources.getColor(R.color.oplus_split_divider_background, null) : resources.getColor(R.color.split_divider_background, null);
    }

    public int getDividerSize(Resources resources) {
        return DividerUtils.getDividerSize(resources);
    }
}
