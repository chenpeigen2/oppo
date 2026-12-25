package com.oplus.systemui.biometrics.ui.binder;

import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.coui.appcompat.lockview.COUILockPatternView;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ CredentialViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.resetErrorMessage();
        COUILockPatternView cOUILockPatternView = OplusCredentialPatternViewBinder.lockPatternView;
        if (cOUILockPatternView != null) {
            cOUILockPatternView.removeCallbacks(OplusCredentialPatternViewBinder.cancelPatternRunnable);
        }
        KeyguardPasswordUtils.triggerPasswordChannelOpen();
        return Unit.INSTANCE;
    }
}
