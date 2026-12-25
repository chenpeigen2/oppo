package com.oplus.systemui;

import android.content.Context;
import com.android.systemui.accessibility.AccessibilityDependencyEx;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.policy.BatteryController;
import com.oplus.systemui.OplusDependencyImpl;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyExImpl;
import com.oplus.systemui.recents.LauncherNotifyExImpl;
import com.oplus.systemui.recents.SecondaryHomeServiceExImpl;
import com.oplus.systemui.util.MessageQueueDumpUtilExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusDependencyImpl$$ExternalSyntheticLambda4 implements OplusDependencyImpl.LazyDependencyCreator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusDependencyImpl f$0;

    public /* synthetic */ OplusDependencyImpl$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
    public final Object createDependency(Context context) {
        int i = this.$r8$classId;
        OplusDependencyImpl oplusDependencyImpl = this.f$0;
        switch (i) {
            case 0:
                return (BatteryController) oplusDependencyImpl.mBatteryController.get();
            case 1:
                return (OplusFlavorManager) oplusDependencyImpl.mOplusFlavorManager.get();
            case 2:
                return (SecondaryHomeServiceExImpl) oplusDependencyImpl.mSecondaryHomeService.get();
            case 3:
                return oplusDependencyImpl.mScreenLifecycle.get();
            case 4:
                return (OplusKeyboardShortcutsDependencyExImpl) oplusDependencyImpl.OplusKeyboardShortcutsEx.get();
            case 5:
                return (LauncherNotifyExImpl) oplusDependencyImpl.mLauncherNotifyEx.get();
            case 6:
                return (MessageQueueDumpUtilExImpl) oplusDependencyImpl.mMessageQueueDumpUtilExLazy.get();
            case 7:
                return oplusDependencyImpl.mPanelAnimationEx.get();
            case 8:
                return oplusDependencyImpl.mScrimControllerEx.get();
            case 9:
                return oplusDependencyImpl.mBlurUtils.get();
            case 10:
                return oplusDependencyImpl.mPlatformBlurManager.get();
            case 11:
                return oplusDependencyImpl.mOplusPeopleSpaceWidgetManagerExLazy.get();
            case 12:
                return oplusDependencyImpl.mStackedNotificationEx.get();
            case 13:
                return oplusDependencyImpl.mBinderCacheManger.get();
            case 14:
                return oplusDependencyImpl.mMediaCarouselControllerExImp.get();
            case 15:
                return oplusDependencyImpl.mNotificationClickNotifier.get();
            case 16:
                return oplusDependencyImpl.mNotificationVisibilityProviderImp.get();
            case 17:
                return oplusDependencyImpl.mOplusSimpleQSFakeController.get();
            case 18:
                return oplusDependencyImpl.mClockSecondsViewBinder.get();
            case 19:
                return oplusDependencyImpl.mOplusQSActivityStarter.get();
            case 20:
                return (AccessibilityDependencyEx) oplusDependencyImpl.mAccessibilityDependencyExImpl.get();
            case 21:
                return oplusDependencyImpl.mOplusKeyguardOrientationManager.get();
            case 22:
                return oplusDependencyImpl.mConfigurationController.get();
            case 23:
                return oplusDependencyImpl.mImeSwitcherMenuUiExtImpl.get();
            case 24:
                return (CentralSurfacesImpl) oplusDependencyImpl.mCentralSurfacesImpl.get();
            case 25:
                return oplusDependencyImpl.mOneShotAnimState.get();
            case 26:
                return oplusDependencyImpl.mOneShotMaskCoordinator.get();
            case 27:
                return oplusDependencyImpl.mWallpaperBlurManager.get();
            case 28:
                return oplusDependencyImpl.mSwitchCameraPreviewStartable.get();
            default:
                return (NavigationBarDependencyEx) oplusDependencyImpl.mNavBarBarDependencyExImpl.get();
        }
    }
}
