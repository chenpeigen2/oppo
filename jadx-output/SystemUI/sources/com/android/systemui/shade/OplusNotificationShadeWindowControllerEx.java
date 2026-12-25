package com.android.systemui.shade;

import android.content.Context;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.notification.NotificationEx;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusNotificationShadeWindowControllerEx implements NotificationEx {
    public void adjustShadeUxFlag(Context context, boolean z) {
    }

    public void applyWindowColorMode(NotificationShadeWindowState notificationShadeWindowState, WindowManager.LayoutParams layoutParams) {
    }

    public void attach(NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl) {
    }

    public void dump(PrintWriter printWriter, String[] strArr) {
    }

    public int getKeepKeyguardOnDuration() {
        return 0;
    }

    public int getKeyguardTurnOffDurationWhenWakingByNotification() {
        return 0;
    }

    public void hideViewIfNeeded() {
    }

    public boolean isErrorFpTouchWhenScreenOff(NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl) {
        return false;
    }

    public boolean isKeepKeyguardOn() {
        return false;
    }

    public boolean isOneshotFollowHandle() {
        return false;
    }

    public boolean isPowerBlock() {
        return false;
    }

    public boolean isShadeExpandedFromOtherScene(NotificationShadeWindowState notificationShadeWindowState, NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl) {
        return false;
    }

    public boolean isWakingByNotification() {
        return false;
    }

    public void logShadeFocusable(NotificationShadeWindowState notificationShadeWindowState, int i) {
    }

    public void logShadeVisible(NotificationShadeWindowState notificationShadeWindowState, boolean z) {
    }

    public void refreshRealPowerBlock(boolean z, NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl) {
    }

    public void restrainNavigationBarInvertColor(boolean z, boolean z2) {
    }

    public void setKeepKeyguardOn(int i) {
    }

    public void setNotificationShadeSurfaceAlpha(float f) {
    }

    public void setPowerBlock(boolean z, NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl) {
    }

    public void setSoftInputMode(WindowManager.LayoutParams layoutParams) {
    }

    public void setUpNotificationShadeView(ViewGroup viewGroup) {
    }

    public boolean shouldShowWallpaper(boolean z, NotificationShadeWindowState notificationShadeWindowState, KeyguardViewMediator keyguardViewMediator) {
        return !(!z || notificationShadeWindowState.mediaBackdropShowing || notificationShadeWindowState.lightRevealScrimOpaque) || keyguardViewMediator.mSurfaceBehindRemoteAnimationRunning;
    }

    public void showWallpaperBeforeScreenOn(NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl) {
    }

    public void updateBackGestureEnable(NotificationShadeWindowState notificationShadeWindowState) {
    }

    public void updateColorMode(boolean z, WindowManager.LayoutParams layoutParams) {
    }

    public void updatePrivateFlags(WindowManager.LayoutParams layoutParams) {
    }

    public boolean useCustomScreenOffTimeout(Context context) {
        return false;
    }
}
