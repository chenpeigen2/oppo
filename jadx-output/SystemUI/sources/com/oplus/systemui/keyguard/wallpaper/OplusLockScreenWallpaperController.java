package com.oplus.systemui.keyguard.wallpaper;

import android.app.WallpaperManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.drawable.Drawable;
import android.os.customize.OplusCustomizeRestrictionManager;
import android.view.MotionEvent;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.keyguard.wallpaper.OplusLockScreenWallpaper;
import com.android.keyguard.wallpaper.OplusPictorialEngineControllerEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.data.personalise.observer.LockScreenWallpaperColorObserver;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader;
import com.oplus.systemui.keyguard.wallpaper.uiengine.EngineWallpaperHelper;
import com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher;
import com.oplus.systemui.keyguard.watcher.PictorialStateWatcher;
import com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import dagger.Lazy;
import java.io.File;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusLockScreenWallpaperController extends OplusLockScreenWallpaper implements ConfigurationController.ConfigurationListener, Dumpable {
    private static final String FILE_NAME = "wallpaper_controller_info";
    private static final String FOLD_DISPLAY_ID_CHANGE_TASK = "fold_display_id_change_with_live_wallpaper";
    public static boolean IS_INITIALIZED = false;
    private static final String KEY_ENABLE_LOCKSCREEN_WALLPAPER = "enable_lockscreen_wallpaper_component";
    private static final String OPLUS_CUSTOMIZE_SETTING_DARK_WALLPAPER = "oplus_customize_settings_dark_wallpaper";
    public static final String PKG_NAME = "com.android.systemui";
    private static final String TABLE_ORIENTATION_CHANGE_TASK = "table_orientation_change";
    private static final String TAG = "OplusLockScreenWallpaper";
    public static boolean isThirdPartyOneshotService;
    private final MutableStateFlow _isLockScreenWallpaperEnableFlow;
    private final Lazy configurationController;
    private final Context context;
    public int currentWallpaperAppliedScreenWidth;
    private final Lazy dumpManager;
    public boolean isKeyguardShowing;
    public boolean isLiveWallpaper;
    public volatile boolean isLockScreenWallpaperEnable;
    private final StateFlow isLockScreenWallpaperEnableFlow;
    public boolean isProcessStartWhenReboot;
    public boolean isSystemLiveWallpaper;
    public boolean isWallpaperBrightColor;
    private final Lazy keyguardClockViewModel;
    private final KeyguardStateController keyguardStateController;
    private final Lazy keyguardUpdateMonitor;
    private final Lazy keyguardVerifyManagerLazy;
    public int latestOrientation;
    public int latestScreenWidth;
    private final OplusLockScreenWallpaperController$lockScreenWallpaperColorListener$1 lockScreenWallpaperColorListener;
    private final LockScreenWallpaperColorObserver lockScreenWallpaperColorObserver;
    private final OplusLockScreenWallpaperController$mCustomizeWallpaperObserver$1 mCustomizeWallpaperObserver;
    private final ContentObserver mDarkWallPaperSettingsChangeObserver;
    private EngineWallpaperHelper mEngineWallpaperHelper;
    public boolean mIsDarkWallPaperSettingsEnable;
    private final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    private final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    private KeyguardWallpaperInfo mLastWallpaperInfo;
    private LocalWallpaperHelper mLocalWallpaperHelper;
    public volatile boolean mNeedRefreshColorAfterWallpaperLoaded;
    private final OplusKeyguardWatcher.Observer mOplusKeyguardObserver;
    private final PictorialMediator mPictorialMediator;
    private PictorialWallpaperHelper mPictorialWallpaperHelper;
    private final Runnable mRefreshHelperRunnable;
    public boolean mRestoreUiEngineAfterPictorial;
    private final OnWallpaperChangeListener mWallpaperChangeListener;
    private volatile BaseWallpaperHelper mWallpaperHelper;
    private final Lazy notificationShadeWindowController;
    private final Lazy oplusImmersiveController;
    private final Lazy oplusWallpaperAnimControllerImpl;
    private final OplusLockScreenWallpaperController$pictorialStateObserver$1 pictorialStateObserver;
    private final UserFileManager userFileManager;
    private final Lazy userFileManagerImpl;
    private WallpaperManager wallpaperManager;
    private final WallpaperServiceInteract wallpaperServiceInteract;
    private final kotlin.Lazy wallpaperSystemChangeListener$delegate;
    public int wallpaperType;
    public static final Companion Companion = new Companion();
    private static final ColorFilter TRANSFORM_TO_DARKEN_FILTER = new LightingColorFilter(12763842, 0);
    private Integer mPreType = -1;
    private String pendingChangeWallpaperTask = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final void setThirdPartyOneshotService(boolean z) {
            OplusLockScreenWallpaperController.isThirdPartyOneshotService = z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OplusLockScreenWallpaperController(android.content.Context r18, com.android.systemui.statusbar.policy.KeyguardStateController r19, com.android.keyguard.KeyguardUpdateMonitor r20, com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator r21, dagger.Lazy r22, dagger.Lazy r23, dagger.Lazy r24, com.oplus.systemui.keyguard.wallpaper.WallpaperServiceInteract r25, dagger.Lazy r26, dagger.Lazy r27, dagger.Lazy r28, dagger.Lazy r29, com.android.systemui.settings.UserFileManager r30, dagger.Lazy r31, dagger.Lazy r32) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController.<init>(android.content.Context, com.android.systemui.statusbar.policy.KeyguardStateController, com.android.keyguard.KeyguardUpdateMonitor, com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator, dagger.Lazy, dagger.Lazy, dagger.Lazy, com.oplus.systemui.keyguard.wallpaper.WallpaperServiceInteract, dagger.Lazy, dagger.Lazy, dagger.Lazy, dagger.Lazy, com.android.systemui.settings.UserFileManager, dagger.Lazy, dagger.Lazy):void");
    }

    public static final void access$dispatchWallpaperChangeIfNeed(OplusLockScreenWallpaperController oplusLockScreenWallpaperController) {
        PictorialWallpaperHelper pictorialWallpaperHelper;
        int mType;
        PictorialWallpaperHelper pictorialWallpaperHelper2;
        PictorialLoader pictorialLoader;
        KeyguardWallpaperInfo currentWallpaperInfo = oplusLockScreenWallpaperController.getCurrentWallpaperInfo();
        boolean z = (oplusLockScreenWallpaperController.mWallpaperHelper instanceof PictorialWallpaperHelper) && PictorialUtils.isSameWallpaperInfo(oplusLockScreenWallpaperController.mLastWallpaperInfo, currentWallpaperInfo);
        boolean z2 = ((oplusLockScreenWallpaperController.mWallpaperHelper instanceof PictorialWallpaperHelper) && ((pictorialWallpaperHelper2 = oplusLockScreenWallpaperController.mPictorialWallpaperHelper) == null || (pictorialLoader = pictorialWallpaperHelper2.getPictorialLoader()) == null || !pictorialLoader.isWallpaperLoaded())) ? false : true;
        KgdLogUtil.i(TAG, "dispatchWallpaperChangeIfNeed isPictorialSame=" + z + " loaded=" + z2);
        WallpaperChangeWatcher wallpaperChangeWatcher = WallpaperChangeWatcher.getInstance();
        wallpaperChangeWatcher.getClass();
        if (currentWallpaperInfo != null && (mType = currentWallpaperInfo.getMType()) != wallpaperChangeWatcher.mPreWallpaperType) {
            wallpaperChangeWatcher.mPreWallpaperType = mType;
            Iterator it = wallpaperChangeWatcher.mObserver.iterator();
            while (it.hasNext()) {
                ((WallpaperChangeWatcher.Observer) it.next()).onWallpaperTypeChange(mType);
            }
        }
        if (!z && z2) {
            oplusLockScreenWallpaperController.mLastWallpaperInfo = currentWallpaperInfo;
            if (currentWallpaperInfo != null) {
                if (currentWallpaperInfo.mType == 0) {
                    KeyguardUtils.Companion.saveKeyguardPictorialUri(oplusLockScreenWallpaperController.context, 0, null);
                } else if (currentWallpaperInfo.isEngineType() || currentWallpaperInfo.mType == 3) {
                    KeyguardUtils.Companion.saveKeyguardPictorialUri(oplusLockScreenWallpaperController.context, 2, null);
                } else {
                    KeyguardUtils.Companion.saveKeyguardPictorialUri(oplusLockScreenWallpaperController.context, 1, ((PictorialWallpaperInfo) currentWallpaperInfo).getFileUri());
                }
            }
            Iterator it2 = WallpaperChangeWatcher.getInstance().mObserver.iterator();
            while (it2.hasNext()) {
                ((WallpaperChangeWatcher.Observer) it2.next()).onWallpaperChange(currentWallpaperInfo);
            }
            oplusLockScreenWallpaperController.mNeedRefreshColorAfterWallpaperLoaded = false;
            oplusLockScreenWallpaperController.refreshLockScreenWallpaperColor("wallpaper_change");
        } else if (z2 && oplusLockScreenWallpaperController.mNeedRefreshColorAfterWallpaperLoaded) {
            oplusLockScreenWallpaperController.mNeedRefreshColorAfterWallpaperLoaded = false;
            KgdLogUtil.i(TAG, "retry refresh color after wallpaper loaded, isPictorialSame=" + z);
            Iterator it3 = WallpaperChangeWatcher.getInstance().mObserver.iterator();
            while (it3.hasNext()) {
                ((WallpaperChangeWatcher.Observer) it3.next()).onWallpaperChange(currentWallpaperInfo);
            }
            oplusLockScreenWallpaperController.refreshLockScreenWallpaperColor("wallpaper_change");
        }
        if (z && z2 && (pictorialWallpaperHelper = oplusLockScreenWallpaperController.mPictorialWallpaperHelper) != null) {
            KeyguardWallpaperInfo wallpaperInfo = pictorialWallpaperHelper.getWallpaperInfo();
            if (wallpaperInfo == null) {
                wallpaperInfo = pictorialWallpaperHelper.mWallpaperInfo;
            }
            pictorialWallpaperHelper.writePictorialFileUriAsync(PictorialWallpaperHelper.extractFileUri(wallpaperInfo));
        }
    }

    public static final boolean access$hasEngineLockRes(OplusLockScreenWallpaperController oplusLockScreenWallpaperController) {
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        if (companion.isCustomLockStyle(oplusLockScreenWallpaperController.context)) {
            return true;
        }
        String keyguardLockResPath = companion.getKeyguardLockResPath(oplusLockScreenWallpaperController.context);
        if (keyguardLockResPath == null) {
            return false;
        }
        return new File(keyguardLockResPath).exists();
    }

    public static final boolean access$isNeedDelayUnlock(OplusLockScreenWallpaperController oplusLockScreenWallpaperController) {
        return ((OplusKeyguardVerifyManagerExImpl) oplusLockScreenWallpaperController.keyguardVerifyManagerLazy.get()).isSystemReboot() && KeyguardUtils.Companion.isSystemFbeMode(oplusLockScreenWallpaperController.context) && ((KeyguardStateControllerImpl) oplusLockScreenWallpaperController.keyguardStateController).mShowing;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences getSharedPrefs() {
        return this.userFileManager.getSharedPreferences(FILE_NAME, 0, KeyguardUpdateMonitor.getCurrentUser());
    }

    private final OplusLockScreenWallpaperController$wallpaperSystemChangeListener$2$1 getWallpaperSystemChangeListener() {
        return (OplusLockScreenWallpaperController$wallpaperSystemChangeListener$2$1) this.wallpaperSystemChangeListener$delegate.getValue();
    }

    private final void setMWallpaperHelper(BaseWallpaperHelper baseWallpaperHelper) {
        if (Intrinsics.areEqual(this.mWallpaperHelper, baseWallpaperHelper)) {
            return;
        }
        this.mWallpaperHelper = baseWallpaperHelper;
        PictorialStateWatcher pictorialStateWatcher = PictorialStateWatcher.getInstance();
        BaseWallpaperHelper baseWallpaperHelper2 = this.mWallpaperHelper;
        Iterator it = pictorialStateWatcher.mObserver.iterator();
        while (it.hasNext()) {
            ((PictorialStateWatcher.Observer) it.next()).onWallpaperHelperChanged(baseWallpaperHelper2);
        }
    }

    public final void applyWallpaperWhenConfigurationChanged() {
        if (this.pendingChangeWallpaperTask.length() > 0) {
            refreshLockScreenWallpaperColor(this.pendingChangeWallpaperTask);
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isFoldDevice()) {
                this.currentWallpaperAppliedScreenWidth = this.latestScreenWidth;
            }
            this.pendingChangeWallpaperTask = "";
        }
    }

    public final void changeHelper(int i, BaseWallpaperHelper baseWallpaperHelper) {
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("changeHelper needEnableType:", i, getWallpaperType(), ",wallpaperType:", TAG);
        if (getWallpaperType() != i) {
            if (getWallpaperType() == 2 && i == 0) {
                this.mRestoreUiEngineAfterPictorial = this.mPictorialMediator.getAutoPlaySwitchState() == 1;
            } else if ((baseWallpaperHelper instanceof PictorialWallpaperHelper) && !(this.mWallpaperHelper instanceof PictorialWallpaperHelper)) {
                if (!this.mRestoreUiEngineAfterPictorial && !(this.mWallpaperHelper instanceof EngineWallpaperHelper) && getWallpaperType() != 2) {
                    z = false;
                }
                this.mRestoreUiEngineAfterPictorial = z;
            }
            BaseWallpaperHelper baseWallpaperHelper2 = this.mWallpaperHelper;
            if (baseWallpaperHelper2 != null) {
                baseWallpaperHelper2.disable(baseWallpaperHelper);
            }
            BaseWallpaperHelper baseWallpaperHelper3 = this.mWallpaperHelper;
            setMWallpaperHelper(baseWallpaperHelper);
            this.mPreType = Integer.valueOf(getWallpaperType());
            BaseWallpaperHelper baseWallpaperHelper4 = this.mWallpaperHelper;
            this.wallpaperType = baseWallpaperHelper4 != null ? baseWallpaperHelper4.type() : -1;
            if (getWallpaperType() != 0) {
                setLiveWallpaper(false);
            }
            BaseWallpaperHelper baseWallpaperHelper5 = this.mWallpaperHelper;
            if (baseWallpaperHelper5 != null) {
                baseWallpaperHelper5.enable(baseWallpaperHelper3);
            }
        }
    }

    public final void clearWallpaperInfo() {
        this.mLastWallpaperInfo = null;
        this.wallpaperServiceInteract.clearWallpaperInfo();
    }

    @Override // com.android.keyguard.wallpaper.OplusLockScreenWallpaper
    public Bitmap copyWallpaperBitmap() {
        BaseWallpaperHelper baseWallpaperHelper = this.mWallpaperHelper;
        if (baseWallpaperHelper != null) {
            return baseWallpaperHelper.copyWallpaperBitmapSafely();
        }
        return null;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("dump args=", Arrays.toString(strArr), "OplusLockScreenWallpaper-->", "SystemUi--Keyguard");
        }
        OplusWallpaperColorManager.INSTANCE.dump(printWriter, strArr, this.context);
        OplusLockscreenWallpaperDimmingHelper.INSTANCE.dump(printWriter, strArr);
    }

    public final BaseWallpaperHelper getCurrentWallpaperHelper() {
        return this.mWallpaperHelper;
    }

    @Override // com.android.keyguard.wallpaper.OplusLockScreenWallpaper
    public KeyguardWallpaperInfo getCurrentWallpaperInfo() {
        BaseWallpaperHelper baseWallpaperHelper = this.mWallpaperHelper;
        if (baseWallpaperHelper != null) {
            return baseWallpaperHelper.getWallpaperInfo();
        }
        return null;
    }

    @Override // com.android.keyguard.wallpaper.OplusLockScreenWallpaper
    public Drawable getDrawable() {
        Drawable wallpaper;
        BaseWallpaperHelper baseWallpaperHelper = this.mWallpaperHelper;
        if (baseWallpaperHelper != null) {
            wallpaper = baseWallpaperHelper.getWallpaper();
            if (wallpaper != null && baseWallpaperHelper.type() != 1) {
                wallpaper.setColorFilter((this.mIsDarkWallPaperSettingsEnable && OplusDarkModeUtil.isNightMode(this.context)) ? TRANSFORM_TO_DARKEN_FILTER : null);
            }
        } else {
            wallpaper = null;
        }
        boolean z = wallpaper != null;
        BaseWallpaperHelper baseWallpaperHelper2 = this.mWallpaperHelper;
        KgdLogUtil.i(TAG, "loadBitmap drawable " + z + ", type: " + (baseWallpaperHelper2 != null ? Integer.valueOf(baseWallpaperHelper2.type()) : null));
        return wallpaper;
    }

    public final OplusPictorialEngineControllerEx getOplusPictorialEngineControllerEx() {
        return ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPictorialEngineController();
    }

    @Override // com.android.keyguard.wallpaper.OplusLockScreenWallpaper
    public int getWallpaperType() {
        return this.wallpaperType;
    }

    public final boolean isDarkWallpaper() {
        return this.mIsDarkWallPaperSettingsEnable && OplusDarkModeUtil.isNightMode(this.context);
    }

    public final boolean isDefaultKeyguard() {
        return KeyguardUtils.Companion.isDefaultKeyguardInSettings(this.context);
    }

    @Override // com.android.keyguard.wallpaper.OplusLockScreenWallpaper
    public final boolean isDefaultStaticWallpaper() {
        BaseWallpaperHelper baseWallpaperHelper = this.mWallpaperHelper;
        LocalWallpaperHelper localWallpaperHelper = baseWallpaperHelper instanceof LocalWallpaperHelper ? (LocalWallpaperHelper) baseWallpaperHelper : null;
        return localWallpaperHelper != null && localWallpaperHelper.isDefaultStaticWallpaper();
    }

    public final boolean isEngineType() {
        return this.mWallpaperHelper instanceof EngineWallpaperHelper;
    }

    @Override // com.android.keyguard.wallpaper.OplusLockScreenWallpaper
    public final boolean isLiveWallpaper() {
        return this.isLiveWallpaper;
    }

    @Override // com.android.keyguard.wallpaper.OplusLockScreenWallpaper
    public final boolean isLivingWallpaper() {
        BaseWallpaperHelper baseWallpaperHelper = this.mWallpaperHelper;
        LocalWallpaperHelper localWallpaperHelper = baseWallpaperHelper instanceof LocalWallpaperHelper ? (LocalWallpaperHelper) baseWallpaperHelper : null;
        return localWallpaperHelper != null && localWallpaperHelper.liveForWallpaper;
    }

    public final boolean isLocalType() {
        return this.mWallpaperHelper instanceof LocalWallpaperHelper;
    }

    public final StateFlow isLockScreenWallpaperEnableFlow() {
        return this.isLockScreenWallpaperEnableFlow;
    }

    @Override // com.android.keyguard.wallpaper.OplusLockScreenWallpaper
    public boolean isNeedIgnoreDragDownInterceptForEngineView(MotionEvent motionEvent, ExpandHelper.Callback callback) {
        if (!OplusKeyguardWatcher.Companion.getInstance().mOplusKeyguardLoad) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        NotificationStackScrollLayout notificationStackScrollLayout = ((NotificationStackScrollLayout.AnonymousClass11) callback).this$0;
        int i = NotificationStackScrollLayout.$r8$clinit;
        return !(notificationStackScrollLayout.getChildAtPosition(x, true, true, y) != null);
    }

    public final boolean isPictorialEnable() {
        PictorialWallpaperHelper pictorialWallpaperHelper = this.mPictorialWallpaperHelper;
        return pictorialWallpaperHelper != null && pictorialWallpaperHelper.isEnableLockScreen();
    }

    public final boolean isPictorialReboot() {
        return (this.mWallpaperHelper instanceof PictorialWallpaperHelper) && this.isProcessStartWhenReboot;
    }

    public final boolean isPictorialType() {
        return this.mWallpaperHelper instanceof PictorialWallpaperHelper;
    }

    public final boolean isThirdLiveWallpaperForLockscreenScene() {
        return this.isLiveWallpaper && !this.isSystemLiveWallpaper;
    }

    @Override // com.android.keyguard.wallpaper.OplusLockScreenWallpaper
    public final boolean isWallpaperBrightColor() {
        return this.isWallpaperBrightColor;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        int i = configuration != null ? configuration.orientation : this.latestOrientation;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet() && this.latestOrientation != i) {
            this.latestOrientation = i;
            if (TABLE_ORIENTATION_CHANGE_TASK.equals(this.pendingChangeWallpaperTask)) {
                this.pendingChangeWallpaperTask = "";
                return;
            }
            this.pendingChangeWallpaperTask = TABLE_ORIENTATION_CHANGE_TASK;
        }
        int i2 = configuration != null ? configuration.screenWidthDp : this.latestScreenWidth;
        if ((this.isLiveWallpaper || (this.mWallpaperHelper instanceof PictorialWallpaperHelper)) && FeatureOption.isFoldDevice() && this.latestScreenWidth != i2) {
            this.latestScreenWidth = i2;
            if (FOLD_DISPLAY_ID_CHANGE_TASK.equals(this.pendingChangeWallpaperTask) && this.currentWallpaperAppliedScreenWidth == this.latestScreenWidth) {
                this.pendingChangeWallpaperTask = "";
                return;
            }
            this.pendingChangeWallpaperTask = FOLD_DISPLAY_ID_CHANGE_TASK;
        }
        if (this.isKeyguardShowing) {
            applyWallpaperWhenConfigurationChanged();
        }
    }

    public final void onKeyguardDone() {
        BaseWallpaperHelper baseWallpaperHelper = this.mWallpaperHelper;
        if (baseWallpaperHelper != null) {
            baseWallpaperHelper.onKeyguardDone();
        }
        this.wallpaperServiceInteract.releaseUndeliveredPictorialBitmap();
    }

    public final void refreshLockScreenWallpaperColor(String str) {
        PictorialWallpaperHelper pictorialWallpaperHelper;
        PictorialLoader pictorialLoader;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("refreshLockScreenWallpaperColor r=", str, "OplusLockScreenWallpaper-->", "SystemUi--Keyguard");
        }
        if (!(this.mWallpaperHelper instanceof PictorialWallpaperHelper) || ((pictorialWallpaperHelper = this.mPictorialWallpaperHelper) != null && (pictorialLoader = pictorialWallpaperHelper.getPictorialLoader()) != null && pictorialLoader.isWallpaperLoaded())) {
            OplusWallpaperColorManager.INSTANCE.onWallpaperChange(this.context, getWallpaperType(), this.isLiveWallpaper, this);
        } else {
            this.mNeedRefreshColorAfterWallpaperLoaded = true;
            KeyguardVFXController$$ExternalSyntheticOutline0.m("mark need refresh color after wallpaper loaded, reason=", str, TAG);
        }
    }

    public final void releaseDrawable() {
        BaseWallpaperHelper baseWallpaperHelper = this.mWallpaperHelper;
        if (baseWallpaperHelper != null) {
            baseWallpaperHelper.releaseDrawable();
        }
    }

    public final void selectWallpaperHelper() {
        if (this.mPictorialWallpaperHelper == null || this.mLocalWallpaperHelper == null || this.mEngineWallpaperHelper == null) {
            return;
        }
        if (SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
            KgdLogUtil.i(TAG, "selectWallpaperHelper ***isSuperPowerSave***");
            LocalWallpaperHelper localWallpaperHelper = this.mLocalWallpaperHelper;
            localWallpaperHelper.getClass();
            changeHelper(0, localWallpaperHelper);
        } else if (isDefaultKeyguard()) {
            if (isPictorialEnable()) {
                KgdLogUtil.i(TAG, "selectWallpaperHelper ***isDefaultKeyguard-Pictorial***");
                PictorialWallpaperHelper pictorialWallpaperHelper = this.mPictorialWallpaperHelper;
                pictorialWallpaperHelper.getClass();
                changeHelper(1, pictorialWallpaperHelper);
            } else {
                KgdLogUtil.i(TAG, "selectWallpaperHelper ***isDefaultKeyguard***");
                LocalWallpaperHelper localWallpaperHelper2 = this.mLocalWallpaperHelper;
                localWallpaperHelper2.getClass();
                changeHelper(0, localWallpaperHelper2);
            }
        } else if (OplusCustomizeRestrictionManager.getInstance(this.context).isChangeWallpaperDisabled((ComponentName) null) || KeyguardUtils.Companion.isThirdThemeWithSmoothTransition(this.context)) {
            KgdLogUtil.i(TAG, "selectWallpaperHelper ***isDefaultKeyguard-isChangeWallpaperDisabled***");
            LocalWallpaperHelper localWallpaperHelper3 = this.mLocalWallpaperHelper;
            localWallpaperHelper3.getClass();
            changeHelper(0, localWallpaperHelper3);
        } else {
            KgdLogUtil.i(TAG, "selectWallpaperHelper ***isEngineWallpaper***");
            EngineWallpaperHelper engineWallpaperHelper = this.mEngineWallpaperHelper;
            engineWallpaperHelper.getClass();
            changeHelper(2, engineWallpaperHelper);
        }
        KgdLogUtil.i(TAG, "select wallpaper helper is : " + getWallpaperType() + ", mWallpaperHelper=" + this.mWallpaperHelper);
    }

    @Override // com.android.keyguard.wallpaper.OplusLockScreenWallpaper
    public void setLiveWallpaper(boolean z) {
        this.isLiveWallpaper = z;
    }

    public final void setLockScreenWallpaperEnable(boolean z) {
        if (this.isLockScreenWallpaperEnable == z) {
            return;
        }
        this.isLockScreenWallpaperEnable = z;
        this._isLockScreenWallpaperEnableFlow.setValue(Boolean.valueOf(z));
        OplusLockScreenWallpaperController$isLockScreenWallpaperEnable$1 oplusLockScreenWallpaperController$isLockScreenWallpaperEnable$1 = new OplusLockScreenWallpaperController$isLockScreenWallpaperEnable$1();
        oplusLockScreenWallpaperController$isLockScreenWallpaperEnable$1.this$0 = this;
        oplusLockScreenWallpaperController$isLockScreenWallpaperEnable$1.$value = z;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(oplusLockScreenWallpaperController$isLockScreenWallpaperEnable$1);
    }

    public final void setProcessStartWhenReboot(boolean z) {
        this.isProcessStartWhenReboot = z;
    }

    public final void setSuperPowerSave(boolean z) {
    }

    public final void setSystemLiveWallpaper(boolean z) {
        this.isSystemLiveWallpaper = z;
    }

    @Override // com.android.keyguard.wallpaper.OplusLockScreenWallpaper
    public void setWallpaperBrightColor(boolean z) {
        this.isWallpaperBrightColor = z;
    }
}
