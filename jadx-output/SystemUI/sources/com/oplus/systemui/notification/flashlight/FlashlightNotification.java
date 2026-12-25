package com.oplus.systemui.notification.flashlight;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.UserHandle;
import android.widget.RemoteViews;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import com.heytap.accessory.bean.FlowControlConfig$$ExternalSyntheticOutline0;
import com.oplus.channel.client.data.Action;
import com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl;
import com.oplus.systemui.qs.observer.FlashlightTorchValueObserver;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.statusbar.notification.flashlight.seeding.FlashlightSeedling;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class FlashlightNotification implements CoreStartable, FlashlightController.FlashlightListener, StatusBarStateController.StateListener, NotifCollectionListener {
    public final Context mContext;
    public final FlashlightController mFlashlightControl;
    public final FlashlightSeedlingChecker mFlashlightSeedlingChecker;
    public final NotificationManager mNotificationManager;
    Lazy mOplusKeyguardDependencyEx;
    public final NotifPipeline mPipeline;
    public final StatusBarStateController mStatusBarStateController;
    public final AnonymousClass1 mFlashlightReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.notification.flashlight.FlashlightNotification.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !"com.android.systemui.ACTION_SWITCH_FLASHLIGHT".equals(intent.getAction())) {
                return;
            }
            if (!intent.getBooleanExtra("intent_extra_flashlight", false)) {
                FlashlightNotification.this.mFlashlightControl.setFlashlightFromUser(true);
                if (1 != FlashlightNotification.this.mCurrentState) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_COMMON, "FlashlightNotification", "onReceive: sendNotification --> click reOpen btn in notification and update it");
                    }
                    FlashlightNotification.this.sendNotification$1(true);
                }
                FlashlightHandler flashlightHandler = FlashlightNotification.this.mFlashlightHandler;
                if (flashlightHandler != null) {
                    flashlightHandler.removeMessages(0);
                    return;
                }
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_COMMON, "FlashlightNotification", "onReceive: sendNotification --> click close btn in notification and update it");
            }
            FlashlightNotification.this.sendNotification$1(false);
            FlashlightNotification flashlightNotification = FlashlightNotification.this;
            flashlightNotification.mIsDelayCancel = true;
            if (flashlightNotification.mFlashlightHandler != null) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_COMMON, "FlashlightNotification", "onReceive: will cancel notification after 3s because close light");
                }
                FlashlightNotification.this.mFlashlightHandler.sendEmptyMessageDelayed(0, 3000L);
            }
            FlashlightNotification.this.mFlashlightControl.setFlashlightFromUser(false);
        }
    };
    public boolean mIsFlashlightOpen = false;
    public boolean mIsDelayCancel = false;
    public boolean mIsNotificationShown = false;
    public int mCurrentState = -1;
    public OplusBlackScreenGestureControllExImpl mBlackScreenGestureExt = null;
    public boolean mIsNightLightEnabled = false;
    public final AnonymousClass2 mFlashlightTorchValueObserver = new FlashlightTorchValueObserver() { // from class: com.oplus.systemui.notification.flashlight.FlashlightNotification.2
        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            FlashlightNotification flashlightNotification = FlashlightNotification.this;
            if (((FlashlightControllerImpl) flashlightNotification.mFlashlightControl).mLevelAdjustSupport) {
                int torchValue = QsSettingsValueProxy.getTorchValue(flashlightNotification.mContext, 0);
                if (LogUtil.getNormalDebug()) {
                    MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(torchValue, "TorchValueChanged value= ", LogUtil.TAG_COMMON, "FlashlightNotification");
                }
                FlashlightNotification.this.getClass();
                if ((FeatureOption.isSupportMultiModeFlashLight || torchValue != 0) && torchValue != 1 && torchValue != 2 && torchValue != 3) {
                    FlashlightNotification.this.getClass();
                    if (!FeatureOption.isSupportMultiModeFlashLight || torchValue < 0 || torchValue > 11) {
                        return;
                    }
                }
                FlashlightNotification flashlightNotification2 = FlashlightNotification.this;
                FlashlightController flashlightController = flashlightNotification2.mFlashlightControl;
                if (((FlashlightControllerImpl) flashlightController).isEnabled()) {
                    if (FeatureOption.isSupportMultiModeFlashLight && torchValue >= 1 && torchValue <= 11) {
                        flashlightNotification2.sendNotification();
                    }
                    if (!FeatureOption.isSupportMultiModeFlashLight && flashlightController.getFlashlightLevel() > 2 && (torchValue == 2 || torchValue == 3)) {
                        flashlightNotification2.sendNotification();
                    }
                }
                FlashlightNotification.this.mFlashlightControl.setFlashlightTorchValue(torchValue);
            }
        }
    };
    public final FlashlightHandler mFlashlightHandler = new FlashlightHandler();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class FlashlightHandler extends Handler {
        public FlashlightHandler() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_COMMON, "FlashlightNotification", "cancel notification : form cancel msg");
                }
                FlashlightNotification.this.cancelNotification$2();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.notification.flashlight.FlashlightNotification$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.systemui.notification.flashlight.FlashlightNotification$2] */
    public FlashlightNotification(Context context, FlashlightController flashlightController, NotificationManager notificationManager, StatusBarStateController statusBarStateController, NotifPipeline notifPipeline, FlashlightSeedlingChecker flashlightSeedlingChecker) {
        this.mContext = context;
        this.mFlashlightControl = flashlightController;
        this.mNotificationManager = notificationManager;
        this.mStatusBarStateController = statusBarStateController;
        this.mPipeline = notifPipeline;
        this.mFlashlightSeedlingChecker = flashlightSeedlingChecker;
    }

    private String getThreeFlashlightTitle() {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (!FlavorOneFeatureOption.isThreeFlashSupport()) {
            return "";
        }
        boolean z = this.mIsNightLightEnabled;
        Context context = this.mContext;
        return z ? context.getString(R.string.oplus_color_temperature_night_light_text) : context.getString(R.string.notification_flashlight);
    }

    public final void cancelNotification$2() {
        NotificationManager notificationManager;
        if (this.mIsNotificationShown && (notificationManager = this.mNotificationManager) != null) {
            UserHandle userHandle = UserHandle.ALL;
            notificationManager.cancelAsUser(null, 10011, userHandle);
            this.mNotificationManager.cancelAsUser(null, 10012, userHandle);
            this.mIsNotificationShown = false;
            this.mIsDelayCancel = false;
        }
    }

    public final Notification.Builder getNotificationBuilder(boolean z) {
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("initRemoteViews: ", LogUtil.TAG_COMMON, "FlashlightNotification", z);
        }
        RemoteViews remoteViews = new RemoteViews(this.mContext.getPackageName(), R.layout.layout_flashlight_notification);
        Context context = this.mContext;
        String string = z ? context.getString(R.string.notification_flashlight_hasopen) : context.getString(R.string.notification_flashlight_hasclose);
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isThreeFlashSupport() && this.mIsNightLightEnabled) {
            string = this.mContext.getString(R.string.oplus_color_temperature_night_light_enabled_notification_text);
        }
        remoteViews.setTextViewText(R.id.content, string);
        remoteViews.setContentDescription(R.id.tv_switch, string);
        remoteViews.setImageViewResource(R.id.tv_switch, z ? R.drawable.status_bar_qs_flashlight_open : R.drawable.status_bar_qs_flashlight_close);
        if (FlavorOneFeatureOption.isThreeFlashSupport() && this.mIsNightLightEnabled) {
            remoteViews.setImageViewResource(R.id.tv_switch, R.drawable.oplus_night_light_notification_switch);
        }
        Intent intent = new Intent("com.android.systemui.ACTION_SWITCH_FLASHLIGHT");
        intent.putExtra("intent_extra_flashlight", z);
        remoteViews.setOnClickPendingIntent(R.id.tv_switch, PendingIntent.getBroadcastAsUser(this.mContext, 0, intent, 201326592, UserHandle.CURRENT));
        Context context2 = this.mContext;
        String string2 = z ? context2.getString(R.string.notification_flashlight_hasopen) : context2.getString(R.string.notification_flashlight_hasclose);
        String string3 = this.mContext.getString(R.string.notification_flashlight);
        if (FlavorOneFeatureOption.isThreeFlashSupport() && this.mIsNightLightEnabled) {
            string2 = this.mContext.getString(R.string.oplus_color_temperature_night_light_enabled_notification_text);
            string3 = this.mContext.getString(R.string.oplus_color_temperature_night_light_text);
        }
        String str = string3;
        Bundle bundle = new Bundle();
        bundle.putString("seedling_event", "flashlightEvent");
        bundle.putBoolean(FlashlightSeedling.KEY_FLASHLIGHT_STATE, z);
        bundle.putString("SYSUI_HIGH_KEY", "SYSUI_HIGH_ENABLE");
        String string4 = this.mContext.getString(R.string.notification_flashlight);
        if (FlavorOneFeatureOption.isThreeFlashSupport()) {
            boolean z2 = this.mIsNightLightEnabled;
            Context context3 = this.mContext;
            if (z2) {
                string4 = context3.getString(R.string.oplus_color_temperature_night_light_text);
                bundle.putString(FlashlightSeedling.KEY_FLASHLIGHT_TITLE, this.mContext.getString(R.string.oplus_color_temperature_night_light_text));
            } else {
                bundle.putString(FlashlightSeedling.KEY_FLASHLIGHT_TITLE, context3.getString(R.string.notification_flashlight));
            }
        }
        bundle.putString("android.substName", string4);
        return getNotificationBuilder(str, string2, remoteViews, true, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEntryInit(com.android.systemui.statusbar.notification.collection.NotificationEntry r8) {
        /*
            r7 = this;
            android.service.notification.StatusBarNotification r7 = r8.getSbn()
            if (r7 == 0) goto L93
            java.lang.String r0 = "com.android.systemui"
            java.lang.String r1 = r7.getPackageName()
            boolean r0 = r0.equals(r1)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L2b
            java.lang.String r0 = r7.getPackageName()
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L20
            r0 = r2
            goto L26
        L20:
            java.lang.String r3 = "android"
            boolean r0 = r3.equals(r0)
        L26:
            if (r0 == 0) goto L29
            goto L2b
        L29:
            r0 = r2
            goto L2c
        L2b:
            r0 = r1
        L2c:
            android.app.Notification r3 = r7.getNotification()
            android.os.Bundle r3 = r3.extras
            java.lang.String r4 = "SYSUI_HIGH_KEY"
            java.lang.String r5 = "SYSUI_HIGH_DISABLE"
            java.lang.String r3 = r3.getString(r4, r5)
            java.lang.String r4 = "SYSUI_HIGH_ENABLE"
            boolean r3 = r3.equals(r4)
            int r4 = r7.getUid()
            int r5 = android.os.UserHandle.getAppId(r4)
            r6 = 1000(0x3e8, float:1.401E-42)
            if (r5 == r6) goto L58
            r6 = 1001(0x3e9, float:1.403E-42)
            if (r5 == r6) goto L58
            if (r4 != 0) goto L53
            goto L58
        L53:
            if (r0 == 0) goto L56
            goto L58
        L56:
            r0 = r2
            goto L59
        L58:
            r0 = r1
        L59:
            boolean r4 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r4 == 0) goto L81
            java.lang.String r4 = "isSystemNotification: "
            java.lang.String r5 = "---pkgName : "
            java.lang.StringBuilder r4 = androidx.slice.widget.RowView$$ExternalSyntheticOutline0.m(r4, r5, r0)
            java.lang.String r7 = r7.getPackageName()
            r4.append(r7)
            java.lang.String r7 = "---enable : "
            r4.append(r7)
            r4.append(r3)
            java.lang.String r7 = r4.toString()
            java.lang.String r4 = "Notification"
            java.lang.String r5 = "OpNotificationUtils"
            com.oplusos.systemui.common.util.LogUtil.d(r4, r5, r7)
        L81:
            com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx r7 = r8.getEx()
            if (r0 == 0) goto L8a
            if (r3 == 0) goto L8a
            goto L8b
        L8a:
            r1 = r2
        L8b:
            r7.setSysUIHighPriority(r1)
            r7 = 17
            r8.setBucket(r7)
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.flashlight.FlashlightNotification.onEntryInit(com.android.systemui.statusbar.notification.collection.NotificationEntry):void");
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightAvailabilityChanged(boolean z) {
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("onFlashlightAvailabilityChanged: ", LogUtil.TAG_COMMON, "FlashlightNotification", z);
        }
        if (z) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_COMMON, "FlashlightNotification", "cancel notification : not available");
        }
        this.mFlashlightSeedlingChecker.triggerFlashlightSeedling(false, getThreeFlashlightTitle());
        cancelNotification$2();
        this.mFlashlightControl.setFlashlight(false);
        FlashlightHandler flashlightHandler = this.mFlashlightHandler;
        if (flashlightHandler != null) {
            flashlightHandler.removeMessages(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e9  */
    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFlashlightChanged(boolean r10) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.flashlight.FlashlightNotification.onFlashlightChanged(boolean):void");
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightError() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_COMMON, "FlashlightNotification", "Error:onFlashlightError");
        }
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onNightLightStateChanged(boolean z) {
        if (this.mIsNightLightEnabled != z) {
            this.mIsNightLightEnabled = z;
            if (LogUtil.getNormalDebug()) {
                ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_QS, "FlashlightNotification", RowView$$ExternalSyntheticOutline0.m("onNightLightStateChanged:", " flashlight enabled:", z), this.mIsFlashlightOpen);
            }
            if (z || !this.mIsFlashlightOpen) {
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "FlashlightNotification", "nightlight is disabled, refresh flashlight text.");
            }
            sendNotification$1(this.mIsFlashlightOpen);
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "newState: ", LogUtil.TAG_COMMON, "FlashlightNotification");
        }
        this.mCurrentState = i;
    }

    public final void sendNotification(Notification.Builder builder, Notification.Builder builder2, int i) {
        NotificationChannel notificationChannel = new NotificationChannel("FLA", this.mContext.getString(R.string.notification_flashlight), 3);
        notificationChannel.setSound(null, null);
        notificationChannel.enableVibration(false);
        notificationChannel.enableLights(false);
        this.mNotificationManager.createNotificationChannel(notificationChannel);
        builder.setPublicVersion(builder2.build());
        this.mNotificationManager.notifyAsUser(null, i, builder.build(), UserHandle.ALL);
        this.mIsNotificationShown = true;
    }

    public final void sendNotification$1(boolean z) {
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("sendNotification: ", LogUtil.TAG_COMMON, "FlashlightNotification", z);
        }
        sendNotification(getNotificationBuilder(z), getNotificationBuilder(z), 10011);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_COMMON, "FlashlightNotification", Action.LIFE_CIRCLE_VALUE_START);
        }
        this.mStatusBarStateController.addCallback(this);
        FlashlightController flashlightController = this.mFlashlightControl;
        if (flashlightController != null) {
            ((FlashlightControllerImpl) flashlightController).addCallback(this);
        }
        ((BroadcastDispatcher) DependencyEx.sDependency.getDependency(BroadcastDispatcher.class)).registerReceiver(this.mFlashlightReceiver, new IntentFilter("com.android.systemui.ACTION_SWITCH_FLASHLIGHT"), null, UserHandle.ALL, 2, "com.android.systemui.permission.SELF");
        this.mPipeline.addCollectionListener(this);
        this.mNotificationManager.cancel(10011);
        this.mNotificationManager.cancel(10012);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_COMMON, "FlashlightNotification", "setTorchValueObserver()");
        }
        registerForUserSwitch(this.mContext, -1, false);
        SuperPowerSaveSettingsObserver superPowerSaveSettingsObserver = SuperPowerSaveSettingsObserver.getInstance();
        FlashlightNotification$$ExternalSyntheticLambda0 flashlightNotification$$ExternalSyntheticLambda0 = new FlashlightNotification$$ExternalSyntheticLambda0();
        flashlightNotification$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        superPowerSaveSettingsObserver.addListener(flashlightNotification$$ExternalSyntheticLambda0);
    }

    public final void sendNotification() {
        String string = this.mContext.getString(R.string.qs_flashlight_decrease_brightness);
        String string2 = this.mContext.getString(R.string.qs_flashlight_decrease_brightness_for_high_temperature);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_COMMON, "FlashlightNotification", CursorUtil$$ExternalSyntheticOutline0.m("sendNotification: title=", string, " content=", string2));
        }
        sendNotification(getNotificationBuilder(string, string2), getNotificationBuilder(string, string2), 10012);
    }

    public final Notification.Builder getNotificationBuilder(String str, String str2) {
        Bundle bundleM = FlowControlConfig$$ExternalSyntheticOutline0.m("SYSUI_HIGH_KEY", "SYSUI_HIGH_ENABLE");
        String string = this.mContext.getString(R.string.notification_flashlight);
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isThreeFlashSupport() && this.mIsNightLightEnabled) {
            string = this.mContext.getString(R.string.oplus_color_temperature_night_light_text);
        }
        bundleM.putString("android.substName", string);
        return getNotificationBuilder(str, str2, null, false, bundleM);
    }

    public final Notification.Builder getNotificationBuilder(String str, String str2, RemoteViews remoteViews, boolean z, Bundle bundle) {
        bundle.putBoolean("isFluidDevice", FeatureOption.isFluidDevice());
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isThreeFlashSupport() && this.mIsNightLightEnabled) {
            return new Notification.Builder(this.mContext, "FLA").setCustomContentView(remoteViews).setCustomBigContentView(remoteViews).setSmallIcon(R.drawable.oplus_night_light_notification_icon).setContentTitle(str).setOngoing(z).setVisibility(1).setGroup(this.mContext.getString(R.string.notification_flashlight)).setOnlyAlertOnce(true).setExtras(bundle).setContentText(str2);
        }
        return new Notification.Builder(this.mContext, "FLA").setCustomContentView(remoteViews).setCustomBigContentView(remoteViews).setSmallIcon(R.drawable.notification_flashlight).setContentTitle(str).setOngoing(z).setVisibility(1).setGroup(this.mContext.getString(R.string.notification_flashlight)).setOnlyAlertOnce(true).setExtras(bundle).setContentText(str2);
    }
}
