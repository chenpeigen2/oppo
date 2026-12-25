package com.oplus.systemui.subdisplay.security;

import android.hardware.biometrics.BiometricSourceType;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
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
import com.coui.appcompat.lockview.COUILockPatternView;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.subdisplay.SubDisplayUiController;
import com.oplus.systemui.subdisplay.security.SubCOUILockPatternView;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardPatternViewController extends OplusSubDisplayKeyguardInputViewController {
    public static final Companion Companion = new Companion();
    private final Runnable cancelPatternRunnable;
    private final Lazy cancelView$delegate;
    private final Lazy clickArea$delegate;
    private final Lazy colorLockPatternView$delegate;
    private final OplusSubDisplayKeyguardPatternViewController$keyguardTipsCallback$1 keyguardTipsCallback;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final SubDisplayUiController subDisplayUiController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SubUnlockPatternListener implements SubCOUILockPatternView.OnPatternListener {
        public /* synthetic */ OplusSubDisplayKeyguardPatternViewController this$0;

        @Override // com.oplus.systemui.subdisplay.security.SubCOUILockPatternView.OnPatternListener
        public void onPatternCellAdded(List<SubCOUILockPatternView.Cell> list) {
            OplusSubDisplayKeyguardPatternViewController oplusSubDisplayKeyguardPatternViewController = this.this$0;
            oplusSubDisplayKeyguardPatternViewController.getKeyguardSecurityCallback().userActivity();
            oplusSubDisplayKeyguardPatternViewController.getKeyguardSecurityCallback().onUserInput();
        }

        @Override // com.oplus.systemui.subdisplay.security.SubCOUILockPatternView.OnPatternListener
        public void onPatternDetected(List<SubCOUILockPatternView.Cell> list) {
            OplusSubDisplayKeyguardPatternViewController oplusSubDisplayKeyguardPatternViewController = this.this$0;
            SubCOUILockPatternView colorLockPatternView = oplusSubDisplayKeyguardPatternViewController.getColorLockPatternView();
            if (colorLockPatternView != null) {
                colorLockPatternView.mInputEnabled = false;
            }
            oplusSubDisplayKeyguardPatternViewController.getChecker().checkPattern(oplusSubDisplayKeyguardPatternViewController.getLockPatternUtils(), SubCOUILockPatternUtils.patternToString(list), oplusSubDisplayKeyguardPatternViewController.getContext(), oplusSubDisplayKeyguardPatternViewController);
        }

        @Override // com.oplus.systemui.subdisplay.security.SubCOUILockPatternView.OnPatternListener
        public final void onPatternStart() {
            OplusSubDisplayKeyguardPatternViewController oplusSubDisplayKeyguardPatternViewController = this.this$0;
            ((OplusSubDisplayKeyguardPatternView) oplusSubDisplayKeyguardPatternViewController.mView).removeCallbacks(oplusSubDisplayKeyguardPatternViewController.cancelPatternRunnable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPatternViewController$onViewAttached$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusSubDisplayKeyguardPatternViewController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    if (FaceSwitchHelper.getInstance(this.this$0.getContext()).mFaceUnlockEnable) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "OplusSubDisplayKeyguardInputViewController-->clickArea startFaceChecking");
                        }
                        this.this$0.keyguardUpdateMonitor.requestFaceAuth("Face auth start because enter into security container");
                        AutoConfigTextView tipTextView = ((OplusSubDisplayKeyguardPatternView) this.this$0.mView).getTipTextView();
                        if (tipTextView != null) {
                            tipTextView.setText(SubKeyboardTipController.Companion.getInstance(this.this$0.getContext()).getDefaultTipTitle());
                            break;
                        }
                    }
                    break;
                default:
                    SubDisplayUiController.showOrHideBouncer$default(this.this$0.subDisplayUiController, false);
                    break;
            }
        }
    }

    public OplusSubDisplayKeyguardPatternViewController(OplusSubDisplayKeyguardPatternView oplusSubDisplayKeyguardPatternView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, SubDisplayUiController subDisplayUiController, dagger.Lazy lazy4, dagger.Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusSubDisplayKeyguardPatternView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, subDisplayUiController, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.subDisplayUiController = subDisplayUiController;
        int i = 0;
        OplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda0 oplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda0 = new OplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda0(i);
        oplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda0.f$0 = oplusSubDisplayKeyguardPatternView;
        VarHandle.storeStoreFence();
        this.clickArea$delegate = LazyKt__LazyJVMKt.lazy(oplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda0);
        OplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda0 oplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda02 = new OplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda0(1);
        oplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda02.f$0 = oplusSubDisplayKeyguardPatternView;
        VarHandle.storeStoreFence();
        this.cancelView$delegate = LazyKt__LazyJVMKt.lazy(oplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda02);
        OplusSubDisplayKeyguardPatternViewController$cancelPatternRunnable$1 oplusSubDisplayKeyguardPatternViewController$cancelPatternRunnable$1 = new OplusSubDisplayKeyguardPatternViewController$cancelPatternRunnable$1(i);
        oplusSubDisplayKeyguardPatternViewController$cancelPatternRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.cancelPatternRunnable = oplusSubDisplayKeyguardPatternViewController$cancelPatternRunnable$1;
        OplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda0 oplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda03 = new OplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda0(2);
        oplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda03.f$0 = oplusSubDisplayKeyguardPatternView;
        VarHandle.storeStoreFence();
        this.colorLockPatternView$delegate = LazyKt__LazyJVMKt.lazy(oplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda03);
        OplusSubDisplayKeyguardPatternViewController$keyguardTipsCallback$1 oplusSubDisplayKeyguardPatternViewController$keyguardTipsCallback$1 = new OplusSubDisplayKeyguardPatternViewController$keyguardTipsCallback$1();
        oplusSubDisplayKeyguardPatternViewController$keyguardTipsCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardTipsCallback = oplusSubDisplayKeyguardPatternViewController$keyguardTipsCallback$1;
    }

    private final AutoConfigTextView getCancelView() {
        return (AutoConfigTextView) this.cancelView$delegate.getValue();
    }

    private final RelativeLayout getClickArea() {
        return (RelativeLayout) this.clickArea$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SubCOUILockPatternView getColorLockPatternView() {
        return (SubCOUILockPatternView) this.colorLockPatternView$delegate.getValue();
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardInputViewController, com.oplus.keyguard.security.OplusLockPatternChecker.OnCheckCallback
    public final void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2) {
        SubCOUILockPatternView colorLockPatternView = getColorLockPatternView();
        if (colorLockPatternView != null) {
            colorLockPatternView.mInputEnabled = true;
        }
        super.onPasswordChecked(z, z2, z3, i, i2);
        if (z) {
            return;
        }
        SubCOUILockPatternView colorLockPatternView2 = getColorLockPatternView();
        if (colorLockPatternView2 != null) {
            colorLockPatternView2.setDisplayMode(COUILockPatternView.DisplayMode.Wrong);
        }
        if (i2 == 0) {
            ((OplusSubDisplayKeyguardPatternView) this.mView).postDelayed(this.cancelPatternRunnable, 1200L);
        }
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onResume(int i) {
        SubCOUILockPatternView colorLockPatternView = getColorLockPatternView();
        if (colorLockPatternView != null) {
            colorLockPatternView.mInputEnabled = true;
        }
        SubCOUILockPatternView colorLockPatternView2 = getColorLockPatternView();
        if (colorLockPatternView2 != null) {
            colorLockPatternView2.clearPattern();
        }
        super.onResume(i);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        SubCOUILockPatternView colorLockPatternView = getColorLockPatternView();
        if (colorLockPatternView != null) {
            SubUnlockPatternListener subUnlockPatternListener = new SubUnlockPatternListener();
            subUnlockPatternListener.this$0 = this;
            VarHandle.storeStoreFence();
            colorLockPatternView.setOnPatternListener(subUnlockPatternListener);
        }
        SubCOUILockPatternView colorLockPatternView2 = getColorLockPatternView();
        int i = 0;
        if (colorLockPatternView2 != null) {
            colorLockPatternView2.setSaveEnabled(false);
        }
        RelativeLayout clickArea = getClickArea();
        if (clickArea != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            clickArea.setOnClickListener(anonymousClass1);
        }
        AutoConfigTextView cancelView = getCancelView();
        if (cancelView != null) {
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.this$0 = this;
            VarHandle.storeStoreFence();
            cancelView.setOnClickListener(anonymousClass12);
        }
        SubKeyboardTipController.Companion.getInstance(getContext()).addCallback(this.keyguardTipsCallback);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        SubCOUILockPatternView colorLockPatternView = getColorLockPatternView();
        if (colorLockPatternView != null) {
            colorLockPatternView.setOnPatternListener(null);
        }
        RelativeLayout clickArea = getClickArea();
        if (clickArea != null) {
            clickArea.setOnClickListener(null);
        }
        AutoConfigTextView cancelView = getCancelView();
        if (cancelView != null) {
            cancelView.setOnClickListener(null);
        }
        SubKeyboardTipController.Companion.getInstance(getContext()).removeCallback(this.keyguardTipsCallback);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public void resetPasswordForBiometricFail(BiometricSourceType biometricSourceType) {
        if (biometricSourceType == BiometricSourceType.FACE) {
            SubCOUILockPatternView colorLockPatternView = getColorLockPatternView();
            if (colorLockPatternView != null) {
                colorLockPatternView.mInputEnabled = false;
            }
            SubCOUILockPatternView colorLockPatternView2 = getColorLockPatternView();
            if (colorLockPatternView2 != null) {
                colorLockPatternView2.setDisplayMode(COUILockPatternView.DisplayMode.FingerprintNoMatch);
            }
            OplusSubDisplayKeyguardPatternView oplusSubDisplayKeyguardPatternView = (OplusSubDisplayKeyguardPatternView) this.mView;
            OplusSubDisplayKeyguardPatternViewController$cancelPatternRunnable$1 oplusSubDisplayKeyguardPatternViewController$cancelPatternRunnable$1 = new OplusSubDisplayKeyguardPatternViewController$cancelPatternRunnable$1(1);
            oplusSubDisplayKeyguardPatternViewController$cancelPatternRunnable$1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusSubDisplayKeyguardPatternView.postDelayed(oplusSubDisplayKeyguardPatternViewController$cancelPatternRunnable$1, 1000L);
        }
    }
}
