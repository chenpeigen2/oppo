package com.android.systemui.globalactions;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.view.Window;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.plugins.GlobalActions;
import com.android.systemui.scrim.ScrimDrawable;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shutdown.GlobalActionsDialogEx;
import com.android.systemui.shutdown.GlobalActionsDialogSubDisplayEx;
import com.android.systemui.shutdown.ShutDownDependencyEx;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.systemui.common.feature.FeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class GlobalActionsImpl implements GlobalActions, CommandQueue.Callbacks {
    public GlobalActionsDialogEx globalActionsDialog;
    public GlobalActionsDialogSubDisplayEx globalActionsDialogSubDisplay;
    public final CommandQueue mCommandQueue;
    public final Context mContext;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public boolean mDisabled;
    public final KeyguardStateController mKeyguardStateController;
    public final ShadeController mShadeController;
    public final ShutdownUi mShutdownUi;

    public GlobalActionsImpl(Context context, CommandQueue commandQueue, GlobalActionsDialogLite globalActionsDialogLite, KeyguardStateController keyguardStateController, DeviceProvisionedController deviceProvisionedController, ShadeController shadeController, ShutdownUi shutdownUi) {
        this.mContext = context;
        this.mKeyguardStateController = keyguardStateController;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mCommandQueue = commandQueue;
        commandQueue.addCallback((CommandQueue.Callbacks) this);
        this.mShutdownUi = shutdownUi;
        this.mShadeController = shadeController;
    }

    private GlobalActionsDialogEx getGlobalActionsDialogEx() {
        if (this.globalActionsDialog == null) {
            this.globalActionsDialog = ((ShutDownDependencyEx) DependencyEx.sDependency.getDependency(ShutDownDependencyEx.class)).getGlobalActionsDialog();
        }
        return this.globalActionsDialog;
    }

    private GlobalActionsDialogSubDisplayEx getGlobalActionsDialogSubDisplayEx() {
        if (this.globalActionsDialogSubDisplay == null) {
            this.globalActionsDialogSubDisplay = ((ShutDownDependencyEx) DependencyEx.sDependency.getDependency(ShutDownDependencyEx.class)).getGlobalActionsDialogSubDisplay();
        }
        return this.globalActionsDialogSubDisplay;
    }

    @Override // com.android.systemui.plugins.GlobalActions
    public final void destroy() {
        this.mCommandQueue.removeCallback((CommandQueue.Callbacks) this);
        getGlobalActionsDialogEx().destroy();
        getGlobalActionsDialogSubDisplayEx().destroy();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
        boolean z2 = (i3 & 8) != 0;
        if (i != this.mContext.getDisplayId() || z2 == this.mDisabled) {
            return;
        }
        this.mDisabled = z2;
        if (z2) {
            getGlobalActionsDialogEx().dismissDialog();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }

    @Override // com.android.systemui.plugins.GlobalActions
    public final void showGlobalActions(GlobalActions.GlobalActionsManager globalActionsManager) {
        if (this.mDisabled) {
            return;
        }
        getGlobalActionsDialogEx().showDialog(((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing, ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).isDeviceProvisioned());
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice() && FeatureOption.isFoldRemapDisabled()) {
            getGlobalActionsDialogSubDisplayEx().showDialog();
        }
    }

    @Override // com.android.systemui.plugins.GlobalActions
    public final void showOrHideGlobalActions(GlobalActions.GlobalActionsManager globalActionsManager) {
        if (this.mDisabled) {
            return;
        }
        getGlobalActionsDialogEx().showOrHideDialog(((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing, ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).isDeviceProvisioned());
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice() && FeatureOption.isFoldRemapDisabled()) {
            getGlobalActionsDialogSubDisplayEx().showDialog();
        }
    }

    @Override // com.android.systemui.plugins.GlobalActions
    public final void showShutdownUi(boolean z, String str) throws Resources.NotFoundException {
        ShutdownUi shutdownUi = this.mShutdownUi;
        shutdownUi.getClass();
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().notifyShutdown(shutdownUi.mContext);
        ScrimDrawable scrimDrawable = new ScrimDrawable();
        Dialog dialog = new Dialog(shutdownUi.mContext, R.style.Theme_SystemUI_Dialog_GlobalActions);
        scrimDrawable.setAlpha((int) (shutdownUi.mContext.getResources().getFloat(R.dimen.shutdown_scrim_behind_alpha) * 255.0f));
        Window window = dialog.getWindow();
        window.requestFeature(1);
        window.getAttributes().systemUiVisibility |= 1792;
        window.getDecorView();
        window.getAttributes().width = -1;
        window.getAttributes().height = -1;
        window.getAttributes().layoutInDisplayCutoutMode = 3;
        window.setType(2020);
        window.getAttributes().setFitInsetsTypes(0);
        window.clearFlags(2);
        window.addFlags(17629472);
        window.setBackgroundDrawable(scrimDrawable);
        window.setWindowAnimations(R.style.Animation_ShutdownUi);
        dialog.setContentView(shutdownUi.getShutdownDialogContent(z));
        dialog.setCancelable(false);
        int color = shutdownUi.mContext.getResources().getColor(R.color.global_actions_shutdown_ui_text, shutdownUi.mContext.getTheme());
        ((ProgressBar) dialog.findViewById(android.R.id.progress)).getIndeterminateDrawable().setTint(color);
        TextView textView = (TextView) dialog.findViewById(android.R.id.text1);
        TextView textView2 = (TextView) dialog.findViewById(android.R.id.text2);
        textView.setTextColor(color);
        textView2.setTextColor(color);
        Typeface typefaceCreate = Typeface.create("variable-label-large-emphasized", 0);
        textView.setTypeface(typefaceCreate);
        textView2.setTypeface(typefaceCreate);
        textView2.setText(shutdownUi.getRebootMessage(z, str));
        String reasonMessage = shutdownUi.getReasonMessage(str);
        if (reasonMessage != null) {
            textView.setVisibility(0);
            textView.setText(reasonMessage);
        }
        dialog.show();
        this.mShadeController.instantCollapseShade();
    }
}
