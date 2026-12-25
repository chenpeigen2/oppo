package com.oplus.systemui.subdisplay;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.qs.SubDisplayQSController;
import com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardWindowView;
import com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardWindowViewController;
import com.oplus.systemui.subdisplay.security.SubBiometricHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubDisplayUiController$showOrHideBouncer$1 implements Runnable {
    public /* synthetic */ boolean $isFromFold;
    public /* synthetic */ boolean $show;
    public /* synthetic */ SubDisplayUiController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        SubDisplayUiController subDisplayUiController = this.this$0;
        boolean z = subDisplayUiController.isSubKeyguardWindowShow;
        boolean z2 = this.$show;
        if (z == z2) {
            return;
        }
        if (!z2) {
            SubDisplayKeyguardWindowViewController subDisplayKeyguardWindowViewController = subDisplayUiController.subDisplayKeyguardWindowViewController;
            if (subDisplayKeyguardWindowViewController != null) {
                subDisplayKeyguardWindowViewController.showOrHideWindow(false, this.$isFromFold);
            }
            SubDisplayQSController.INSTANCE.setQsWindowDisable(this.this$0.context, false, "password");
            return;
        }
        if (SubBiometricHelper.getInstance(subDisplayUiController.context).isUnlock()) {
            KgdLogUtil.i("SubDisplayUiControl", "showOrHideBouncer unlock return ");
            return;
        }
        SubDisplayKeyguardWindowViewController subDisplayKeyguardWindowViewController2 = this.this$0.subDisplayKeyguardWindowViewController;
        if ((subDisplayKeyguardWindowViewController2 == null || !subDisplayKeyguardWindowViewController2.isAttachedToWindow()) && ((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitorLazy.get()).mDeviceInteractive) {
            Context subDisplayContext = OplusSubDisplayUtils.Companion.getInstance(this.this$0.context).getSubDisplayContext();
            Context contextCreateWindowContext = subDisplayContext != null ? subDisplayContext.createWindowContext(2009, null) : null;
            Object systemService = contextCreateWindowContext != null ? contextCreateWindowContext.getSystemService("window") : null;
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            SubDisplayKeyguardWindowView subDisplayKeyguardWindowView = (SubDisplayKeyguardWindowView) LayoutInflater.from(contextCreateWindowContext).inflate(R.layout.oplus_sub_keyguard_window_view, (ViewGroup) null);
            SubDisplayUiController subDisplayUiController2 = this.this$0;
            subDisplayUiController2.subDisplayKeyguardWindowViewController = new SubDisplayKeyguardWindowViewController(subDisplayKeyguardWindowView, subDisplayUiController2, (OplusKeyguardVerifyManagerExImpl) subDisplayUiController2.oplusKeyguardVerifyManagerLazy.get(), (KeyguardStateController) this.this$0.keyguardStateControllerLazy.get(), this.this$0.subDisplayBouncerController, windowManager, (KeyguardViewController) this.this$0.keyguardViewController.get(), (OplusBiometricAuthController) this.this$0.oplusBiometricAuthController.get());
            SubDisplayQSController.INSTANCE.setQsWindowDisable(this.this$0.context, true, "password");
            SubDisplayKeyguardWindowViewController subDisplayKeyguardWindowViewController3 = this.this$0.subDisplayKeyguardWindowViewController;
            if (subDisplayKeyguardWindowViewController3 != null) {
                subDisplayKeyguardWindowViewController3.init();
            }
            SubDisplayKeyguardWindowViewController subDisplayKeyguardWindowViewController4 = this.this$0.subDisplayKeyguardWindowViewController;
            if (subDisplayKeyguardWindowViewController4 != null) {
                subDisplayKeyguardWindowViewController4.showOrHideWindow(true, false);
            }
        }
    }
}
