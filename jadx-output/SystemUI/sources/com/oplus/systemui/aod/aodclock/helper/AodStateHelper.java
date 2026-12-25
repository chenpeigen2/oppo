package com.oplus.systemui.aod.aodclock.helper;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Handler;
import android.text.TextUtils;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.qs.deprecated.PagedTileLayout$2$$ExternalSyntheticOutline0;
import com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl;
import com.oplus.systemui.aod.aodclock.constant.AodConstants;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.aodclock.util.AodUploadStatistic;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.display.SmoothTransitionController$updateCurrentAODType$2$1;
import com.oplus.systemui.aod.plugin.AodApkUtil;
import com.oplus.systemui.aod.plugin.AodDataMigration;
import com.oplus.systemui.aod.plugin.AodDataMigration$$ExternalSyntheticLambda0;
import com.oplus.systemui.aod.proxy.AodSettingsValueProxy;
import com.oplus.systemui.aod.stealthmode.AodStealthModeManager;
import com.oplus.systemui.aod.utils.AodSwitchEnableObserver;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplus.systemui.aod.utils.SubAodSwitchEnableObserver;
import com.oplus.systemui.aod.utils.SurfaceData;
import com.oplus.systemui.aod.zenmode.ZenAodUtils;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class AodStateHelper {
    public final AnonymousClass3 mAodClockHeightObserver;
    public final AnonymousClass3 mAodClockMarginTopObserver;
    public final AnonymousClass3 mAodCurvedDisplayNotificationObserver;
    public final AnonymousClass1 mAodSwitchEnableListener;
    public final AnonymousClass3 mAodWallpaperHeightObserver;
    public final KeyguardUpdateMonitorCallback mCallback;
    public final Context mContext;
    public final AnonymousClass7 mFingerSwitchChangeCallback;
    public final OplusWallpaperColorManagerCallback mOplusWallpaperColorManagerCallback;
    public final AnonymousClass3 mShowFpWhenScreenOffObserver;
    public final AnonymousClass3 mShowWallpaperInAodObserver;
    public final AnonymousClass3 mStealthSecurityModeObserver;
    public final AnonymousClass3 mSubAodClockMarginTopObserver;
    public final AnonymousClass1 mSubAodSwitchEnableListener;
    public final AnonymousClass12 mThemeReceiverListener;
    public int mUiMode;
    public final AnonymousClass3 mZenAodModeSwitchObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.aodclock.helper.AodStateHelper$1, reason: invalid class name */
    public final class AnonymousClass1 implements IObserverListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ AodStateHelper this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.oplusos.systemui.common.observer.IObserverListener
        public final void onChange(boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    AodStateHelper aodStateHelper = this.this$0;
                    aodStateHelper.setAodEnableState();
                    AodData aodData = AodData.getInstance(aodStateHelper.mContext);
                    aodData.mAodOptionsMgr.reloadOptions();
                    int aodEnableState = AodSwitchEnableObserver.Companion.getInstance().getAodEnableState();
                    aodData.setAodSwitchEnable(aodEnableState);
                    LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "aodData.setAodSwitchEnable: " + aodData.mAodOptionsMgr.isCurrentAodSwitchEnable() + ", aodEnableState=" + aodEnableState);
                    AodFeatureOption.INSTANCE.getClass();
                    if (AodFeatureOption.isLcdScreenAodModeSupport()) {
                        AodStateHelper$1$$ExternalSyntheticLambda0 aodStateHelper$1$$ExternalSyntheticLambda0 = new AodStateHelper$1$$ExternalSyntheticLambda0();
                        aodStateHelper$1$$ExternalSyntheticLambda0.f$0 = aodEnableState;
                        VarHandle.storeStoreFence();
                        AodThreadUtil.runOnWorkThread(aodStateHelper$1$$ExternalSyntheticLambda0);
                        break;
                    }
                    break;
                default:
                    AodStateHelper aodStateHelper2 = this.this$0;
                    aodStateHelper2.setAodEnableState();
                    AodData aodData2 = AodData.getInstance(aodStateHelper2.mContext);
                    aodData2.mAodOptionsMgr.reloadOptions();
                    int subAodEnableState = SubAodSwitchEnableObserver.Companion.getInstance().getSubAodEnableState();
                    aodData2.setSubAodSwitchEnable(subAodEnableState);
                    LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "aodData.isSubAodSwitchEnable=" + aodData2.mAodOptionsMgr.isSubAodSwitchEnable() + ", subAodEnableState=" + subAodEnableState);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.aodclock.helper.AodStateHelper$12, reason: invalid class name */
    public final class AnonymousClass12 implements IReceiverListener {
        public /* synthetic */ AodStateHelper this$0;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r4v2 */
        @Override // com.oplusos.systemui.common.receiver.IReceiverListener
        public final void onReceive(Context context, Intent intent) throws Resources.NotFoundException {
            AodStateHelper aodStateHelper = this.this$0;
            if (intent == null || !OplusKeyguardUpdateMonitorExImpl.ACTION_SKIN_CHANGED.equals(intent.getAction())) {
                return;
            }
            boolean booleanExtra = intent.getBooleanExtra("theme_skin_changed", false);
            Context context2 = aodStateHelper.mContext;
            if (!booleanExtra) {
                boolean isGlobalThemeClock = AodSettingsValueProxy.getIsGlobalThemeClock(context2);
                TaskbarDelegate$1$$ExternalSyntheticOutline0.m("mThemeReceiverListener , not theme Change ", LogUtil.TAG_AOD, "AodStateHelper", isGlobalThemeClock);
                AodData.getInstance(aodStateHelper.mContext).setIsGlobalThemeClock(isGlobalThemeClock);
                return;
            }
            boolean z = AbsSettingsValueProxy.getSecureIntValue(context2, "Setting_AodIsUserSwitching", 0, 0) != 0;
            int integer = aodStateHelper.mContext.getResources().getInteger(R.integer.aod_clock_theme_type);
            ?? r4 = integer == 0 ? 0 : 1;
            if (r4 == 0) {
                AodDataMigration aodDataMigration = AodDataMigration.getInstance();
                Context context3 = aodStateHelper.mContext;
                aodDataMigration.getClass();
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", "restore to default theme");
                }
                aodDataMigration.bindAodService(2, context3);
            }
            LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mThemeReceiverListener , userSwitching:" + z);
            if (context.getUserId() == 0 && z) {
                AbsSettingsValueProxy.setSecureIntValue(aodStateHelper.mContext, "Setting_AodIsUserSwitching", 0, 0);
                LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mThemeReceiverListener , return");
            } else {
                if (z || context.getUserId() != 0) {
                    return;
                }
                PagedTileLayout$2$$ExternalSyntheticOutline0.m(integer, "mThemeReceiverListener onReceive ACTION_SKIN_CHANGED, clockType:", LogUtil.TAG_AOD, "AodStateHelper");
                AbsSettingsValueProxy.setSecureIntValue(context, "Setting_AodIsCreateGlobalThemeFile", 0);
                AbsSettingsValueProxy.setSecureIntValue(aodStateHelper.mContext, "Setting_AodIsGlobalThemeClock", r4);
                AodData.getInstance(aodStateHelper.mContext).setIsGlobalThemeClock(r4);
                AodDataMigration.getInstance().setThemePreview(aodStateHelper.mContext);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.aodclock.helper.AodStateHelper$13, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass13 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ AodStateHelper this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onDreamingStateChanged(boolean z) {
            AodStateHelper aodStateHelper = this.this$0;
            if (z) {
                AodFeatureOption.INSTANCE.getClass();
                if (AodFeatureOption.isSupportRamLessAod()) {
                    KeyguardFeatureOption.INSTANCE.getClass();
                    if (KeyguardFeatureOption.isSupportUdfps() && FingerSwitchHelper.Companion.getInstance(aodStateHelper.mContext).isFingerprintUnlockEnable()) {
                        OplusOSAodManager.getInstance().updateFingerPrintArea(aodStateHelper.mContext);
                    }
                }
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            AodStateHelper aodStateHelper = this.this$0;
            if (((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing) {
                AodDataMigration.getInstance().unbindAodService(aodStateHelper.mContext);
            }
            AodData.getInstance(aodStateHelper.mContext).updateScreenOnKeyguardDuration(((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState() == 2, ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing, ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardOccluded);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserUnlocked() {
            AodApkUtil.getInstance(this.this$0.mContext).getClass();
            if (AodApkUtil.mIsAodInstalled) {
                LogUtil.w(LogUtil.TAG_AOD, "AodStateHelper", "startMigrationService onUserUnlocked");
                AodDataMigration aodDataMigration = AodDataMigration.getInstance();
                Context context = this.this$0.mContext;
                aodDataMigration.getClass();
                if (AodDataMigration.sHasNotifyAod) {
                    LogUtil.w(LogUtil.TAG_AOD, "AodDataMigration", "startMigrationService already or not need");
                } else {
                    boolean z = AbsSettingsValueProxy.getSecureIntValue(context, "canvas_aod_enabled", 0, 0) != 0;
                    if (LogUtil.getNormalDebug()) {
                        MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("startMigrationService, isEnabledCanvas:", LogUtil.TAG_AOD, "AodDataMigration", z);
                    }
                    if (z) {
                        boolean z2 = AbsSettingsValueProxy.getSecureIntValue(context, "Setting_AodHasMigrateCanvas", 0, 0) != 0;
                        FlavorTwoFeatureOption.INSTANCE.getClass();
                        boolean zIsFlavorTwoDeviceCN = FlavorTwoFeatureOption.isFlavorTwoDeviceCN();
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("startRestoreCanvas, hasMigrated:", ", isFlavorTwoDomestic:", z2, zIsFlavorTwoDeviceCN));
                        }
                        if (zIsFlavorTwoDeviceCN && !z2) {
                            synchronized (AodDataMigration.class) {
                                ExecutorService executorService = aodDataMigration.mExecutor;
                                AodDataMigration$$ExternalSyntheticLambda0 aodDataMigration$$ExternalSyntheticLambda0 = new AodDataMigration$$ExternalSyntheticLambda0(1);
                                aodDataMigration$$ExternalSyntheticLambda0.f$0 = aodDataMigration;
                                aodDataMigration$$ExternalSyntheticLambda0.f$1 = context;
                                VarHandle.storeStoreFence();
                                executorService.submit(aodDataMigration$$ExternalSyntheticLambda0);
                            }
                        }
                    }
                }
                AodDataMigration aodDataMigration2 = AodDataMigration.getInstance();
                Context context2 = this.this$0.mContext;
                aodDataMigration2.getClass();
                if (AbsSettingsValueProxy.getSecureIntValue(context2, "aod_upgrade_clock_style", 0) == 1) {
                    aodDataMigration2.bindAodService(1001, context2);
                    AbsSettingsValueProxy.setSecureIntValue(context2, "aod_upgrade_clock_style", 0);
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", "handle upgrade aod clock style");
                    }
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.aodclock.helper.AodStateHelper$15, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass15 implements OplusWallpaperColorManagerCallback {
        public /* synthetic */ AodStateHelper this$0;

        @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
        public /* bridge */ /* synthetic */ Rect getColorRect() {
            return super.getColorRect();
        }

        @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
        public /* bridge */ /* synthetic */ int getWallpaperColorScene() {
            return super.getWallpaperColorScene();
        }

        @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
        public void onColorBitmapChanged(boolean z, final Bitmap bitmap) {
            if (bitmap == null) {
                LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "onColorBitmapChanged, bitmap == null");
                return;
            }
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isFoldDevice()) {
                LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "onColorBitmapChanged, fold devices do not process.");
                return;
            }
            int wallpaperType = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockScreenWallpaperController().getWallpaperType();
            if (wallpaperType == 1 || wallpaperType == 11) {
                LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "onColorBitmapChanged, isPictorialType.");
                return;
            }
            LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "onColorBitmapChanged, isWallpaperFromCache = " + z);
            AodThreadUtil.sWorkHandler.postDelayed(new Runnable() { // from class: com.oplus.systemui.aod.aodclock.helper.AodStateHelper.15.1
                @Override // java.lang.Runnable
                public final void run() {
                    Bitmap bitmap2 = null;
                    try {
                        try {
                            if (bitmap.isRecycled()) {
                                LogUtil.w(LogUtil.TAG_AOD, "AodStateHelper", "bitmap is recycled skip");
                                return;
                            }
                            Bitmap bitmap3 = bitmap;
                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap3, bitmap3.getWidth() / 4, bitmap.getHeight() / 4, true);
                            int width = bitmapCreateScaledBitmap.getWidth();
                            int height = bitmapCreateScaledBitmap.getHeight();
                            long jMax = 0;
                            for (int i = 0; i < height; i++) {
                                for (int i2 = 0; i2 < width; i2++) {
                                    int pixel = bitmapCreateScaledBitmap.getPixel(i2, i);
                                    int iRed = Color.red(pixel);
                                    int iGreen = Color.green(pixel);
                                    jMax += Math.max(Math.max(iRed, iGreen), Color.blue(pixel));
                                }
                            }
                            int i3 = (int) (jMax / (width * height));
                            LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "onColorBitmapChanged, grayAverage = " + i3);
                            FeatureOption.INSTANCE.getClass();
                            if (!FeatureOption.isLightOs()) {
                                HashMap map = new HashMap();
                                map.put("wallpaper_gray_change", String.valueOf(i3));
                                KeyguardStatistic.sendEventData(AnonymousClass15.this.this$0.mContext, "wallpaper_gray_change", map);
                            }
                            if (bitmapCreateScaledBitmap == bitmap || bitmapCreateScaledBitmap.isRecycled()) {
                                return;
                            }
                            bitmapCreateScaledBitmap.recycle();
                        } catch (IllegalArgumentException | IllegalStateException e) {
                            LogUtil.e(LogUtil.TAG_AOD, "AodStateHelper", "onColorBitmapChanged, calculate wallpaper gray failed", e);
                            if (0 == 0 || null == bitmap || bitmap2.isRecycled()) {
                                return;
                            }
                            bitmap2.recycle();
                        }
                    } catch (Throwable th) {
                        if (0 != 0 && null != bitmap && !bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                        throw th;
                    }
                }
            }, 1000L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.aodclock.helper.AodStateHelper$7, reason: invalid class name */
    public final class AnonymousClass7 implements FingerSwitchHelper.FingerSwitchChangeCallback {
        public /* synthetic */ AodStateHelper this$0;

        @Override // com.oplus.systemui.biometrics.finger.FingerSwitchHelper.FingerSwitchChangeCallback
        public final void onFingerprintSwitchChange(boolean z) {
            this.this$0.setAodEnableState();
            LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "fingerprint unlock switch:" + z);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.oplus.systemui.aod.aodclock.helper.AodStateHelper$3] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.systemui.aod.aodclock.helper.AodStateHelper$3] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.systemui.aod.aodclock.helper.AodStateHelper$3] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.oplus.systemui.aod.aodclock.helper.AodStateHelper$3] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.oplus.systemui.aod.aodclock.helper.AodStateHelper$3] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.oplus.systemui.aod.aodclock.helper.AodStateHelper$3] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.oplus.systemui.aod.aodclock.helper.AodStateHelper$3] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.oplus.systemui.aod.aodclock.helper.AodStateHelper$3] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.oplus.systemui.aod.aodclock.helper.AodStateHelper$3] */
    public AodStateHelper(Context context) {
        final int i = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAodSwitchEnableListener = anonymousClass1;
        final int i2 = 1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(i2);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSubAodSwitchEnableListener = anonymousClass12;
        this.mStealthSecurityModeObserver = new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.aod.aodclock.helper.AodStateHelper.3
            public final /* synthetic */ AodStateHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean z2 = false;
                switch (i) {
                    case 0:
                        super.onChange(z);
                        AodStealthModeManager.INSTANCE.loadStealthSecurityMode(this.this$0.mContext);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "Stealth security modeObserver");
                        break;
                    case 1:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockMarginTop(this.this$0.mContext, true);
                        break;
                    case 2:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setAodWorkShopWallpaperHeight(this.this$0.mContext);
                        break;
                    case 3:
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodCurvedDisplayNotificationObserver: ");
                        SurfaceData.getInstance(this.this$0.mContext).initData();
                        Context context2 = this.this$0.mContext;
                        SurfaceData surfaceData = SurfaceData.getInstance(context2);
                        Context context3 = surfaceData.mContext;
                        String str = surfaceData.mSurfaceColorEnable;
                        String defaultCurvedDisplayNotiColor = AodConstants.getDefaultCurvedDisplayNotiColor(context3);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(defaultCurvedDisplayNotiColor)) {
                            z2 = !TextUtils.equals(defaultCurvedDisplayNotiColor, str);
                        }
                        String str2 = z2 ? "ON" : "OFF";
                        boolean z3 = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
                        HashMap map = new HashMap();
                        map.put("curved_display_notification_switch", str2);
                        KeyguardStatistic.sendEventData(context2, "curved_display_notification_switch", map);
                        this.this$0.setAodEnableState();
                        break;
                    case 4:
                        super.onChange(z);
                        ZenAodUtils.setZenAodSwitchState(this.this$0.mContext);
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "zen aod modeObserver");
                        break;
                    case 5:
                        super.onChange(z);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "show fp when screen off observer");
                        break;
                    case 6:
                        AodData aodData = AodData.getInstance(this.this$0.mContext);
                        aodData.mShouldShowWallpaperInAOD = AbsSettingsValueProxy.getSecureIntValue(aodData.mContext, "Setting_Aod_ShowWallpaper", 0);
                        break;
                    case 7:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockHeight(this.this$0.mContext);
                        break;
                    default:
                        super.onChange(z);
                        AodData aodData2 = AodData.getInstance(this.this$0.mContext);
                        aodData2.setWorkShopAodClockMarginTop(this.this$0.mContext, false);
                        SmoothTransitionController smoothTransitionController = SmoothTransitionController.getInstance(this.this$0.mContext);
                        if (smoothTransitionController.isWorkShopAod()) {
                            if (!aodData2.mAodIsInShow) {
                                SmoothTransitionController.Companion.getClass();
                                if (!SmoothTransitionController.isGoingToSleep) {
                                }
                            }
                            if (aodData2.getmAodAreaTop() <= 0) {
                                LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodClockMarginTopObserver: aodAreaTop=" + aodData2.getmAodAreaTop() + ", marginTop=" + aodData2.getWorkShopAodClockMarginTop() + ", updateAodToDefaultPosition");
                                if (smoothTransitionController.isWorkShopAod()) {
                                    KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                                    SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(5);
                                    smoothTransitionController$updateCurrentAODType$2$1.this$0 = smoothTransitionController;
                                    VarHandle.storeStoreFence();
                                    companion.postOnMainThreadImmediately(smoothTransitionController$updateCurrentAODType$2$1);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        final int i3 = 4;
        this.mZenAodModeSwitchObserver = new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.aod.aodclock.helper.AodStateHelper.3
            public final /* synthetic */ AodStateHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean z2 = false;
                switch (i3) {
                    case 0:
                        super.onChange(z);
                        AodStealthModeManager.INSTANCE.loadStealthSecurityMode(this.this$0.mContext);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "Stealth security modeObserver");
                        break;
                    case 1:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockMarginTop(this.this$0.mContext, true);
                        break;
                    case 2:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setAodWorkShopWallpaperHeight(this.this$0.mContext);
                        break;
                    case 3:
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodCurvedDisplayNotificationObserver: ");
                        SurfaceData.getInstance(this.this$0.mContext).initData();
                        Context context2 = this.this$0.mContext;
                        SurfaceData surfaceData = SurfaceData.getInstance(context2);
                        Context context3 = surfaceData.mContext;
                        String str = surfaceData.mSurfaceColorEnable;
                        String defaultCurvedDisplayNotiColor = AodConstants.getDefaultCurvedDisplayNotiColor(context3);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(defaultCurvedDisplayNotiColor)) {
                            z2 = !TextUtils.equals(defaultCurvedDisplayNotiColor, str);
                        }
                        String str2 = z2 ? "ON" : "OFF";
                        boolean z3 = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
                        HashMap map = new HashMap();
                        map.put("curved_display_notification_switch", str2);
                        KeyguardStatistic.sendEventData(context2, "curved_display_notification_switch", map);
                        this.this$0.setAodEnableState();
                        break;
                    case 4:
                        super.onChange(z);
                        ZenAodUtils.setZenAodSwitchState(this.this$0.mContext);
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "zen aod modeObserver");
                        break;
                    case 5:
                        super.onChange(z);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "show fp when screen off observer");
                        break;
                    case 6:
                        AodData aodData = AodData.getInstance(this.this$0.mContext);
                        aodData.mShouldShowWallpaperInAOD = AbsSettingsValueProxy.getSecureIntValue(aodData.mContext, "Setting_Aod_ShowWallpaper", 0);
                        break;
                    case 7:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockHeight(this.this$0.mContext);
                        break;
                    default:
                        super.onChange(z);
                        AodData aodData2 = AodData.getInstance(this.this$0.mContext);
                        aodData2.setWorkShopAodClockMarginTop(this.this$0.mContext, false);
                        SmoothTransitionController smoothTransitionController = SmoothTransitionController.getInstance(this.this$0.mContext);
                        if (smoothTransitionController.isWorkShopAod()) {
                            if (!aodData2.mAodIsInShow) {
                                SmoothTransitionController.Companion.getClass();
                                if (!SmoothTransitionController.isGoingToSleep) {
                                }
                            }
                            if (aodData2.getmAodAreaTop() <= 0) {
                                LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodClockMarginTopObserver: aodAreaTop=" + aodData2.getmAodAreaTop() + ", marginTop=" + aodData2.getWorkShopAodClockMarginTop() + ", updateAodToDefaultPosition");
                                if (smoothTransitionController.isWorkShopAod()) {
                                    KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                                    SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(5);
                                    smoothTransitionController$updateCurrentAODType$2$1.this$0 = smoothTransitionController;
                                    VarHandle.storeStoreFence();
                                    companion.postOnMainThreadImmediately(smoothTransitionController$updateCurrentAODType$2$1);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        final int i4 = 5;
        this.mShowFpWhenScreenOffObserver = new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.aod.aodclock.helper.AodStateHelper.3
            public final /* synthetic */ AodStateHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean z2 = false;
                switch (i4) {
                    case 0:
                        super.onChange(z);
                        AodStealthModeManager.INSTANCE.loadStealthSecurityMode(this.this$0.mContext);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "Stealth security modeObserver");
                        break;
                    case 1:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockMarginTop(this.this$0.mContext, true);
                        break;
                    case 2:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setAodWorkShopWallpaperHeight(this.this$0.mContext);
                        break;
                    case 3:
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodCurvedDisplayNotificationObserver: ");
                        SurfaceData.getInstance(this.this$0.mContext).initData();
                        Context context2 = this.this$0.mContext;
                        SurfaceData surfaceData = SurfaceData.getInstance(context2);
                        Context context3 = surfaceData.mContext;
                        String str = surfaceData.mSurfaceColorEnable;
                        String defaultCurvedDisplayNotiColor = AodConstants.getDefaultCurvedDisplayNotiColor(context3);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(defaultCurvedDisplayNotiColor)) {
                            z2 = !TextUtils.equals(defaultCurvedDisplayNotiColor, str);
                        }
                        String str2 = z2 ? "ON" : "OFF";
                        boolean z3 = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
                        HashMap map = new HashMap();
                        map.put("curved_display_notification_switch", str2);
                        KeyguardStatistic.sendEventData(context2, "curved_display_notification_switch", map);
                        this.this$0.setAodEnableState();
                        break;
                    case 4:
                        super.onChange(z);
                        ZenAodUtils.setZenAodSwitchState(this.this$0.mContext);
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "zen aod modeObserver");
                        break;
                    case 5:
                        super.onChange(z);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "show fp when screen off observer");
                        break;
                    case 6:
                        AodData aodData = AodData.getInstance(this.this$0.mContext);
                        aodData.mShouldShowWallpaperInAOD = AbsSettingsValueProxy.getSecureIntValue(aodData.mContext, "Setting_Aod_ShowWallpaper", 0);
                        break;
                    case 7:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockHeight(this.this$0.mContext);
                        break;
                    default:
                        super.onChange(z);
                        AodData aodData2 = AodData.getInstance(this.this$0.mContext);
                        aodData2.setWorkShopAodClockMarginTop(this.this$0.mContext, false);
                        SmoothTransitionController smoothTransitionController = SmoothTransitionController.getInstance(this.this$0.mContext);
                        if (smoothTransitionController.isWorkShopAod()) {
                            if (!aodData2.mAodIsInShow) {
                                SmoothTransitionController.Companion.getClass();
                                if (!SmoothTransitionController.isGoingToSleep) {
                                }
                            }
                            if (aodData2.getmAodAreaTop() <= 0) {
                                LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodClockMarginTopObserver: aodAreaTop=" + aodData2.getmAodAreaTop() + ", marginTop=" + aodData2.getWorkShopAodClockMarginTop() + ", updateAodToDefaultPosition");
                                if (smoothTransitionController.isWorkShopAod()) {
                                    KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                                    SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(5);
                                    smoothTransitionController$updateCurrentAODType$2$1.this$0 = smoothTransitionController;
                                    VarHandle.storeStoreFence();
                                    companion.postOnMainThreadImmediately(smoothTransitionController$updateCurrentAODType$2$1);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        final int i5 = 6;
        this.mShowWallpaperInAodObserver = new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.aod.aodclock.helper.AodStateHelper.3
            public final /* synthetic */ AodStateHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean z2 = false;
                switch (i5) {
                    case 0:
                        super.onChange(z);
                        AodStealthModeManager.INSTANCE.loadStealthSecurityMode(this.this$0.mContext);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "Stealth security modeObserver");
                        break;
                    case 1:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockMarginTop(this.this$0.mContext, true);
                        break;
                    case 2:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setAodWorkShopWallpaperHeight(this.this$0.mContext);
                        break;
                    case 3:
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodCurvedDisplayNotificationObserver: ");
                        SurfaceData.getInstance(this.this$0.mContext).initData();
                        Context context2 = this.this$0.mContext;
                        SurfaceData surfaceData = SurfaceData.getInstance(context2);
                        Context context3 = surfaceData.mContext;
                        String str = surfaceData.mSurfaceColorEnable;
                        String defaultCurvedDisplayNotiColor = AodConstants.getDefaultCurvedDisplayNotiColor(context3);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(defaultCurvedDisplayNotiColor)) {
                            z2 = !TextUtils.equals(defaultCurvedDisplayNotiColor, str);
                        }
                        String str2 = z2 ? "ON" : "OFF";
                        boolean z3 = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
                        HashMap map = new HashMap();
                        map.put("curved_display_notification_switch", str2);
                        KeyguardStatistic.sendEventData(context2, "curved_display_notification_switch", map);
                        this.this$0.setAodEnableState();
                        break;
                    case 4:
                        super.onChange(z);
                        ZenAodUtils.setZenAodSwitchState(this.this$0.mContext);
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "zen aod modeObserver");
                        break;
                    case 5:
                        super.onChange(z);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "show fp when screen off observer");
                        break;
                    case 6:
                        AodData aodData = AodData.getInstance(this.this$0.mContext);
                        aodData.mShouldShowWallpaperInAOD = AbsSettingsValueProxy.getSecureIntValue(aodData.mContext, "Setting_Aod_ShowWallpaper", 0);
                        break;
                    case 7:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockHeight(this.this$0.mContext);
                        break;
                    default:
                        super.onChange(z);
                        AodData aodData2 = AodData.getInstance(this.this$0.mContext);
                        aodData2.setWorkShopAodClockMarginTop(this.this$0.mContext, false);
                        SmoothTransitionController smoothTransitionController = SmoothTransitionController.getInstance(this.this$0.mContext);
                        if (smoothTransitionController.isWorkShopAod()) {
                            if (!aodData2.mAodIsInShow) {
                                SmoothTransitionController.Companion.getClass();
                                if (!SmoothTransitionController.isGoingToSleep) {
                                }
                            }
                            if (aodData2.getmAodAreaTop() <= 0) {
                                LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodClockMarginTopObserver: aodAreaTop=" + aodData2.getmAodAreaTop() + ", marginTop=" + aodData2.getWorkShopAodClockMarginTop() + ", updateAodToDefaultPosition");
                                if (smoothTransitionController.isWorkShopAod()) {
                                    KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                                    SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(5);
                                    smoothTransitionController$updateCurrentAODType$2$1.this$0 = smoothTransitionController;
                                    VarHandle.storeStoreFence();
                                    companion.postOnMainThreadImmediately(smoothTransitionController$updateCurrentAODType$2$1);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFingerSwitchChangeCallback = anonymousClass7;
        final int i6 = 7;
        this.mAodClockHeightObserver = new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.aod.aodclock.helper.AodStateHelper.3
            public final /* synthetic */ AodStateHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean z2 = false;
                switch (i6) {
                    case 0:
                        super.onChange(z);
                        AodStealthModeManager.INSTANCE.loadStealthSecurityMode(this.this$0.mContext);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "Stealth security modeObserver");
                        break;
                    case 1:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockMarginTop(this.this$0.mContext, true);
                        break;
                    case 2:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setAodWorkShopWallpaperHeight(this.this$0.mContext);
                        break;
                    case 3:
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodCurvedDisplayNotificationObserver: ");
                        SurfaceData.getInstance(this.this$0.mContext).initData();
                        Context context2 = this.this$0.mContext;
                        SurfaceData surfaceData = SurfaceData.getInstance(context2);
                        Context context3 = surfaceData.mContext;
                        String str = surfaceData.mSurfaceColorEnable;
                        String defaultCurvedDisplayNotiColor = AodConstants.getDefaultCurvedDisplayNotiColor(context3);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(defaultCurvedDisplayNotiColor)) {
                            z2 = !TextUtils.equals(defaultCurvedDisplayNotiColor, str);
                        }
                        String str2 = z2 ? "ON" : "OFF";
                        boolean z3 = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
                        HashMap map = new HashMap();
                        map.put("curved_display_notification_switch", str2);
                        KeyguardStatistic.sendEventData(context2, "curved_display_notification_switch", map);
                        this.this$0.setAodEnableState();
                        break;
                    case 4:
                        super.onChange(z);
                        ZenAodUtils.setZenAodSwitchState(this.this$0.mContext);
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "zen aod modeObserver");
                        break;
                    case 5:
                        super.onChange(z);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "show fp when screen off observer");
                        break;
                    case 6:
                        AodData aodData = AodData.getInstance(this.this$0.mContext);
                        aodData.mShouldShowWallpaperInAOD = AbsSettingsValueProxy.getSecureIntValue(aodData.mContext, "Setting_Aod_ShowWallpaper", 0);
                        break;
                    case 7:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockHeight(this.this$0.mContext);
                        break;
                    default:
                        super.onChange(z);
                        AodData aodData2 = AodData.getInstance(this.this$0.mContext);
                        aodData2.setWorkShopAodClockMarginTop(this.this$0.mContext, false);
                        SmoothTransitionController smoothTransitionController = SmoothTransitionController.getInstance(this.this$0.mContext);
                        if (smoothTransitionController.isWorkShopAod()) {
                            if (!aodData2.mAodIsInShow) {
                                SmoothTransitionController.Companion.getClass();
                                if (!SmoothTransitionController.isGoingToSleep) {
                                }
                            }
                            if (aodData2.getmAodAreaTop() <= 0) {
                                LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodClockMarginTopObserver: aodAreaTop=" + aodData2.getmAodAreaTop() + ", marginTop=" + aodData2.getWorkShopAodClockMarginTop() + ", updateAodToDefaultPosition");
                                if (smoothTransitionController.isWorkShopAod()) {
                                    KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                                    SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(5);
                                    smoothTransitionController$updateCurrentAODType$2$1.this$0 = smoothTransitionController;
                                    VarHandle.storeStoreFence();
                                    companion.postOnMainThreadImmediately(smoothTransitionController$updateCurrentAODType$2$1);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        final int i7 = 8;
        this.mAodClockMarginTopObserver = new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.aod.aodclock.helper.AodStateHelper.3
            public final /* synthetic */ AodStateHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean z2 = false;
                switch (i7) {
                    case 0:
                        super.onChange(z);
                        AodStealthModeManager.INSTANCE.loadStealthSecurityMode(this.this$0.mContext);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "Stealth security modeObserver");
                        break;
                    case 1:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockMarginTop(this.this$0.mContext, true);
                        break;
                    case 2:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setAodWorkShopWallpaperHeight(this.this$0.mContext);
                        break;
                    case 3:
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodCurvedDisplayNotificationObserver: ");
                        SurfaceData.getInstance(this.this$0.mContext).initData();
                        Context context2 = this.this$0.mContext;
                        SurfaceData surfaceData = SurfaceData.getInstance(context2);
                        Context context3 = surfaceData.mContext;
                        String str = surfaceData.mSurfaceColorEnable;
                        String defaultCurvedDisplayNotiColor = AodConstants.getDefaultCurvedDisplayNotiColor(context3);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(defaultCurvedDisplayNotiColor)) {
                            z2 = !TextUtils.equals(defaultCurvedDisplayNotiColor, str);
                        }
                        String str2 = z2 ? "ON" : "OFF";
                        boolean z3 = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
                        HashMap map = new HashMap();
                        map.put("curved_display_notification_switch", str2);
                        KeyguardStatistic.sendEventData(context2, "curved_display_notification_switch", map);
                        this.this$0.setAodEnableState();
                        break;
                    case 4:
                        super.onChange(z);
                        ZenAodUtils.setZenAodSwitchState(this.this$0.mContext);
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "zen aod modeObserver");
                        break;
                    case 5:
                        super.onChange(z);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "show fp when screen off observer");
                        break;
                    case 6:
                        AodData aodData = AodData.getInstance(this.this$0.mContext);
                        aodData.mShouldShowWallpaperInAOD = AbsSettingsValueProxy.getSecureIntValue(aodData.mContext, "Setting_Aod_ShowWallpaper", 0);
                        break;
                    case 7:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockHeight(this.this$0.mContext);
                        break;
                    default:
                        super.onChange(z);
                        AodData aodData2 = AodData.getInstance(this.this$0.mContext);
                        aodData2.setWorkShopAodClockMarginTop(this.this$0.mContext, false);
                        SmoothTransitionController smoothTransitionController = SmoothTransitionController.getInstance(this.this$0.mContext);
                        if (smoothTransitionController.isWorkShopAod()) {
                            if (!aodData2.mAodIsInShow) {
                                SmoothTransitionController.Companion.getClass();
                                if (!SmoothTransitionController.isGoingToSleep) {
                                }
                            }
                            if (aodData2.getmAodAreaTop() <= 0) {
                                LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodClockMarginTopObserver: aodAreaTop=" + aodData2.getmAodAreaTop() + ", marginTop=" + aodData2.getWorkShopAodClockMarginTop() + ", updateAodToDefaultPosition");
                                if (smoothTransitionController.isWorkShopAod()) {
                                    KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                                    SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(5);
                                    smoothTransitionController$updateCurrentAODType$2$1.this$0 = smoothTransitionController;
                                    VarHandle.storeStoreFence();
                                    companion.postOnMainThreadImmediately(smoothTransitionController$updateCurrentAODType$2$1);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        this.mSubAodClockMarginTopObserver = new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.aod.aodclock.helper.AodStateHelper.3
            public final /* synthetic */ AodStateHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean z2 = false;
                switch (i2) {
                    case 0:
                        super.onChange(z);
                        AodStealthModeManager.INSTANCE.loadStealthSecurityMode(this.this$0.mContext);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "Stealth security modeObserver");
                        break;
                    case 1:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockMarginTop(this.this$0.mContext, true);
                        break;
                    case 2:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setAodWorkShopWallpaperHeight(this.this$0.mContext);
                        break;
                    case 3:
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodCurvedDisplayNotificationObserver: ");
                        SurfaceData.getInstance(this.this$0.mContext).initData();
                        Context context2 = this.this$0.mContext;
                        SurfaceData surfaceData = SurfaceData.getInstance(context2);
                        Context context3 = surfaceData.mContext;
                        String str = surfaceData.mSurfaceColorEnable;
                        String defaultCurvedDisplayNotiColor = AodConstants.getDefaultCurvedDisplayNotiColor(context3);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(defaultCurvedDisplayNotiColor)) {
                            z2 = !TextUtils.equals(defaultCurvedDisplayNotiColor, str);
                        }
                        String str2 = z2 ? "ON" : "OFF";
                        boolean z3 = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
                        HashMap map = new HashMap();
                        map.put("curved_display_notification_switch", str2);
                        KeyguardStatistic.sendEventData(context2, "curved_display_notification_switch", map);
                        this.this$0.setAodEnableState();
                        break;
                    case 4:
                        super.onChange(z);
                        ZenAodUtils.setZenAodSwitchState(this.this$0.mContext);
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "zen aod modeObserver");
                        break;
                    case 5:
                        super.onChange(z);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "show fp when screen off observer");
                        break;
                    case 6:
                        AodData aodData = AodData.getInstance(this.this$0.mContext);
                        aodData.mShouldShowWallpaperInAOD = AbsSettingsValueProxy.getSecureIntValue(aodData.mContext, "Setting_Aod_ShowWallpaper", 0);
                        break;
                    case 7:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockHeight(this.this$0.mContext);
                        break;
                    default:
                        super.onChange(z);
                        AodData aodData2 = AodData.getInstance(this.this$0.mContext);
                        aodData2.setWorkShopAodClockMarginTop(this.this$0.mContext, false);
                        SmoothTransitionController smoothTransitionController = SmoothTransitionController.getInstance(this.this$0.mContext);
                        if (smoothTransitionController.isWorkShopAod()) {
                            if (!aodData2.mAodIsInShow) {
                                SmoothTransitionController.Companion.getClass();
                                if (!SmoothTransitionController.isGoingToSleep) {
                                }
                            }
                            if (aodData2.getmAodAreaTop() <= 0) {
                                LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodClockMarginTopObserver: aodAreaTop=" + aodData2.getmAodAreaTop() + ", marginTop=" + aodData2.getWorkShopAodClockMarginTop() + ", updateAodToDefaultPosition");
                                if (smoothTransitionController.isWorkShopAod()) {
                                    KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                                    SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(5);
                                    smoothTransitionController$updateCurrentAODType$2$1.this$0 = smoothTransitionController;
                                    VarHandle.storeStoreFence();
                                    companion.postOnMainThreadImmediately(smoothTransitionController$updateCurrentAODType$2$1);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        final int i8 = 2;
        this.mAodWallpaperHeightObserver = new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.aod.aodclock.helper.AodStateHelper.3
            public final /* synthetic */ AodStateHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean z2 = false;
                switch (i8) {
                    case 0:
                        super.onChange(z);
                        AodStealthModeManager.INSTANCE.loadStealthSecurityMode(this.this$0.mContext);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "Stealth security modeObserver");
                        break;
                    case 1:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockMarginTop(this.this$0.mContext, true);
                        break;
                    case 2:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setAodWorkShopWallpaperHeight(this.this$0.mContext);
                        break;
                    case 3:
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodCurvedDisplayNotificationObserver: ");
                        SurfaceData.getInstance(this.this$0.mContext).initData();
                        Context context2 = this.this$0.mContext;
                        SurfaceData surfaceData = SurfaceData.getInstance(context2);
                        Context context3 = surfaceData.mContext;
                        String str = surfaceData.mSurfaceColorEnable;
                        String defaultCurvedDisplayNotiColor = AodConstants.getDefaultCurvedDisplayNotiColor(context3);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(defaultCurvedDisplayNotiColor)) {
                            z2 = !TextUtils.equals(defaultCurvedDisplayNotiColor, str);
                        }
                        String str2 = z2 ? "ON" : "OFF";
                        boolean z3 = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
                        HashMap map = new HashMap();
                        map.put("curved_display_notification_switch", str2);
                        KeyguardStatistic.sendEventData(context2, "curved_display_notification_switch", map);
                        this.this$0.setAodEnableState();
                        break;
                    case 4:
                        super.onChange(z);
                        ZenAodUtils.setZenAodSwitchState(this.this$0.mContext);
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "zen aod modeObserver");
                        break;
                    case 5:
                        super.onChange(z);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "show fp when screen off observer");
                        break;
                    case 6:
                        AodData aodData = AodData.getInstance(this.this$0.mContext);
                        aodData.mShouldShowWallpaperInAOD = AbsSettingsValueProxy.getSecureIntValue(aodData.mContext, "Setting_Aod_ShowWallpaper", 0);
                        break;
                    case 7:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockHeight(this.this$0.mContext);
                        break;
                    default:
                        super.onChange(z);
                        AodData aodData2 = AodData.getInstance(this.this$0.mContext);
                        aodData2.setWorkShopAodClockMarginTop(this.this$0.mContext, false);
                        SmoothTransitionController smoothTransitionController = SmoothTransitionController.getInstance(this.this$0.mContext);
                        if (smoothTransitionController.isWorkShopAod()) {
                            if (!aodData2.mAodIsInShow) {
                                SmoothTransitionController.Companion.getClass();
                                if (!SmoothTransitionController.isGoingToSleep) {
                                }
                            }
                            if (aodData2.getmAodAreaTop() <= 0) {
                                LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodClockMarginTopObserver: aodAreaTop=" + aodData2.getmAodAreaTop() + ", marginTop=" + aodData2.getWorkShopAodClockMarginTop() + ", updateAodToDefaultPosition");
                                if (smoothTransitionController.isWorkShopAod()) {
                                    KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                                    SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(5);
                                    smoothTransitionController$updateCurrentAODType$2$1.this$0 = smoothTransitionController;
                                    VarHandle.storeStoreFence();
                                    companion.postOnMainThreadImmediately(smoothTransitionController$updateCurrentAODType$2$1);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        AnonymousClass12 anonymousClass122 = new AnonymousClass12();
        anonymousClass122.this$0 = this;
        VarHandle.storeStoreFence();
        this.mThemeReceiverListener = anonymousClass122;
        AnonymousClass13 anonymousClass13 = new AnonymousClass13();
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = anonymousClass13;
        final int i9 = 3;
        this.mAodCurvedDisplayNotificationObserver = new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.aod.aodclock.helper.AodStateHelper.3
            public final /* synthetic */ AodStateHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean z2 = false;
                switch (i9) {
                    case 0:
                        super.onChange(z);
                        AodStealthModeManager.INSTANCE.loadStealthSecurityMode(this.this$0.mContext);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "Stealth security modeObserver");
                        break;
                    case 1:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockMarginTop(this.this$0.mContext, true);
                        break;
                    case 2:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setAodWorkShopWallpaperHeight(this.this$0.mContext);
                        break;
                    case 3:
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodCurvedDisplayNotificationObserver: ");
                        SurfaceData.getInstance(this.this$0.mContext).initData();
                        Context context2 = this.this$0.mContext;
                        SurfaceData surfaceData = SurfaceData.getInstance(context2);
                        Context context3 = surfaceData.mContext;
                        String str = surfaceData.mSurfaceColorEnable;
                        String defaultCurvedDisplayNotiColor = AodConstants.getDefaultCurvedDisplayNotiColor(context3);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(defaultCurvedDisplayNotiColor)) {
                            z2 = !TextUtils.equals(defaultCurvedDisplayNotiColor, str);
                        }
                        String str2 = z2 ? "ON" : "OFF";
                        boolean z3 = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
                        HashMap map = new HashMap();
                        map.put("curved_display_notification_switch", str2);
                        KeyguardStatistic.sendEventData(context2, "curved_display_notification_switch", map);
                        this.this$0.setAodEnableState();
                        break;
                    case 4:
                        super.onChange(z);
                        ZenAodUtils.setZenAodSwitchState(this.this$0.mContext);
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "zen aod modeObserver");
                        break;
                    case 5:
                        super.onChange(z);
                        this.this$0.setAodEnableState();
                        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "show fp when screen off observer");
                        break;
                    case 6:
                        AodData aodData = AodData.getInstance(this.this$0.mContext);
                        aodData.mShouldShowWallpaperInAOD = AbsSettingsValueProxy.getSecureIntValue(aodData.mContext, "Setting_Aod_ShowWallpaper", 0);
                        break;
                    case 7:
                        super.onChange(z);
                        AodData.getInstance(this.this$0.mContext).setWorkShopAodClockHeight(this.this$0.mContext);
                        break;
                    default:
                        super.onChange(z);
                        AodData aodData2 = AodData.getInstance(this.this$0.mContext);
                        aodData2.setWorkShopAodClockMarginTop(this.this$0.mContext, false);
                        SmoothTransitionController smoothTransitionController = SmoothTransitionController.getInstance(this.this$0.mContext);
                        if (smoothTransitionController.isWorkShopAod()) {
                            if (!aodData2.mAodIsInShow) {
                                SmoothTransitionController.Companion.getClass();
                                if (!SmoothTransitionController.isGoingToSleep) {
                                }
                            }
                            if (aodData2.getmAodAreaTop() <= 0) {
                                LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", "mAodClockMarginTopObserver: aodAreaTop=" + aodData2.getmAodAreaTop() + ", marginTop=" + aodData2.getWorkShopAodClockMarginTop() + ", updateAodToDefaultPosition");
                                if (smoothTransitionController.isWorkShopAod()) {
                                    KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                                    SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(5);
                                    smoothTransitionController$updateCurrentAODType$2$1.this$0 = smoothTransitionController;
                                    VarHandle.storeStoreFence();
                                    companion.postOnMainThreadImmediately(smoothTransitionController$updateCurrentAODType$2$1);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        AnonymousClass15 anonymousClass15 = new AnonymousClass15();
        anonymousClass15.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOplusWallpaperColorManagerCallback = anonymousClass15;
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.mUiMode = applicationContext.getResources().getConfiguration().uiMode & 48;
        AodStateHelper$$ExternalSyntheticLambda0 aodStateHelper$$ExternalSyntheticLambda0 = new AodStateHelper$$ExternalSyntheticLambda0(0);
        aodStateHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(aodStateHelper$$ExternalSyntheticLambda0);
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportAod()) {
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(anonymousClass13);
        }
    }

    public final void setAodEnableState() {
        boolean z;
        FlavorTwoFeatureOption.INSTANCE.getClass();
        if (FlavorTwoFeatureOption.isFlavorTwoDeviceExp() && KeyguardUpdateMonitor.getCurrentUser() == 0) {
            z = false;
        } else {
            String secureStringValue = MultiUserContentHelper.getSecureStringValue(this.mContext, "oplus_customize_comm_incallui_curved_display_notification_color", OsBinderCacheUtils.getCurrentUserId());
            Context context = this.mContext;
            int secureIntValue = MultiUserContentHelper.getSecureIntValue(context, "oplus_customize_aod_curved_display_notification_switch", AodConstants.getDefaultCurvedDisplayNotiSwitch(context));
            Context context2 = this.mContext;
            boolean z2 = secureIntValue == 1 || MultiUserContentHelper.getSecureIntValue(context2, "oplus_customize_aod_display_notification_msg_switch", AodConstants.getDefaultCurvedDisplayNotiSwitch(context2)) == 1;
            String defaultCurvedDisplayNotiColor = AodConstants.getDefaultCurvedDisplayNotiColor(this.mContext);
            z = ((TextUtils.isEmpty(secureStringValue) || TextUtils.isEmpty(defaultCurvedDisplayNotiColor)) ? false : TextUtils.equals(defaultCurvedDisplayNotiColor, secureStringValue) ^ true) || z2;
            TaskbarDelegate$1$$ExternalSyntheticOutline0.m("setAodEnableState() isEnableCurvedDisplay = ", LogUtil.TAG_AOD, "AodStateHelper", z);
        }
        boolean z3 = AodSettingsValueProxy.getAodSwitchEnable(this.mContext) == 1;
        if (z3) {
            AodFeatureOption.INSTANCE.getClass();
            if (!AodFeatureOption.isSupportAod()) {
                AbsSettingsValueProxy.setSecureIntValue(this.mContext, "Setting_AodSwitchEnable", 0);
                LogUtil.w(LogUtil.TAG_AOD, "AodStateHelper", "setAodEnableState() switch is on, but device not support aod, change to off!");
                z3 = false;
            }
        }
        boolean z4 = AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_Sub_AodSwitchEnable", 0) == 1;
        AodStealthModeManager.INSTANCE.getClass();
        boolean zIsStealthSecurityModeEnable = AodStealthModeManager.isStealthSecurityModeEnable();
        boolean zNeedEnterDozeForBlindUnlock = OnScreenFpSwitchHelper.Companion.getInstance(this.mContext).needEnterDozeForBlindUnlock(this.mContext);
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("setAodEnableState() isEnableCurvedDisplay = ", ", isAodSwitchEnabled = ", ", isSubAodSwitchEnabled = ", z, z3);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isStealthSecurityModeEnable = ", " needEnterDozeForBlindUnlock = ", sbM, z4, zIsStealthSecurityModeEnable);
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_AOD, "AodStateHelper", sbM, zNeedEnterDozeForBlindUnlock);
        if (z3 || z4 || z || zIsStealthSecurityModeEnable || zNeedEnterDozeForBlindUnlock) {
            Context context3 = this.mContext;
            boolean z5 = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
            HashMap map = new HashMap();
            map.put("aod_enable", "ON");
            KeyguardStatistic.sendEventData(context3, "aod_enable", map);
            AodData.getInstance(this.mContext).setAodEnable(1);
            MultiUserContentHelper.setSecureIntValue(this.mContext, "Setting_AodEnable", 1);
            return;
        }
        Context context4 = this.mContext;
        boolean z6 = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
        HashMap map2 = new HashMap();
        map2.put("aod_enable", "OFF");
        KeyguardStatistic.sendEventData(context4, "aod_enable", map2);
        AodData.getInstance(this.mContext).setAodEnable(0);
        MultiUserContentHelper.setSecureIntValue(this.mContext, "Setting_AodEnable", 0);
    }
}
