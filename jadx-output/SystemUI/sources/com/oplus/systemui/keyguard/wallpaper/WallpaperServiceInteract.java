package com.oplus.systemui.keyguard.wallpaper;

import android.app.IWallpaperManager;
import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.ServiceManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.DependencyEx;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.wallpapers.CanvasEngineEx;
import com.android.systemui.wallpapers.CanvasEngineWrapper;
import com.android.systemui.wallpapers.ImageWallpaper;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.settings.proxy.KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.watcher.PictorialStateWatcher;
import com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher;
import com.oplus.systemui.wallpapers.pictorialwallpaper.PictorialCanvasEngineExImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WallpaperServiceInteract {
    public static final String CLASS_NAME = "com.android.systemui.wallpapers.ImageWallpaper";
    public static final Companion Companion = new Companion();
    public static final String FILE_NAME = "wallpaper_service_interact_info";
    public static final String KEY_LOCK_SCREEN_IS_STATIC_WPP_WHEN_PICTORIAL_ENABLED = "lock_screen_is_static_wpp_when_pictorial_enabled";
    public static final String KEY_LOCK_SCREEN_LAST_WALLPAPER_INFO_COMPONENT_CLZ = "last_wallpaper_info_component_clz";
    public static final String KEY_LOCK_SCREEN_LAST_WALLPAPER_INFO_COMPONENT_PKG = "last_wallpaper_info_component_pkg";
    public static final String PKG_NAME = "com.android.systemui";
    public static final String SETTINGS_RESET_ACTIVITY = "com.android.settings.SubSettings";
    public static final String TAG = "WallpaperServiceInteract";
    private final Context context;
    private volatile WeakReference<CanvasEngineWrapper> engineWrapperReference;
    private final DeviceStateController.StateChangedListener foldStateListener;
    public boolean hasEnabledPictorial;
    public boolean inited;
    public boolean isSuperPowerMode;
    private KeyguardWallpaperInfo lastKeyguardWallpaperInfo;
    public boolean lastKeyguardWallpaperLoaded;
    private final Lazy notificationShadeWindowController;
    private final Lazy oplusLockScreenWallpaperController;
    private final Lazy pictorialMediator;
    private final WallpaperServiceInteract$pictorialStateObserver$1 pictorialStateObserver;
    private IWallpaperManager service;
    private SharedPreferences sharedPrefs;
    private final Lazy styleClockController;
    private final UserFileManager userFileManager;
    private final UserTracker userTracker;
    private WallpaperServiceInteract$wallpaperChangeWatcher$1 wallpaperChangeWatcher;
    private WallpaperManager wallpaperManager;
    private final String[] restoreWallpapersList = {"com.coloros.childrenspace"};
    private AtomicBoolean isWallpaperSaved = new AtomicBoolean(false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public WallpaperServiceInteract(Context context, UserFileManager userFileManager, UserTracker userTracker, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4) {
        this.context = context;
        this.userFileManager = userFileManager;
        this.userTracker = userTracker;
        this.notificationShadeWindowController = lazy;
        this.pictorialMediator = lazy2;
        this.oplusLockScreenWallpaperController = lazy3;
        this.styleClockController = lazy4;
        this.sharedPrefs = userFileManager.getSharedPreferences(FILE_NAME, 0, userTracker.getUserId());
        WallpaperServiceInteract$pictorialStateObserver$1 wallpaperServiceInteract$pictorialStateObserver$1 = new WallpaperServiceInteract$pictorialStateObserver$1();
        wallpaperServiceInteract$pictorialStateObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.pictorialStateObserver = wallpaperServiceInteract$pictorialStateObserver$1;
        WallpaperServiceInteract$wallpaperChangeWatcher$1 wallpaperServiceInteract$wallpaperChangeWatcher$1 = new WallpaperServiceInteract$wallpaperChangeWatcher$1();
        wallpaperServiceInteract$wallpaperChangeWatcher$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperChangeWatcher = wallpaperServiceInteract$wallpaperChangeWatcher$1;
        WallpaperServiceInteract$foldStateListener$1 wallpaperServiceInteract$foldStateListener$1 = new WallpaperServiceInteract$foldStateListener$1();
        wallpaperServiceInteract$foldStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.foldStateListener = wallpaperServiceInteract$foldStateListener$1;
    }

    public static final void access$checkEngineWrapperReference(WallpaperServiceInteract wallpaperServiceInteract) {
        if (wallpaperServiceInteract.engineWrapperReference == null) {
            if (KeyguardUpdateMonitor.getCurrentUser() == 0) {
                ((PictorialMediator) wallpaperServiceInteract.pictorialMediator.get()).setFestivalWallpaperSkipFlag(true);
            }
            WallpaperManager wallpaperManager = wallpaperServiceInteract.wallpaperManager;
            if (wallpaperManager != null) {
                wallpaperManager.setWallpaperComponentWithFlags(new ComponentName("com.android.systemui", CLASS_NAME), 2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$handlePictorialWppHelperDisable(int r8, android.content.ComponentName r9, com.oplus.systemui.keyguard.wallpaper.WallpaperServiceInteract r10, java.lang.String r11, boolean r12, boolean r13) {
        /*
            android.content.SharedPreferences r0 = r10.sharedPrefs
            java.lang.String r1 = "lock_screen_is_static_wpp_when_pictorial_enabled"
            boolean r0 = r0.contains(r1)
            android.content.SharedPreferences r2 = r10.sharedPrefs
            r3 = 0
            boolean r1 = r2.getBoolean(r1, r3)
            if (r9 == 0) goto L17
            java.lang.String r2 = r9.getPackageName()
            goto L18
        L17:
            r2 = 0
        L18:
            r4 = 1
            if (r12 == 0) goto L4e
            if (r8 != 0) goto L4e
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r2)
            if (r2 != 0) goto L4e
            dagger.Lazy r2 = r10.pictorialMediator
            java.lang.Object r2 = r2.get()
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator r2 = (com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator) r2
            r2.getClass()
            java.util.concurrent.atomic.AtomicBoolean r2 = com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator.sPictorialFestivalWallpaperUsed
            boolean r2 = r2.get()
            if (r2 != 0) goto L4e
            dagger.Lazy r2 = r10.pictorialMediator
            java.lang.Object r2 = r2.get()
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator r2 = (com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator) r2
            boolean r2 = r2.isAutoPlaySwitchOn()
            if (r2 != 0) goto L4e
            android.content.Context r2 = r10.context
            boolean r2 = com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils.isFestivalWallpaperEnabled(r2)
            if (r2 == 0) goto L4e
            r2 = r4
            goto L4f
        L4e:
            r2 = r3
        L4f:
            java.lang.String r5 = " shouldResumeWallpaperWhenFestivalStoping: "
            java.lang.String r6 = " isStaticValueExist = "
            java.lang.String r7 = "handlePictorialWppHelperEnable last records: isStatic: "
            java.lang.StringBuilder r5 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r7, r5, r6, r1, r2)
            java.lang.String r6 = "WallpaperServiceInteract"
            com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0.m(r6, r5, r0)
            if (r9 != 0) goto L61
            goto L7a
        L61:
            java.lang.String r5 = r9.getPackageName()
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r5)
            if (r11 == 0) goto L6c
            goto L78
        L6c:
            java.lang.String[] r11 = r10.restoreWallpapersList
            java.lang.String r9 = r9.getPackageName()
            boolean r9 = kotlin.collections.ArraysKt___ArraysKt.contains(r11, r9)
            if (r9 == 0) goto L7a
        L78:
            if (r12 == 0) goto L85
        L7a:
            if (r2 != 0) goto L85
            if (r13 != 0) goto L83
            boolean r9 = r10.hasEnabledPictorial
            if (r9 == 0) goto L83
            goto L85
        L83:
            r9 = r3
            goto L86
        L85:
            r9 = r4
        L86:
            if (r1 != 0) goto Laf
            if (r9 == 0) goto Laf
            if (r0 != 0) goto L9a
            dagger.Lazy r9 = r10.styleClockController
            java.lang.Object r9 = r9.get()
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl r9 = (com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl) r9
            boolean r9 = r9.canShowDeepScenery(r4)
            if (r9 != 0) goto Laf
        L9a:
            android.content.SharedPreferences r9 = r10.sharedPrefs
            java.lang.String r11 = "last_wallpaper_info_component_pkg"
            java.lang.String r13 = ""
            java.lang.String r9 = r9.getString(r11, r13)
            android.content.SharedPreferences r11 = r10.sharedPrefs
            java.lang.String r0 = "last_wallpaper_info_component_clz"
            java.lang.String r11 = r11.getString(r0, r13)
            r10.restoreOriginWallpaper(r8, r9, r11)
        Laf:
            if (r12 == 0) goto Lb6
            java.util.concurrent.atomic.AtomicBoolean r8 = r10.isWallpaperSaved
            r8.set(r3)
        Lb6:
            r10.hasEnabledPictorial = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.WallpaperServiceInteract.access$handlePictorialWppHelperDisable(int, android.content.ComponentName, com.oplus.systemui.keyguard.wallpaper.WallpaperServiceInteract, java.lang.String, boolean, boolean):void");
    }

    public static final ComponentName access$saveWppComponent(int i, ComponentName componentName, WallpaperServiceInteract wallpaperServiceInteract, String str, boolean z, boolean z2) {
        if ((componentName == null || (!Intrinsics.areEqual(str, componentName.getPackageName()) && !SETTINGS_RESET_ACTIVITY.equals(componentName.getClassName()))) && !z && ((PictorialMediator) wallpaperServiceInteract.pictorialMediator.get()).mContext.getSharedPreferences("rm_pictorial_info", 0).getInt("rm_pictorial_open_auto_play_by_itself", 0) != 1) {
            return null;
        }
        wallpaperServiceInteract.isWallpaperSaved.set(true);
        SharedPreferences.Editor editorEdit = wallpaperServiceInteract.sharedPrefs.edit();
        editorEdit.putBoolean(KEY_LOCK_SCREEN_IS_STATIC_WPP_WHEN_PICTORIAL_ENABLED, z2);
        if (!z2) {
            WallpaperManager wallpaperManager = wallpaperServiceInteract.wallpaperManager;
            WallpaperInfo wallpaperInfo = wallpaperManager != null ? wallpaperManager.getWallpaperInfo(2, i) : null;
            component = wallpaperInfo != null ? wallpaperInfo.getComponent() : null;
            KgdLogUtil.i(TAG, "lsWpComponentName record: " + component);
            if (component != null) {
                editorEdit.putString(KEY_LOCK_SCREEN_LAST_WALLPAPER_INFO_COMPONENT_PKG, component.getPackageName());
                editorEdit.putString(KEY_LOCK_SCREEN_LAST_WALLPAPER_INFO_COMPONENT_CLZ, component.getClassName());
            } else {
                editorEdit.remove(KEY_LOCK_SCREEN_LAST_WALLPAPER_INFO_COMPONENT_PKG);
                editorEdit.remove(KEY_LOCK_SCREEN_LAST_WALLPAPER_INFO_COMPONENT_CLZ);
            }
        }
        editorEdit.apply();
        return component;
    }

    public static final void access$settingsCheck(WallpaperServiceInteract wallpaperServiceInteract, boolean z, boolean z2, ComponentName componentName, int i) {
        if (((PictorialMediator) wallpaperServiceInteract.pictorialMediator.get()).isAutoPlaySwitchOn() || z || z2) {
            return;
        }
        KgdLogUtil.i(TAG, "AutoPlaySwitchOn is off, restore wallpaper");
        wallpaperServiceInteract.restoreOriginWallpaper(i, componentName != null ? componentName.getPackageName() : null, componentName != null ? componentName.getClassName() : null);
    }

    public static final boolean access$shouldSaveWallpaperWhenFestivalWorking(WallpaperServiceInteract wallpaperServiceInteract, int i) {
        if (i == 0) {
            PictorialMediator pictorialMediator = (PictorialMediator) wallpaperServiceInteract.pictorialMediator.get();
            if ((!pictorialMediator.mIsSupportPictorialFestivalWallpaper ? false : pictorialMediator.mIsPictorialFestivalWallpaperReady) && !((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController().isConfigPackageAsGalleryClock()) {
                return true;
            }
        }
        return false;
    }

    public final void clearWallpaperInfo() {
        this.lastKeyguardWallpaperInfo = null;
        this.lastKeyguardWallpaperLoaded = false;
    }

    public final void holdEngineWrapper(WeakReference<CanvasEngineWrapper> weakReference) {
        WeakReference<CanvasEngineWrapper> weakReference2 = this.engineWrapperReference;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.engineWrapperReference = weakReference;
    }

    public final void init() {
        if (this.inited) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_WALLPAPER, TAG, "init", null, 8);
        Object systemService = this.context.getSystemService(LauncherMessenger.KEY_WALLPAPER);
        this.wallpaperManager = systemService instanceof WallpaperManager ? (WallpaperManager) systemService : null;
        this.service = IWallpaperManager.Stub.asInterface(ServiceManager.getService(LauncherMessenger.KEY_WALLPAPER));
        PictorialStateWatcher.getInstance().addCallback((PictorialStateWatcher.Observer) this.pictorialStateObserver);
        WallpaperChangeWatcher.getInstance().addCallback((WallpaperChangeWatcher.Observer) this.wallpaperChangeWatcher);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isDragonfly()) {
            DeviceStateController.getInstance().addCallback(this.foldStateListener);
        }
        this.inited = true;
    }

    public final void onSuperPowerSaveChanged(boolean z) {
        LogUtil.i$default(LogUtil.TAG_WALLPAPER, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("onSuperPowerSaveChanged: ", z), null, 8);
        this.isSuperPowerMode = z;
        ((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) this.notificationShadeWindowController.get())).reapplyCurrentState();
    }

    public final void releaseEngineWrapper() {
        WeakReference<CanvasEngineWrapper> weakReference = this.engineWrapperReference;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.engineWrapperReference = null;
    }

    public final void releaseUndeliveredPictorialBitmap() {
        CanvasEngineWrapper canvasEngineWrapper;
        WeakReference<CanvasEngineWrapper> weakReference = this.engineWrapperReference;
        CanvasEngineEx engineExt = (weakReference == null || (canvasEngineWrapper = weakReference.get()) == null) ? null : ((ImageWallpaper.CanvasEngine.AnonymousClass1) canvasEngineWrapper).getEngineExt();
        if (engineExt instanceof PictorialCanvasEngineExImpl) {
            ((PictorialCanvasEngineExImpl) engineExt).releaseUndeliveredCurBitmap();
        }
    }

    public final void restoreOriginWallpaper(int i, String str, String str2) {
        Object objM10817constructorimpl;
        KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("lsWpComponentName write:", str, " ", str2, TAG);
        try {
            WallpaperManager wallpaperManager = this.wallpaperManager;
            if (wallpaperManager != null) {
                wallpaperManager.clearWallpaper(2, i);
            }
            if (str != null && str.length() > 0 && str2 != null && str2.length() > 0) {
                ComponentName componentName = new ComponentName(str, str2);
                WallpaperManager wallpaperManager2 = this.wallpaperManager;
                if (wallpaperManager2 != null) {
                    wallpaperManager2.setWallpaperComponentWithFlags(componentName, 2, i);
                }
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("handlePictorialWppHelperEnable err=", TAG, thM10818exceptionOrNullimpl);
        }
    }
}
