package com.android.systemui.stylus;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.BatteryState;
import android.hardware.input.InputManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.UserHandle;
import android.util.Log;
import androidx.core.app.NotificationCompat$Builder;
import androidx.core.app.NotificationManagerCompat;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.shared.hardware.InputManagerKt;
import com.android.systemui.stylus.StylusUsiPowerUI;
import com.android.systemui.util.NotificationChannels;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StylusUsiPowerUI {
    public static final String ACTION_CLICKED_LOW_BATTERY = "StylusUsiPowerUI.click";
    public static final String ACTION_DISMISSED_LOW_BATTERY = "StylusUsiPowerUI.dismiss";
    public static final String ACTION_STYLUS_USI_DETAILS = "com.android.settings.STYLUS_USI_DETAILS_SETTINGS";
    public static final Companion Companion = new Companion();
    public static final String KEY_DEVICE_INPUT_ID = "device_input_id";
    public static final String KEY_SETTINGS_FRAGMENT_ARGS = ":settings:show_fragment_args";
    private static final String TAG;
    public static final int USI_NOTIFICATION_ID;
    private final Context context;
    private final Handler handler;
    private Integer inputDeviceId;
    private final InputManager inputManager;
    private InstanceId instanceId;
    private final NotificationManagerCompat notificationManager;
    public boolean suppressed;
    private final UiEventLogger uiEventLogger;
    public float batteryCapacity = 1.0f;
    private InstanceIdSequence instanceIdSequence = new InstanceIdSequence(8192);
    private final BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.android.systemui.stylus.StylusUsiPowerUI$receiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode != -263791366) {
                    if (iHashCode == 710718844 && action.equals(StylusUsiPowerUI.ACTION_DISMISSED_LOW_BATTERY)) {
                        boolean z = Build.IS_DEBUGGABLE;
                        Reflection.getOrCreateKotlinClass(StylusUsiPowerUI$receiver$1.class).getSimpleName();
                        StylusUsiPowerUI stylusUsiPowerUI = this.this$0;
                        StylusUiEvent stylusUiEvent = StylusUiEvent.STYLUS_LOW_BATTERY_NOTIFICATION_DISMISSED;
                        StylusUsiPowerUI.Companion companion = StylusUsiPowerUI.Companion;
                        stylusUsiPowerUI.logUiEvent(stylusUiEvent);
                        this.this$0.updateSuppression(true);
                        return;
                    }
                    return;
                }
                if (action.equals(StylusUsiPowerUI.ACTION_CLICKED_LOW_BATTERY)) {
                    boolean z2 = Build.IS_DEBUGGABLE;
                    Reflection.getOrCreateKotlinClass(StylusUsiPowerUI$receiver$1.class).getSimpleName();
                    StylusUsiPowerUI stylusUsiPowerUI2 = this.this$0;
                    StylusUiEvent stylusUiEvent2 = StylusUiEvent.STYLUS_LOW_BATTERY_NOTIFICATION_CLICKED;
                    StylusUsiPowerUI.Companion companion2 = StylusUsiPowerUI.Companion;
                    stylusUsiPowerUI2.logUiEvent(stylusUiEvent2);
                    this.this$0.updateSuppression(true);
                    if (this.this$0.getInputDeviceId() == null) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    Integer inputDeviceId = this.this$0.getInputDeviceId();
                    inputDeviceId.getClass();
                    bundle.putInt(StylusUsiPowerUI.KEY_DEVICE_INPUT_ID, inputDeviceId.intValue());
                    try {
                        context.startActivity(new Intent(StylusUsiPowerUI.ACTION_STYLUS_USI_DETAILS).putExtra(":settings:show_fragment_args", bundle).addFlags(67108864).addFlags(268435456));
                    } catch (ActivityNotFoundException unused) {
                        Log.e("StylusUsiPowerUI", "Cannot open USI details page.");
                    }
                }
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        @VisibleForTesting
        public static /* synthetic */ void getACTION_CLICKED_LOW_BATTERY$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getACTION_DISMISSED_LOW_BATTERY$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getACTION_STYLUS_USI_DETAILS$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getKEY_DEVICE_INPUT_ID$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getKEY_SETTINGS_FRAGMENT_ARGS$annotations() {
        }

        public final String getTAG() {
            return StylusUsiPowerUI.TAG;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.stylus.StylusUsiPowerUI$refresh$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ StylusUsiPowerUI this$0;

        @Override // java.lang.Runnable
        public final void run() {
            StylusUsiPowerUI stylusUsiPowerUI = this.this$0;
            boolean z = !Float.isNaN(stylusUsiPowerUI.batteryCapacity) && stylusUsiPowerUI.batteryCapacity <= 0.16f;
            StylusUsiPowerUI stylusUsiPowerUI2 = this.this$0;
            if (!stylusUsiPowerUI2.suppressed && !StylusUsiPowerUI.access$hasConnectedBluetoothStylus(stylusUsiPowerUI2) && z) {
                StylusUsiPowerUI.access$showOrUpdateNotification(this.this$0);
                return;
            }
            StylusUsiPowerUI stylusUsiPowerUI3 = this.this$0;
            if (stylusUsiPowerUI3.suppressed || !z) {
                StylusUsiPowerUI.access$hideNotification(stylusUsiPowerUI3);
            }
            if (z) {
                return;
            }
            this.this$0.suppressed = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.stylus.StylusUsiPowerUI$updateBatteryState$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    public final class RunnableC16871 implements Runnable {
        public /* synthetic */ BatteryState $batteryState;
        public /* synthetic */ int $deviceId;
        public /* synthetic */ StylusUsiPowerUI this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.inputDeviceId = Integer.valueOf(this.$deviceId);
            if (this.$batteryState.getCapacity() != this.this$0.batteryCapacity && this.$batteryState.getCapacity() > 0.0f) {
                this.this$0.batteryCapacity = this.$batteryState.getCapacity();
                boolean z = Build.IS_DEBUGGABLE;
                Reflection.getOrCreateKotlinClass(StylusUsiPowerUI.class).getSimpleName();
                this.this$0.refresh();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.stylus.StylusUsiPowerUI$updateSuppression$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    public final class RunnableC16881 implements Runnable {
        public /* synthetic */ boolean $suppress;
        public /* synthetic */ StylusUsiPowerUI this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.suppressed == this.$suppress) {
                return;
            }
            boolean z = Build.IS_DEBUGGABLE;
            Reflection.getOrCreateKotlinClass(StylusUsiPowerUI.class).getSimpleName();
            StylusUsiPowerUI stylusUsiPowerUI = this.this$0;
            stylusUsiPowerUI.suppressed = this.$suppress;
            stylusUsiPowerUI.refresh();
        }
    }

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(StylusUsiPowerUI.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        TAG = simpleName;
        USI_NOTIFICATION_ID = R.string.stylus_battery_low_percentage;
    }

    public StylusUsiPowerUI(Context context, NotificationManagerCompat notificationManagerCompat, InputManager inputManager, Handler handler, UiEventLogger uiEventLogger) {
        this.context = context;
        this.notificationManager = notificationManagerCompat;
        this.inputManager = inputManager;
        this.handler = handler;
        this.uiEventLogger = uiEventLogger;
    }

    public static final boolean access$hasConnectedBluetoothStylus(StylusUsiPowerUI stylusUsiPowerUI) {
        return InputManagerKt.hasInputDevice(stylusUsiPowerUI.inputManager, new StylusUsiPowerUI$$ExternalSyntheticLambda0());
    }

    public static final void access$hideNotification(StylusUsiPowerUI stylusUsiPowerUI) {
        boolean z = Build.IS_DEBUGGABLE;
        Reflection.getOrCreateKotlinClass(StylusUsiPowerUI.class).getSimpleName();
        stylusUsiPowerUI.instanceId = null;
        NotificationManagerCompat notificationManagerCompat = stylusUsiPowerUI.notificationManager;
        notificationManagerCompat.mNotificationManager.cancel(null, USI_NOTIFICATION_ID);
    }

    public static final void access$showOrUpdateNotification(StylusUsiPowerUI stylusUsiPowerUI) {
        Notification notificationBuild = new NotificationCompat$Builder(stylusUsiPowerUI.context, NotificationChannels.BATTERY).setSmallIcon(R.drawable.ic_power_low).setDeleteIntent(PendingIntent.getBroadcast(stylusUsiPowerUI.context, 0, new Intent(ACTION_DISMISSED_LOW_BATTERY).setPackage(stylusUsiPowerUI.context.getPackageName()), 67108864)).setContentIntent(PendingIntent.getBroadcast(stylusUsiPowerUI.context, 0, new Intent(ACTION_CLICKED_LOW_BATTERY).setPackage(stylusUsiPowerUI.context.getPackageName()), 67108864)).setContentTitle(stylusUsiPowerUI.context.getString(R.string.stylus_battery_low_percentage, NumberFormat.getPercentInstance().format(Float.valueOf(stylusUsiPowerUI.batteryCapacity)))).setContentText(stylusUsiPowerUI.context.getString(R.string.stylus_battery_low_subtitle)).setPriority(0).setLocalOnly(true).setOnlyAlertOnce(true).setAutoCancel(true).build();
        boolean z = Build.IS_DEBUGGABLE;
        Reflection.getOrCreateKotlinClass(StylusUsiPowerUI.class).getSimpleName();
        stylusUsiPowerUI.logUiEvent(StylusUiEvent.STYLUS_LOW_BATTERY_NOTIFICATION_SHOWN);
        NotificationManagerCompat notificationManagerCompat = stylusUsiPowerUI.notificationManager;
        int i = USI_NOTIFICATION_ID;
        notificationManagerCompat.getClass();
        Bundle bundle = notificationBuild.extras;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            notificationManagerCompat.mNotificationManager.notify(null, i, notificationBuild);
            return;
        }
        String packageName = notificationManagerCompat.mContext.getPackageName();
        NotificationManagerCompat.NotifyTask notifyTask = new NotificationManagerCompat.NotifyTask();
        notifyTask.packageName = packageName;
        notifyTask.id = i;
        notifyTask.notif = notificationBuild;
        VarHandle.storeStoreFence();
        synchronized (NotificationManagerCompat.sLock) {
            try {
                if (NotificationManagerCompat.sSideChannelManager == null) {
                    NotificationManagerCompat.sSideChannelManager = new NotificationManagerCompat.SideChannelManager(notificationManagerCompat.mContext.getApplicationContext());
                }
                NotificationManagerCompat.sSideChannelManager.mHandler.obtainMessage(0, notifyTask).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
        notificationManagerCompat.mNotificationManager.cancel(null, i);
    }

    @VisibleForTesting
    public static /* synthetic */ void getInputDeviceId$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getInstanceIdSequence$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getReceiver$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    public final Integer getInputDeviceId() {
        return this.inputDeviceId;
    }

    @VisibleForTesting
    public final InstanceId getInstanceId() {
        InstanceId instanceIdNewInstanceId = this.instanceId;
        if (instanceIdNewInstanceId == null) {
            if (instanceIdNewInstanceId == null) {
                instanceIdNewInstanceId = this.instanceIdSequence.newInstanceId();
            }
            this.instanceId = instanceIdNewInstanceId;
        }
        return this.instanceId;
    }

    public final InstanceIdSequence getInstanceIdSequence() {
        return this.instanceIdSequence;
    }

    public final BroadcastReceiver getReceiver$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.receiver;
    }

    public final void init() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ACTION_DISMISSED_LOW_BATTERY);
        intentFilter.addAction(ACTION_CLICKED_LOW_BATTERY);
        this.context.registerReceiverAsUser(this.receiver, UserHandle.ALL, intentFilter, "android.permission.DEVICE_POWER", this.handler, 4);
    }

    public final void logUiEvent(StylusUiEvent stylusUiEvent) {
        this.uiEventLogger.logWithInstanceIdAndPosition(stylusUiEvent, ActivityManager.getCurrentUser(), this.context.getPackageName(), getInstanceId(), (int) (this.batteryCapacity * 100.0d));
    }

    public final void refresh() {
        Handler handler = this.handler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    public final void setInstanceIdSequence(InstanceIdSequence instanceIdSequence) {
        this.instanceIdSequence = instanceIdSequence;
    }

    public final void updateBatteryState(int i, BatteryState batteryState) {
        Handler handler = this.handler;
        RunnableC16871 runnableC16871 = new RunnableC16871();
        runnableC16871.this$0 = this;
        runnableC16871.$deviceId = i;
        runnableC16871.$batteryState = batteryState;
        VarHandle.storeStoreFence();
        handler.post(runnableC16871);
    }

    public final void updateSuppression(boolean z) {
        Handler handler = this.handler;
        RunnableC16881 runnableC16881 = new RunnableC16881();
        runnableC16881.this$0 = this;
        runnableC16881.$suppress = z;
        VarHandle.storeStoreFence();
        handler.post(runnableC16881);
    }
}
