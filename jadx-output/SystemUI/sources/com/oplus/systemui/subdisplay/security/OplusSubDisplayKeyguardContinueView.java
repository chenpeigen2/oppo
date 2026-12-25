package com.oplus.systemui.subdisplay.security;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import com.airbnb.lottie.LottieAnimationView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.textview.COUITextView;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardContinueView extends OplusSubDisplayKeyguardInputView implements IAnimation {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SubDisplayContinueView";
    private COUITextView expandView;
    private LottieAnimationView lottieAnimationView;
    private COUITextView tvDescription;
    private COUITextView tvInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static Unit $r8$lambda$kWg7yB6GWvXKa0wTYV8zJaW2fD0(OplusSubDisplayKeyguardContinueView oplusSubDisplayKeyguardContinueView) {
        LottieAnimationView lottieAnimationView = oplusSubDisplayKeyguardContinueView.lottieAnimationView;
        if (lottieAnimationView != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("[startLottieAnimation] isAnimating=", "SubDisplayContinueView-->", "SystemUi--Keyguard", lottieAnimationView.isAnimating());
            }
            if (!lottieAnimationView.isAnimating()) {
                lottieAnimationView.playAnimation();
            }
        }
        return Unit.INSTANCE;
    }

    public OplusSubDisplayKeyguardContinueView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.oplus.systemui.subdisplay.security.IAnimation
    public Animator animationEnter() {
        OplusSubDisplayKeyguardContinueView$$ExternalSyntheticLambda0 oplusSubDisplayKeyguardContinueView$$ExternalSyntheticLambda0 = new OplusSubDisplayKeyguardContinueView$$ExternalSyntheticLambda0();
        oplusSubDisplayKeyguardContinueView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return SubAnimationUtils.keyguardTipViewEnterAnim(this, oplusSubDisplayKeyguardContinueView$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.systemui.subdisplay.security.IAnimation
    public Animator animationExit() {
        return SubAnimationUtils.keyguardTipViewExitAnim(SubBiometricHelper.getInstance(getContext()).isUnlock(), this, null);
    }

    public final COUITextView getExpandView() {
        return this.expandView;
    }

    public final LottieAnimationView getLottieAnimationView() {
        return this.lottieAnimationView;
    }

    public final COUITextView getTvDescription() {
        return this.tvDescription;
    }

    public final COUITextView getTvInfo() {
        return this.tvInfo;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.tvInfo = (COUITextView) findViewById(R.id.tv_title);
        this.tvDescription = (COUITextView) findViewById(R.id.tv_sub_title);
        this.lottieAnimationView = (LottieAnimationView) findViewById(R.id.lottie_animation_view);
        this.expandView = (COUITextView) findViewById(R.id.expand_text_view);
    }

    public final void setExpandView(COUITextView cOUITextView) {
        this.expandView = cOUITextView;
    }

    public final void setLottieAnimationView(LottieAnimationView lottieAnimationView) {
        this.lottieAnimationView = lottieAnimationView;
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardInputView
    public final void setPasswordEntryEnabled(boolean z, boolean z2) {
    }

    public final void setTvDescription(COUITextView cOUITextView) {
        this.tvDescription = cOUITextView;
    }

    public final void setTvInfo(COUITextView cOUITextView) {
        this.tvInfo = cOUITextView;
    }
}
