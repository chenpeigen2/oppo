package com.oplus.systemui.aod.aodclock.off;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.aodclock.util.AodUploadStatistic;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.aodclock.util.DeviceLightUtils;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.receiver.AodHideReceiver;
import com.oplus.systemui.aod.receiver.AodUpdateReceiver;
import com.oplus.systemui.aod.receiver.AodWakeUpReceiver;
import com.oplus.systemui.aod.stealthmode.AodStealthModeManager;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Calendar;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodUpdateManager {
    public static volatile AodUpdateManager sInstance;
    public AlarmManager mAlarmManager;
    public AodData mAodData;
    public final Context mContext;
    public boolean mHasRegisterHideBroadcast;
    public boolean mHasRegisterUpdateReceiver;
    public boolean mHasRegisterWakeupBroadcast;
    public final AodUpdateManager$$ExternalSyntheticLambda4 mHideAodReceiver;
    public PendingIntent mHideIntent;
    public final AnonymousClass2 mLightSensorListener;
    public boolean mShowClockFromAwake;
    public PendingIntent mUpdateIntent;
    public final AodUpdateManager$$ExternalSyntheticLambda4 mWakeUpReceiver;
    public PendingIntent mWakeupIntent;
    public final AtomicInteger mAodPreventUpdateCount = new AtomicInteger(0);
    public final AtomicInteger mTotalUpdateCount = new AtomicInteger(0);
    public long mCurrentDisplayTime = -60000;
    public boolean mIsHideBySpecialRule = false;
    public long mLastCheckLightTime = 0;
    public long mLastRegisterLightSensorTime = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.aodclock.off.AodUpdateManager$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements PendingIntent.CancelListener {
        public /* synthetic */ AodUpdateManager this$0;
        public /* synthetic */ Intent val$hideIntent;

        public final void onCanceled(PendingIntent pendingIntent) {
            LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "onCanceled");
            this.this$0.initHideIntent();
            this.this$0.mContext.sendBroadcast(this.val$hideIntent);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.aodclock.off.AodUpdateManager$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements SensorEventListener {
        public /* synthetic */ AodUpdateManager this$0;

        public final void hideAodByDarkLight(int i) {
            this.this$0.setIsHideBySpecialRule(true);
            this.this$0.resetAodAlwaysDisplayTime();
            OplusOSAodManager.getInstance().setAodNearState(6);
            Context context = this.this$0.mContext;
            boolean z = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
            HashMap map = new HashMap();
            if (AodData.getInstance(context).mIsAodInDeepSleepMode) {
                map.put("aod_dismiss_low_light", "aod_dismiss_night_sleep_low_light");
            } else {
                map.put("aod_dismiss_low_light", "aod_dismiss_low_light");
            }
            KeyguardStatistic.sendEventData(context, "aod_dismiss_low_light", map);
            LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "hideAodByDarkLight: dismiss at night when low light, reason: " + i);
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 5) {
                float f = sensorEvent.values[0];
                AodUpdateManager aodUpdateManager = this.this$0;
                boolean z = aodUpdateManager.mCurrentDisplayTime - aodUpdateManager.mLastCheckLightTime >= AodData.getInstance(aodUpdateManager.mContext).getAodNightModeDuring();
                if (f <= 0.1f && this.this$0.mCurrentDisplayTime > 0) {
                    hideAodByDarkLight(1);
                } else if (z) {
                    AodUpdateManager aodUpdateManager2 = this.this$0;
                    aodUpdateManager2.mLastCheckLightTime = aodUpdateManager2.mCurrentDisplayTime;
                    if (f <= 5.0f) {
                        hideAodByDarkLight(0);
                    }
                }
                Context context = this.this$0.mContext;
                if (context != null) {
                    if (DeviceLightUtils.sSensorManager == null) {
                        DeviceLightUtils.sSensorManager = (SensorManager) context.getSystemService("sensor");
                    }
                    DeviceLightUtils.sSensorManager.unregisterListener(this);
                }
                LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "getLightValue:" + f);
            }
        }
    }

    public AodUpdateManager(Context context) {
        AodUpdateManager$$ExternalSyntheticLambda4 aodUpdateManager$$ExternalSyntheticLambda4 = new AodUpdateManager$$ExternalSyntheticLambda4(0);
        aodUpdateManager$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mWakeUpReceiver = aodUpdateManager$$ExternalSyntheticLambda4;
        AodUpdateManager$$ExternalSyntheticLambda4 aodUpdateManager$$ExternalSyntheticLambda42 = new AodUpdateManager$$ExternalSyntheticLambda4(1);
        aodUpdateManager$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideAodReceiver = aodUpdateManager$$ExternalSyntheticLambda42;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLightSensorListener = anonymousClass2;
        this.mContext = context;
        initHideIntent();
        init();
    }

    public static AodUpdateManager getInstance(Context context) {
        if (sInstance == null) {
            synchronized (AodUpdateManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AodUpdateManager(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public final void cancelHideAlarm() {
        if (this.mHideIntent != null) {
            AodUpdateManager$$ExternalSyntheticLambda0 aodUpdateManager$$ExternalSyntheticLambda0 = new AodUpdateManager$$ExternalSyntheticLambda0(3);
            aodUpdateManager$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(aodUpdateManager$$ExternalSyntheticLambda0);
        }
    }

    public int getPreventUpdateCount() {
        return this.mAodPreventUpdateCount.get();
    }

    public int getTotalUpdateCount() {
        return this.mTotalUpdateCount.get();
    }

    public final void init() {
        if (this.mAodData == null) {
            this.mAodData = AodData.getInstance(this.mContext);
        }
        if (this.mAlarmManager == null) {
            this.mAlarmManager = (AlarmManager) this.mContext.getSystemService("alarm");
        }
        resetAllUpdateCounter();
        if (!this.mHasRegisterUpdateReceiver) {
            AodUpdateReceiver.getInstance().register(this.mContext);
            Intent intent = new Intent("com.android.systemui.aod.UPDATE_TIME");
            intent.setPackage(this.mContext.getPackageName());
            this.mHasRegisterUpdateReceiver = true;
            this.mUpdateIntent = PendingIntent.getBroadcast(this.mContext, 0, intent, 335544320);
        } else if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AodUpdateManager", "registerUpdateBroadcast has been done, ignore");
        }
        if (this.mAodData.mAodOptionsMgr.isCurrentEnergySavingOpen() || AODDisplayUtil.getInstance(this.mContext).isPanoramicProcessType()) {
            AodStealthModeManager.INSTANCE.getClass();
            if (AodStealthModeManager.isStealthSecurityModeEnable()) {
                return;
            }
            registerHideBroadcast();
        }
    }

    public final void initHideIntent() {
        LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "initHideIntent");
        Intent intent = new Intent("com.android.systemui.aod.HIDE_TIME");
        intent.setPackage(this.mContext.getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(this.mContext, 0, intent, 201326592);
        this.mHideIntent = broadcast;
        if (broadcast != null) {
            Executor workExecutor = AodThreadUtil.getWorkExecutor();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.val$hideIntent = intent;
            VarHandle.storeStoreFence();
            broadcast.addCancelListener(workExecutor, anonymousClass1);
        }
    }

    public final boolean isDisplayModeAllowUpdateClock() {
        if (AODDisplayUtil.getInstance(this.mContext).getKeepAodOn() != 1) {
            if (this.mAodData.mAodOptionsMgr.isCurrentAodSwitchEnable()) {
                if (!this.mAodData.mAodOptionsMgr.isCurrentEnergySavingOpen()) {
                    boolean zNeedDisplayAodInSpecialRule = needDisplayAodInSpecialRule();
                    if (this.mAodData.mAodOptionsMgr.isCurrentAodEnableImmediateOpen()) {
                        return zNeedDisplayAodInSpecialRule;
                    }
                    if (!this.mAodData.mAodOptionsMgr.isCurrentAodEnableTimeOpen() || (this.mAodData.mAodOptionsMgr.isCurrentAodEnableTimeOpen() && CommonUtils.checkInDuration(this.mContext) && zNeedDisplayAodInSpecialRule)) {
                    }
                } else if (this.mAodData.mAodOptionsMgr.isCurrentEnergySavingOpen()) {
                    if (this.mShowClockFromAwake) {
                        resetAllUpdateCounter();
                        this.mAodData.setCurrentHideTime(0L);
                        this.mShowClockFromAwake = false;
                        return true;
                    }
                    if (!this.mAodData.mAodIsInShow) {
                        this.mAodData.updateCurrentHideTime(true);
                    }
                    if (LogUtil.getNormalDebug()) {
                        StringBuilder sb = new StringBuilder("checkEnergySavingOpen:,currentHideTime:");
                        sb.append(this.mAodData.getCurrentHideTime());
                        sb.append(", minimumHideTime:");
                        sb.append(this.mAodData.getMinimumHideTime());
                        sb.append(", mTotalUpdateSecondCount:");
                        sb.append(this.mTotalUpdateCount);
                        sb.append(", maxUpdateTimes:");
                        sb.append(this.mAodData.getMaxUpdateTimes());
                        sb.append(", mAodPreventUpdateCount:");
                        sb.append(this.mAodPreventUpdateCount);
                        sb.append(", getEnergySavingIntervalTimes:");
                        sb.append(this.mAodData.getEnergySavingIntervalTimes());
                        sb.append(",isHideFromReset:");
                        ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_AOD, "AodUpdateManager", sb, this.mAodData.mHideFromReset);
                    }
                    AodData aodData = this.mAodData;
                    if (aodData.getCurrentHideTime() >= aodData.getMinimumHideTime()) {
                        AodData aodData2 = this.mAodData;
                        if (aodData2.mIsTriggerByUser) {
                            resetAllUpdateCounter();
                            this.mAodData.setCurrentHideTime(0L);
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_AOD, "AodUpdateManager", "checkEnergySavingOpen: show clock by user trigger");
                                return true;
                            }
                        } else if (aodData2.mHideFromReset) {
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_AOD, "AodUpdateManager", "checkEnergySavingOpen: clock not display when hide from reset");
                                return false;
                            }
                        }
                    }
                    AodData aodData3 = this.mAodData;
                    if (this.mTotalUpdateCount.get() >= aodData3.getMaxUpdateTimes() && aodData3.getCurrentHideTime() < aodData3.getMinimumHideTime()) {
                        long minimumHideTime = this.mAodData.getMinimumHideTime() - this.mAodData.getCurrentHideTime();
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_AOD, "AodUpdateManager", "checkEnergySavingOpen: hide display. it's not reached the minimum time forceHideTime " + minimumHideTime);
                        }
                        AodData aodData4 = this.mAodData;
                        aodData4.mForceDisappearCount++;
                        if (LogUtil.getNormalDebug()) {
                            ClipboardOverlayView$$ExternalSyntheticOutline0.m(aodData4.mForceDisappearCount, LogUtil.TAG_AOD, "AodData", new StringBuilder("updateForceDisappearCount: mForceDisappearCount "));
                        }
                        aodData4.mContext.getSharedPreferences("aod_prevent_burn_settings", 0).edit().putInt("aod_force_disappear_count", aodData4.mForceDisappearCount).apply();
                        AodData aodData5 = this.mAodData;
                        aodData5.mForceDisappearTime = ((aodData5.mMinimumHideTime * 60000) - aodData5.mCurrentHideTime) + aodData5.mForceDisappearTime;
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_AOD, "AodData", "updateForceDisappearTime: mForceDisappearTime " + aodData5.mForceDisappearTime);
                        }
                        aodData5.mContext.getSharedPreferences("aod_prevent_burn_settings", 0).edit().putLong("aod_force_disappear_time", aodData5.mForceDisappearTime).apply();
                        OplusOSAodManager.IAodDisplayStateChange iAodDisplayStateChange = OplusOSAodManager.getInstance().mAodDisplayStateChange;
                        if (iAodDisplayStateChange != null) {
                            iAodDisplayStateChange.onEnergySavingNotifyHide();
                            return false;
                        }
                    } else if (this.mAodPreventUpdateCount.get() >= this.mAodData.getEnergySavingIntervalTimes()) {
                        AodData aodData6 = this.mAodData;
                        if (!aodData6.mIsTriggerByUser) {
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_AOD, "AodUpdateManager", "checkEnergySavingOpen: hide display to reset update times");
                            }
                            OplusOSAodManager.IAodDisplayStateChange iAodDisplayStateChange2 = OplusOSAodManager.getInstance().mAodDisplayStateChange;
                            if (iAodDisplayStateChange2 != null) {
                                iAodDisplayStateChange2.onEnergySavingNotifyHide();
                                return false;
                            }
                        } else if (aodData6.isEnergySavingIntervalMin()) {
                            this.mAodPreventUpdateCount.set(0);
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean needDisplayAodInSpecialRule() {
        if (this.mIsHideBySpecialRule) {
            LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "needDisplayAodInSpecialRule,return false");
            return false;
        }
        LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "checkAodAlwaysOn: mCurrentDisplayTime " + this.mCurrentDisplayTime + ",mLastCheckLightTime:" + this.mLastCheckLightTime + ",checkInNight():" + CommonUtils.checkInNight(this.mContext));
        if (this.mAodData.mIsTriggerByUser) {
            LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "needDisplayAodInSpecialRule has trigger return true");
            return true;
        }
        if (CommonUtils.checkInNight(this.mContext) && this.mCurrentDisplayTime > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.mLastRegisterLightSensorTime;
            if (j == 0 || Math.abs((jCurrentTimeMillis - 60000) - j) <= 2000) {
                this.mLastRegisterLightSensorTime = jCurrentTimeMillis;
                LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "needDisplayAodInSpecialRule registerLightSensormLastRegisterLightSensorTime:" + this.mLastRegisterLightSensorTime);
                DeviceLightUtils.registerLightSensor(this.mContext, this.mLightSensorListener);
            }
        }
        long aodDayDuring = AodData.getInstance(this.mContext).getAodDayDuring();
        if (this.mCurrentDisplayTime < aodDayDuring) {
            return true;
        }
        LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(aodDayDuring, "checkAodAlwaysOn: dismiss in ", "ms"));
        setIsHideBySpecialRule(true);
        resetAodAlwaysDisplayTime();
        Context context = this.mContext;
        boolean z = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
        HashMap map = new HashMap();
        map.put("aod_dismiss_four_hours", "aod_dismiss_four_hours");
        KeyguardStatistic.sendEventData(context, "aod_dismiss_four_hours", map);
        return false;
    }

    public final void registerHideBroadcast() {
        if (this.mHasRegisterHideBroadcast) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodUpdateManager", "registerHideBroadcast has been done, ignore");
            }
        } else {
            AodHideReceiver.getInstance().register(this.mContext);
            AodHideReceiver.getInstance().addListener(this.mHideAodReceiver);
            this.mHasRegisterHideBroadcast = true;
        }
    }

    public final void registerWakeupBroadcast() {
        if (AODDisplayUtil.getInstance(this.mContext).mPerformAodType == 0 || !this.mAodData.mAodOptionsMgr.isCurrentAodEnableTimeOpen() || CommonUtils.checkInDuration(this.mContext)) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodUpdateManager", "no need to register wakeup broadcast.");
                return;
            }
            return;
        }
        AodWakeUpReceiver.getInstance().register(this.mContext);
        this.mHasRegisterWakeupBroadcast = true;
        LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "registerWakeupBroadcast(): AodWakeUpReceiver has register.mContext address" + this.mContext.toString());
        Intent intent = new Intent("com.android.systemui.aod.WAKEUP_TIME");
        intent.setPackage(this.mContext.getPackageName());
        this.mWakeupIntent = PendingIntent.getBroadcast(this.mContext, 0, intent, 335544320);
        LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "registerAodBroadcast: with oplus safe permissions");
        AodWakeUpReceiver.getInstance().addListener(this.mWakeUpReceiver);
    }

    public final void resetAllUpdateCounter() {
        this.mAodPreventUpdateCount.set(0);
        this.mTotalUpdateCount.set(0);
    }

    public final void resetAodAlwaysDisplayTime() {
        this.mCurrentDisplayTime = -60000L;
        this.mLastCheckLightTime = 0L;
        this.mLastRegisterLightSensorTime = 0L;
    }

    public void setExactTimeForUpdateAlarm(long j) {
        LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "setExactTimeForAlarm: timeToAlarm is " + j);
        AodUpdateManager$$ExternalSyntheticLambda1 aodUpdateManager$$ExternalSyntheticLambda1 = new AodUpdateManager$$ExternalSyntheticLambda1();
        aodUpdateManager$$ExternalSyntheticLambda1.f$0 = this;
        aodUpdateManager$$ExternalSyntheticLambda1.f$1 = j;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(aodUpdateManager$$ExternalSyntheticLambda1);
    }

    public final void setHideAlarm() {
        if (!this.mHasRegisterHideBroadcast) {
            registerHideBroadcast();
        }
        cancelHideAlarm();
        AodUpdateManager$$ExternalSyntheticLambda0 aodUpdateManager$$ExternalSyntheticLambda0 = new AodUpdateManager$$ExternalSyntheticLambda0(2);
        aodUpdateManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(aodUpdateManager$$ExternalSyntheticLambda0);
    }

    public void setIsHideBySpecialRule(boolean z) {
        this.mIsHideBySpecialRule = z;
    }

    public void setShowClockFromAwake(boolean z) {
        this.mShowClockFromAwake = z;
    }

    public final void setWakeupAlarm() {
        int i;
        int i2;
        int i3;
        if (this.mAodData.mAodOptionsMgr.isCurrentAodEnableTimeOpen()) {
            PendingIntent pendingIntent = this.mWakeupIntent;
            if (pendingIntent != null) {
                this.mAlarmManager.cancel(pendingIntent);
            }
            Context context = this.mContext;
            Calendar calendar = Calendar.getInstance();
            if (calendar != null) {
                i = calendar.get(11);
                i3 = calendar.get(12);
                i2 = calendar.get(13);
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
            }
            int beginHour = AodData.getInstance(context).getBeginHour();
            int beginMin = AodData.getInstance(context).getBeginMin();
            if (i > beginHour || (i == beginHour && i3 > beginMin)) {
                beginHour += 24;
            }
            long j = (((((beginHour * 60) + beginMin) * 60) - (((i * 60) + i3) * 60)) - i2) * 1000;
            if (LogUtil.getNormalDebug()) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("getMillisToBeginTime  begin = ", beginHour, beginMin, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, ", beginReal=");
                RectList$$ExternalSyntheticOutline0.m(beginHour, beginMin, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, ", msToStart=", sbM);
                sbM.append(j);
                LogUtil.d(LogUtil.TAG_AOD, "CommonUtils", sbM.toString());
            }
            LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "setStartShowAlarm: suspend and make a alarm to wake up. timeToStartInMillis " + j);
            this.mAlarmManager.setExactAndAllowWhileIdle(2, SystemClock.elapsedRealtime() + j, this.mWakeupIntent);
        }
    }

    public final void unregisterHideBroadcast() {
        cancelHideAlarm();
        if (this.mHasRegisterHideBroadcast) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodUpdateManager", "unregisterHideBroadcast(): AodHideReceiver ready unregister.mContext address" + this.mContext.toString());
            }
            AodHideReceiver.getInstance().removeListener(this.mHideAodReceiver);
            AodHideReceiver.getInstance().unregister(this.mContext);
            this.mHasRegisterHideBroadcast = false;
        }
    }

    public final void unregisterWakeupBroadcast() {
        AodUpdateManager$$ExternalSyntheticLambda0 aodUpdateManager$$ExternalSyntheticLambda0 = new AodUpdateManager$$ExternalSyntheticLambda0(0);
        aodUpdateManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(aodUpdateManager$$ExternalSyntheticLambda0);
        if (this.mHasRegisterWakeupBroadcast) {
            LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "unregisterWakeupBroadcast(): AodWakeUpReceiver ready unregister.mContext address " + this.mContext.toString());
            AodWakeUpReceiver.getInstance().unregister(this.mContext);
            AodWakeUpReceiver.getInstance().removeListener(this.mWakeUpReceiver);
            this.mHasRegisterWakeupBroadcast = false;
        }
    }
}
