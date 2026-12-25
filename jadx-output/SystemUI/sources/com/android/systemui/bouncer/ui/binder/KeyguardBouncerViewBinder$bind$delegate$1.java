package com.android.systemui.bouncer.ui.binder;

import android.util.Log;
import android.view.KeyEvent;
import android.window.OnBackAnimationCallback;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityContainerController$$ExternalSyntheticLambda13;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.bouncer.ui.BouncerViewDelegate;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardBouncerViewBinder$bind$delegate$1 implements BouncerViewDelegate {
    public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
    public /* synthetic */ SelectedUserInteractor $selectedUserInteractor;

    @Override // com.android.systemui.bouncer.ui.BouncerViewDelegate
    public OnBackAnimationCallback getBackCallback() {
        return this.$securityContainerController.getBackCallback();
    }

    @Override // com.android.systemui.bouncer.ui.BouncerViewDelegate
    public final boolean interceptMediaKey(KeyEvent keyEvent) {
        return this.$securityContainerController.interceptMediaKey(keyEvent);
    }

    @Override // com.android.systemui.bouncer.ui.BouncerViewDelegate
    public final void setDismissAction(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable) {
        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
        Runnable runnable2 = keyguardSecurityContainerController.mCancelAction;
        if (runnable2 != null) {
            runnable2.run();
        }
        keyguardSecurityContainerController.mDismissAction = onDismissAction;
        keyguardSecurityContainerController.mCancelAction = runnable;
    }

    @Override // com.android.systemui.bouncer.ui.BouncerViewDelegate
    public final void startDisappearAnimation(Runnable runnable) {
        this.$securityContainerController.startDisappearAnimation(runnable);
    }

    @Override // com.android.systemui.bouncer.ui.BouncerViewDelegate
    public final void startRetractBouncerAnimation(Runnable runnable) {
        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
        Log.i("KeyguardSecurityView", "startBouncerRetractAnimation(), mCurrentSecurityMode: " + keyguardSecurityContainerController.mCurrentSecurityMode);
        if (keyguardSecurityContainerController.mCurrentSecurityMode != KeyguardSecurityModel.SecurityMode.None) {
            keyguardSecurityContainerController.mUpdateMonitor.setBouncerRetractShown(true);
            KeyguardSecurityContainerController$$ExternalSyntheticLambda13 keyguardSecurityContainerController$$ExternalSyntheticLambda13 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda13(1);
            keyguardSecurityContainerController$$ExternalSyntheticLambda13.f$0 = runnable;
            VarHandle.storeStoreFence();
            keyguardSecurityContainerController.getCurrentSecurityController(keyguardSecurityContainerController$$ExternalSyntheticLambda13);
        }
    }
}
