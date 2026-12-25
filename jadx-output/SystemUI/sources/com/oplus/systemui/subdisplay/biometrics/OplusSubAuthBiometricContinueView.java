package com.oplus.systemui.subdisplay.biometrics;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.ParentAuthBiometricView;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.systemui.subdisplay.security.SubAnimationUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubAuthBiometricContinueView extends ParentAuthBiometricView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusSubAuthBiometricContinueView";
    private COUITextView expandView;
    private LottieAnimationView lottieAnimationView;
    private ParentAuthBiometricView.Callback mCallback;
    private final Runnable runnable;
    private OplusSubAuthLockViewHelper subAuthLockViewHelper;
    private COUITextView tvDescription;
    private COUITextView tvInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.biometrics.OplusSubAuthBiometricContinueView$onFinishInflate$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ OplusSubAuthBiometricContinueView this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OplusSubAuthBiometricContinueView oplusSubAuthBiometricContinueView = this.this$0;
            Companion companion = OplusSubAuthBiometricContinueView.Companion;
            oplusSubAuthBiometricContinueView.getMCallback();
        }
    }

    public static Unit $r8$lambda$ZkcY5eAeokMDoBouAPKncNY4w78(OplusSubAuthBiometricContinueView oplusSubAuthBiometricContinueView, Runnable runnable) {
        LottieAnimationView lottieAnimationView = oplusSubAuthBiometricContinueView.lottieAnimationView;
        if (lottieAnimationView != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("[startLottieAnimation] isAnimating=", "OplusSubAuthBiometricContinueView-->", "SystemUi--Keyguard", lottieAnimationView.isAnimating());
            }
            if (!lottieAnimationView.isAnimating()) {
                lottieAnimationView.playAnimation();
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    public OplusSubAuthBiometricContinueView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        OplusSubAuthBiometricContinueView$runnable$1 oplusSubAuthBiometricContinueView$runnable$1 = new OplusSubAuthBiometricContinueView$runnable$1();
        oplusSubAuthBiometricContinueView$runnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.runnable = oplusSubAuthBiometricContinueView$runnable$1;
    }

    public final ParentAuthBiometricView.Callback getMCallback() {
        return null;
    }

    public final Runnable getRunnable() {
        return this.runnable;
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public void onAuthenticationFailed(int i, String str) {
        if (i == 2) {
            OplusSubAuthLockViewHelper oplusSubAuthLockViewHelper = this.subAuthLockViewHelper;
            if (oplusSubAuthLockViewHelper != null) {
                oplusSubAuthLockViewHelper.updateState(8);
                return;
            }
            return;
        }
        OplusSubAuthLockViewHelper oplusSubAuthLockViewHelper2 = this.subAuthLockViewHelper;
        if (i != 8) {
            if (oplusSubAuthLockViewHelper2 != null) {
                oplusSubAuthLockViewHelper2.updateState(9);
            }
        } else if (oplusSubAuthLockViewHelper2 != null) {
            oplusSubAuthLockViewHelper2.updateState(6);
        }
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public void onError(int i, String str) {
        if (i == 2) {
            OplusSubAuthLockViewHelper oplusSubAuthLockViewHelper = this.subAuthLockViewHelper;
            if (oplusSubAuthLockViewHelper != null) {
                oplusSubAuthLockViewHelper.updateState(8);
                return;
            }
            return;
        }
        OplusSubAuthLockViewHelper oplusSubAuthLockViewHelper2 = this.subAuthLockViewHelper;
        if (i != 8) {
            if (oplusSubAuthLockViewHelper2 != null) {
                oplusSubAuthLockViewHelper2.updateState(9);
            }
        } else if (oplusSubAuthLockViewHelper2 != null) {
            oplusSubAuthLockViewHelper2.updateState(7);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.tvInfo = (COUITextView) findViewById(R.id.tv_title);
        this.tvDescription = (COUITextView) findViewById(R.id.tv_sub_title);
        this.lottieAnimationView = (LottieAnimationView) findViewById(R.id.lottie_animation_view);
        this.expandView = (COUITextView) findViewById(R.id.expand_text_view);
        COUITextView cOUITextView = this.tvInfo;
        if (cOUITextView != null) {
            cOUITextView.setText(getContext().getString(R.string.sub_biometric_title));
        }
        COUITextView cOUITextView2 = this.tvDescription;
        if (cOUITextView2 != null) {
            cOUITextView2.setText(getContext().getString(R.string.sub_display_kgd_not_support_continue_sub_title));
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(anonymousClass1);
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public void onHelp(int i, String str) {
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public void onSaveState(Bundle bundle) {
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public void restoreState(Bundle bundle) {
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void setCallback(ParentAuthBiometricView.Callback callback) {
    }

    public final void setMCallback(ParentAuthBiometricView.Callback callback) {
    }

    public final void setSubAuthLockViewHelper(OplusSubAuthLockViewHelper oplusSubAuthLockViewHelper) {
        this.subAuthLockViewHelper = oplusSubAuthLockViewHelper;
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void subAnimationEnter(Runnable runnable) {
        OplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0 oplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0 = new OplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0(0);
        oplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0.f$0 = this;
        oplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        SubAnimationUtils.keyguardTipViewEnterAnim(this, oplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0).start();
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void subAnimationExit(boolean z, boolean z2, Runnable runnable) {
        if (!z) {
            OplusSubAuthBiometricContinueView$$ExternalSyntheticLambda2 oplusSubAuthBiometricContinueView$$ExternalSyntheticLambda2 = new OplusSubAuthBiometricContinueView$$ExternalSyntheticLambda2();
            oplusSubAuthBiometricContinueView$$ExternalSyntheticLambda2.f$0 = runnable;
            VarHandle.storeStoreFence();
            SubAnimationUtils.keyguardTipViewExitAnim(z2, this, oplusSubAuthBiometricContinueView$$ExternalSyntheticLambda2).start();
            return;
        }
        OplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0 oplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0 = new OplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0(1);
        oplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0.f$0 = this;
        oplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        SubAnimationUtils.animatorAlpha(this, 1.0f, 0.0f, 300L, oplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0).start();
    }
}
