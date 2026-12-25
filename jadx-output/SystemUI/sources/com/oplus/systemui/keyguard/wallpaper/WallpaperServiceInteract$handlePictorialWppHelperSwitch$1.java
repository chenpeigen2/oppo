package com.oplus.systemui.keyguard.wallpaper;

import android.app.ActivityManager;
import android.app.IWallpaperManager;
import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.ComponentName;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.wallpapers.CanvasEngineWrapper;
import com.android.systemui.wallpapers.ImageWallpaper;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WallpaperServiceInteract$handlePictorialWppHelperSwitch$1 implements Runnable {
    public /* synthetic */ boolean $enabled;
    public /* synthetic */ boolean $isFestivalWallpapr;
    public /* synthetic */ WallpaperServiceInteract this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.WallpaperServiceInteract$handlePictorialWppHelperSwitch$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ WallpaperServiceInteract this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ((KeyguardStyleClockControllerImpl) this.this$0.styleClockController.get()).clearLiveClockTypeIfNeeded("pictorial_wpp_helper_enable", false);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        CanvasEngineWrapper canvasEngineWrapper;
        IWallpaperManager iWallpaperManager = this.this$0.service;
        WallpaperInfo wallpaperInfoWithFlags = iWallpaperManager != null ? iWallpaperManager.getWallpaperInfoWithFlags(2, -2) : null;
        IWallpaperManager iWallpaperManager2 = this.this$0.service;
        WallpaperInfo wallpaperInfoWithFlags2 = iWallpaperManager2 != null ? iWallpaperManager2.getWallpaperInfoWithFlags(1, -2) : null;
        IWallpaperManager iWallpaperManager3 = this.this$0.service;
        boolean z2 = iWallpaperManager3 != null && iWallpaperManager3.isStaticWallpaper(2);
        ActivityManager.RunningTaskInfo runningTask = ActivityManagerWrapper.getInstance().getRunningTask();
        ComponentName componentName = runningTask != null ? runningTask.topActivity : null;
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        ((PictorialMediator) this.this$0.pictorialMediator.get()).getClass();
        boolean z3 = PictorialMediator.sPictorialFestivalWallpaperUsed.get();
        boolean z4 = ((PictorialMediator) this.this$0.pictorialMediator.get()).mPictorialEnabled;
        boolean zAccess$shouldSaveWallpaperWhenFestivalWorking = WallpaperServiceInteract.access$shouldSaveWallpaperWhenFestivalWorking(this.this$0, currentUser);
        String pictorialPackageName = ((PictorialMediator) this.this$0.pictorialMediator.get()).getPictorialPackageName();
        boolean z5 = this.$enabled;
        WeakReference weakReference = this.this$0.engineWrapperReference;
        boolean z6 = this.$isFestivalWallpapr;
        boolean z7 = this.this$0.isWallpaperSaved.get();
        boolean z8 = this.this$0.hasEnabledPictorial;
        StringBuilder sb = new StringBuilder("handlePictorialWppHelperSwitch: ");
        sb.append(z5);
        sb.append(", engineWrapperReference: ");
        sb.append(weakReference);
        sb.append(" isStaticWallpaper: ");
        sb.append(z2);
        sb.append(" lockWallpaperInfo: ");
        sb.append(wallpaperInfoWithFlags);
        sb.append(" desktopWallpaperInfo: ");
        sb.append(wallpaperInfoWithFlags2);
        sb.append(" isFestivalWallpapr: ");
        sb.append(z6);
        sb.append(" isWallpaperSaved: ");
        KeyguardLogger$$ExternalSyntheticOutline0.m(" isFestivalWallpaperUsed: ", " shouldSaveWallpaperWhenFestival: ", sb, z7, z3);
        sb.append(zAccess$shouldSaveWallpaperWhenFestivalWorking);
        sb.append(" topActivity: ");
        sb.append(componentName);
        sb.append(" user: ");
        BluetoothUtils$$ExternalSyntheticOutline0.m(currentUser, " pictorialPkgName: ", pictorialPackageName, " isAppEnabled: ", sb);
        UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(" hasEnabledPictorial: ", WallpaperServiceInteract.TAG, sb, z4, z8);
        if (this.$enabled) {
            boolean z9 = zAccess$shouldSaveWallpaperWhenFestivalWorking && z3 && !this.this$0.isWallpaperSaved.get();
            WallpaperServiceInteract wallpaperServiceInteract = this.this$0;
            pictorialPackageName.getClass();
            ComponentName componentNameAccess$saveWppComponent = WallpaperServiceInteract.access$saveWppComponent(currentUser, componentName, wallpaperServiceInteract, pictorialPackageName, z9, z2);
            if (!z2) {
                if (currentUser == 0) {
                    ((PictorialMediator) this.this$0.pictorialMediator.get()).setFestivalWallpaperSkipFlag(true);
                }
                WallpaperManager wallpaperManager = this.this$0.wallpaperManager;
                if (wallpaperManager != null) {
                    wallpaperManager.setWallpaperComponentWithFlags(new ComponentName("com.android.systemui", WallpaperServiceInteract.CLASS_NAME), 2, currentUser);
                }
            }
            WallpaperServiceInteract wallpaperServiceInteract2 = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = wallpaperServiceInteract2;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(anonymousClass1);
            WallpaperServiceInteract.access$settingsCheck(this.this$0, zAccess$shouldSaveWallpaperWhenFestivalWorking, z3, componentNameAccess$saveWppComponent, currentUser);
            z = true;
            this.this$0.hasEnabledPictorial = true;
        } else {
            z = true;
            WallpaperServiceInteract wallpaperServiceInteract3 = this.this$0;
            boolean z10 = this.$isFestivalWallpapr;
            pictorialPackageName.getClass();
            WallpaperServiceInteract.access$handlePictorialWppHelperDisable(currentUser, componentName, wallpaperServiceInteract3, pictorialPackageName, z10, z4);
        }
        OplusLockScreenWallpaperController.Companion.getClass();
        boolean z11 = (OplusLockScreenWallpaperController.IS_INITIALIZED && ((OplusLockScreenWallpaperController) this.this$0.oplusLockScreenWallpaperController.get()).isPictorialReboot()) ? z : false;
        boolean z12 = this.this$0.isSuperPowerMode;
        boolean z13 = (z12 || z11) ? false : z;
        OlockStateUtil$$ExternalSyntheticOutline0.m("handlePictorialWppHelperSwitch isSuperPowerMode: ", ", isPictorialReboot: ", WallpaperServiceInteract.TAG, z12, z11);
        WeakReference weakReference2 = this.this$0.engineWrapperReference;
        if (weakReference2 == null || (canvasEngineWrapper = (CanvasEngineWrapper) weakReference2.get()) == null) {
            return;
        }
        ((ImageWallpaper.CanvasEngine.AnonymousClass1) canvasEngineWrapper).updateEngine(z13);
    }
}
