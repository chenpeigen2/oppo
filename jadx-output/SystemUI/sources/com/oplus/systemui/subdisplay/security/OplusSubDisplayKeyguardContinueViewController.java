package com.oplus.systemui.subdisplay.security;

import android.hardware.biometrics.BiometricSourceType;
import android.view.View;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.systemui.subdisplay.SubDisplayUiController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardContinueViewController extends OplusSubDisplayKeyguardInputViewController {
    private final OplusSubDisplayKeyguardContinueViewController$keyguardTipsCallback$1 keyguardTipsCallback;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final SubDisplayUiController subDisplayUiController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardContinueViewController$onViewAttached$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ OplusSubDisplayKeyguardContinueViewController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SubDisplayUiController.showOrHideBouncer$default(this.this$0.subDisplayUiController, false);
        }
    }

    public OplusSubDisplayKeyguardContinueViewController(OplusSubDisplayKeyguardContinueView oplusSubDisplayKeyguardContinueView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, Lazy lazy, Lazy lazy2, Lazy lazy3, SubDisplayUiController subDisplayUiController, Lazy lazy4, Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusSubDisplayKeyguardContinueView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, subDisplayUiController, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.subDisplayUiController = subDisplayUiController;
        OplusSubDisplayKeyguardContinueViewController$keyguardTipsCallback$1 oplusSubDisplayKeyguardContinueViewController$keyguardTipsCallback$1 = new OplusSubDisplayKeyguardContinueViewController$keyguardTipsCallback$1();
        oplusSubDisplayKeyguardContinueViewController$keyguardTipsCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardTipsCallback = oplusSubDisplayKeyguardContinueViewController$keyguardTipsCallback$1;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        OplusSubDisplayKeyguardContinueView oplusSubDisplayKeyguardContinueView = (OplusSubDisplayKeyguardContinueView) this.mView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        oplusSubDisplayKeyguardContinueView.setOnClickListener(anonymousClass1);
        SubContinueTipController.Companion.getInstance(getContext()).addCallback(this.keyguardTipsCallback);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        ((OplusSubDisplayKeyguardContinueView) this.mView).setOnClickListener(null);
        SubContinueTipController.Companion.getInstance(getContext()).removeCallback(this.keyguardTipsCallback);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public void resetPasswordForBiometricFail(BiometricSourceType biometricSourceType) {
    }
}
