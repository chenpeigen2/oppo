package com.oplus.systemui.statusbar.notification.power;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.Settings;
import android.view.ContextThemeWrapper;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.android.systemui.util.NotificationChannels;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils;
import com.oplus.systemui.statusbar.notification.helper.LowBatteryWarningDelayHelper;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import com.oplus.view.OplusWindowAttributesManager;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.observer.HighTempSafetyObserver;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import com.oplusos.systemui.statusbar.StatusBarWindowStateControllerForSubDisplay;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPowerNotificationWarnings {
    public static Context sContext;
    public static volatile OplusPowerNotificationWarnings sInstance;
    public int mBatteryLowTitleId;
    public Notification.Action[] mDlgActions;
    public String mDlgNotificationContent;
    public PendingIntent mDlgNotificationContentIntnet;
    public String mDlgNotificationTitle;
    public final OplusPowerNotificationWarnings$$ExternalSyntheticLambda1 mHighTempSafetyListener;
    public AlertDialog mInvalidChargerDialog;
    public boolean mIsSavePowerMode;
    public LowBatteryDialog mLowBatteryDialog;
    public LowBatteryDialog mLowBatteryDialogForSubdisplay;
    public LowBatteryWarningDelayHelper mLowBatteryWarningDelayHelper;
    public final OplusPowerNotificationWarningsForSubDisplay mOplusPowerNotificationWarningsForSubDisplay;
    public int mChargeErrorDialogType = -1;
    public int mOldChargeVolStatus = 3;
    public boolean mOldChargeTimeout = false;
    public boolean mOldBatteryPlugged = false;
    public boolean mBatteryPlugged = false;
    public NotificationManager mNotificationManager = null;
    public AlertDialog mChargeErrorDialog = null;
    public int mOldBatteryVolStatus = 3;
    public int mEvent = 0;
    public int mPlugged = 0;
    public int mBatteryStatus = 1;
    public int mLastBatteryStatus = 1;
    public int mBatteryVolStatus = -1;
    public int mBatteryLevel = 0;
    public boolean mShowChargeTimeoutDialog = false;
    public boolean mLastBatteryConnect = false;
    public boolean mBatteryConnect = false;
    public boolean mBatteryLowTemperature = false;
    public boolean mLastBatteryLowTemperature = false;
    public boolean mBatteryConnectShow = false;
    public boolean mBatteryLowTmpShow = false;
    public boolean mBatteryOverTmpShow = false;
    public boolean mBatteryTimeout = false;
    public boolean mLastBatteryTimeout = false;
    public boolean mBatteryFull = false;
    public boolean mBatteryOverVol = false;
    public boolean mLastBatteryOverVol = false;
    public boolean mLastBatteryFull = false;
    public boolean mChargeOverVol = false;
    public boolean mLastChargeOverVol = false;
    public boolean mBatteryOverTemperature = false;
    public boolean mLastBatteryOverTemperature = false;
    public boolean mBatteryTimeoutShow = false;
    public boolean mBatteryFullShow = false;
    public boolean mBatteryOverCVShow = false;
    public boolean mShowChargerVoltageDialog = false;
    public boolean mShowBatteryVoltageDialog = false;
    public boolean mChargeTimeout = false;
    public final PowerManager mPowerManager = (PowerManager) sContext.getSystemService("power");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.power.OplusPowerNotificationWarnings$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements DialogInterface.OnClickListener {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        private final void onClick$com$oplus$systemui$statusbar$notification$power$OplusPowerNotificationWarnings$2(int i, DialogInterface dialogInterface) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            switch (this.$r8$classId) {
                case 0:
                    break;
                case 1:
                    LowBatteryUiController.getInstance().dismissAll();
                    break;
                default:
                    LowBatteryUiController.getInstance().dismissBatteryWarningOnSecondDisplay();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.power.OplusPowerNotificationWarnings$4, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass4 implements DialogInterface.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;
        public /* synthetic */ Context val$context;

        public /* synthetic */ AnonymousClass4(int i) {
            this.$r8$classId = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            switch (this.$r8$classId) {
                case 0:
                    ((OplusPowerNotificationWarnings) this.this$0).turnOnPowerSaveMode();
                    PowerUIStatistics.collectPowerSaveClickData(18, 1, this.val$context);
                    LowBatteryUiController.getInstance().dismissBatteryWarningOnSecondDisplay();
                    break;
                default:
                    try {
                        LowBatteryUiController.getInstance().dismissAll();
                        this.val$context.startActivityAsUser((Intent) this.this$0, UserHandle.CURRENT);
                    } catch (Exception e) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_COMMON, "Oplus_PowerUI.Notification", "createPlugChargerDialog: Exception " + e);
                        }
                    }
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_COMMON, "Oplus_PowerUI.Notification", "createPlugChargerDialog: startActivity power consumption");
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.power.OplusPowerNotificationWarnings$5, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass5 implements DialogInterface.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Context val$context;

        public /* synthetic */ AnonymousClass5(int i) {
            this.$r8$classId = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            switch (this.$r8$classId) {
                case 0:
                    PowerUIStatistics.collectPowerSaveClickData(18, 2, this.val$context);
                    LowBatteryUiController.getInstance().dismissBatteryWarningOnSecondDisplay();
                    break;
                case 1:
                    PowerUIStatistics.collectPowerSaveClickData(17, 2, this.val$context);
                    break;
                default:
                    Settings.System.putIntForUser(this.val$context.getContentResolver(), "super_powersave_launcher_enter", 1, 0);
                    Context context = this.val$context;
                    HashMap map = new HashMap();
                    map.put("user_action", String.valueOf(true));
                    OplusTrackProxyUtil.onCommon(context, "20082", "super_save_power_mode_action", map, 2);
                    PowerUIStatistics.collectPowerSaveClickData(17, 1, OplusPowerNotificationWarnings.sContext);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.power.OplusPowerNotificationWarnings$6, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass6 implements DialogInterface.OnDismissListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object val$context;

        public /* synthetic */ AnonymousClass6(int i) {
            this.$r8$classId = i;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            switch (this.$r8$classId) {
                case 0:
                    PowerUIStatistics.collectPowerSaveClickData(18, 3, (Context) this.val$context);
                    break;
                case 1:
                    PowerUIStatistics.collectPowerSaveClickData(17, 3, (Context) this.val$context);
                    break;
                default:
                    ((OplusPowerNotificationWarnings) this.val$context).mInvalidChargerDialog = null;
                    break;
            }
        }
    }

    public OplusPowerNotificationWarnings() {
        OplusPowerNotificationWarningsForSubDisplay oplusPowerNotificationWarningsForSubDisplay = null;
        this.mIsSavePowerMode = Settings.Global.getInt(sContext.getContentResolver(), CommonSettingsValueProxy.KEY_POWER_SAVING_MODE, 0) == 1;
        COUIThemeOverlay.getInstance().applyThemeOverlays(new ContextThemeWrapper(sContext, R.style.Theme_COUI_Green));
        OplusPowerNotificationWarnings$$ExternalSyntheticLambda1 oplusPowerNotificationWarnings$$ExternalSyntheticLambda1 = new OplusPowerNotificationWarnings$$ExternalSyntheticLambda1();
        oplusPowerNotificationWarnings$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        HighTempSafetyObserver.getInstance().addListener(oplusPowerNotificationWarnings$$ExternalSyntheticLambda1);
        Context context = sContext;
        synchronized (OplusPowerNotificationWarningsForSubDisplay.class) {
            try {
                if (OplusSubDisplayUtils.Companion.getInstance(context).getSupportSubDisplay()) {
                    if (OplusPowerNotificationWarningsForSubDisplay.mInstance == null) {
                        OplusPowerNotificationWarningsForSubDisplay.mInstance = new OplusPowerNotificationWarningsForSubDisplay(context);
                    }
                    oplusPowerNotificationWarningsForSubDisplay = OplusPowerNotificationWarningsForSubDisplay.mInstance;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mOplusPowerNotificationWarningsForSubDisplay = oplusPowerNotificationWarningsForSubDisplay;
    }

    public static OplusPowerNotificationWarnings getInstance(Context context) {
        sContext = context;
        if (sInstance == null) {
            synchronized (OplusPowerNotificationWarnings.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new OplusPowerNotificationWarnings();
                    }
                } finally {
                }
            }
        }
        if (sInstance != null) {
            OplusPowerNotificationWarnings oplusPowerNotificationWarnings = sInstance;
            Context context2 = sContext;
            if (oplusPowerNotificationWarnings.mLowBatteryWarningDelayHelper == null) {
                oplusPowerNotificationWarnings.mLowBatteryWarningDelayHelper = LowBatteryWarningDelayHelper.Companion.getInstance(context2);
            }
        }
        return sInstance;
    }

    public static boolean isCurrentFullscreen() {
        if (!CustomizeFeatureOption.sIsSupportMiniApp || !OplusSubDisplayUtils.Companion.getInstance(sContext).getSupportSubDisplay() || !DeviceStateController.getInstance().isFolding()) {
            return AppInfoUtil.getTopIsFullscreen();
        }
        int statusBarState = StatusBarWindowStateControllerForSubDisplay.Companion.getInstance(sContext).getStatusBarState();
        return statusBarState == 1 || statusBarState == 2;
    }

    public final void createNotification(String str, String str2, PendingIntent pendingIntent, Notification.Action[] actionArr, Context context, boolean z) {
        if (this.mNotificationManager == null) {
            this.mNotificationManager = (NotificationManager) context.getSystemService("notification");
        }
        if (SystemProperties.getBoolean(sContext.getString(R.string.prop_sys_eng_full_aging), false) || HighTempSafetyObserver.getInstance().mHighTempSafetyState) {
            return;
        }
        Context context2 = sContext;
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isSupportMiniCapsule() && Settings.System.getIntForUser(context2.getContentResolver(), "mini_capsule_switch", 1, -2) == 1 && Settings.System.getInt(context2.getContentResolver(), "mini_capsule_battery_switch", 1) == 1) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("createNotification:", str, LogUtil.TAG_COMMON, "Oplus_PowerUI.Notification");
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("force_show", true);
        bundle.putBoolean("force_simple_banner", z);
        Notification.Builder builderAddExtras = new Notification.Builder(context, "ALR").setSmallIcon(R.drawable.battery_full_notification).setContentIntent(pendingIntent).setContentTitle(str).setContentText(str2).setShowWhen(false).setAutoCancel(true).addExtras(bundle);
        if (actionArr != null) {
            for (Notification.Action action : actionArr) {
                builderAddExtras.addAction(action);
            }
        } else {
            Intent intent = new Intent("oplus.intent.action.CANCEL_NOTIFICAITON");
            intent.setPackage(sContext.getPackageName());
            builderAddExtras.addAction(new Notification.Action.Builder((Icon) null, context.getString(R.string.button_confirm), PendingIntent.getBroadcast(context, 0, intent, 335544320)).build());
        }
        NotificationManager notificationManager = this.mNotificationManager;
        UserHandle userHandle = UserHandle.ALL;
        notificationManager.cancelAsUser(null, 10007, userHandle);
        this.mNotificationManager.notifyAsUser(null, 10007, builderAddExtras.build(), userHandle);
    }

    public final LowBatteryDialog createPlugChargerDialog(int i, Context context) {
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "createPlugChargerDialog: percent= ", LogUtil.TAG_COMMON, "Oplus_PowerUI.Notification");
        }
        this.mBatteryLowTitleId = R.string.low_battery_warnning_charger_plug;
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(context), R.style.COUIAlertDialog_Center);
        cOUIAlertDialogBuilder.setTitle((CharSequence) context.getString(R.string.low_battery_warnning_charger_plug, Integer.valueOf(i)));
        cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.button_confirm, (DialogInterface.OnClickListener) new AnonymousClass2(2));
        Intent intentMakeRestartActivityTask = Intent.makeRestartActivityTask(new ComponentName("com.oplus.battery", "com.oplus.powermanager.fuelgaue.PowerConsumptionActivity"));
        intentMakeRestartActivityTask.removeCategory("android.intent.category.LAUNCHER");
        intentMakeRestartActivityTask.addFlags(335544320);
        intentMakeRestartActivityTask.putExtra(OplusKeyBoardUtils.SOURCE, "Dialog");
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(1);
        anonymousClass4.val$context = context;
        anonymousClass4.this$0 = intentMakeRestartActivityTask;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.m8897setNegativeButton(R.string.button_view_detail, (DialogInterface.OnClickListener) anonymousClass4);
        cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
        alertDialogCreate.getWindow().getAttributes().privateFlags |= 16;
        alertDialogCreate.setCancelable(false);
        this.mDlgNotificationTitle = context.getString(R.string.low_battery_warnning_super_power_save_notification_title, Integer.valueOf(i));
        this.mDlgNotificationContent = context.getString(R.string.low_battery_warnning_power_charge_notification_content);
        this.mDlgNotificationContentIntnet = PendingIntent.getActivity(context, 0, intentMakeRestartActivityTask, 335544320);
        this.mDlgActions = null;
        return new LowBatteryDialog(alertDialogCreate, cOUIAlertDialogBuilder);
    }

    public final void dismissChargeErrorWarring(int i) {
        int i2;
        if (this.mChargeErrorDialog != null && ((i2 = this.mChargeErrorDialogType) == i || -1 == i || i2 == -1)) {
            if (LogUtil.getNormalDebug()) {
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mChargeErrorDialogType, LogUtil.TAG_COMMON, "Oplus_PowerUI.Notification", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "dismissChargeErrorWarring type:", " mChargeErrorDialogType:"));
            }
            this.mChargeErrorDialog.dismiss();
            this.mChargeErrorDialog = null;
        }
        try {
            this.mNotificationManager.cancelAsUser(null, 10006, UserHandle.ALL);
        } catch (Exception unused) {
        }
        this.mChargeErrorDialogType = -1;
    }

    public final void dismissLowBatteryWarning() {
        LowBatteryDialog lowBatteryDialog = this.mLowBatteryDialog;
        if (lowBatteryDialog != null) {
            lowBatteryDialog.dismiss();
            this.mLowBatteryDialog = null;
        }
        LowBatteryUiController.getInstance().dismissBatteryWarningOnSecondDisplay();
        NotificationManager notificationManager = this.mNotificationManager;
        if (notificationManager != null) {
            notificationManager.cancelAsUser(null, 10007, UserHandle.ALL);
        }
        LowBatteryWarningDelayHelper lowBatteryWarningDelayHelper = this.mLowBatteryWarningDelayHelper;
        if (lowBatteryWarningDelayHelper == null || !lowBatteryWarningDelayHelper.getHoldLowBatteryWarning()) {
            return;
        }
        this.mLowBatteryWarningDelayHelper.setNeedShowDialog(false);
    }

    public void setBatteryLowDialogPowerLevel(int i) {
        OplusPowerNotificationWarningsForSubDisplay oplusPowerNotificationWarningsForSubDisplay = this.mOplusPowerNotificationWarningsForSubDisplay;
        if (oplusPowerNotificationWarningsForSubDisplay != null) {
            oplusPowerNotificationWarningsForSubDisplay.mBatteryLevel = i;
        }
        this.mBatteryLevel = i;
        LowBatteryDialog lowBatteryDialog = this.mLowBatteryDialog;
        if (lowBatteryDialog != null && lowBatteryDialog.isShowing()) {
            this.mLowBatteryDialog.getDialog().setTitle(sContext.getString(this.mBatteryLowTitleId, Integer.valueOf(i)));
        }
        LowBatteryDialog lowBatteryDialog2 = this.mLowBatteryDialogForSubdisplay;
        if (lowBatteryDialog2 == null || !lowBatteryDialog2.isShowing()) {
            return;
        }
        this.mLowBatteryDialogForSubdisplay.getDialog().setTitle(sContext.getString(this.mBatteryLowTitleId, Integer.valueOf(i)));
    }

    public void setBatteryStatus(int i) {
        this.mLastBatteryStatus = this.mBatteryStatus;
        this.mBatteryStatus = i;
    }

    public final void showChargeErrorDialog(int i) {
        int i2;
        int i3;
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "showChargeErrorDialog type = ", LogUtil.TAG_COMMON, "Oplus_PowerUI.Notification");
        }
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isChargingErrorNoAlert()) {
            int i4 = 0;
            if (!SystemProperties.getBoolean("sys.batterylow.hidetips", false) && !SystemProperties.getBoolean(sContext.getString(R.string.prop_sys_eng_full_aging), false)) {
                int i5 = R.string.battery_voltage_anomaly;
                switch (i) {
                    case 1:
                        i2 = R.string.charge_voltage_high;
                        break;
                    case 2:
                        i2 = R.string.battery_voltage_high;
                        break;
                    case 3:
                        i3 = R.string.battery_temp_low_noty;
                        i2 = i3;
                        i5 = R.string.battery_temp_anomaly;
                        break;
                    case 4:
                        i3 = R.string.battery_temp_high;
                        i2 = i3;
                        i5 = R.string.battery_temp_anomaly;
                        break;
                    case 5:
                        i5 = R.string.battery_contact_anomaly;
                        i2 = R.string.battery_contact_not_well;
                        break;
                    case 6:
                        i5 = R.string.oplus_charging_anomaly_title;
                        i2 = R.string.oplus_charging_anomaly_time_long;
                        break;
                    case 7:
                        i2 = R.string.oplus_charging_full_content;
                        i5 = R.string.oplus_charging_full_title;
                        break;
                    case 8:
                        i2 = R.string.oplus_charging_full_content_high;
                        i5 = R.string.oplus_charging_full_title;
                        break;
                    case 9:
                        i2 = R.string.oplus_charging_full_content_low;
                        i5 = R.string.oplus_charging_full_title;
                        break;
                    case 10:
                        i5 = R.string.non_orginal_charge_complete_title;
                        i2 = R.string.non_orginal_charge_complete_issue;
                        break;
                    default:
                        i5 = 0;
                        i2 = 0;
                        break;
                }
                this.mChargeErrorDialogType = i;
                if (i2 == 0) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_COMMON, "Oplus_PowerUI.Notification", "showChargeErrorDialogOrNotification content is null  return ");
                        return;
                    }
                    return;
                }
                if (i == 1 || i == 3 || i == 5 || i == 7) {
                    if (this.mNotificationManager == null) {
                        this.mNotificationManager = (NotificationManager) sContext.getSystemService("notification");
                    }
                    if (SystemProperties.getBoolean(sContext.getString(R.string.prop_sys_eng_full_aging), false)) {
                        return;
                    }
                    Notification.Builder autoCancel = new Notification.Builder(sContext, NotificationChannels.BATTERY).setSmallIcon(R.drawable.battery_full_notification).setContentTitle(sContext.getString(i5)).setContentText(sContext.getString(i2)).setShowWhen(true).setVisibility(1).setCategory("sys").setAutoCancel(true);
                    if (i == 7) {
                        Intent intentMakeRestartActivityTask = Intent.makeRestartActivityTask(new ComponentName("com.oplus.battery", "com.oplus.powermanager.fuelgaue.PowerConsumptionActivity"));
                        intentMakeRestartActivityTask.removeCategory("android.intent.category.LAUNCHER");
                        intentMakeRestartActivityTask.addFlags(335544320);
                        intentMakeRestartActivityTask.putExtra(OplusKeyBoardUtils.SOURCE, "Dialog");
                        autoCancel.setContentIntent(PendingIntent.getActivity(sContext, 0, intentMakeRestartActivityTask, 335544320));
                    }
                    this.mNotificationManager.notifyAsUser(null, 10006, autoCancel.build(), UserHandle.ALL);
                    return;
                }
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(sContext, R.style.COUIAlertDialog_Center);
                cOUIAlertDialogBuilder.setTitle(i2).m8901setPositiveButton(R.string.button_confirm, (DialogInterface.OnClickListener) new AnonymousClass2(i4));
                cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
                AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
                alertDialogCreate.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
                alertDialogCreate.getWindow().getAttributes().privateFlags |= 16;
                dismissChargeErrorWarring(-1);
                this.mChargeErrorDialog = alertDialogCreate;
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) sContext.getSystemService("power")).newWakeLock(805306394, "OplusPowerUI : dialog");
                wakeLockNewWakeLock.setReferenceCounted(false);
                wakeLockNewWakeLock.acquire();
                this.mChargeErrorDialog.setCancelable(false);
                Window window = this.mChargeErrorDialog.getWindow();
                window.getAttributes();
                OplusWindowAttributesManager.setIgnoreHomeMenuKeyState(window, 1);
                this.mChargeErrorDialog.show();
                cOUIAlertDialogBuilder.updateViewAfterShown();
                wakeLockNewWakeLock.release();
                return;
            }
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_COMMON, "Oplus_PowerUI.Notification", "showChargeErrorDialog isChargingErrorNoAlert  return ");
        }
    }

    public final void showInvalidChargerDialog(Context context) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_COMMON, "Oplus_PowerUI.Notification", "showing invalid charger dialog");
        }
        if (SystemProperties.getBoolean(context.getString(R.string.prop_sys_eng_full_aging), false)) {
            return;
        }
        dismissLowBatteryWarning();
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context, R.style.COUIAlertDialog_Center);
        cOUIAlertDialogBuilder.setCancelable(false);
        cOUIAlertDialogBuilder.setTitle(R.string.invalid_charger);
        cOUIAlertDialogBuilder.setIconAttribute(android.R.attr.alertDialogIcon);
        cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.button_confirm, (DialogInterface.OnClickListener) null);
        cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        AnonymousClass6 anonymousClass6 = new AnonymousClass6(2);
        anonymousClass6.val$context = this;
        VarHandle.storeStoreFence();
        alertDialogCreate.setOnDismissListener(anonymousClass6);
        alertDialogCreate.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
        alertDialogCreate.getWindow().getAttributes().privateFlags |= 16;
        OplusWindowAttributesManager.setIgnoreHomeMenuKeyState(alertDialogCreate.getWindow(), 1);
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isChargingErrorNoAlert()) {
            alertDialogCreate.show();
            cOUIAlertDialogBuilder.updateViewAfterShown();
        }
        this.mInvalidChargerDialog = alertDialogCreate;
    }

    public final void showLowBatteryDialog() {
        if (this.mLowBatteryDialog == null || HighTempSafetyObserver.getInstance().mHighTempSafetyState) {
            return;
        }
        this.mLowBatteryDialog.show();
        LowBatteryUiController lowBatteryUiController = LowBatteryUiController.getInstance();
        LowBatteryDialog lowBatteryDialog = lowBatteryUiController.mLowBatteryDialogOnSecondDisplay;
        if (lowBatteryDialog != null && !lowBatteryDialog.isShowing()) {
            lowBatteryUiController.mLowBatteryDialogOnSecondDisplay.show();
        }
        TextView textView = (TextView) this.mLowBatteryDialog.getDialog().findViewById(R.id.alertTitle);
        if (textView != null) {
            textView.setMaxLines(3);
        }
        TextView textView2 = (TextView) this.mLowBatteryDialog.getDialog().findViewById(android.R.id.message);
        if (textView2 != null) {
            textView2.setGravity(17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0392 A[LOOP:0: B:106:0x038a->B:108:0x0392, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0360  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean showLowBatteryWarning(int r28, boolean r29, int r30, boolean r31, com.oplus.systemui.statusbar.notification.power.OplusPowerUI.BatteryHandler r32) {
        /*
            Method dump skipped, instructions count: 1823
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.power.OplusPowerNotificationWarnings.showLowBatteryWarning(int, boolean, int, boolean, com.oplus.systemui.statusbar.notification.power.OplusPowerUI$BatteryHandler):boolean");
    }

    public final void turnOnPowerSaveMode() {
        if (this.mIsSavePowerMode) {
            return;
        }
        this.mPowerManager.setPowerSaveModeEnabled(true);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_COMMON, "Oplus_PowerUI.Notification", "turnOnPowerSaveMode: turn on Power Save Mode!");
        }
    }

    public static OplusPowerNotificationWarnings getInstance() {
        return sInstance;
    }
}
