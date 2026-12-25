package com.android.systemui.statusbar.notification.headsup;

import android.content.Context;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.R;
import com.android.systemui.statusbar.ui.SystemBarUtilsProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HeadsUpAnimator {
    public int headsUpAppearHeightBottom;
    public int headsUpAppearStartAboveScreen;
    public int stackTopMargin;
    public int statusBarHeight;
    private final SystemBarUtilsProxy systemBarUtilsProxy;

    public HeadsUpAnimator(Context context, SystemBarUtilsProxy systemBarUtilsProxy) {
        this.systemBarUtilsProxy = systemBarUtilsProxy;
        this.headsUpAppearStartAboveScreen = context.getResources().getDimensionPixelSize(R.dimen.heads_up_appear_y_above_screen);
        this.statusBarHeight = systemBarUtilsProxy != null ? systemBarUtilsProxy.getStatusBarHeight(null) : SystemBarUtils.getStatusBarHeight(context);
    }

    public final int getHeadsUpAppearHeightBottom() {
        return this.headsUpAppearHeightBottom;
    }

    public final int getStackTopMargin() {
        return this.stackTopMargin;
    }

    public final void setHeadsUpAppearHeightBottom(int i) {
        this.headsUpAppearHeightBottom = i;
    }

    public final void setStackTopMargin(int i) {
        this.stackTopMargin = i;
    }

    public final void updateResources(Context context) {
        this.headsUpAppearStartAboveScreen = context.getResources().getDimensionPixelSize(R.dimen.heads_up_appear_y_above_screen);
        SystemBarUtilsProxy systemBarUtilsProxy = this.systemBarUtilsProxy;
        this.statusBarHeight = systemBarUtilsProxy != null ? systemBarUtilsProxy.getStatusBarHeight(null) : SystemBarUtils.getStatusBarHeight(context);
    }
}
