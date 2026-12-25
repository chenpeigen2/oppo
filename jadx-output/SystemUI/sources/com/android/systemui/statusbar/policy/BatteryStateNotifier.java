package com.android.systemui.statusbar.policy;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BatteryStateNotifier implements BatteryController.BatteryStateChangeCallback {
    private final Context context;
    private final BatteryController controller;
    private final DelayableExecutor delayableExecutor;
    private final NotificationManager noMan;
    public boolean stateUnknown;

    public static Unit $r8$lambda$eJAtpdwlQ5YekrH0AopeJExED6E(BatteryStateNotifier batteryStateNotifier) {
        if (!batteryStateNotifier.stateUnknown) {
            batteryStateNotifier.noMan.cancel(666);
        }
        return Unit.INSTANCE;
    }

    public BatteryStateNotifier(BatteryController batteryController, NotificationManager notificationManager, DelayableExecutor delayableExecutor, Context context) {
        this.controller = batteryController;
        this.noMan = notificationManager;
        this.delayableExecutor = delayableExecutor;
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    public final BatteryController getController() {
        return this.controller;
    }

    public final DelayableExecutor getDelayableExecutor() {
        return this.delayableExecutor;
    }

    public final NotificationManager getNoMan() {
        return this.noMan;
    }

    public final boolean getStateUnknown() {
        return this.stateUnknown;
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryUnknownStateChanged(boolean z) {
        this.stateUnknown = z;
        if (z) {
            NotificationChannel notificationChannel = new NotificationChannel("battery_status", "Battery status", 3);
            this.noMan.createNotificationChannel(notificationChannel);
            this.noMan.notify("BatteryStateNotifier", 666, new Notification.Builder(this.context, notificationChannel.getId()).setAutoCancel(false).setContentTitle(this.context.getString(R.string.battery_state_unknown_notification_title)).setContentText(this.context.getString(R.string.battery_state_unknown_notification_text)).setSmallIcon(android.R.drawable.text_select_handle_middle_material).setContentIntent(PendingIntent.getActivity(this.context, 0, new Intent("android.intent.action.VIEW", Uri.parse(this.context.getString(R.string.config_batteryStateUnknownUrl))), 67108864)).setAutoCancel(true).setOngoing(true).build());
            return;
        }
        BatteryStateNotifier$$ExternalSyntheticLambda0 batteryStateNotifier$$ExternalSyntheticLambda0 = new BatteryStateNotifier$$ExternalSyntheticLambda0();
        batteryStateNotifier$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        DelayableExecutor delayableExecutor = this.delayableExecutor;
        BatteryStateNotifierKt$sam$java_lang_Runnable$0 batteryStateNotifierKt$sam$java_lang_Runnable$0 = new BatteryStateNotifierKt$sam$java_lang_Runnable$0();
        batteryStateNotifierKt$sam$java_lang_Runnable$0.function = batteryStateNotifier$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        delayableExecutor.executeDelayed(batteryStateNotifierKt$sam$java_lang_Runnable$0, 14400000L);
    }

    public final void setStateUnknown(boolean z) {
        this.stateUnknown = z;
    }

    public final void startListening() {
        ((BatteryControllerImpl) this.controller).addCallback(this);
    }
}
