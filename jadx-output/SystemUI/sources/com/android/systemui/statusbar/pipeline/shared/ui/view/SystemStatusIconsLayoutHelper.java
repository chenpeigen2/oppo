package com.android.systemui.statusbar.pipeline.shared.ui.view;

import android.widget.LinearLayout;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SystemStatusIconsLayoutHelper {
    public static final SystemStatusIconsLayoutHelper INSTANCE = new SystemStatusIconsLayoutHelper();

    public static final void configurePaddingForNewStatusBarIcons(LinearLayout linearLayout) {
        linearLayout.setPaddingRelative(linearLayout.getPaddingStart(), linearLayout.getPaddingTop(), linearLayout.getContext().getResources().getDimensionPixelSize(R.dimen.signal_cluster_battery_padding_new), linearLayout.getPaddingBottom());
    }
}
