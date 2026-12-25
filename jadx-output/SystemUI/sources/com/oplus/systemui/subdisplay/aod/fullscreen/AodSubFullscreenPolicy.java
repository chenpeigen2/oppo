package com.oplus.systemui.subdisplay.aod.fullscreen;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.util.Log;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import com.oplus.dispatch.OCDHandler;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.off.battery.BatteryStatus;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.receiver.AodSubFullscreenHideReceiver;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Calendar;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodSubFullscreenPolicy {
    public static final Companion Companion = new Companion();
    private static final String PROP_DEBUG_AOD_HIDE_DELAY = "debug.subdisplay_aod_hide_delay";
    private static final String PROP_DEBUG_AOD_SHOW_CHANGE_COUNT = "debug.subdisplay_aod_show_change_count";
    private static final String TAG = "AodSubFullscreenPolicy";
    private final Lazy alarmTimeUpdateIntent$delegate;
    public final OCDHandler aodHandler;
    private final AlarmManager mAlarmManager;
    private final AodSubFullscreenPolicy$mAodDisplayStateListener$1 mAodDisplayStateListener;
    private BatteryStatus mBatteryStatus;
    private final Context mContext;
    private final AodSubFullscreenPolicy$mHideAodReceiver$1 mHideAodReceiver;
    private final Lazy mHideIntent$delegate;
    private final AtomicInteger mHideReceiveCount;
    private Consumer<Integer> mUpdateCallback;
    private final Lazy timeUpdateReceiver$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static PendingIntent $r8$lambda$ayFmuB3NXbt9lG6J24aCJGEwUNQ(AodSubFullscreenPolicy aodSubFullscreenPolicy) {
        Intent intent = new Intent("com.android.systemui.aod.SUB_FULLSCREEN_UPDATE_TIME");
        intent.setPackage(aodSubFullscreenPolicy.mContext.getPackageName());
        return PendingIntent.getBroadcast(aodSubFullscreenPolicy.mContext, 0, intent, 335544320);
    }

    public static PendingIntent $r8$lambda$nfbNS5N5pd3WTbeO9aOluxQYg80(AodSubFullscreenPolicy aodSubFullscreenPolicy) {
        Intent intent = new Intent("com.android.systemui.aod.SUB_FULLSCREN_HIDE_TIME");
        intent.setPackage(aodSubFullscreenPolicy.mContext.getPackageName());
        return PendingIntent.getBroadcast(aodSubFullscreenPolicy.mContext, 0, intent, 335544320);
    }

    public AodSubFullscreenPolicy(Context context) {
        this.mContext = context;
        Object systemService = context.getSystemService("alarm");
        this.mAlarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        AodSubFullscreenPolicy$$ExternalSyntheticLambda0 aodSubFullscreenPolicy$$ExternalSyntheticLambda0 = new AodSubFullscreenPolicy$$ExternalSyntheticLambda0(0);
        aodSubFullscreenPolicy$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideIntent$delegate = LazyKt__LazyJVMKt.lazy(aodSubFullscreenPolicy$$ExternalSyntheticLambda0);
        this.mHideReceiveCount = new AtomicInteger(0);
        this.aodHandler = AodThreadUtil.getsWorkHandler();
        AodSubFullscreenPolicy$mHideAodReceiver$1 aodSubFullscreenPolicy$mHideAodReceiver$1 = new AodSubFullscreenPolicy$mHideAodReceiver$1();
        aodSubFullscreenPolicy$mHideAodReceiver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHideAodReceiver = aodSubFullscreenPolicy$mHideAodReceiver$1;
        AodSubFullscreenPolicy$mAodDisplayStateListener$1 aodSubFullscreenPolicy$mAodDisplayStateListener$1 = new AodSubFullscreenPolicy$mAodDisplayStateListener$1();
        aodSubFullscreenPolicy$mAodDisplayStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAodDisplayStateListener = aodSubFullscreenPolicy$mAodDisplayStateListener$1;
        AodSubFullscreenPolicy$$ExternalSyntheticLambda0 aodSubFullscreenPolicy$$ExternalSyntheticLambda02 = new AodSubFullscreenPolicy$$ExternalSyntheticLambda0(1);
        aodSubFullscreenPolicy$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.timeUpdateReceiver$delegate = LazyKt__LazyJVMKt.lazy(aodSubFullscreenPolicy$$ExternalSyntheticLambda02);
        AodSubFullscreenPolicy$$ExternalSyntheticLambda0 aodSubFullscreenPolicy$$ExternalSyntheticLambda03 = new AodSubFullscreenPolicy$$ExternalSyntheticLambda0(2);
        aodSubFullscreenPolicy$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.alarmTimeUpdateIntent$delegate = LazyKt__LazyJVMKt.lazy(aodSubFullscreenPolicy$$ExternalSyntheticLambda03);
    }

    public static final boolean access$checkShowAod(AodSubFullscreenPolicy aodSubFullscreenPolicy) {
        aodSubFullscreenPolicy.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (AodManager.getInstance(aodSubFullscreenPolicy.mContext).isInCall()) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "is in call", null, 8);
            return false;
        }
        BatteryStatus batteryStatus = aodSubFullscreenPolicy.mBatteryStatus;
        if (batteryStatus != null) {
            batteryStatus.updateInfo();
        }
        BatteryStatus batteryStatus2 = aodSubFullscreenPolicy.mBatteryStatus;
        if (batteryStatus2 != null && batteryStatus2.isLowBattery()) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "is low battery", null, 8);
            return false;
        }
        if (SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "is super power save state", null, 8);
            return false;
        }
        if (AodData.getInstance(aodSubFullscreenPolicy.mContext).mAodIsInShow) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "checkShowAod but isAodIsInShow value is true, return!", null, 8);
            return false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m(System.currentTimeMillis() - jCurrentTimeMillis, "check show aod time: ", "AodSubFullscreenPolicy-->", "SystemUi--Aod");
        }
        return true;
    }

    public static final void access$hideAod(AodSubFullscreenPolicy aodSubFullscreenPolicy) {
        if (KeyguardThreadUtil.Companion.canRunOnCurrentThread(aodSubFullscreenPolicy.aodHandler)) {
            Consumer<Integer> consumer = aodSubFullscreenPolicy.mUpdateCallback;
            if (consumer != null) {
                consumer.accept(2);
                return;
            }
            return;
        }
        OCDHandler oCDHandler = aodSubFullscreenPolicy.aodHandler;
        AodSubFullscreenPolicy$hideAod$1 aodSubFullscreenPolicy$hideAod$1 = new AodSubFullscreenPolicy$hideAod$1(0);
        aodSubFullscreenPolicy$hideAod$1.this$0 = aodSubFullscreenPolicy;
        VarHandle.storeStoreFence();
        oCDHandler.post(aodSubFullscreenPolicy$hideAod$1);
    }

    public static final void access$registerHideBroadcast(AodSubFullscreenPolicy aodSubFullscreenPolicy) {
        aodSubFullscreenPolicy.getClass();
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "registerHideBroadcast.", null, 8);
        AodSubFullscreenHideReceiver.getInstance().register(aodSubFullscreenPolicy.mContext);
        AodSubFullscreenHideReceiver.getInstance().addListener(aodSubFullscreenPolicy.mHideAodReceiver);
    }

    public static final void access$registerTimeUpdateBroadcast(AodSubFullscreenPolicy aodSubFullscreenPolicy) {
        aodSubFullscreenPolicy.getClass();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "AodSubFullscreenPolicy-->registerTimeUpdateBroadcast.");
        }
        AodSubFullscreenUpdateReceiver.getInstance().register(aodSubFullscreenPolicy.mContext);
        AodSubFullscreenUpdateReceiver.getInstance().addListener(aodSubFullscreenPolicy.getTimeUpdateReceiver());
    }

    public static final void access$resetAod(AodSubFullscreenPolicy aodSubFullscreenPolicy) {
        aodSubFullscreenPolicy.getClass();
        int i = 3;
        if (KeyguardThreadUtil.Companion.canRunOnCurrentThread(aodSubFullscreenPolicy.aodHandler)) {
            Consumer<Integer> consumer = aodSubFullscreenPolicy.mUpdateCallback;
            if (consumer != null) {
                consumer.accept(3);
                return;
            }
            return;
        }
        OCDHandler oCDHandler = aodSubFullscreenPolicy.aodHandler;
        AodSubFullscreenPolicy$hideAod$1 aodSubFullscreenPolicy$hideAod$1 = new AodSubFullscreenPolicy$hideAod$1(i);
        aodSubFullscreenPolicy$hideAod$1.this$0 = aodSubFullscreenPolicy;
        VarHandle.storeStoreFence();
        oCDHandler.post(aodSubFullscreenPolicy$hideAod$1);
    }

    public static final void access$showAod(AodSubFullscreenPolicy aodSubFullscreenPolicy) {
        Consumer<Integer> consumer;
        aodSubFullscreenPolicy.getClass();
        if (KeyguardThreadUtil.Companion.canRunOnCurrentThread(aodSubFullscreenPolicy.aodHandler)) {
            if (AodData.getInstance(aodSubFullscreenPolicy.mContext).mAodIsInShow || (consumer = aodSubFullscreenPolicy.mUpdateCallback) == null) {
                return;
            }
            consumer.accept(1);
            return;
        }
        OCDHandler oCDHandler = aodSubFullscreenPolicy.aodHandler;
        AodSubFullscreenPolicy$hideAod$1 aodSubFullscreenPolicy$hideAod$1 = new AodSubFullscreenPolicy$hideAod$1(4);
        aodSubFullscreenPolicy$hideAod$1.this$0 = aodSubFullscreenPolicy;
        VarHandle.storeStoreFence();
        oCDHandler.post(aodSubFullscreenPolicy$hideAod$1);
    }

    public static final void access$unRegisterHideBroadcast(AodSubFullscreenPolicy aodSubFullscreenPolicy) {
        aodSubFullscreenPolicy.getClass();
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "unRegisterHideBroadcast.", null, 8);
        AodSubFullscreenHideReceiver.getInstance().unregister(aodSubFullscreenPolicy.mContext);
        AodSubFullscreenHideReceiver.getInstance().removeListener(aodSubFullscreenPolicy.mHideAodReceiver);
    }

    public static final void access$unRegisterTimeUpdateBroadcast(AodSubFullscreenPolicy aodSubFullscreenPolicy) {
        aodSubFullscreenPolicy.getClass();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "AodSubFullscreenPolicy-->unRegisterTimeUpdateBroadcast.");
        }
        AodSubFullscreenUpdateReceiver.getInstance().unregister(aodSubFullscreenPolicy.mContext);
        AodSubFullscreenUpdateReceiver.getInstance().removeListener(aodSubFullscreenPolicy.getTimeUpdateReceiver());
    }

    private final PendingIntent getAlarmTimeUpdateIntent() {
        return (PendingIntent) this.alarmTimeUpdateIntent$delegate.getValue();
    }

    private final PendingIntent getMHideIntent() {
        return (PendingIntent) this.mHideIntent$delegate.getValue();
    }

    private final AodSubFullscreenPolicy$timeUpdateReceiver$2$1 getTimeUpdateReceiver() {
        return (AodSubFullscreenPolicy$timeUpdateReceiver$2$1) this.timeUpdateReceiver$delegate.getValue();
    }

    public final void cancelHideAlarm() {
        AlarmManager alarmManager;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "AodSubFullscreenPolicy-->cancelHideAlarm");
        }
        if (getMHideIntent() == null || (alarmManager = this.mAlarmManager) == null) {
            return;
        }
        alarmManager.cancel(getMHideIntent());
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final void onHideAndResetState() {
        AodData.getInstance(this.mContext).setAodIsInShow(false);
        cancelHideAlarm();
        stopAlarmTimeUpdate();
    }

    public final void onHideFullscreen() {
        AodData.getInstance(this.mContext).setAodIsInShow(false);
        cancelHideAlarm();
        stopAlarmTimeUpdate();
    }

    public final void onShowFullscreen() {
        AodData.getInstance(this.mContext).setAodIsInShow(true);
        AodData.getInstance(this.mContext).setHideFromReset(false);
        this.mHideReceiveCount.set(0);
        cancelHideAlarm();
        setHideAlarm();
        stopAlarmTimeUpdate();
        startAlarmTimeUpdate();
    }

    public final void setHideAlarm() {
        long j = SystemProperties.getLong(PROP_DEBUG_AOD_HIDE_DELAY, 0L);
        long j2 = j == 0 ? 10000L : 1000 * j;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m(j2, "setHideAlarm: delayedTime-->", "AodSubFullscreenPolicy-->", "SystemUi--Aod");
        }
        AlarmManager alarmManager = this.mAlarmManager;
        if (alarmManager != null) {
            alarmManager.setExactAndAllowWhileIdle(2, SystemClock.elapsedRealtime() + j2, getMHideIntent());
        }
    }

    public final void setUpdateCallback(Consumer<Integer> consumer) {
        this.mUpdateCallback = consumer;
    }

    public final void startAlarmTimeUpdate() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "AodSubFullscreenPolicy-->startAlarmTimeUpdate.");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(14, 0);
        calendar.set(13, 0);
        calendar.add(12, 1);
        long timeInMillis = calendar.getTimeInMillis();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(jCurrentTimeMillis, "roundToNextMinute: ", " -> ");
            sbM.append(timeInMillis);
            sbM.append(".");
            Log.d("SystemUi--Aod", "AodSubFullscreenPolicy-->".concat(sbM.toString()));
        }
        AlarmManager alarmManager = this.mAlarmManager;
        if (alarmManager != null) {
            alarmManager.setExactAndAllowWhileIdle(0, timeInMillis, getAlarmTimeUpdateIntent());
        }
    }

    public final void stopAlarmTimeUpdate() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "AodSubFullscreenPolicy-->stopAlarmTimeUpdate.");
        }
        AlarmManager alarmManager = this.mAlarmManager;
        if (alarmManager != null) {
            alarmManager.cancel(getAlarmTimeUpdateIntent());
        }
    }
}
