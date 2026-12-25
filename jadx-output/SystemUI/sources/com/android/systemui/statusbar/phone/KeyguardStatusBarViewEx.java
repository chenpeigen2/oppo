package com.android.systemui.statusbar.phone;

import android.graphics.Rect;
import android.view.DisplayCutout;
import android.view.ViewGroup;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import java.io.PrintWriter;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class KeyguardStatusBarViewEx {
    public void dump(PrintWriter printWriter, String[] strArr) {
    }

    public int getLastRotation() {
        return 0;
    }

    public float getPanelKgdAnimAlpha() {
        return 1.0f;
    }

    public boolean hookDozingState(boolean z) {
        return !z;
    }

    public void onAttachedToWindow() {
    }

    public void onDetachedFromWindow() {
    }

    public void onFinishInflate(KeyguardStatusBarView keyguardStatusBarView) {
    }

    public void onThemeChanged(TintedIconManager tintedIconManager) {
    }

    public void onViewAttached(KeyguardStatusBarViewController keyguardStatusBarViewController, TintedIconManager tintedIconManager) {
    }

    public void onViewDetached() {
    }

    public void setKeyguardStatusBarPadding() {
    }

    public void setNotificationPanelController(NotificationPanelViewController notificationPanelViewController) {
    }

    public void updateCustKeyguardStatusBarHeight(ViewGroup.LayoutParams layoutParams, DisplayCutout displayCutout) {
    }

    public void updateIconsAndTextColors(ArrayList<Rect> arrayList, float f, int i) {
    }

    public void updateLayoutParamsForCutout() {
    }

    public void updateLayoutParamsNoCutout() {
    }
}
