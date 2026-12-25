package com.android.wm.shell.common.split;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.wm.shell.R;
import com.android.wm.shell.splitscreen.DividerOrientation;
import com.oplus.splitscreen.SplitToggleHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class SplitWindowManagerExt {
    private final boolean mEnable = SplitToggleHelper.getInstance().mHasColorSplitFeature;

    public DividerView onCreateDividerView(Context context) {
        return (DividerView) LayoutInflater.from(context).inflate(DividerOrientation.isHorizontalDivision(context) ? R.layout.split_divider_tb : R.layout.split_divider_lr, (ViewGroup) null);
    }
}
