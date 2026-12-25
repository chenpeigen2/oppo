package com.android.systemui.statusbar.phone;

import android.app.Fragment;
import android.app.TaskInfo;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.composefragment.QSFragmentCompose;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.android.systemui.shade.ShadeSurface;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.NotificationLaunchAnimatorControllerProvider;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.wm.shell.startingsurface.StartingSurface;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusCentralSurfacesEx {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public final int fadeKeyguardDuration(Context context) {
            return !ScrimUtil.isMiddleOrHighAnimLevel(context, false) ? 250 : 300;
        }
    }

    public void collapseShadePanel() {
    }

    public QS createDefaultQSFragment(FragmentService fragmentService, NotificationShadeWindowView notificationShadeWindowView, boolean z) {
        FragmentHostManager fragmentHostManager = fragmentService.getFragmentHostManager(notificationShadeWindowView);
        return (QS) fragmentHostManager.mPlugins.instantiate(fragmentHostManager.mContext, QSFragmentCompose.class.getName(), null);
    }

    public void dismissSettingsPanel(String str) {
    }

    public ActivityTransitionAnimator.Controller getAnimatorController(ExpandableNotificationRow expandableNotificationRow, NotificationLaunchAnimatorControllerProvider notificationLaunchAnimatorControllerProvider) {
        return notificationLaunchAnimatorControllerProvider.getAnimatorController(expandableNotificationRow, null);
    }

    public int getBackgroundColor(TaskInfo taskInfo, Optional<StartingSurface> optional) {
        return 0;
    }

    public Intent getDoubleTapPowerOpAppIntent(int i, int i2) {
        return null;
    }

    public boolean getIsPanelShowing() {
        return false;
    }

    public boolean getShouldBeKeyguard() {
        return false;
    }

    public void initKeyguard(NotificationShadeWindowViewController notificationShadeWindowViewController, NotificationPanelViewController notificationPanelViewController) {
    }

    public boolean isCustomizeKgdSwitchOFF() {
        return false;
    }

    public boolean isInBackGesture() {
        return false;
    }

    public boolean isInterceptScrimToUnlock() {
        return false;
    }

    public boolean isPanoramicAodInShowWhenFpUnlock() {
        return false;
    }

    public boolean isTransitionInterrupt(ShadeSurface shadeSurface) {
        return false;
    }

    public boolean isWakingFromFingerprintButNotUnlocking(boolean z) {
        return false;
    }

    public void onCentralSurfacesStartComplete(CentralSurfaces centralSurfaces, ActivityIntentHelper activityIntentHelper, NotificationActivityStarter notificationActivityStarter, NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationPanelViewController notificationPanelViewController) {
    }

    public void onScreenTurnedOff(boolean z) {
    }

    public void onStatusBarViewUpdated(PhoneStatusBarView phoneStatusBarView, PhoneStatusBarViewController phoneStatusBarViewController, PhoneStatusBarTransitions phoneStatusBarTransitions) {
    }

    public void setBrightnessMirrorController(Fragment fragment, MirrorController mirrorController) {
    }

    public void setShouldBeKeyguard(boolean z) {
    }

    public boolean shouldDeferHideKeyguardForRemoteAppOpen() {
        return false;
    }
}
