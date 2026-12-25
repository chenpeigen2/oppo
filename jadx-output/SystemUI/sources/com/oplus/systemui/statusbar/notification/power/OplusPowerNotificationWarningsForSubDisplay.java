package com.oplus.systemui.statusbar.notification.power;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Display;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.HighTempSafetyObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPowerNotificationWarningsForSubDisplay {
    public static OplusPowerNotificationWarningsForSubDisplay mInstance;
    public final Handler mBackgroundHandler;
    public final Context mContext;
    public final AnonymousClass1 mDisplayListener;
    public final LowBatteryUiController mLowBatteryControlInstance;
    public final Display mSubdisplay;
    public Context mWindowContext;
    public int mCurrentSecondaryDisplayState = 0;
    public int mBatteryLevel = 0;
    public int mWarningLevel = 0;
    public boolean mPlugged = false;
    public final Handler mMainHandler = new Handler();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.power.OplusPowerNotificationWarningsForSubDisplay$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements DisplayManager.DisplayListener {
        public /* synthetic */ OplusPowerNotificationWarningsForSubDisplay this$0;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            LowBatteryDialog lowBatteryDialog;
            LowBatteryUiController lowBatteryUiController;
            LowBatteryDialog lowBatteryDialog2;
            int state = this.this$0.mSubdisplay.getState();
            if (this.this$0.mCurrentSecondaryDisplayState != state) {
                LogUtil.i(LogUtil.TAG_COMMON, "OplusPowerNotificationWarningsForSubDisplay", Fragment$5$$ExternalSyntheticOutline0.m(new StringBuilder("last aod state is: "), this.this$0.mCurrentSecondaryDisplayState, state, " new aod state is: "));
                if (OplusPowerNotificationWarningsForSubDisplay.isAodState(state) && !OplusPowerNotificationWarningsForSubDisplay.isAodState(this.this$0.mCurrentSecondaryDisplayState)) {
                    this.this$0.mLowBatteryControlInstance.dismissBatteryWarningOnSecondDisplay();
                }
                if (!OplusPowerNotificationWarningsForSubDisplay.isAodState(state) && OplusPowerNotificationWarningsForSubDisplay.isAodState(this.this$0.mCurrentSecondaryDisplayState) && (lowBatteryDialog = this.this$0.mLowBatteryControlInstance.mLowBatteryDialogOnMainDisplay) != null && lowBatteryDialog.isShowing()) {
                    this.this$0.mLowBatteryControlInstance.dismissBatteryWarningOnSecondDisplay();
                    OplusPowerNotificationWarningsForSubDisplay oplusPowerNotificationWarningsForSubDisplay = this.this$0;
                    this.this$0.mLowBatteryControlInstance.mLowBatteryDialogOnSecondDisplay = oplusPowerNotificationWarningsForSubDisplay.createBatteryLowDialogForSubDisplay(oplusPowerNotificationWarningsForSubDisplay.mWarningLevel, oplusPowerNotificationWarningsForSubDisplay.mBatteryLevel, oplusPowerNotificationWarningsForSubDisplay.mPlugged);
                    if (!HighTempSafetyObserver.getInstance().mHighTempSafetyState && (lowBatteryDialog2 = (lowBatteryUiController = this.this$0.mLowBatteryControlInstance).mLowBatteryDialogOnSecondDisplay) != null && !lowBatteryDialog2.isShowing()) {
                        lowBatteryUiController.mLowBatteryDialogOnSecondDisplay.show();
                    }
                }
                this.this$0.mCurrentSecondaryDisplayState = state;
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.power.OplusPowerNotificationWarningsForSubDisplay$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements DialogInterface.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusPowerNotificationWarningsForSubDisplay this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.mLowBatteryControlInstance.dismissAll();
                    break;
                case 1:
                    OplusPowerNotificationWarnings.getInstance().turnOnPowerSaveMode();
                    PowerUIStatistics.collectPowerSaveClickData(18, 1, this.this$0.mContext);
                    this.this$0.mLowBatteryControlInstance.dismissAll();
                    break;
                default:
                    PowerUIStatistics.collectPowerSaveClickData(18, 2, this.this$0.mContext);
                    this.this$0.mLowBatteryControlInstance.dismissAll();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.power.OplusPowerNotificationWarningsForSubDisplay$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            LowBatteryUiController.getInstance().dismissAll();
        }
    }

    public OplusPowerNotificationWarningsForSubDisplay(Context context) {
        this.mLowBatteryControlInstance = null;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayListener = anonymousClass1;
        this.mContext = context;
        this.mBackgroundHandler = new Handler((Looper) Dependency.sDependency.getDependencyInner(Dependency.BG_LOOPER));
        DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        this.mSubdisplay = displayManager.getDisplay(OplusSubDisplayUtils.Companion.getInstance(context).getSecondaryDisplayId());
        Handler handler = this.mBackgroundHandler;
        OplusPowerNotificationWarningsForSubDisplay$$ExternalSyntheticLambda0 oplusPowerNotificationWarningsForSubDisplay$$ExternalSyntheticLambda0 = new OplusPowerNotificationWarningsForSubDisplay$$ExternalSyntheticLambda0();
        oplusPowerNotificationWarningsForSubDisplay$$ExternalSyntheticLambda0.f$0 = this;
        oplusPowerNotificationWarningsForSubDisplay$$ExternalSyntheticLambda0.f$1 = displayManager;
        VarHandle.storeStoreFence();
        handler.post(oplusPowerNotificationWarningsForSubDisplay$$ExternalSyntheticLambda0);
        this.mLowBatteryControlInstance = LowBatteryUiController.getInstance();
    }

    public static boolean isAodState(int i) {
        return i == 3 || i == 4;
    }

    public final LowBatteryDialog createBatteryLowDialogForSubDisplay(int i, int i2, boolean z) {
        this.mBatteryLevel = i2;
        this.mPlugged = z;
        this.mWarningLevel = i;
        StringBuilder sb = new StringBuilder("createBatteryLowDialogForSubDisplay mBatteryLevel: ");
        sb.append(this.mBatteryLevel);
        sb.append("   mPlugged = ");
        sb.append(this.mPlugged);
        sb.append("  mWarningLevel :");
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mWarningLevel, LogUtil.TAG_COMMON, "OplusPowerNotificationWarningsForSubDisplay", sb);
        Context context = this.mContext;
        Context contextCreateWindowContext = context.createDisplayContext(((DisplayManager) context.getSystemService("display")).getDisplay(OplusSubDisplayUtils.Companion.getInstance(context).getSecondaryDisplayId())).createWindowContext(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT, null);
        Configuration configuration = new Configuration(contextCreateWindowContext.getResources().getConfiguration());
        configuration.densityDpi = 300;
        configuration.fontScale = 1.0f;
        this.mWindowContext = contextCreateWindowContext.createConfigurationContext(configuration);
        if (isAodState(this.mSubdisplay.getState())) {
            return null;
        }
        int i3 = 2;
        int i4 = 1;
        if (i == 2) {
            if (z) {
                LogUtil.i(LogUtil.TAG_COMMON, "OplusPowerNotificationWarningsForSubDisplay", "createBatteryLowDialogForSubDisplay: warnningLevel is 2, and plug is in. do nothing.");
                return null;
            }
            Log.i("OplusPowerNotificationWarningsForSubDisplay", "createCritcalLowDialogForSubDisplay : " + i2);
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(this.mWindowContext), R.style.COUIAlertDialog_Center);
            cOUIAlertDialogBuilder.setTitle((CharSequence) this.mContext.getString(R.string.critical_battery_warnning_charger_plug, Integer.valueOf(i2)));
            cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.button_confirm, (DialogInterface.OnClickListener) new AnonymousClass3());
            cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
            AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
            alertDialogCreate.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
            alertDialogCreate.getDelegate().setLocalNightMode(1);
            alertDialogCreate.getWindow().getAttributes().privateFlags |= 16;
            alertDialogCreate.setCancelable(false);
            return new LowBatteryDialog(alertDialogCreate, cOUIAlertDialogBuilder);
        }
        if (i != 20) {
            LogUtil.i(LogUtil.TAG, "OplusPowerNotificationWarningsForSubDisplay", "createBatteryLowDialogForSubDisplay: warnningLevel(" + i + ") is ivalid");
            return null;
        }
        if (FeatureOption.INSTANCE.isDisablePowerSave(this.mContext)) {
            LogUtil.i(LogUtil.TAG_COMMON, "OplusPowerNotificationWarningsForSubDisplay", "createBatteryLowDialogForSubDisplay: FEATURE_DISABLE_POWER_SAVE is true.");
            if (!z) {
                return createPlugChargerDialogforSubdisplay(i2);
            }
            LogUtil.i(LogUtil.TAG_COMMON, "OplusPowerNotificationWarningsForSubDisplay", "createBatteryLowDialogForSubDisplay: save power is on, and plug is in. do nothing.");
            return null;
        }
        if (!OplusPowerNotificationWarnings.getInstance().mIsSavePowerMode) {
            OplusPowerNotificationWarnings.getInstance().getClass();
            if (!AutoSaveModeSwitchObserver.Companion.getInstance().isAutoSaveModeOn || AutoSaveModeLevelObserver.Companion.getInstance().getAutoSaveModeLevel() != i2) {
                if (LogUtil.getNormalDebug()) {
                    MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i2, "createSavePowerDialogForSubDisplay: percent= ", LogUtil.TAG_COMMON, "OplusPowerNotificationWarningsForSubDisplay");
                }
                COUIAlertDialogBuilder cOUIAlertDialogBuilder2 = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(this.mWindowContext), R.style.COUIAlertDialog_Center_CustomAssignment);
                cOUIAlertDialogBuilder2.setTitle((CharSequence) this.mContext.getString(R.string.low_battery_warnning_power_save_title, Integer.valueOf(i2)));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(i4);
                anonymousClass2.this$0 = this;
                VarHandle.storeStoreFence();
                cOUIAlertDialogBuilder2.m8901setPositiveButton(R.string.startup_low_power_mode_new, (DialogInterface.OnClickListener) anonymousClass2);
                AnonymousClass2 anonymousClass22 = new AnonymousClass2(i3);
                anonymousClass22.this$0 = this;
                VarHandle.storeStoreFence();
                cOUIAlertDialogBuilder2.m8897setNegativeButton(R.string.button_cancel, (DialogInterface.OnClickListener) anonymousClass22);
                cOUIAlertDialogBuilder2.setBlurBackgroundDrawable(true);
                AlertDialog alertDialogCreate2 = cOUIAlertDialogBuilder2.create();
                alertDialogCreate2.getDelegate().setLocalNightMode(1);
                alertDialogCreate2.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
                alertDialogCreate2.getWindow().getAttributes().privateFlags |= 16;
                alertDialogCreate2.setCancelable(false);
                return new LowBatteryDialog(alertDialogCreate2, cOUIAlertDialogBuilder2);
            }
        }
        if (!z) {
            return createPlugChargerDialogforSubdisplay(i2);
        }
        LogUtil.i(LogUtil.TAG_COMMON, "OplusPowerNotificationWarningsForSubDisplay", "createBatteryLowDialogForSubDisplay: save power is on, and plug is in. do nothing.");
        return null;
    }

    public final LowBatteryDialog createPlugChargerDialogforSubdisplay(int i) {
        LogUtil.i(LogUtil.TAG_COMMON, "OplusPowerNotificationWarningsForSubDisplay", "createPlugChargerDialogForSubDisplay: percent= " + i);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(this.mWindowContext), R.style.COUIAlertDialog_Center);
        cOUIAlertDialogBuilder.setTitle((CharSequence) this.mContext.getString(R.string.low_battery_warnning_charger_plug, Integer.valueOf(i)));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.button_confirm, (DialogInterface.OnClickListener) anonymousClass2);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
        alertDialogCreate.getDelegate().setLocalNightMode(1);
        alertDialogCreate.getWindow().getAttributes().privateFlags |= 16;
        alertDialogCreate.setCancelable(false);
        return new LowBatteryDialog(alertDialogCreate, cOUIAlertDialogBuilder);
    }
}
