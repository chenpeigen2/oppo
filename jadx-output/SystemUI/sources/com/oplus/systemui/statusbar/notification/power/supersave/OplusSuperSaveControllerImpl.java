package com.oplus.systemui.statusbar.notification.power.supersave;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.SystemProperties;
import android.telecom.TelecomManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.statusbar.notification.power.LowBatteryUiController;
import com.oplus.systemui.statusbar.notification.power.OplusPowerUISoundUtil;
import com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl;
import com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveCountDownTimer;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.receiver.AbstractReceiver;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.utils.Util;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSuperSaveControllerImpl implements OplusSuperSaveController, UserTracker.Callback, KeyguardStateController.Callback {
    private static final String ALLOW_LIST = "allow_list";
    private static final String GET_POWER_CONTROL_LIST = "getPowerControlList";
    private static final String TAG = "SuperSaveControllerImpl";
    public static final String UN_STANDARD_CHARGE = "CRG";
    private static final String VISERNEO_PACKGE = "com.smartviser.viserneo";
    public int batteryLevel;
    public int batteryStatus;
    public final int batteryValueMin;
    private AbstractReceiver broadcastDispatcher;
    private final Context context;
    private OplusSuperSaveCountDownDialog enterSuperSaveDialog;
    private OplusSuperSaveCountDownNotification enterSuperSaveNotification;
    private OplusSuperSaveCountDownTimer enterSuperSaveTimerTask;
    private final Lazy enterTimerTaskListener$delegate;
    private OplusSuperSaveCountDownDialog enteredSuperSaveDialog;
    private OplusSuperSaveEnteredNotification enteredSuperSaveNotification;
    private OplusSuperSaveDialog exitSuperSaveDialog;
    private OplusSuperSaveCountDownTimer exitSuperSaveTimerTask;
    private final Lazy exitTimerTaskListener$delegate;
    private final KeyguardStateController keyguardStateController;
    private final DeviceProvisionedController mDeviceProvisionedController;
    private final Lazy notificationManager$delegate;
    public int plugType;
    private final OplusPowerUISoundUtil powerUISoundUtil;
    private OplusSubDisplaySuperSaveCountDownDialog subDisplaySuperSaveCountDownDialog;
    public int superSaveFlag;
    private final OplusSuperSaveMode superSaveMode;
    public int telecomState;
    public static final Companion Companion = new Companion();
    private static final Uri URI_POWER_CONTROL = Uri.parse("content://com.oplus.powermanager");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class EnterTimerTaskListener implements OplusSuperSaveCountDownTimer.Listener {
        public EnterTimerTaskListener() {
        }

        @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveCountDownTimer.Listener
        public final void onTimerCancel() {
            OplusSuperSaveControllerImpl.this.enterSuperSaveTimerTask = null;
            OplusSuperSaveCountDownNotification oplusSuperSaveCountDownNotification = OplusSuperSaveControllerImpl.this.enterSuperSaveNotification;
            if (oplusSuperSaveCountDownNotification != null) {
                oplusSuperSaveCountDownNotification.hide();
            }
            OplusSuperSaveCountDownDialog oplusSuperSaveCountDownDialog = OplusSuperSaveControllerImpl.this.enterSuperSaveDialog;
            if (oplusSuperSaveCountDownDialog != null) {
                oplusSuperSaveCountDownDialog.hide();
            }
            OplusSubDisplaySuperSaveCountDownDialog oplusSubDisplaySuperSaveCountDownDialog = OplusSuperSaveControllerImpl.this.subDisplaySuperSaveCountDownDialog;
            if (oplusSubDisplaySuperSaveCountDownDialog != null) {
                oplusSubDisplaySuperSaveCountDownDialog.hide();
            }
            OplusSuperSaveEnteredNotification oplusSuperSaveEnteredNotification = OplusSuperSaveControllerImpl.this.enteredSuperSaveNotification;
            if (oplusSuperSaveEnteredNotification != null) {
                oplusSuperSaveEnteredNotification.hide();
            }
            OplusSuperSaveCountDownDialog oplusSuperSaveCountDownDialog2 = OplusSuperSaveControllerImpl.this.enteredSuperSaveDialog;
            if (oplusSuperSaveCountDownDialog2 != null) {
                oplusSuperSaveCountDownDialog2.hide();
            }
        }

        @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveCountDownTimer.Listener
        public final void onTimerChange(int i) throws Resources.NotFoundException {
            OplusSuperSaveCountDownDialog oplusSuperSaveCountDownDialog = OplusSuperSaveControllerImpl.this.enterSuperSaveDialog;
            if (oplusSuperSaveCountDownDialog != null && oplusSuperSaveCountDownDialog.isShowing()) {
                String quantityString = oplusSuperSaveCountDownDialog.getContext().getResources().getQuantityString(R.plurals.oplus_super_save_enter_unlock_des, i, Integer.valueOf(i));
                AlertDialog dialog = oplusSuperSaveCountDownDialog.getDialog();
                if (dialog != null) {
                    dialog.setMessage(quantityString);
                }
            }
            OplusSubDisplaySuperSaveCountDownDialog oplusSubDisplaySuperSaveCountDownDialog = OplusSuperSaveControllerImpl.this.subDisplaySuperSaveCountDownDialog;
            if (oplusSubDisplaySuperSaveCountDownDialog != null && oplusSubDisplaySuperSaveCountDownDialog.isShowing()) {
                oplusSubDisplaySuperSaveCountDownDialog.onTimerChange(i);
            }
            OplusSuperSaveCountDownNotification oplusSuperSaveCountDownNotification = OplusSuperSaveControllerImpl.this.enterSuperSaveNotification;
            if (oplusSuperSaveCountDownNotification != null) {
                oplusSuperSaveCountDownNotification.show(i);
            }
        }

        @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveCountDownTimer.Listener
        public final void onTimerStart() throws Resources.NotFoundException {
            boolean z = ((KeyguardStateControllerImpl) OplusSuperSaveControllerImpl.this.keyguardStateController).mShowing;
            OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl = OplusSuperSaveControllerImpl.this;
            if (z) {
                OplusSuperSaveControllerImpl.access$showEnterNotification(oplusSuperSaveControllerImpl);
                return;
            }
            if (oplusSuperSaveControllerImpl.telecomState == 0) {
                oplusSuperSaveControllerImpl.showEnterSuperSaveDialog(10);
                OplusSuperSaveControllerImpl.access$playPowerUISound(OplusSuperSaveControllerImpl.this);
            } else {
                OplusSuperSaveCountDownDialog oplusSuperSaveCountDownDialog = oplusSuperSaveControllerImpl.enteredSuperSaveDialog;
                if (oplusSuperSaveCountDownDialog != null) {
                    oplusSuperSaveCountDownDialog.hide();
                }
                OplusSuperSaveControllerImpl.access$playPowerUISound(OplusSuperSaveControllerImpl.this);
            }
        }

        @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveCountDownTimer.Listener
        public final void onTimerStop() throws Resources.NotFoundException {
            if (((KeyguardStateControllerImpl) OplusSuperSaveControllerImpl.this.keyguardStateController).mShowing) {
                OplusSuperSaveControllerImpl.access$showEnteredNotification(OplusSuperSaveControllerImpl.this);
            }
            OplusSuperSaveCountDownNotification oplusSuperSaveCountDownNotification = OplusSuperSaveControllerImpl.this.enterSuperSaveNotification;
            if (oplusSuperSaveCountDownNotification != null) {
                oplusSuperSaveCountDownNotification.hide();
            }
            OplusSuperSaveCountDownDialog oplusSuperSaveCountDownDialog = OplusSuperSaveControllerImpl.this.enterSuperSaveDialog;
            if (oplusSuperSaveCountDownDialog != null) {
                oplusSuperSaveCountDownDialog.hide();
            }
            OplusSubDisplaySuperSaveCountDownDialog oplusSubDisplaySuperSaveCountDownDialog = OplusSuperSaveControllerImpl.this.subDisplaySuperSaveCountDownDialog;
            if (oplusSubDisplaySuperSaveCountDownDialog != null) {
                oplusSubDisplaySuperSaveCountDownDialog.hide();
            }
            OplusSuperSaveControllerImpl.this.setSuperSaveState(1);
            OplusSuperSaveControllerImpl.this.enterSuperSaveTimerTask = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ExitTimerTaskListener implements OplusSuperSaveCountDownTimer.Listener {
        public ExitTimerTaskListener() {
        }

        @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveCountDownTimer.Listener
        public final void onTimerCancel() {
            OplusSuperSaveControllerImpl.this.exitSuperSaveTimerTask = null;
            OplusSuperSaveDialog oplusSuperSaveDialog = OplusSuperSaveControllerImpl.this.exitSuperSaveDialog;
            if (oplusSuperSaveDialog != null) {
                oplusSuperSaveDialog.hide();
            }
        }

        @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveCountDownTimer.Listener
        public final void onTimerChange(int i) {
        }

        @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveCountDownTimer.Listener
        public final void onTimerStart() {
            if (OplusSuperSaveControllerImpl.this.exitSuperSaveDialog == null) {
                OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl = OplusSuperSaveControllerImpl.this;
                Context context = oplusSuperSaveControllerImpl.context;
                final OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl2 = OplusSuperSaveControllerImpl.this;
                oplusSuperSaveControllerImpl.exitSuperSaveDialog = new OplusSuperSaveDialog(context, new OplusSuperSaveNoticeCallback() { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl$ExitTimerTaskListener$onTimerStart$1
                    @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveNoticeCallback
                    public final void onDismiss() {
                        LowBatteryUiController.getInstance().dismissAll();
                        oplusSuperSaveControllerImpl2.exitSuperSaveDialog = null;
                    }
                });
            }
            String string = OplusSuperSaveControllerImpl.this.context.getString(R.string.auto_quit_super_power_save_model_title);
            OplusSuperSaveDialog oplusSuperSaveDialog = OplusSuperSaveControllerImpl.this.exitSuperSaveDialog;
            if (oplusSuperSaveDialog != null) {
                oplusSuperSaveDialog.show(string, "");
            }
        }

        @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveCountDownTimer.Listener
        public final void onTimerStop() {
            OplusSuperSaveControllerImpl.this.setSuperSaveState(4);
            onTimerCancel();
        }
    }

    public static NotificationManager $r8$lambda$iHYiGv8SZ2NvWW3qhxU0VL_0_fg(OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl) {
        return (NotificationManager) oplusSuperSaveControllerImpl.context.getSystemService("notification");
    }

    public OplusSuperSaveControllerImpl(Context context, UserTracker userTracker, Executor executor, KeyguardStateController keyguardStateController, OplusPowerUISoundUtil oplusPowerUISoundUtil, DeviceProvisionedController deviceProvisionedController) {
        this.context = context;
        this.keyguardStateController = keyguardStateController;
        this.powerUISoundUtil = oplusPowerUISoundUtil;
        this.mDeviceProvisionedController = deviceProvisionedController;
        OplusSuperSaveControllerImpl$$ExternalSyntheticLambda0 oplusSuperSaveControllerImpl$$ExternalSyntheticLambda0 = new OplusSuperSaveControllerImpl$$ExternalSyntheticLambda0(0);
        oplusSuperSaveControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.notificationManager$delegate = LazyKt__LazyJVMKt.lazy(oplusSuperSaveControllerImpl$$ExternalSyntheticLambda0);
        this.superSaveMode = new OplusSuperSaveMode(context);
        OplusSuperSaveControllerImpl$$ExternalSyntheticLambda0 oplusSuperSaveControllerImpl$$ExternalSyntheticLambda02 = new OplusSuperSaveControllerImpl$$ExternalSyntheticLambda0(1);
        oplusSuperSaveControllerImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.exitTimerTaskListener$delegate = LazyKt__LazyJVMKt.lazy(oplusSuperSaveControllerImpl$$ExternalSyntheticLambda02);
        OplusSuperSaveControllerImpl$$ExternalSyntheticLambda0 oplusSuperSaveControllerImpl$$ExternalSyntheticLambda03 = new OplusSuperSaveControllerImpl$$ExternalSyntheticLambda0(2);
        oplusSuperSaveControllerImpl$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.enterTimerTaskListener$delegate = LazyKt__LazyJVMKt.lazy(oplusSuperSaveControllerImpl$$ExternalSyntheticLambda03);
        this.batteryLevel = 100;
        this.batteryStatus = 1;
        this.batteryValueMin = SystemProperties.getInt("persist.vendor.battery_value_min", 1);
        userTracker.addCallback(this, executor);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) this);
        getNotificationManager().createNotificationChannel(new NotificationChannel(UN_STANDARD_CHARGE, context.getString(R.string.non_standard_charging_notification_channel), 3));
        SuperPowerSaveSettingsObserver.Companion.getInstance().addListener(new IObserverListener() { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl$registerSuperPowerSaveListener$superPowerSaveListener$1
            @Override // com.oplusos.systemui.common.observer.IObserverListener
            public final void onChange(boolean z) {
                OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    OplusSuperSaveControllerImpl.Companion companion = OplusSuperSaveControllerImpl.Companion;
                    oplusSuperSaveControllerImpl.getClass();
                    Log.d("SystemUi--Common", KeyguardVFXController$$ExternalSyntheticOutline0.m("superPowerSaveListener isSuperSaveMode: ", oplusSuperSaveControllerImpl.getSuperSaveState(), " ,getSuperSaveState:", "SuperSaveControllerImpl-->", OplusSuperSaveControllerImpl.isSuperSaveMode()));
                }
                if (this.this$0.getSuperSaveState() == 1) {
                    this.this$0.getClass();
                    if (!OplusSuperSaveControllerImpl.isSuperSaveMode()) {
                        this.this$0.resetAutoSuperSaveAll();
                        this.this$0.setSuperSaveState(3);
                    }
                }
                if (this.this$0.getSuperSaveState() != 1) {
                    this.this$0.getClass();
                    if (OplusSuperSaveControllerImpl.isSuperSaveMode()) {
                        this.this$0.resetAutoSuperSaveAll();
                        this.this$0.setSuperSaveState(2);
                    }
                }
            }
        });
        SystemUIThreadUtil.runOnWorkThread(new Runnable() { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl.1
            @Override // java.lang.Runnable
            public final void run() {
                Object systemService = OplusSuperSaveControllerImpl.this.context.getSystemService("batterymanager");
                final BatteryManager batteryManager = systemService instanceof BatteryManager ? (BatteryManager) systemService : null;
                if (batteryManager != null) {
                    final OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl = OplusSuperSaveControllerImpl.this;
                    final int intProperty = batteryManager.getIntProperty(4);
                    int i = intProperty < 0 ? 0 : intProperty;
                    if (i > 100) {
                        i = 100;
                    }
                    oplusSuperSaveControllerImpl.batteryLevel = i;
                    oplusSuperSaveControllerImpl.superSaveFlag = oplusSuperSaveControllerImpl.superSaveMode.getAutoEnterSuperSavePowerModeFlag() ? 1 : 0;
                    SystemUIThreadUtil.runOnUiThread(new Runnable() { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl$1$1$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            LogUtil.i$default(LogUtil.TAG_COMMON, "SuperSaveControllerImpl", KeyguardLogger$$ExternalSyntheticOutline0.m("init initLevel ", intProperty, " ,isCharging ", batteryManager.isCharging()), null, 8);
                            OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl2 = oplusSuperSaveControllerImpl;
                            oplusSuperSaveControllerImpl2.autoEnterOrExitSuperSave(oplusSuperSaveControllerImpl2.batteryLevel, oplusSuperSaveControllerImpl2.plugType != 0, batteryManager.isCharging());
                        }
                    });
                }
            }
        });
    }

    public static final void access$playPowerUISound(OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl) {
        oplusSuperSaveControllerImpl.powerUISoundUtil.playPowerUISound(0);
    }

    public static final void access$showEnterNotification(final OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl) throws Resources.NotFoundException {
        if (oplusSuperSaveControllerImpl.enterSuperSaveNotification == null) {
            if (oplusSuperSaveControllerImpl.broadcastDispatcher == null) {
                oplusSuperSaveControllerImpl.broadcastDispatcher = new AbstractReceiver() { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl$registerPendIntentBroadcast$1
                    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
                    public String[] getActions() {
                        return new String[]{OplusSuperSaveCountDownNotification.OPLUS_SUPER_SAVE_ENTER_COUNT_DOWN_INTENT_DELETE};
                    }

                    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
                    public final void onReceive(Context context, Intent intent) {
                        if (OplusSuperSaveCountDownNotification.OPLUS_SUPER_SAVE_ENTER_COUNT_DOWN_INTENT_DELETE.equals(intent.getAction())) {
                            this.this$0.enterSuperSaveNotification = null;
                            OplusSuperSaveControllerImpl.access$unregisterPendIntentBroadcast(this.this$0);
                        }
                    }
                };
            }
            AbstractReceiver abstractReceiver = oplusSuperSaveControllerImpl.broadcastDispatcher;
            if (abstractReceiver != null) {
                abstractReceiver.register(oplusSuperSaveControllerImpl.context);
            }
            oplusSuperSaveControllerImpl.enterSuperSaveNotification = new OplusSuperSaveCountDownNotification(oplusSuperSaveControllerImpl.context, oplusSuperSaveControllerImpl.getNotificationManager(), new OplusSuperSaveNoticeCallback() { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl$showEnterNotification$1
                @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveNoticeCallback
                public final void onDismiss() {
                    OplusSuperSaveControllerImpl.access$unregisterPendIntentBroadcast(this.this$0);
                    this.this$0.enterSuperSaveNotification = null;
                }
            });
        }
        OplusSuperSaveCountDownNotification oplusSuperSaveCountDownNotification = oplusSuperSaveControllerImpl.enterSuperSaveNotification;
        if (oplusSuperSaveCountDownNotification != null) {
            oplusSuperSaveCountDownNotification.show(10);
        }
    }

    public static final void access$showEnteredNotification(final OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl) throws Resources.NotFoundException {
        if (oplusSuperSaveControllerImpl.enteredSuperSaveNotification == null) {
            oplusSuperSaveControllerImpl.enteredSuperSaveNotification = new OplusSuperSaveEnteredNotification(oplusSuperSaveControllerImpl.context, oplusSuperSaveControllerImpl.getNotificationManager(), new OplusSuperSaveNoticeCallback() { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl$showEnteredNotification$1
                @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveNoticeCallback
                public final void onDismiss() {
                    this.this$0.enteredSuperSaveNotification = null;
                }
            });
        }
        OplusSuperSaveEnteredNotification oplusSuperSaveEnteredNotification = oplusSuperSaveControllerImpl.enteredSuperSaveNotification;
        if (oplusSuperSaveEnteredNotification != null) {
            oplusSuperSaveEnteredNotification.show();
        }
    }

    public static final void access$startExitTimerTask(OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl) {
        if (oplusSuperSaveControllerImpl.exitSuperSaveTimerTask == null) {
            oplusSuperSaveControllerImpl.exitSuperSaveTimerTask = new OplusSuperSaveCountDownTimer();
        }
        OplusSuperSaveCountDownTimer oplusSuperSaveCountDownTimer = oplusSuperSaveControllerImpl.exitSuperSaveTimerTask;
        if (oplusSuperSaveCountDownTimer != null) {
            oplusSuperSaveCountDownTimer.addTimerListener(oplusSuperSaveControllerImpl.getExitTimerTaskListener());
        }
        OplusSuperSaveCountDownTimer oplusSuperSaveCountDownTimer2 = oplusSuperSaveControllerImpl.exitSuperSaveTimerTask;
        if (oplusSuperSaveCountDownTimer2 != null) {
            oplusSuperSaveCountDownTimer2.startTimer();
        }
    }

    public static final void access$unregisterPendIntentBroadcast(OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl) {
        AbstractReceiver abstractReceiver = oplusSuperSaveControllerImpl.broadcastDispatcher;
        if (abstractReceiver != null) {
            abstractReceiver.unregister(oplusSuperSaveControllerImpl.context);
        }
        oplusSuperSaveControllerImpl.broadcastDispatcher = null;
    }

    private final EnterTimerTaskListener getEnterTimerTaskListener() {
        return (EnterTimerTaskListener) this.enterTimerTaskListener$delegate.getValue();
    }

    private final ExitTimerTaskListener getExitTimerTaskListener() {
        return (ExitTimerTaskListener) this.exitTimerTaskListener$delegate.getValue();
    }

    private final NotificationManager getNotificationManager() {
        return (NotificationManager) this.notificationManager$delegate.getValue();
    }

    public static boolean isSuperSaveMode() {
        return SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState;
    }

    public final void autoEnterOrExitSuperSave(int i, boolean z, boolean z2) {
        OplusSuperSaveCountDownTimer oplusSuperSaveCountDownTimer;
        int i2;
        boolean normalDebug = LogUtil.getNormalDebug();
        int i3 = this.batteryValueMin;
        if (normalDebug && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            int i4 = this.batteryStatus;
            int superSaveState = getSuperSaveState();
            boolean zIsSuperSaveMode = isSuperSaveMode();
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("plugged = ", i4, " ,batteryStatus: ", "  ,batteryLevel: ", z);
            RectList$$ExternalSyntheticOutline0.m(i, i3, " ,batteryValueMin: ", " ,getSuperSaveState: ", sbM);
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(superSaveState, " ,isSuperSaveMode: ", " , isCharging: ", sbM, zIsSuperSaveMode);
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("SuperSaveControllerImpl-->", "SystemUi--Common", sbM, z2);
        }
        if (!isEnableSuperSaveNotice(this.context)) {
            resetAutoSuperSaveAll();
            return;
        }
        if (i > i3) {
            if (!isSuperSaveMode()) {
                resetAutoSuperSaveAll();
                if (getSuperSaveState() != 1) {
                    setSuperSaveState(0);
                    return;
                } else {
                    LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "exitSuperSave during enter superSave", null, 8);
                    setSuperSaveState(4);
                    return;
                }
            }
            OplusSuperSaveCountDownTimer oplusSuperSaveCountDownTimer2 = this.enterSuperSaveTimerTask;
            if (oplusSuperSaveCountDownTimer2 != null) {
                oplusSuperSaveCountDownTimer2.cancelTimer();
            }
            resetEnteredSuperSaveNotice();
            if (this.exitSuperSaveTimerTask == null && getSuperSaveState() == 1) {
                if (((KeyguardStateControllerImpl) this.keyguardStateController).mShowing) {
                    setSuperSaveState(4);
                    return;
                } else {
                    final String string = this.context.getString(R.string.super_power_save_top_activity);
                    SystemUIThreadUtil.runOnWorkThread(new Runnable() { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl$exitSuperSave$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str = string;
                            Context unused = this.context;
                            if (Util.isActivityAtTop(str)) {
                                LogUtil.i$default(LogUtil.TAG_COMMON, "SuperSaveControllerImpl", "exitSuperSave topActivity is launcher", null, 8);
                                this.setSuperSaveState(4);
                            } else {
                                final OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl = this;
                                SystemUIThreadUtil.runOnUiThread(new Runnable() { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl$exitSuperSave$1.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        OplusSuperSaveControllerImpl.access$startExitTimerTask(oplusSuperSaveControllerImpl);
                                    }
                                });
                            }
                        }
                    });
                    return;
                }
            }
            return;
        }
        OplusSuperSaveCountDownTimer oplusSuperSaveCountDownTimer3 = this.exitSuperSaveTimerTask;
        if (oplusSuperSaveCountDownTimer3 != null) {
            oplusSuperSaveCountDownTimer3.cancelTimer();
        }
        resetEnteredSuperSaveNotice();
        if ((z && ((i2 = this.batteryStatus) == 2 || i2 == 5)) || z2 || isSuperSaveMode() || getSuperSaveState() == 3 || (oplusSuperSaveCountDownTimer = this.enterSuperSaveTimerTask) != null) {
            return;
        }
        if (oplusSuperSaveCountDownTimer == null) {
            this.enterSuperSaveTimerTask = new OplusSuperSaveCountDownTimer();
        }
        OplusSuperSaveCountDownTimer oplusSuperSaveCountDownTimer4 = this.enterSuperSaveTimerTask;
        if (oplusSuperSaveCountDownTimer4 != null) {
            oplusSuperSaveCountDownTimer4.addTimerListener(getEnterTimerTaskListener());
        }
        OplusSuperSaveCountDownTimer oplusSuperSaveCountDownTimer5 = this.enterSuperSaveTimerTask;
        if (oplusSuperSaveCountDownTimer5 != null) {
            oplusSuperSaveCountDownTimer5.startTimer();
        }
    }

    public final int getSuperSaveState() {
        return this.superSaveFlag;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isEnableSuperSaveNotice(android.content.Context r10) {
        /*
            r9 = this;
            int r0 = com.android.systemui.oplusutils.OsBinderCacheUtils.getCurrentUserId()
            r1 = 8
            java.lang.String r2 = "SuperSaveControllerImpl"
            java.lang.String r3 = "Common"
            r4 = 0
            r5 = 0
            if (r0 == 0) goto L18
            java.lang.String r9 = "isEnableSuperSaveNotice is false as currentUserId="
            java.lang.String r9 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r0, r9)
            com.oplusos.systemui.common.util.LogUtil.i$default(r3, r2, r9, r4, r1)
            return r5
        L18:
            com.android.systemui.statusbar.policy.DeviceProvisionedController r0 = r9.mDeviceProvisionedController
            com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl r0 = (com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl) r0
            boolean r0 = r0.isCurrentUserSetup()
            if (r0 != 0) goto L2c
            java.lang.String r9 = "isEnableSuperSaveNotice is false as isCurrentUserSetup="
            java.lang.String r9 = com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r9, r0)
            com.oplusos.systemui.common.util.LogUtil.i$default(r3, r2, r9, r4, r1)
            return r5
        L2c:
            int r0 = r9.batteryLevel
            int r6 = r9.batteryValueMin
            if (r0 > r6) goto La1
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE     // Catch: java.lang.Throwable -> L7a
            r0.getClass()     // Catch: java.lang.Throwable -> L7a
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L7d
            android.content.ContentResolver r0 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L7a
            android.net.Uri r6 = com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl.URI_POWER_CONTROL     // Catch: java.lang.Throwable -> L7a
            android.content.ContentProviderClient r0 = r0.acquireUnstableContentProviderClient(r6)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L7d
            java.lang.String r6 = r6.getAuthority()     // Catch: java.lang.Throwable -> L6b
            if (r6 == 0) goto L6d
            java.lang.String r7 = "getPowerControlList"
            android.os.Bundle r8 = new android.os.Bundle     // Catch: java.lang.Throwable -> L6b
            r8.<init>()     // Catch: java.lang.Throwable -> L6b
            android.os.Bundle r6 = r0.call(r6, r7, r4, r8)     // Catch: java.lang.Throwable -> L6b
            if (r6 == 0) goto L6d
            java.lang.String r7 = "allow_list"
            java.util.ArrayList r6 = r6.getStringArrayList(r7)     // Catch: java.lang.Throwable -> L6b
            if (r6 == 0) goto L6d
            java.lang.String r7 = "com.smartviser.viserneo"
            boolean r6 = r6.contains(r7)     // Catch: java.lang.Throwable -> L6b
            goto L6e
        L6b:
            r6 = move-exception
            goto L74
        L6d:
            r6 = r5
        L6e:
            kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r4)     // Catch: java.lang.Throwable -> L72
            goto L7e
        L72:
            r0 = move-exception
            goto L85
        L74:
            throw r6     // Catch: java.lang.Throwable -> L75
        L75:
            r7 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r6)     // Catch: java.lang.Throwable -> L7a
            throw r7     // Catch: java.lang.Throwable -> L7a
        L7a:
            r0 = move-exception
            r6 = r5
            goto L85
        L7d:
            r6 = r5
        L7e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L72
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)     // Catch: java.lang.Throwable -> L72
            goto L8d
        L85:
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)
        L8d:
            java.lang.Throwable r0 = kotlin.Result.m10818exceptionOrNullimpl(r0)
            if (r0 == 0) goto La2
            java.lang.String r0 = r0.getMessage()
            java.lang.String r7 = "isEnableSuperSaveNotice: e "
            java.lang.String r0 = android.support.v4.content.FileProvider$$ExternalSyntheticOutline0.m(r7, r0)
            com.oplusos.systemui.common.util.LogUtil.e$default(r3, r2, r0, r4, r1)
            goto La2
        La1:
            r6 = r5
        La2:
            if (r6 == 0) goto Lb0
            int r9 = r9.batteryLevel
            java.lang.String r10 = "isEnableSuperSaveNotice is false as inFullPermissionForBackgroundOperations=true,batteryLevel="
            java.lang.String r9 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r9, r10)
            com.oplusos.systemui.common.util.LogUtil.i$default(r3, r2, r9, r4, r1)
            return r5
        Lb0:
            com.oplusos.systemui.common.feature.FeatureOption r9 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            boolean r0 = r9.isSuperPowerModeDisabled(r10)
            if (r0 == 0) goto Lbe
            java.lang.String r9 = "isEnableSuperSaveNotice is false as isSuperPowerModeDisabled=true"
            com.oplusos.systemui.common.util.LogUtil.i$default(r3, r2, r9, r4, r1)
            return r5
        Lbe:
            boolean r9 = r9.isDisablePowerSave(r10)
            if (r9 == 0) goto Lca
            java.lang.String r9 = "isEnableSuperSaveNotice is false as isDisablePowerSave = true"
            com.oplusos.systemui.common.util.LogUtil.i$default(r3, r2, r9, r4, r1)
            return r5
        Lca:
            r9 = 1
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl.isEnableSuperSaveNotice(android.content.Context):boolean");
    }

    public final boolean isSupportSuperSaveScene() {
        if (!CustomizeFeatureOption.sIsSupportMode || !isEnableSuperSaveNotice(this.context)) {
            return false;
        }
        boolean zIsSuperSaveMode = isSuperSaveMode();
        int i = this.batteryValueMin;
        if (zIsSuperSaveMode) {
            if (getSuperSaveState() != 1 || this.batteryLevel <= i) {
                return false;
            }
        } else if (this.batteryLevel > i) {
            return false;
        }
        return true;
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() throws Resources.NotFoundException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("isKeyguardShowing: ", "SuperSaveControllerImpl-->", "SystemUi--Common", ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing);
        }
        if (((KeyguardStateControllerImpl) this.keyguardStateController).mShowing) {
            return;
        }
        OplusSuperSaveCountDownTimer oplusSuperSaveCountDownTimer = this.enterSuperSaveTimerTask;
        if (oplusSuperSaveCountDownTimer != null && this.telecomState == 0 && this.enterSuperSaveDialog == null && this.subDisplaySuperSaveCountDownDialog == null) {
            showEnterSuperSaveDialog(oplusSuperSaveCountDownTimer.getCurrentTimeValue());
        }
        if (this.enteredSuperSaveNotification != null) {
            String string = this.context.getResources().getString(R.string.oplus_super_save_entered_unlock_title);
            String string2 = this.context.getString(R.string.oplus_super_save_entered_unlock_des);
            if (this.enteredSuperSaveDialog == null) {
                this.enteredSuperSaveDialog = new OplusSuperSaveCountDownDialog(this.context, new OplusSuperSaveNoticeCallback() { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl$showEnteredSuperSaveDialog$1
                    @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveNoticeCallback
                    public final void onDismiss() {
                        LowBatteryUiController.getInstance().dismissAll();
                        this.this$0.enteredSuperSaveDialog = null;
                    }
                });
            }
            OplusSuperSaveCountDownDialog oplusSuperSaveCountDownDialog = this.enteredSuperSaveDialog;
            if (oplusSuperSaveCountDownDialog != null) {
                oplusSuperSaveCountDownDialog.show(string, string2);
            }
            OplusSuperSaveEnteredNotification oplusSuperSaveEnteredNotification = this.enteredSuperSaveNotification;
            if (oplusSuperSaveEnteredNotification != null) {
                oplusSuperSaveEnteredNotification.hide();
            }
            LowBatteryUiController.getInstance().dismissAll();
        }
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
        super.onProfilesChanged(list);
    }

    @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveController
    public void onReceiverChange(Intent intent) {
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        if ("android.intent.action.BATTERY_CHANGED".equals(action)) {
            this.batteryLevel = intent.getIntExtra("level", 100);
            this.batteryStatus = intent.getIntExtra("status", 1);
            int intExtra = intent.getIntExtra("plugged", 0);
            this.plugType = intExtra;
            autoEnterOrExitSuperSave(this.batteryLevel, intExtra != 0, false);
            return;
        }
        if (!Intrinsics.areEqual(action, "android.intent.action.ACTION_POWER_CONNECTED") && !Intrinsics.areEqual(action, "android.intent.action.ACTION_POWER_DISCONNECTED")) {
            if (Intrinsics.areEqual(action, "android.intent.action.PHONE_STATE")) {
                SystemUIThreadUtil.runOnWorkThread(new Runnable() { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl$onPhoneStateChange$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        Object systemService = this.this$0.context.getSystemService("telecom");
                        TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
                        this.this$0.telecomState = telecomManager != null ? telecomManager.getCallState() : 0;
                    }
                });
            }
        } else if (Intrinsics.areEqual(action, "android.intent.action.ACTION_POWER_CONNECTED")) {
            OplusSuperSaveCountDownTimer oplusSuperSaveCountDownTimer = this.enterSuperSaveTimerTask;
            if (oplusSuperSaveCountDownTimer != null) {
                oplusSuperSaveCountDownTimer.cancelTimer();
            }
            resetEnteredSuperSaveNotice();
        }
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public void onUserChanged(int i, Context context) {
        super.onUserChanged(i, context);
        resetAutoSuperSaveAll();
        if (i == 0) {
            setSuperSaveState(0);
            autoEnterOrExitSuperSave(this.batteryLevel, this.plugType != 0, false);
        }
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
        super.onUserChanging(i, context);
    }

    public final void resetAutoSuperSaveAll() {
        OplusSuperSaveCountDownTimer oplusSuperSaveCountDownTimer = this.enterSuperSaveTimerTask;
        if (oplusSuperSaveCountDownTimer != null) {
            oplusSuperSaveCountDownTimer.cancelTimer();
        }
        OplusSuperSaveCountDownTimer oplusSuperSaveCountDownTimer2 = this.exitSuperSaveTimerTask;
        if (oplusSuperSaveCountDownTimer2 != null) {
            oplusSuperSaveCountDownTimer2.cancelTimer();
        }
        resetEnteredSuperSaveNotice();
    }

    public final void resetEnteredSuperSaveNotice() {
        OplusSuperSaveCountDownDialog oplusSuperSaveCountDownDialog = this.enteredSuperSaveDialog;
        if (oplusSuperSaveCountDownDialog != null) {
            oplusSuperSaveCountDownDialog.hide();
        }
        OplusSuperSaveEnteredNotification oplusSuperSaveEnteredNotification = this.enteredSuperSaveNotification;
        if (oplusSuperSaveEnteredNotification != null) {
            oplusSuperSaveEnteredNotification.hide();
        }
    }

    public final void setSuperSaveState(int i) {
        this.superSaveFlag = i;
        if (i == 1) {
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "setSuperSaveState enterSuperSaveMode", null, 8);
            this.superSaveMode.enterSuperSaveMode();
            return;
        }
        if (i == 2 || i == 3) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(i, "setSuperSaveState reset superSaveModleFlag state: ", " ", "SuperSaveControllerImpl-->", "SystemUi--Common");
            }
            this.superSaveMode.resetAutoEnterSupperSavePowerModeFlag();
            return;
        }
        if (i != 4) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "setSuperSaveState exitSuperSaveMode", null, 8);
        this.superSaveMode.exitSuperSaveMode();
    }

    public final void showEnterSuperSaveDialog(int i) throws Resources.NotFoundException {
        String string = this.context.getString(R.string.oplus_super_save_enter_unlock_title);
        String quantityString = this.context.getResources().getQuantityString(R.plurals.oplus_super_save_enter_unlock_des, i, Integer.valueOf(i));
        if (this.enterSuperSaveDialog == null) {
            this.enterSuperSaveDialog = new OplusSuperSaveCountDownDialog(this.context, new OplusSuperSaveNoticeCallback() { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl.showEnterSuperSaveDialog.1
                @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveNoticeCallback
                public final void onDismiss() {
                    LowBatteryUiController.getInstance().dismissAll();
                    OplusSuperSaveControllerImpl.this.enterSuperSaveDialog = null;
                }
            });
        }
        if (this.subDisplaySuperSaveCountDownDialog == null) {
            if (OplusSubDisplayUtils.Companion.getInstance(this.context).getSupportSubDisplay()) {
                this.subDisplaySuperSaveCountDownDialog = new OplusSubDisplaySuperSaveCountDownDialog(this.context, new OplusSuperSaveNoticeCallback() { // from class: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl.showEnterSuperSaveDialog.2
                    @Override // com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveNoticeCallback
                    public final void onDismiss() {
                        LowBatteryUiController.getInstance().dismissAll();
                        OplusSuperSaveControllerImpl.this.subDisplaySuperSaveCountDownDialog = null;
                    }
                });
            }
        }
        OplusSuperSaveCountDownDialog oplusSuperSaveCountDownDialog = this.enterSuperSaveDialog;
        if (oplusSuperSaveCountDownDialog != null) {
            oplusSuperSaveCountDownDialog.show(string, quantityString);
        }
        OplusSubDisplaySuperSaveCountDownDialog oplusSubDisplaySuperSaveCountDownDialog = this.subDisplaySuperSaveCountDownDialog;
        if (oplusSubDisplaySuperSaveCountDownDialog != null) {
            oplusSubDisplaySuperSaveCountDownDialog.show(i);
        }
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
        super.onUserChanging(i, context, runnable);
    }
}
