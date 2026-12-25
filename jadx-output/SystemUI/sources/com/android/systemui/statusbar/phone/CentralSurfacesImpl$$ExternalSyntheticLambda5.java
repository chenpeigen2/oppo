package com.android.systemui.statusbar.phone;

import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.shade.CameraLauncher;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CentralSurfacesImpl f$0;

    public /* synthetic */ CentralSurfacesImpl$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        switch (i) {
            case 0:
                centralSurfacesImpl.checkBarModes$1();
                break;
            case 1:
                centralSurfacesImpl.mWakeUpCoordinator.setWakingUp(true);
                centralSurfacesImpl.updateIsKeyguard(false);
                DozeParameters dozeParameters = centralSurfacesImpl.mDozeParameters;
                boolean z = dozeParameters.getAlwaysOn() && !dozeParameters.getDisplayNeedsBlanking();
                centralSurfacesImpl.mShouldDelayLockscreenTransitionFromAod = z;
                if (!z) {
                    centralSurfacesImpl.mDozeServiceHost.stopDozing();
                    centralSurfacesImpl.updateNotificationPanelTouchState();
                    centralSurfacesImpl.mShadeTouchableRegionManager.updateTouchableRegion();
                    if (centralSurfacesImpl.mScreenOffAnimationController.shouldHideLightRevealScrimOnWakeUp()) {
                        centralSurfacesImpl.mShadeController.makeExpandedInvisible();
                        break;
                    }
                }
                break;
            case 2:
                UiEventLogger uiEventLogger = CentralSurfacesImpl.sUiEventLogger;
                centralSurfacesImpl.mDozeServiceHost.stopDozing();
                centralSurfacesImpl.updateNotificationPanelTouchState();
                centralSurfacesImpl.mShadeTouchableRegionManager.updateTouchableRegion();
                if (centralSurfacesImpl.mScreenOffAnimationController.shouldHideLightRevealScrimOnWakeUp()) {
                    centralSurfacesImpl.mShadeController.makeExpandedInvisible();
                    break;
                }
                break;
            case 3:
                UiEventLogger uiEventLogger2 = CentralSurfacesImpl.sUiEventLogger;
                centralSurfacesImpl.onLaunchTransitionFadingEnded();
                break;
            case 4:
                float wallpaperDimAmount = (!centralSurfacesImpl.mWallpaperSupported || centralSurfacesImpl.mWallpaperManager.lockScreenWallpaperExists()) ? centralSurfacesImpl.mWallpaperManager.getWallpaperDimAmount() : 0.0f;
                DelayableExecutor delayableExecutor = centralSurfacesImpl.mMainExecutor;
                CentralSurfacesImpl$$ExternalSyntheticLambda13 centralSurfacesImpl$$ExternalSyntheticLambda13 = new CentralSurfacesImpl$$ExternalSyntheticLambda13();
                centralSurfacesImpl$$ExternalSyntheticLambda13.f$0 = centralSurfacesImpl;
                centralSurfacesImpl$$ExternalSyntheticLambda13.f$1 = wallpaperDimAmount;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$$ExternalSyntheticLambda13);
                break;
            case 5:
                UiEventLogger uiEventLogger3 = CentralSurfacesImpl.sUiEventLogger;
                try {
                    centralSurfacesImpl.mDreamManager.awaken();
                    break;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            case 6:
                KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) centralSurfacesImpl.mKeyguardStateController;
                if (keyguardStateControllerImpl.mShowing && keyguardStateControllerImpl.mCanDismissLockScreen && !centralSurfacesImpl.mStatusBarKeyguardViewManager.needsFullscreenBouncer()) {
                    Log.d("CentralSurfaces", "try to fast unlock for slide up");
                    centralSurfacesImpl.mPendingSlideUpUnlock = true;
                    Handler mainThreadHandler = centralSurfacesImpl.mContext.getMainThreadHandler();
                    CentralSurfacesImpl$$ExternalSyntheticLambda5 centralSurfacesImpl$$ExternalSyntheticLambda5 = new CentralSurfacesImpl$$ExternalSyntheticLambda5(7);
                    centralSurfacesImpl$$ExternalSyntheticLambda5.f$0 = centralSurfacesImpl;
                    VarHandle.storeStoreFence();
                    mainThreadHandler.post(centralSurfacesImpl$$ExternalSyntheticLambda5);
                    break;
                }
                break;
            case 7:
                centralSurfacesImpl.mPendingSlideUpUnlock = false;
                centralSurfacesImpl.mKeyguardViewMediator.keyguardDone();
                break;
            case 8:
                NotificationShadeWindowController notificationShadeWindowController = centralSurfacesImpl.mNotificationShadeWindowController;
                LightRevealScrim lightRevealScrim = centralSurfacesImpl.mLightRevealScrim;
                notificationShadeWindowController.setLightRevealScrimOpaque(lightRevealScrim.isScrimOpaque);
                centralSurfacesImpl.mScreenOffAnimationController.onScrimOpaqueChanged(lightRevealScrim.isScrimOpaque);
                break;
            default:
                UiEventLogger uiEventLogger4 = CentralSurfacesImpl.sUiEventLogger;
                Log.w("CentralSurfaces", "Launch transition: Timeout!");
                ((CameraLauncher) centralSurfacesImpl.mCameraLauncherLazy.get()).setLaunchingAffordance(false);
                centralSurfacesImpl.releaseGestureWakeLock();
                centralSurfacesImpl.mShadeSurface.resetViews(false);
                break;
        }
    }
}
