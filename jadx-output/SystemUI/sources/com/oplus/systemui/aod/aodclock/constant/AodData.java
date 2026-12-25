package com.oplus.systemui.aod.aodclock.constant;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.provider.Settings;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.keyguard.settings.KeyguardSettingUtil;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.stealthmode.AodStealthModeManager;
import com.oplus.systemui.aod.utils.AodStyleTypeSettingsObserver;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplus.systemui.aod.zenmode.ZenAodUtils;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$aodShowListener$1;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AodData {
    public static volatile AodData sAodData;
    public long mAllDayLongAODTotalShowDuration;
    public int mAodAreaBottom;
    public int mAodAreaFpLimit;
    public int mAodAreaTop;
    public float mAodClockAlpha;
    public float mAodClockImageAlpha;
    public boolean mAodDelayState;
    public volatile boolean mAodIsInShow;
    public AodOptionsManager mAodOptionsMgr;
    public boolean mAodThreekeyIsInShow;
    public final Context mContext;
    public String mCurrentAodDisplayKey;
    public long mCurrentDayTotalDisplayTime;
    public long mCurrentDayTotalHideTime;
    public long mCurrentHideTime;
    public long mCurrentTime;
    public int mDefaultAodAreaTop;
    public boolean mDisableAodBurninAnim;
    public int mEnergySavingIntervalTimeBurnOne;
    public int mEnergySavingIntervalTimeBurnTwo;
    public int mEnergySavingIntervalTimeNormal;
    public boolean mFirstTimeInAod;
    public int mForceDisappearCount;
    public long mForceDisappearTime;
    public boolean mHideFromReset;
    public volatile boolean mIsAodInsightClockStyle;
    public boolean mIsAodNeedUpdateInFirstTime;
    public boolean mIsGlobalThemeClock;
    public boolean mIsLastDisplayDoze;
    public boolean mIsShowingCurvedDisplay;
    public boolean mIsTriggerByUser;
    public long mKeyguardDuration;
    public long mLastAODShowTime;
    public long mLastScreenOnTime;
    public int mMaxUpdateTimesBurnOne;
    public int mMaxUpdateTimesBurnTwo;
    public int mMaxUpdateTimesNormal;
    public int mMinimumHideTime;
    public int mMobileDisplayCount;
    public boolean mNeedUpdateAodSetting;
    public int mScreenArea;
    public long mScreenOnDuration;
    public int mScreenOnNumber;
    public int mScreenOnNumberOnKeyguard;
    public boolean mShowSamllFontLanaguage;
    public boolean mStartShow;
    public long mTimeTodayCount;
    public final CountDownLatch mSettingsInitLatch = new CountDownLatch(1);
    public final Map mAodDisplayTimeMap = new HashMap();
    public int mAodClockMode = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
    public int mAodEnableDateMode = 1;
    public int mAodEnableClockOnly = 0;
    public int mAodEnable = 0;
    public int m1HzAodRUSDisabled = 0;
    public long mAodDayModeDuring = 14400000;
    public long mPanoramicAodDayModeDuring = 14400000;
    public long mAodNightModeStartTime = 1320;
    public long mAodNightModeEndTime = 360;
    public long mAodNightModeDuring = 300000;
    public long mAodFirstShowDisplayTime = 0;
    public boolean mIsAodInDeepSleepMode = false;
    public int mDefaultAreaOrder = 8;
    public int mAodWorkShopClockHeight = -1;
    public int mAodWorkShopWallpaperHeight = -1;
    public int mAodWorkShopClockMarginTop = 0;
    public int mSubAodWorkShopClockMarginTop = 0;
    public int mSelectId = 0;
    public int mAodUpdateIndex = -1;
    public boolean mIsKeyguardTiming = false;
    public long mLastScreenOnKeyguardTime = 0;
    public int mScreenOnNumberForWorkShopAod = 1;
    public Map mAllDayLongAODPerShowDuration = new HashMap();
    public int mShouldShowWallpaperInAOD = 0;
    public boolean mOddTrigger = true;
    public int mAodBurningTop = 0;
    public int mAodSceneInfoSwitchEnable = 0;
    public final CopyOnWriteArrayList mAodShowListeners = new CopyOnWriteArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.aodclock.constant.AodData$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends TypeToken<Map<Integer, Integer>> {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IAodShowListener {
    }

    public AodData(Context context) {
        this.mContext = context.getApplicationContext();
        AodData$$ExternalSyntheticLambda0 aodData$$ExternalSyntheticLambda0 = new AodData$$ExternalSyntheticLambda0(0);
        aodData$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThreadAtFront(aodData$$ExternalSyntheticLambda0);
    }

    public static void appendWithSeparator(StringBuilder sb, String str) {
        if (!sb.isEmpty()) {
            sb.append("|");
        }
        sb.append(str);
    }

    private int getAodDefaultBurnEnergySaveDisplayTime() {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isFlavorOneDevice()) {
            AodFeatureOption.INSTANCE.getClass();
            if (AodFeatureOption.isDisableAodAlwaysOnDisplayMode()) {
                return 5;
            }
        }
        AodFeatureOption.INSTANCE.getClass();
        return AodFeatureOption.isVideoModeAodSupport() ? 5 : 10;
    }

    public static int getAodShowingTimeLevel(long j) {
        int iRound = Math.round(j / 60000.0f);
        if (iRound <= 60) {
            return (iRound / 15) + 1;
        }
        if (iRound <= 240) {
            return ListPopupWindow$$ExternalSyntheticOutline0.m(iRound, 60, 30, 5);
        }
        return 11;
    }

    public static AodData getInstance(Context context) {
        if (sAodData == null) {
            synchronized (AodData.class) {
                try {
                    if (sAodData == null) {
                        sAodData = new AodData(context);
                    }
                } finally {
                }
            }
        }
        AodData aodData = sAodData;
        aodData.getClass();
        if (!KeyguardThreadUtil.canRunOnCurrentThread(AodThreadUtil.sWorkHandler)) {
            try {
                aodData.mSettingsInitLatch.await();
            } catch (InterruptedException unused) {
                LogUtil.w(LogUtil.TAG_AOD, "AodData", "awaitSettingsInit: interrupted");
                Thread.currentThread().interrupt();
            }
        }
        return sAodData;
    }

    private float getProportion() {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportResolutionSwitch()) {
            return ScreenResolutionHelper.Companion.getInstance(this.mContext).getDisplayChangeProportion();
        }
        return 1.0f;
    }

    public static boolean needUpdateNextTime() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(13);
        int i2 = calendar.get(14);
        return ((long) (i == 59 ? 1000 - i2 : (1000 - i2) + ((59 - i) * 1000))) > 20000;
    }

    public final int checkWorkShopMarginTop(int i, boolean z) {
        int iMin;
        if (getInstance(this.mContext).getAodType() != 1) {
            return i;
        }
        boolean subDisplayShow = OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow();
        int i2 = subDisplayShow ? this.mSubAodWorkShopClockMarginTop : this.mAodWorkShopClockMarginTop;
        if (i2 == 0 && isWorkShopAod()) {
            setWorkShopAodClockMarginTop(this.mContext, subDisplayShow);
            i2 = subDisplayShow ? this.mSubAodWorkShopClockMarginTop : this.mAodWorkShopClockMarginTop;
        }
        if (i2 != 0) {
            iMin = z ? Math.min(i2, i) : i2;
        } else {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodData", "topMargin's setting has not prepared and get default value 0, should use topRegion " + i + " to replace it");
            }
            iMin = i;
        }
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(i, LogUtil.TAG_AOD, "AodData", FloatList$$ExternalSyntheticOutline0.m("checkWorkShopMarginTop: aodWorkShopClockMarginTop= ", i2, iMin, ", workShopMarginTop=", ", topRegion="));
        }
        return iMin;
    }

    public String getAllDayLongAODPerShowDuration() {
        return new Gson().toJson(this.mAllDayLongAODPerShowDuration);
    }

    public int getAllDayLongAODTotalShowDuration() {
        return getAodShowingTimeLevel(this.mAllDayLongAODTotalShowDuration);
    }

    public int getAodAreaBottom() {
        return this.mAodAreaBottom;
    }

    public int getAodBurningTop() {
        return this.mAodBurningTop;
    }

    public float getAodClockAlpha() {
        return this.mAodClockAlpha;
    }

    public int getAodClockMode() {
        return this.mAodClockMode;
    }

    public int getAodClockSelectItem() {
        return this.mSelectId;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getAodCurvedNotificationState() {
        /*
            r6 = this;
            android.content.Context r0 = r6.mContext
            java.lang.String r1 = "oplus_customize_comm_incallui_curved_display_notification_color"
            java.lang.String r0 = com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy.getSecureStringValue(r0, r1)
            r1 = 0
            if (r0 == 0) goto L3e
            r0.hashCode()
            int r2 = r0.hashCode()
            r3 = 2
            r4 = 1
            r5 = -1
            switch(r2) {
                case 112785: goto L30;
                case 3027034: goto L25;
                case 3178592: goto L1a;
                default: goto L19;
            }
        L19:
            goto L3b
        L1a:
            java.lang.String r2 = "gold"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L23
            goto L3b
        L23:
            r5 = r3
            goto L3b
        L25:
            java.lang.String r2 = "blue"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L2e
            goto L3b
        L2e:
            r5 = r4
            goto L3b
        L30:
            java.lang.String r2 = "red"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L3a
            goto L3b
        L3a:
            r5 = r1
        L3b:
            switch(r5) {
                case 0: goto L43;
                case 1: goto L42;
                case 2: goto L40;
                default: goto L3e;
            }
        L3e:
            r3 = r1
            goto L43
        L40:
            r3 = 3
            goto L43
        L42:
            r3 = r4
        L43:
            android.content.Context r6 = r6.mContext
            java.lang.String r0 = "oplus_customize_aod_curved_display_call_switch"
            int r6 = com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy.getSecureIntValue(r6, r0, r1)
            java.lang.String r0 = "curved_option:"
            java.lang.String r1 = "|call:"
            java.lang.String r6 = androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0.m(r3, r6, r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.aodclock.constant.AodData.getAodCurvedNotificationState():java.lang.String");
    }

    public int getAodCurvedNotificationSwitch() {
        return MultiUserContentHelper.getSecureIntValue(this.mContext, "oplus_customize_aod_curved_display_notification_switch", 0);
    }

    public long getAodDayDuring() {
        return AODDisplayUtil.getInstance(this.mContext).isPanoramicProcessType() ? this.mPanoramicAodDayModeDuring : this.mAodDayModeDuring;
    }

    public Map<String, Long> getAodDisplayTimeMap() {
        return this.mAodDisplayTimeMap;
    }

    public int getAodEnableClockOnly() {
        return this.mAodEnableClockOnly;
    }

    public int getAodEnableDateMode() {
        return this.mAodEnableDateMode;
    }

    public String getAodExtraInfo() {
        StringBuilder sb = new StringBuilder();
        if (AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_AodAdditionalTime", 1) == 1) {
            sb.append(0);
        }
        if (AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_AodAdditionalNotification", 1) == 1) {
            appendWithSeparator(sb, String.valueOf(1));
        }
        if (AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_AodAdditionalBattery", 1) == 1) {
            appendWithSeparator(sb, String.valueOf(2));
        }
        if (AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_AodAdditionalDate", 1) == 1) {
            appendWithSeparator(sb, String.valueOf(3));
        }
        if (AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_AodAdditionalLunar", 0) == 1) {
            appendWithSeparator(sb, String.valueOf(4));
        }
        return sb.toString();
    }

    public long getAodFirstShowDisplayTime() {
        return this.mAodFirstShowDisplayTime;
    }

    public float getAodImageAlpha() {
        return this.mAodClockImageAlpha;
    }

    public long getAodNightEndHour() {
        return this.mAodNightModeEndTime;
    }

    public long getAodNightModeDuring() {
        boolean z = Settings.System.getInt(this.mContext.getContentResolver(), "oplus_deep_sleep_status", 0) == 1;
        this.mIsAodInDeepSleepMode = z;
        if (!z) {
            return this.mAodNightModeDuring;
        }
        LogUtil.i(LogUtil.TAG_AOD, "AodData", "night sleep mode");
        return 0L;
    }

    public long getAodNightStartHour() {
        return this.mAodNightModeStartTime;
    }

    public int getAodScenesInfoStatus() {
        return Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "Setting_AodSceneInfoSwitchEnable", 0, 0);
    }

    public int getAodScenesMusicStatus() {
        return Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "Setting_AodSceneMusicSwitchEnable", 0, 0);
    }

    public int getAodType() {
        return AodStyleTypeSettingsObserver.Companion.getInstance().getAodStyleType();
    }

    public int getAodUpdateIndex() {
        return this.mAodUpdateIndex;
    }

    public int getBeginHour() {
        return this.mAodOptionsMgr.getCurrentBeginHour();
    }

    public int getBeginMin() {
        return this.mAodOptionsMgr.getCurrentBeginMin();
    }

    public long getCurrentDayTotalDisplayTime() {
        return this.mCurrentDayTotalDisplayTime;
    }

    public long getCurrentDayTotalHideTime() {
        return this.mCurrentDayTotalHideTime;
    }

    public long getCurrentHideTime() {
        return this.mCurrentHideTime;
    }

    public int getDefaultAodPosition() {
        return this.mDefaultAodAreaTop;
    }

    public int getDefaultAreaOrder() {
        return this.mDefaultAreaOrder;
    }

    public int getDefaultClockHeight() {
        return (int) ((KeyguardUtils.Companion.getInitialDisplayDensity() / 160.0f) * 360.0f);
    }

    public int getDoubleClickSwitchState() {
        int intForUser;
        try {
            intForUser = Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "oplus_customize_gesture_double_touch", -2);
        } catch (Settings.SettingNotFoundException unused) {
            KgdLogUtil.w("AodData", "SettingNotFoundException GESTURE_DOUBLE_TOUCH not Found, try get DOUBLE_TOUCH");
            try {
                intForUser = Settings.System.getIntForUser(this.mContext.getContentResolver(), "double_touch", -2);
            } catch (Settings.SettingNotFoundException unused2) {
                KgdLogUtil.d("AodData", "isGestureSwitchOn SettingNotFoundException return DOUBLE_TOUCH = 0");
                intForUser = 0;
            }
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m(intForUser, "isDoubleClickSwitchOn = ", "AodData");
        return intForUser == 1 ? 1 : 0;
    }

    public int getEndHour() {
        return this.mAodOptionsMgr.getCurrentEndHour();
    }

    public int getEndMin() {
        return this.mAodOptionsMgr.getCurrentEndMin();
    }

    public int getEnergySavingIntervalTimes() {
        int currentEnergySavingOpen = this.mAodOptionsMgr.getCurrentEnergySavingOpen();
        if (currentEnergySavingOpen == 1) {
            return this.mEnergySavingIntervalTimeNormal;
        }
        if (currentEnergySavingOpen == 2) {
            return this.mEnergySavingIntervalTimeBurnOne;
        }
        if (currentEnergySavingOpen != 3) {
            return -1;
        }
        return this.mEnergySavingIntervalTimeBurnTwo;
    }

    public int getFingerprintNotifyStyle() {
        ContentResolver contentResolver = this.mContext.getContentResolver();
        FeatureOption.INSTANCE.getClass();
        return Settings.Secure.getIntForUser(contentResolver, OnScreenFpSwitchHelper.KEY_FINGERPRINT_OVERLAY_NOTIFICATION, !FeatureOption.isFirstApiLevelLessThanB() ? 1 : 0, -2);
    }

    public int getForceDisappearCount() {
        return this.mForceDisappearCount;
    }

    public long getForceDisappearTime() {
        return this.mForceDisappearTime;
    }

    public String getFpQuickLaunchSet() {
        return FingerSwitchHelper.Companion.getInstance(this.mContext).isQuickLaunchEnable ? FpQLHelper.Companion.getInstance(this.mContext).getCurrentUsingAppInfos() : "";
    }

    public int getKeyguardShowMediaStatus() {
        return KeyguardSettingUtil.getShowMediaOnLockScreenSettings(this.mContext) ? 1 : 0;
    }

    public int getMaxUpdateTimes() {
        int currentEnergySavingOpen = this.mAodOptionsMgr.getCurrentEnergySavingOpen();
        if (currentEnergySavingOpen == 1) {
            return this.mMaxUpdateTimesNormal;
        }
        if (currentEnergySavingOpen == 2) {
            return this.mMaxUpdateTimesBurnOne;
        }
        if (currentEnergySavingOpen != 3) {
            return -1;
        }
        return this.mMaxUpdateTimesBurnTwo;
    }

    public long getMinimumHideTime() {
        return this.mMinimumHideTime * 1000;
    }

    public int getMobileDisplayCount() {
        return this.mMobileDisplayCount;
    }

    public int getResetAodAreaTop() {
        return Math.min(this.mDefaultAodAreaTop, this.mAodBurningTop);
    }

    public int getScreenOnDuration() {
        return Math.round(this.mScreenOnDuration / 60000.0f);
    }

    public int getScreenOnKeyguardDuration() {
        return Math.round(this.mKeyguardDuration / 1000.0f);
    }

    public int getScreenOnNumber() {
        return this.mScreenOnNumber;
    }

    public String getSubFullscreenCountFromSP() {
        return this.mContext.getSharedPreferences("aod_energy_saving_settings", 0).getString("energy_saving_sub_fullscreen_setting", null);
    }

    public int getWakeupGestureSwitchState() {
        return FingerSwitchHelper.Companion.isWakeUpGestureSwitchOn(this.mContext) ? 1 : 0;
    }

    public int getWorkShopAodClockHeight() {
        return this.mAodWorkShopClockHeight;
    }

    public int getWorkShopAodClockMarginTop() {
        return this.mAodWorkShopClockMarginTop;
    }

    public int getWorkShopAodWallpaperHeight() {
        return this.mAodWorkShopWallpaperHeight;
    }

    public int getmAodAreaTop() {
        return this.mAodAreaTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initAodRegion() {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.aodclock.constant.AodData.initAodRegion():void");
    }

    public final boolean isAodEnable() {
        return this.mAodEnable == 1;
    }

    public final boolean isAodFullScreenEnable() {
        boolean zIsFullScreenEnable = this.mAodOptionsMgr.isFullScreenEnable();
        OplusOSAodManager.getInstance().setFakeAodState(zIsFullScreenEnable ? 2 : 0);
        return zIsFullScreenEnable;
    }

    public final boolean isEnergySavingIntervalMin() {
        return this.mAodOptionsMgr.isCurrentEnergySavingOpen() && getEnergySavingIntervalTimes() % 60 == 0 && getEnergySavingIntervalTimes() / 60 >= 1;
    }

    public final boolean isPanoramicAod() {
        return getAodType() == 2 && this.mAodOptionsMgr.isCurrentAodSwitchEnable();
    }

    public final boolean isPanoramicAodInShow() {
        return isPanoramicAod() && this.mAodIsInShow;
    }

    public final boolean isWorkShopAod() {
        return getAodType() == 1 && this.mAodOptionsMgr.isCurrentAodSwitchEnable();
    }

    public void set1HzAodRUSDisabled(int i) {
        this.m1HzAodRUSDisabled = i;
    }

    public void setAodClockSelectItem(int i) {
        this.mSelectId = i;
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "setAodClockSelectItem,selectId:", LogUtil.TAG_AOD, "AodData");
        }
    }

    public void setAodDelayState(boolean z) {
        this.mAodDelayState = z;
    }

    public void setAodEnable(int i) {
        this.mAodEnable = i;
    }

    public void setAodEnableClockOnly(int i) {
        this.mAodEnableClockOnly = i;
    }

    public void setAodEnableDateMode(int i) {
        this.mAodEnableDateMode = i;
    }

    public void setAodEnableImmediate(int i) {
        this.mAodOptionsMgr.setAodEnableImmediate(i, false);
    }

    public void setAodEnableTime(int i) {
        this.mAodOptionsMgr.setAodEnableTime(i, false);
    }

    public void setAodEnergySaving(int i) {
        this.mAodOptionsMgr.setAodEnableEnergySaving(i, false);
    }

    public void setAodInsightClockStyle(boolean z) {
        this.mIsAodInsightClockStyle = z;
    }

    public void setAodIsInShow(boolean z) {
        if (this.mAodIsInShow != z) {
            TaskbarDelegate$1$$ExternalSyntheticOutline0.m("setAodIsInShow: ", LogUtil.TAG_AOD, "AodData", z);
        }
        this.mAodIsInShow = z;
    }

    public void setAodNeedUpdateInFirstTime(boolean z) {
        this.mIsAodNeedUpdateInFirstTime = z;
    }

    public void setAodSwitchEnable(int i) {
        this.mAodOptionsMgr.setAodSwitchEnable(i, false);
        SmoothTransitionController.getInstance(this.mContext).setBackLightFullScreenAOD();
        SmoothTransitionController.getInstance(this.mContext).setDisplayStateByCurrentAodStyleType();
    }

    public void setAodThreekeyIsInShow(boolean z) {
        if (this.mAodThreekeyIsInShow != z) {
            TaskbarDelegate$1$$ExternalSyntheticOutline0.m("setAodThreekeyIsInShow: ", LogUtil.TAG_AOD, "AodData", z);
        }
        this.mAodThreekeyIsInShow = z;
    }

    public void setAodUpdateIndex(int i) {
        this.mAodUpdateIndex = i;
    }

    public void setAodWorkShopWallpaperHeight(Context context) {
        this.mAodWorkShopWallpaperHeight = MultiUserContentHelper.getSystemIntValue(context, "oplus_keyguardstyle_aod_wallpaper_content_height", 0, -2);
        if (SmoothTransitionController.getInstance(this.mContext).notShowWallpaperHeight()) {
            this.mAodWorkShopWallpaperHeight = 0;
        }
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mAodWorkShopWallpaperHeight, LogUtil.TAG_AOD, "AodData", new StringBuilder("setWorkShowAodWallpaperHeight, workshopAODViewInfoChange mAodWorkShopWallpaperHeight:"));
        }
    }

    public void setBeginHour(int i) {
        this.mAodOptionsMgr.setBeginHour(i, false);
    }

    public void setBeginMin(int i) {
        this.mAodOptionsMgr.setBeginMin(i, false);
    }

    public void setCurrentHideTime(long j) {
        this.mCurrentHideTime = j;
    }

    public void setCurrentTime(long j) {
        this.mCurrentTime = j;
    }

    public void setCurvedDisplaySwitchOn(boolean z) {
    }

    public void setEndHour(int i) {
        this.mAodOptionsMgr.setEndHour(i, false);
    }

    public void setEndMin(int i) {
        this.mAodOptionsMgr.setEndMin(i, false);
    }

    public void setFirstTimeInAod(boolean z) {
        this.mFirstTimeInAod = z;
    }

    public void setHideFromReset(boolean z) {
        this.mHideFromReset = z;
    }

    public void setIsGlobalThemeClock(boolean z) {
        this.mIsGlobalThemeClock = z;
    }

    public void setMyMmLanguage(boolean z) {
    }

    public void setShowSamllFontLanaguage(boolean z) {
        this.mShowSamllFontLanaguage = z;
    }

    public void setShowingCurvedDisplay(boolean z) {
        if (this.mIsShowingCurvedDisplay != z) {
            TaskbarDelegate$1$$ExternalSyntheticOutline0.m("setShowingCurvedDisplay: ", LogUtil.TAG_AOD, "AodData", z);
        }
        this.mIsShowingCurvedDisplay = z;
    }

    public void setSmoothTransitionBacklightAnimationDuration(int i) {
        Context context = this.mContext;
        AbsSettingsValueProxy.setSecureIntValue(context, "on_to_doze_during", i);
        AbsSettingsValueProxy.setSecureIntValue(context, "doze_to_on_during", i);
    }

    public void setSubAodEnableImmediate(int i) {
        this.mAodOptionsMgr.setAodEnableImmediate(i, true);
    }

    public void setSubAodEnableTime(int i) {
        this.mAodOptionsMgr.setAodEnableTime(i, true);
    }

    public void setSubAodEnergySaving(int i) {
        this.mAodOptionsMgr.setAodEnableEnergySaving(i, true);
    }

    public void setSubAodFullScreen(int i) {
        this.mAodOptionsMgr.setFullScreenEnable(i);
        OplusOSAodManager.getInstance().setFakeAodState(i == 1 ? 2 : 0);
        AbsSettingsValueProxy.setSecureIntValue(this.mContext, "sub_display_aod_on_to_doze_switch", i);
        OplusOSAodManager.getInstance().setSubDisplayFullscreenAodToSF(i == 1);
        LogUtil.i(LogUtil.TAG_AOD, "AodData", "set sub display fullscreen " + i);
    }

    public void setSubAodSwitchEnable(int i) {
        this.mAodOptionsMgr.setAodSwitchEnable(i, true);
        if (isAodFullScreenEnable()) {
            OplusOSAodManager.getInstance().setFakeAodState(i == 1 ? 2 : 0);
            AbsSettingsValueProxy.setSecureIntValue(this.mContext, "sub_display_aod_on_to_doze_switch", i);
            OplusOSAodManager.getInstance().setSubDisplayFullscreenAodToSF(i == 1);
            LogUtil.i(LogUtil.TAG_AOD, "AodData", "set sub display aod fullscreen switch " + i);
        }
    }

    public void setSubBeginHour(int i) {
        this.mAodOptionsMgr.setBeginHour(i, true);
    }

    public void setSubBeginMin(int i) {
        this.mAodOptionsMgr.setBeginMin(i, true);
    }

    public void setSubEndHour(int i) {
        this.mAodOptionsMgr.setEndHour(i, true);
    }

    public void setSubEndMin(int i) {
        this.mAodOptionsMgr.setEndMin(i, true);
    }

    public void setUserTrigger(boolean z) {
        this.mIsTriggerByUser = z;
    }

    public void setWorkShopAodClockHeight(Context context) {
        this.mAodWorkShopClockHeight = MultiUserContentHelper.getSystemIntValue(context, "oplus_keyguardstyle_aod_clock_height", 0, -2);
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mAodWorkShopClockHeight, LogUtil.TAG_AOD, "AodData", new StringBuilder("setWorkShowAodClockHeight, workshopAODViewInfoChange mAodWorkShopClockHeight:"));
        }
    }

    public final void setWorkShopAodClockMarginTop(Context context, boolean z) {
        int systemIntValue = MultiUserContentHelper.getSystemIntValue(context, z ? "oplus_keyguardstyle_sub_aod_clock_margin_top" : "oplus_keyguardstyle_aod_clock_margin_top", 0, -2);
        if (z) {
            this.mSubAodWorkShopClockMarginTop = systemIntValue;
        } else {
            this.mAodWorkShopClockMarginTop = systemIntValue;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AodData", KeyguardLogger$$ExternalSyntheticOutline0.m("setWorkShopAodClockMarginTop, isSubDisplay=", z, ", marginTop=", systemIntValue));
        }
    }

    public final boolean shouldShowWallpaperInAOD() {
        return this.mShouldShowWallpaperInAOD == 1 || KeyguardUtils.Companion.isThirdThemeWithSmoothTransition(this.mContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldUseNewRenderMethod() {
        /*
            r6 = this;
            android.content.Context r0 = r6.mContext
            boolean r0 = com.oplus.util.OplusDarkModeUtil.isNightMode(r0)
            r1 = 1
            if (r0 != 0) goto L79
            com.oplus.systemui.subdisplay.OplusSubDisplayUtils$Companion r0 = com.oplus.systemui.subdisplay.OplusSubDisplayUtils.Companion
            android.content.Context r2 = r6.mContext
            com.oplus.systemui.subdisplay.OplusSubDisplayUtils r0 = r0.getInstance(r2)
            boolean r0 = r0.getSubDisplayShow()
            if (r0 == 0) goto L18
            goto L79
        L18:
            com.oplus.systemui.aod.stealthmode.AodStealthModeManager r0 = com.oplus.systemui.aod.stealthmode.AodStealthModeManager.INSTANCE
            r0.getClass()
            boolean r0 = com.oplus.systemui.aod.stealthmode.AodStealthModeManager.isStealthSecurityModeEnable()
            if (r0 == 0) goto L24
            goto L79
        L24:
            boolean r0 = r6.isWorkShopAod()
            if (r0 == 0) goto L2b
            goto L79
        L2b:
            android.content.Context r0 = r6.mContext
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131427334(0x7f0b0006, float:1.8476281E38)
            int r0 = r0.getInteger(r2)
            r2 = 0
            if (r0 == 0) goto L48
            com.oplusos.systemui.common.feature.AodFeatureOption r0 = com.oplusos.systemui.common.feature.AodFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.AodFeatureOption.isSupportRamLessAod()
            if (r0 != 0) goto L48
            r0 = r1
            goto L49
        L48:
            r0 = r2
        L49:
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r3 == 0) goto L66
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "shouldUseNewRenderMethod,mIsGlobalThemeClock:"
            r3.<init>(r4)
            boolean r4 = r6.mIsGlobalThemeClock
            java.lang.String r5 = ",isGlobalThemeClockExist:"
            java.lang.String r3 = com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r3, r4, r5, r0)
            java.lang.String r4 = "Aod"
            java.lang.String r5 = "AodData"
            com.oplusos.systemui.common.util.LogUtil.d(r4, r5, r3)
        L66:
            boolean r3 = r6.mIsGlobalThemeClock
            if (r3 == 0) goto L75
            if (r0 != 0) goto L75
            r6.mIsGlobalThemeClock = r2
            android.content.Context r0 = r6.mContext
            java.lang.String r3 = "Setting_AodIsGlobalThemeClock"
            com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy.setSecureIntValue(r0, r3, r2)
        L75:
            boolean r6 = r6.mIsGlobalThemeClock
            r6 = r6 ^ r1
            return r6
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.aodclock.constant.AodData.shouldUseNewRenderMethod():boolean");
    }

    public final void showAodClock() {
        LogUtil.i(LogUtil.TAG_AOD, "AodData", "showAodClock-listenerSize=" + this.mAodShowListeners.size());
        Iterator it = this.mAodShowListeners.iterator();
        while (it.hasNext()) {
            KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = ((KeyguardStyleClockControllerImpl$aodShowListener$1) ((IAodShowListener) it.next())).this$0;
            keyguardStyleClockControllerImpl.refreshAodTime();
            keyguardStyleClockControllerImpl.clockSizeChangeWrapper.setClockSize((OplusKeyguardClockViewModel.ClockSizeState) keyguardStyleClockControllerImpl.keyguardClockViewModel.getClockSizeStateFlow().getValue(), true);
        }
    }

    public final void updateAodEnergyData() {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("aod_prevent_burn_settings", 0);
        this.mDefaultAreaOrder = sharedPreferences.getInt("area_order_setting", 8);
        this.mMinimumHideTime = sharedPreferences.getInt("minimum_hide_minute_setting", 5) * 60;
        this.mEnergySavingIntervalTimeBurnTwo = sharedPreferences.getInt("reset_update_times_setting", 10) * 60;
        this.mMaxUpdateTimesBurnTwo = this.mEnergySavingIntervalTimeBurnTwo * sharedPreferences.getInt("display_period_setting", 12);
        this.mAodClockAlpha = sharedPreferences.getFloat("aod_clock_alpha_setting", AodConstants.getAodClockAlpha());
        this.mAodClockImageAlpha = sharedPreferences.getFloat("aod_clock_alpha_only_image", AodConstants.getAodClockImageAlpha());
        this.m1HzAodRUSDisabled = sharedPreferences.getInt("aod_1hz_disabled", 0);
        SharedPreferences sharedPreferences2 = this.mContext.getSharedPreferences("aod_energy_saving_settings", 0);
        this.mEnergySavingIntervalTimeNormal = sharedPreferences2.getInt("energy_saving_normal_interval_setting", 10);
        this.mMaxUpdateTimesNormal = sharedPreferences2.getInt("energy_saving_normal_period_setting", 720) * this.mEnergySavingIntervalTimeNormal;
        this.mEnergySavingIntervalTimeBurnOne = sharedPreferences2.getInt("energy_saving_burn_interval_setting", getAodDefaultBurnEnergySaveDisplayTime());
        this.mMaxUpdateTimesBurnOne = sharedPreferences2.getInt("energy_saving_burn_period_setting", 720) * this.mEnergySavingIntervalTimeBurnOne;
        this.mAodDayModeDuring = sharedPreferences2.getLong("aod_energy_saving_mode_day_during", 14400000L);
        this.mPanoramicAodDayModeDuring = sharedPreferences2.getLong("panoramic_aod_rule_for_show_all_day_in_daytime", 14400000L);
        this.mAodNightModeStartTime = sharedPreferences2.getLong("aod_energy_saving_mode_night_start_time", 1320L);
        this.mAodNightModeEndTime = sharedPreferences2.getLong("aod_energy_saving_mode_night_end_time", 360L);
        this.mAodNightModeDuring = sharedPreferences2.getLong("aod_energy_saving_mode_night_during", 300000L);
    }

    public final void updateAodTotalShowingDuration(int i) {
        int i2 = 1;
        if (AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_AodEnableImmediate", 0) != 1) {
            return;
        }
        boolean z = i == 3 || i == 4;
        if (this.mIsLastDisplayDoze == z) {
            return;
        }
        this.mIsLastDisplayDoze = z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.mLastAODShowTime == 0) {
            this.mLastAODShowTime = jElapsedRealtime;
        }
        if (this.mIsLastDisplayDoze) {
            this.mLastAODShowTime = jElapsedRealtime;
            return;
        }
        long j = jElapsedRealtime - this.mLastAODShowTime;
        this.mAllDayLongAODTotalShowDuration += j;
        int aodShowingTimeLevel = getAodShowingTimeLevel(j);
        this.mAllDayLongAODPerShowDuration.put(Integer.valueOf(aodShowingTimeLevel), Integer.valueOf(((Integer) this.mAllDayLongAODPerShowDuration.getOrDefault(Integer.valueOf(aodShowingTimeLevel), 0)).intValue() + 1));
        AodData$$ExternalSyntheticLambda0 aodData$$ExternalSyntheticLambda0 = new AodData$$ExternalSyntheticLambda0(i2);
        aodData$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(aodData$$ExternalSyntheticLambda0);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AodData", "updateAodTotalShowingDuration totalShowDuration: " + this.mAllDayLongAODTotalShowDuration + " perShowDuration " + this.mAllDayLongAODPerShowDuration);
        }
    }

    public final void updateCurrentAODDisplayKey() {
        this.mCurrentAodDisplayKey = "aod_duration_none";
        if (AODDisplayUtil.getInstance(this.mContext).isClassicProcessType()) {
            AodStealthModeManager.INSTANCE.getClass();
            if (AodStealthModeManager.isStealthSecurityModeEnable() || (ZenAodUtils.shouldShowZenAod(this.mContext) && ZenAodUtils.isInZenMode(this.mContext))) {
                this.mCurrentAodDisplayKey = "aod_duration_none";
                return;
            }
            if (this.mAodOptionsMgr.isCurrentAodEnableImmediateOpen()) {
                this.mCurrentAodDisplayKey = "aod_duration_classic_always_display";
                return;
            } else if (this.mAodOptionsMgr.isCurrentAodEnableTimeOpen()) {
                this.mCurrentAodDisplayKey = "aod_duration_classic_timing_mode";
                return;
            } else {
                if (this.mAodOptionsMgr.isCurrentEnergySavingOpen()) {
                    this.mCurrentAodDisplayKey = "aod_duration_classic_energy_saving";
                    return;
                }
                return;
            }
        }
        if (AODDisplayUtil.getInstance(this.mContext).isWorkshopProcessType()) {
            if (this.mAodOptionsMgr.isCurrentAodEnableImmediateOpen()) {
                this.mCurrentAodDisplayKey = "aod_duration_workshop_always_display";
                return;
            } else if (this.mAodOptionsMgr.isCurrentAodEnableTimeOpen()) {
                this.mCurrentAodDisplayKey = "aod_duration_workshop_timing_mode";
                return;
            } else {
                if (this.mAodOptionsMgr.isCurrentEnergySavingOpen()) {
                    this.mCurrentAodDisplayKey = "aod_duration_workshop_energy_saving";
                    return;
                }
                return;
            }
        }
        if (AODDisplayUtil.getInstance(this.mContext).isPanoramicPerformType()) {
            if (!SmoothTransitionController.getInstance(this.mContext).isSupportPanoramicAllDay) {
                this.mCurrentAodDisplayKey = "aod_duration_panoramic_energy_saving";
                return;
            }
            if (this.mAodOptionsMgr.isCurrentAodEnableImmediateOpen()) {
                this.mCurrentAodDisplayKey = "aod_duration_panoramic_always_display";
            } else if (this.mAodOptionsMgr.isCurrentAodEnableTimeOpen()) {
                this.mCurrentAodDisplayKey = "aod_duration_panoramic_timing_mode";
            } else if (this.mAodOptionsMgr.isCurrentEnergySavingOpen()) {
                this.mCurrentAodDisplayKey = "aod_duration_panoramic_energy_saving";
            }
        }
    }

    public final void updateCurrentDayDisplayTime() {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("aod_prevent_burn_settings", 0);
        this.mCurrentDayTotalDisplayTime = sharedPreferences.getLong("aod_current_day_display_time", 0L);
        this.mAodDisplayTimeMap.put(this.mCurrentAodDisplayKey, Long.valueOf(sharedPreferences.getLong(this.mCurrentAodDisplayKey, 0L)));
    }

    public final void updateCurrentHideTime(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mCurrentTime == 0) {
            this.mCurrentTime = jCurrentTimeMillis;
        }
        if (z) {
            this.mCurrentHideTime = (jCurrentTimeMillis - this.mCurrentTime) + this.mCurrentHideTime;
        }
        this.mCurrentTime = jCurrentTimeMillis;
        this.mCurrentDayTotalHideTime += this.mCurrentHideTime;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AodData", "saveCurrentDayHideTime: mCurrentDayTotalHideTime " + this.mCurrentDayTotalHideTime);
        }
        this.mContext.getSharedPreferences("aod_prevent_burn_settings", 0).edit().putLong("aod_current_day_hide_time", this.mCurrentDayTotalHideTime).apply();
    }

    public final void updateScreenOnDuration(boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.mLastScreenOnTime == 0) {
            this.mLastScreenOnTime = jElapsedRealtime;
        }
        updateScreenOnKeyguardDuration(z, ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing, ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardOccluded);
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("aod_showing_statistics", 0);
        if (!z) {
            this.mScreenOnDuration = (jElapsedRealtime - this.mLastScreenOnTime) + this.mScreenOnDuration;
            sharedPreferences.edit().putLong("screen_on_duration", this.mScreenOnDuration).apply();
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodData", "updateScreenOnDuration mScreenOnDuration: " + this.mScreenOnDuration);
                return;
            }
            return;
        }
        this.mLastScreenOnTime = jElapsedRealtime;
        this.mScreenOnNumber++;
        if (((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing && !((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardOccluded) {
            this.mScreenOnNumberOnKeyguard++;
        }
        if (AODDisplayUtil.getInstance(this.mContext).isWorkshopProcessType()) {
            this.mScreenOnNumberForWorkShopAod++;
        }
        sharedPreferences.edit().putInt("screen_on_number", this.mScreenOnNumber).apply();
        sharedPreferences.edit().putInt("keyguard_num", this.mScreenOnNumberOnKeyguard).apply();
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("updateScreenOnDuration mScreenOnNumber: ");
            sb.append(this.mScreenOnNumber);
            sb.append(" mScreenOnNumberOnKeyguard: ");
            sb.append(this.mScreenOnNumberOnKeyguard);
            sb.append(" mScreenOnNumberForWorkShopAod: ");
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mScreenOnNumberForWorkShopAod, LogUtil.TAG_AOD, "AodData", sb);
        }
    }

    public final void updateScreenOnKeyguardDuration(boolean z, boolean z2, boolean z3) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z4 = z && z2 && !z3;
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("aod_showing_statistics", 0);
        boolean z5 = this.mIsKeyguardTiming;
        if (z4) {
            if (z5) {
                return;
            }
            this.mLastScreenOnKeyguardTime = jElapsedRealtime;
            this.mIsKeyguardTiming = true;
            return;
        }
        if (z5) {
            this.mKeyguardDuration = (jElapsedRealtime - this.mLastScreenOnKeyguardTime) + this.mKeyguardDuration;
            this.mIsKeyguardTiming = false;
            sharedPreferences.edit().putLong("keyguard_duration", this.mKeyguardDuration).apply();
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodData", "mKeyguardDuration: " + this.mKeyguardDuration);
            }
        }
    }

    public final void updateTodayDisplayTimeForUpload(boolean z) {
        if (this.mStartShow == z) {
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("updateCurrentDayTotalDisplayTime: return startShow ", LogUtil.TAG_AOD, "AodData", z);
                return;
            }
            return;
        }
        this.mStartShow = z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mTimeTodayCount == 0) {
            this.mTimeTodayCount = jCurrentTimeMillis;
        }
        if (z) {
            this.mTimeTodayCount = jCurrentTimeMillis;
        } else {
            long j = jCurrentTimeMillis - this.mTimeTodayCount;
            this.mCurrentDayTotalDisplayTime += j;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodData", "saveCurrentDayDisplayTime: mCurrentDayTotalDisplayTime " + this.mCurrentDayTotalDisplayTime);
            }
            this.mContext.getSharedPreferences("aod_prevent_burn_settings", 0).edit().putLong("aod_current_day_display_time", this.mCurrentDayTotalDisplayTime).apply();
            String str = this.mCurrentAodDisplayKey;
            if (str == null) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "AodData", "saveCurrentAodDisplayTime: key is null, not need upload.");
                }
            } else if (!"aod_duration_none".equals(str)) {
                Long l = (Long) this.mAodDisplayTimeMap.get(this.mCurrentAodDisplayKey);
                if (l == null) {
                    l = 0L;
                }
                long jLongValue = l.longValue() + j;
                Long lValueOf = Long.valueOf(jLongValue);
                this.mAodDisplayTimeMap.put(this.mCurrentAodDisplayKey, lValueOf);
                this.mContext.getSharedPreferences("aod_prevent_burn_settings", 0).edit().putLong(this.mCurrentAodDisplayKey, jLongValue).apply();
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "AodData", "saveCurrentAodDisplayTime: mCurrentAodDisplayKey = " + this.mCurrentAodDisplayKey + " addTime = " + j + " timeInMap = " + lValueOf);
                }
            } else if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodData", "saveCurrentAodDisplayTime: none key, not need upload.");
            }
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AodData", "updateCurrentDayTotalDisplayTime: mCurrentDayTotalDisplayTime " + this.mCurrentDayTotalDisplayTime);
        }
    }
}
