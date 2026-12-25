package com.oplus.systemui.aod.aodclock.helper;

import android.content.Context;
import android.os.Trace;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.AodUploadStatistic;
import com.oplus.systemui.aod.plugin.AodApkUtil;
import com.oplus.systemui.aod.stealthmode.AodStealthModeManager;
import com.oplus.systemui.aod.utils.AodCustomizeKeyguardSwitchObserver;
import com.oplus.systemui.aod.utils.AodDarkModeWaitScreenOffObserver;
import com.oplus.systemui.aod.utils.AodSettingsObserver;
import com.oplus.systemui.aod.utils.AodStyleTypeSettingsObserver;
import com.oplus.systemui.aod.utils.AodSwitchEnableObserver;
import com.oplus.systemui.aod.utils.NoneLocalHbmAodRusManager;
import com.oplus.systemui.aod.utils.SubAodSwitchEnableObserver;
import com.oplus.systemui.aod.utils.SurfaceData;
import com.oplus.systemui.aod.utils.oneplus.AodProviderObserver;
import com.oplus.systemui.aod.zenmode.ZenAodConstants;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.receiver.ThemeReceiver;
import com.oplusos.systemui.common.util.BrandUtils;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodStateHelper$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AodStateHelper f$0;

    public /* synthetic */ AodStateHelper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AodUploadStatistic aodUploadStatistic;
        int i = this.$r8$classId;
        int i2 = 1;
        AodStateHelper aodStateHelper = this.f$0;
        switch (i) {
            case 0:
                Trace.traceBegin(8L, "AodStateHelper init ");
                AodData.getInstance(aodStateHelper.mContext);
                AodFeatureOption.INSTANCE.getClass();
                if (AodFeatureOption.isSupportAod()) {
                    AodSwitchEnableObserver companion = AodSwitchEnableObserver.Companion.getInstance();
                    companion.addListener(aodStateHelper.mAodSwitchEnableListener);
                    companion.registerForUserSwitch(aodStateHelper.mContext, false);
                    if (OplusSubDisplayUtils.Companion.getInstance(aodStateHelper.mContext).getSupportSubDisplay()) {
                        SubAodSwitchEnableObserver companion2 = SubAodSwitchEnableObserver.Companion.getInstance();
                        companion2.addListener(aodStateHelper.mSubAodSwitchEnableListener);
                        companion2.registerForUserSwitch(aodStateHelper.mContext, false);
                    }
                    MultiUserContentHelper.registerForUserSwitch(aodStateHelper.mContext, MultiUserContentHelper.getGlobalUri("stealth_security_mode"), false, aodStateHelper.mStealthSecurityModeObserver, -2);
                    MultiUserContentHelper.registerForUserSwitch(aodStateHelper.mContext, MultiUserContentHelper.getSecureUri(ZenAodConstants.SETTINGS_KEY_ZEN_AOD_SWITCH), false, aodStateHelper.mZenAodModeSwitchObserver, -2);
                    MultiUserContentHelper.registerForUserSwitch(aodStateHelper.mContext, MultiUserContentHelper.getSecureUri(OnScreenFpSwitchHelper.KEY_SHOW_FINGERPRINT_IN_SCREEN_OFF), false, aodStateHelper.mShowFpWhenScreenOffObserver, -2);
                    FingerSwitchHelper.Companion.getInstance(aodStateHelper.mContext).addCallback(aodStateHelper.mFingerSwitchChangeCallback);
                    AodStyleTypeSettingsObserver.Companion.getInstance().registerForUserSwitch(aodStateHelper.mContext, false);
                    AodCustomizeKeyguardSwitchObserver.Companion.getInstance().registerForUserSwitch(aodStateHelper.mContext, -1, false);
                    AodDarkModeWaitScreenOffObserver.Companion.getInstance(aodStateHelper.mContext).registerForUserSwitch(aodStateHelper.mContext, -1, false);
                    MultiUserContentHelper.registerForUserSwitch(aodStateHelper.mContext, MultiUserContentHelper.getSecureUri("Setting_Aod_ShowWallpaper"), false, aodStateHelper.mShowWallpaperInAodObserver, -2);
                }
                MultiUserContentHelper.registerForUserSwitch(aodStateHelper.mContext, MultiUserContentHelper.getSystemUri("oplus_keyguardstyle_aod_clock_height"), false, aodStateHelper.mAodClockHeightObserver, -2);
                MultiUserContentHelper.registerForUserSwitch(aodStateHelper.mContext, MultiUserContentHelper.getSystemUri("oplus_keyguardstyle_aod_clock_margin_top"), false, aodStateHelper.mAodClockMarginTopObserver, -2);
                if (OplusSubDisplayUtils.Companion.getInstance(aodStateHelper.mContext).getSupportSubDisplay()) {
                    MultiUserContentHelper.registerForUserSwitch(aodStateHelper.mContext, MultiUserContentHelper.getSystemUri("oplus_keyguardstyle_sub_aod_clock_margin_top"), false, aodStateHelper.mSubAodClockMarginTopObserver, -2);
                }
                MultiUserContentHelper.registerForUserSwitch(aodStateHelper.mContext, MultiUserContentHelper.getSystemUri("oplus_keyguardstyle_aod_wallpaper_content_height"), false, aodStateHelper.mAodWallpaperHeightObserver, -2);
                if (AodFeatureOption.isSupportCurvedDisplay()) {
                    MultiUserContentHelper.registerForUserSwitch(aodStateHelper.mContext, MultiUserContentHelper.getSecureUri("oplus_customize_comm_incallui_curved_display_notification_color"), false, aodStateHelper.mAodCurvedDisplayNotificationObserver, -2);
                }
                OplusWallpaperColorManager.INSTANCE.addCallback(aodStateHelper.mContext, aodStateHelper.mOplusWallpaperColorManagerCallback);
                new AodSettingsObserver(aodStateHelper.mContext).observe();
                AodStateHelper$$ExternalSyntheticLambda0 aodStateHelper$$ExternalSyntheticLambda0 = new AodStateHelper$$ExternalSyntheticLambda0(i2);
                aodStateHelper$$ExternalSyntheticLambda0.f$0 = aodStateHelper;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(aodStateHelper$$ExternalSyntheticLambda0);
                AodApkUtil.getInstance(aodStateHelper.mContext).getClass();
                if (AodApkUtil.mIsAodInstalled) {
                    BrandUtils.INSTANCE.getClass();
                    if (BrandUtils.isOneplus) {
                        new AodProviderObserver(aodStateHelper.mContext).observe();
                    } else {
                        new com.oplus.systemui.aod.utils.AodProviderObserver(aodStateHelper.mContext).observe();
                    }
                }
                AodData.getInstance(aodStateHelper.mContext).setAodEnableImmediate(MultiUserContentHelper.getSecureIntValue(aodStateHelper.mContext, "Setting_AodEnableImmediate", 0));
                AodStealthModeManager.INSTANCE.loadStealthSecurityMode(aodStateHelper.mContext);
                aodStateHelper.setAodEnableState();
                if (AodFeatureOption.isSupportCurvedDisplay()) {
                    SurfaceData.getInstance(aodStateHelper.mContext).initData();
                }
                ThemeReceiver.Companion.getInstance().addListener(aodStateHelper.mThemeReceiverListener);
                KeyguardFeatureOption.INSTANCE.getClass();
                if (KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp()) {
                    NoneLocalHbmAodRusManager.Companion.getInstance().initNonLocalHbmPanoramicAodLimit(aodStateHelper.mContext);
                }
                Trace.traceEnd(8L);
                return;
            default:
                Context context = aodStateHelper.mContext;
                boolean z = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
                synchronized (AodUploadStatistic.class) {
                    try {
                        if (AodUploadStatistic.sInstance == null) {
                            Context applicationContext = context.getApplicationContext();
                            AodUploadStatistic aodUploadStatistic2 = new AodUploadStatistic();
                            AodUploadStatistic.AnonymousClass1 anonymousClass1 = new AodUploadStatistic.AnonymousClass1();
                            anonymousClass1.this$0 = aodUploadStatistic2;
                            VarHandle.storeStoreFence();
                            aodUploadStatistic2.mNotificationListener = anonymousClass1;
                            aodUploadStatistic2.mContext = applicationContext;
                            AodUploadStatistic.sInstance = aodUploadStatistic2;
                        }
                        aodUploadStatistic = AodUploadStatistic.sInstance;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (aodUploadStatistic.mInited) {
                    return;
                }
                aodUploadStatistic.mInited = true;
                ScreenLifecycle screenLifecycle = (ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class);
                AodUploadStatistic.AnonymousClass2 anonymousClass2 = new AodUploadStatistic.AnonymousClass2();
                anonymousClass2.this$0 = aodUploadStatistic;
                VarHandle.storeStoreFence();
                screenLifecycle.mObservers.add(anonymousClass2);
                return;
        }
    }
}
