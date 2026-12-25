package com.oplus.systemui.capsule.flow;

import android.app.AlarmManager;
import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkTemplate;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.Log;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.oplus.keyguard.folder.OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0;
import com.oplus.systemui.capsule.flow.FlowEffectController;
import com.oplus.systemui.capsule.utils.DateUtils;
import com.oplus.systemui.qs.utils.DataUsageUtils;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlowEffectController extends KeyguardUpdateMonitorCallback {
    public static final Companion Companion = new Companion();
    private static final String DAILY_ALERT_PROVIDER_STR = "content://com.android.phone.DailyAlertProvider";
    public static final Uri DAILY_ALERT_PROVIDER_URI = Uri.parse(DAILY_ALERT_PROVIDER_STR);
    public static final String FLOW_EVENT = "flowEvent";
    private static final String KEY_DAILY_ALERT = "oplus_comm_trafficmonitor_daily_alert_";
    public static final String KEY_DAILY_ALERT_CHANGE = "oplus_comm_trafficmonitor_daily_alert_change";
    private static final String KEY_DAILY_ALERT_USE_NEW_METHOD = "daily_alert_use_new_method";
    public static final String KEY_DESCRIPTION = "description";
    public static final String KEY_FLOW_SLOT_ID = "slotID";
    public static final String KEY_FLOW_STATE = "flowState";
    public static final String KEY_ICCID = "iccid";
    public static final String KEY_RESULT = "result";
    public static final String KEY_VALUE = "value";
    private static final String METHOD_GET_DAILY_ALERT = "get_daily_alert";
    public static final String TAG = "FlowEffectController";
    private AlarmManager alarmManager;
    public boolean alarmStarted;
    private final Handler bgHandler;
    private final Context context;
    public boolean flowLimitListenerRegistered;
    private FlowLimitObserver flowLimitObserver;
    public boolean flowUsageListenerRegistered;
    public boolean isListening;
    private NetworkStatsManager networkStatsManager;
    public final int simSlotNumber;
    private SubscriptionManager subscriptionManager;
    private TelephonyManager telephonyManager;
    private ConcurrentHashMap<Integer, SimDataInfo> validSimInfoMap = new ConcurrentHashMap<>();
    private FlowEffectController$flowLimitListener$1 flowLimitListener = new IObserverListener() { // from class: com.oplus.systemui.capsule.flow.FlowEffectController$flowLimitListener$1
        @Override // com.oplusos.systemui.common.observer.IObserverListener
        public final void onChange(boolean z) {
            FlowEffectController.access$updateFlowLimitAll(this.this$0);
        }
    };
    private FlowEffectController$flowUsageReceiver$1 flowUsageReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.capsule.flow.FlowEffectController$flowUsageReceiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            FlowEffectController.access$updateFlowUsageAll(this.this$0);
        }
    };
    private AlarmManager.OnAlarmListener alarmListener = new AlarmManager.OnAlarmListener() { // from class: com.oplus.systemui.capsule.flow.FlowEffectController$alarmListener$1
        @Override // android.app.AlarmManager.OnAlarmListener
        public final void onAlarm() {
            FlowEffectController.access$resetAndClearWarning(this.this$0);
            this.this$0.setAlarm();
        }
    };
    private final Runnable removeRunnable = new Runnable() { // from class: com.oplus.systemui.capsule.flow.FlowEffectController$removeRunnable$1
        @Override // java.lang.Runnable
        public final void run() {
            Intent intent = new Intent(FlowEffectController.FLOW_EVENT);
            intent.putExtra(FlowEffectController.KEY_FLOW_STATE, 1);
            Context context = this.this$0.getContext();
            if (context != null) {
                context.sendBroadcast(intent);
            }
        }
    };
    private Handler mainHandler = Handler.getMain();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FlowLimitObserver extends AbstractObserver {
        private final Handler innerHandler;

        public FlowLimitObserver(Handler handler) {
            this.innerHandler = handler;
        }

        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public Handler getHandler() {
            return this.innerHandler;
        }

        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public String getKey() {
            return FlowEffectController.KEY_DAILY_ALERT_CHANGE;
        }

        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public Function<String, Uri> getUri() {
            return AbstractObserver.Companion.toGlobalUri();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SimDataInfo {
        public long dailyLimitLevel;
        public long dailyUsageLevel;
        public boolean isReminded;
        public int subId = -1;
        public int slotId = -1;

        public SimDataInfo() {
        }

        public final long getDailyLimitLevel() {
            return this.dailyLimitLevel;
        }

        public final long getDailyUsageLevel() {
            return this.dailyUsageLevel;
        }

        public final int getSlotId() {
            return this.slotId;
        }

        public final int getSubId() {
            return this.subId;
        }

        public final void setDailyLimitLevel(long j) {
            this.dailyLimitLevel = j;
        }

        public final void setDailyUsageLevel(long j) {
            this.dailyUsageLevel = j;
        }

        public final void setReminded(boolean z) {
            this.isReminded = z;
        }

        public final void setSlotId(int i) {
            this.slotId = i;
        }

        public final void setSubId(int i) {
            this.subId = i;
        }

        public String toString() {
            int i = this.subId;
            int i2 = this.slotId;
            long j = this.dailyLimitLevel;
            long j2 = this.dailyUsageLevel;
            boolean z = this.isReminded;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("SimDataInfo(subId=", i, i2, ", slotId=", ", dailyLimitLevel=");
            sbM.append(j);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ", dailyUsageLevel=", j2, ", isReminded=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, z);
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.systemui.capsule.flow.FlowEffectController$flowLimitListener$1] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.oplus.systemui.capsule.flow.FlowEffectController$flowUsageReceiver$1] */
    public FlowEffectController(Context context, Handler handler) {
        this.context = context;
        this.bgHandler = handler;
        this.telephonyManager = (TelephonyManager) context.getSystemService("phone");
        this.subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
        this.alarmManager = (AlarmManager) context.getSystemService("alarm");
        this.networkStatsManager = (NetworkStatsManager) context.getSystemService("netstats");
        this.simSlotNumber = this.telephonyManager.getActiveModemCount();
        this.flowLimitObserver = new FlowLimitObserver(handler);
    }

    public static final String access$formatBytes(FlowEffectController flowEffectController, long j) {
        Context context = flowEffectController.context;
        if (j < 0) {
            j = 0;
        }
        return Formatter.formatFileSize(context, j, 8);
    }

    public static final void access$resetAndClearWarning(FlowEffectController flowEffectController) {
        Iterator<Integer> it = flowEffectController.validSimInfoMap.keySet().iterator();
        while (it.hasNext()) {
            SimDataInfo simDataInfo = flowEffectController.validSimInfoMap.get(it.next());
            if (simDataInfo != null) {
                if (simDataInfo.isReminded) {
                    flowEffectController.removeRunnable.run();
                }
                simDataInfo.setReminded(false);
                simDataInfo.setDailyUsageLevel(-1L);
            }
        }
    }

    public static final void access$updateFlowLimitAll(FlowEffectController flowEffectController) {
        for (Integer num : flowEffectController.validSimInfoMap.keySet()) {
            num.getClass();
            flowEffectController.updateFlowLimitForSlot(num.intValue());
        }
    }

    public static final void access$updateFlowUsageAll(FlowEffectController flowEffectController) {
        for (Integer num : flowEffectController.validSimInfoMap.keySet()) {
            num.getClass();
            flowEffectController.updateFlowUsageForSlot(num.intValue());
        }
    }

    public final void calculateUsageLimitForSlot(final int i) {
        SimDataInfo simDataInfo = this.validSimInfoMap.get(Integer.valueOf(i));
        if (simDataInfo != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_MINI_CAPSULE)) {
                OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("calculateUsageLimitForSlot() called with: simInfo = ", this.validSimInfoMap.get(Integer.valueOf(i)), "FlowEffectController-->", "SystemUi--MiniCapsule");
            }
            if ((simDataInfo.getDailyLimitLevel() > 0) && (simDataInfo.getDailyUsageLevel() > 0)) {
                if ((simDataInfo.getDailyUsageLevel() * 1.0d) / simDataInfo.getDailyLimitLevel() < 0.8999999761581421d || simDataInfo.getDailyUsageLevel() >= simDataInfo.getDailyLimitLevel()) {
                    if (simDataInfo.isReminded) {
                        this.removeRunnable.run();
                        return;
                    }
                    return;
                }
                if (simDataInfo.isReminded || !this.isListening) {
                    return;
                }
                SimDataInfo simDataInfo2 = this.validSimInfoMap.get(Integer.valueOf(i));
                if (simDataInfo2 != null) {
                    simDataInfo2.setReminded(true);
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_MINI_CAPSULE)) {
                    OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("state:2 validSimInfoMap[slotId]:", this.validSimInfoMap.get(Integer.valueOf(i)), "FlowEffectController-->", "SystemUi--MiniCapsule");
                }
                if (this.validSimInfoMap.get(Integer.valueOf(i)) != null) {
                    Intent intent = new Intent(FLOW_EVENT);
                    intent.putExtra(KEY_FLOW_STATE, 2);
                    intent.putExtra(KEY_FLOW_SLOT_ID, i);
                    intent.putExtra("description", (String) new Supplier() { // from class: com.oplus.systemui.capsule.flow.FlowEffectController$getDataSupplierForSlot$1
                        @Override // java.util.function.Supplier
                        public final String get() {
                            String string;
                            FlowEffectController.SimDataInfo simDataInfo3 = (FlowEffectController.SimDataInfo) this.this$0.validSimInfoMap.get(Integer.valueOf(i));
                            if (simDataInfo3 != null) {
                                FlowEffectController flowEffectController = this.this$0;
                                string = flowEffectController.getContext().getString(R.string.mini_capsule_flow_tip_residual, FlowEffectController.access$formatBytes(flowEffectController, simDataInfo3.getDailyLimitLevel() - simDataInfo3.getDailyUsageLevel()));
                            } else {
                                string = null;
                            }
                            return String.valueOf(string);
                        }
                    }.get());
                    Context context = this.context;
                    if (context != null) {
                        context.sendBroadcast(intent);
                    }
                    this.bgHandler.removeCallbacks(this.removeRunnable);
                    this.bgHandler.postDelayed(this.removeRunnable, 30000L);
                }
            }
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final TelephonyManager getTelephonyManager() {
        return this.telephonyManager;
    }

    public final void listen(boolean z) {
        if (this.isListening == z) {
            return;
        }
        this.isListening = z;
        if (z) {
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(this);
            return;
        }
        this.validSimInfoMap.clear();
        ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).removeCallback(this);
        if (this.flowLimitListenerRegistered) {
            FlowLimitObserver flowLimitObserver = this.flowLimitObserver;
            flowLimitObserver.unregister(this.context);
            flowLimitObserver.removeListener(this.flowLimitListener);
            this.flowLimitListenerRegistered = false;
        }
        if (this.flowUsageListenerRegistered) {
            ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).unregisterReceiver(this.flowUsageReceiver);
            this.flowUsageListenerRegistered = false;
        }
        if (this.alarmStarted) {
            this.alarmManager.cancel(this.alarmListener);
            this.alarmStarted = false;
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSimStateChanged(int i, final int i2, int i3) {
        if ((i2 < 0) || (i2 >= this.simSlotNumber)) {
            return;
        }
        ConcurrentHashMap<Integer, SimDataInfo> concurrentHashMap = this.validSimInfoMap;
        if (i3 == 5) {
            SimDataInfo simDataInfo = concurrentHashMap.get(Integer.valueOf(i2));
            if (simDataInfo == null || simDataInfo.getSubId() != i) {
                ConcurrentHashMap<Integer, SimDataInfo> concurrentHashMap2 = this.validSimInfoMap;
                Integer numValueOf = Integer.valueOf(i2);
                SimDataInfo simDataInfo2 = new SimDataInfo();
                simDataInfo2.setSubId(i);
                simDataInfo2.setSlotId(i2);
                concurrentHashMap2.put(numValueOf, simDataInfo2);
            }
        } else if (concurrentHashMap.remove(Integer.valueOf(i2)) == null) {
            return;
        }
        boolean zIsEmpty = this.validSimInfoMap.isEmpty();
        boolean z = this.flowLimitListenerRegistered;
        if (zIsEmpty) {
            if (z) {
                FlowLimitObserver flowLimitObserver = this.flowLimitObserver;
                flowLimitObserver.unregister(this.context);
                flowLimitObserver.removeListener(this.flowLimitListener);
                this.flowLimitListenerRegistered = false;
            }
            if (this.flowUsageListenerRegistered) {
                ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).unregisterReceiver(this.flowUsageReceiver);
                this.flowUsageListenerRegistered = false;
            }
            if (this.alarmStarted) {
                this.alarmManager.cancel(this.alarmListener);
                this.alarmStarted = false;
            }
        } else {
            if (!z) {
                FlowLimitObserver flowLimitObserver2 = this.flowLimitObserver;
                flowLimitObserver2.register(this.context, false);
                flowLimitObserver2.addListener(this.flowLimitListener);
                this.flowLimitListenerRegistered = true;
            }
            if (!this.flowUsageListenerRegistered) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.android.server.action.NETWORK_STATS_UPDATED");
                BroadcastDispatcher.registerReceiverWithHandler$default((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class), this.flowUsageReceiver, intentFilter, this.bgHandler, null, 0, 24);
                this.flowUsageListenerRegistered = true;
            }
            if (!this.alarmStarted) {
                setAlarm();
                this.alarmStarted = true;
            }
        }
        if (i3 == 5) {
            this.bgHandler.post(new Runnable() { // from class: com.oplus.systemui.capsule.flow.FlowEffectController.onSimStateChanged.2
                @Override // java.lang.Runnable
                public final void run() {
                    FlowEffectController flowEffectController = FlowEffectController.this;
                    int i4 = i2;
                    Companion companion = FlowEffectController.Companion;
                    flowEffectController.updateFlowLimitForSlot(i4);
                    FlowEffectController.this.updateFlowUsageForSlot(i2);
                }
            });
        }
    }

    public final void setAlarm() {
        this.alarmManager.setExact(0, DateUtils.getNextDayStart(), TAG, this.alarmListener, this.bgHandler);
    }

    public final void setTelephonyManager(TelephonyManager telephonyManager) {
        this.telephonyManager = telephonyManager;
    }

    public final void updateFlowLimitForSlot(int i) {
        SimDataInfo simDataInfo = this.validSimInfoMap.get(Integer.valueOf(i));
        if (simDataInfo != null) {
            ContentResolver contentResolver = this.context.getContentResolver();
            SubscriptionInfo activeSubscriptionInfoForSimSlotIndex = this.subscriptionManager.getActiveSubscriptionInfoForSimSlotIndex(i);
            String iccId = activeSubscriptionInfoForSimSlotIndex != null ? activeSubscriptionInfoForSimSlotIndex.getIccId() : null;
            if (TextUtils.isEmpty(iccId)) {
                return;
            }
            int i2 = Settings.Global.getInt(contentResolver, KEY_DAILY_ALERT_USE_NEW_METHOD, -1);
            long j = Settings.Global.getLong(contentResolver, KEY_DAILY_ALERT + iccId, -1L);
            if (i2 != 1 || j == -1) {
                Bundle bundle = new Bundle();
                bundle.putString(KEY_ICCID, iccId);
                bundle.putLong("value", -1L);
                Bundle bundleCall = this.context.getContentResolver().call(DAILY_ALERT_PROVIDER_URI, METHOD_GET_DAILY_ALERT, (String) null, bundle);
                j = bundleCall != null ? bundleCall.getLong("result", -1L) : 0L;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_MINI_CAPSULE)) {
                long dailyLimitLevel = simDataInfo.getDailyLimitLevel();
                StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "updateFlowLimitForSlot() called , dailyLimit = ", " , it.dailyLimitLevel = ");
                sbM.append(dailyLimitLevel);
                sbM.append(" , slotId = ");
                sbM.append(i);
                Log.d("SystemUi--MiniCapsule", "FlowEffectController-->".concat(sbM.toString()));
            }
            if (j == simDataInfo.getDailyLimitLevel()) {
                return;
            }
            simDataInfo.setDailyLimitLevel(j);
            if (simDataInfo.getDailyLimitLevel() < 0 && simDataInfo.isReminded) {
                this.removeRunnable.run();
            }
            simDataInfo.setReminded(false);
            calculateUsageLimitForSlot(i);
        }
    }

    public final void updateFlowUsageForSlot(int i) {
        SimDataInfo simDataInfo = this.validSimInfoMap.get(Integer.valueOf(i));
        if (simDataInfo != null) {
            NetworkTemplate mobileTemplate = DataUsageUtils.getMobileTemplate(simDataInfo.getSubId(), this.context);
            if (mobileTemplate != null) {
                NetworkStats.Bucket bucketQuerySummaryForDevice = this.networkStatsManager.querySummaryForDevice(mobileTemplate, DateUtils.getStartTimeOfDay(), DateUtils.getTodayEnd());
                simDataInfo.setDailyUsageLevel(bucketQuerySummaryForDevice.getTxBytes() + bucketQuerySummaryForDevice.getRxBytes());
            }
            calculateUsageLimitForSlot(i);
        }
    }
}
