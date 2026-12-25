package com.android.systemui.statusbar.ui;

import android.content.Context;
import android.graphics.Insets;
import android.view.DisplayCutout;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SystemBarUtilsProxyImpl implements SystemBarUtilsProxy {
    private final Context appContext;

    public SystemBarUtilsProxyImpl(Context context) {
        this.appContext = context;
    }

    @Override // com.android.systemui.statusbar.ui.SystemBarUtilsProxy
    public int getStatusBarHeaderHeightKeyguard(Context context) {
        Insets waterfallInsets;
        if (context == null) {
            context = this.appContext;
        }
        DisplayCutout cutout = context.getDisplay().getCutout();
        return Math.max(getStatusBarHeight(null), context.getResources().getDimensionPixelSize(R.dimen.status_bar_header_height_keyguard) + ((cutout == null || (waterfallInsets = cutout.getWaterfallInsets()) == null) ? 0 : waterfallInsets.top));
    }

    @Override // com.android.systemui.statusbar.ui.SystemBarUtilsProxy
    public int getStatusBarHeight(Context context) {
        if (context == null) {
            context = this.appContext;
        }
        return SystemBarUtils.getStatusBarHeight(context);
    }
}
