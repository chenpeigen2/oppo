package com.oplus.systemui.subdisplay.security;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardPatternView extends OplusSubDisplayKeyguardInputView implements IAnimation {
    private View cancelView;
    private SubCOUILockPatternView colorLockPatternView;
    private AutoConfigTextView tipTextView;

    public OplusSubDisplayKeyguardPatternView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.oplus.systemui.subdisplay.security.IAnimation
    public Animator animationEnter() {
        AutoConfigTextView autoConfigTextView = this.tipTextView;
        if (autoConfigTextView != null) {
            autoConfigTextView.setText(SubKeyboardTipController.Companion.getInstance(getContext()).getDefaultTipTitle());
        }
        SubCOUILockPatternView subCOUILockPatternView = this.colorLockPatternView;
        if (subCOUILockPatternView != null && this.tipTextView != null && this.cancelView != null) {
            subCOUILockPatternView.getClass();
            AutoConfigTextView autoConfigTextView2 = this.tipTextView;
            autoConfigTextView2.getClass();
            View view = this.cancelView;
            view.getClass();
            return SubAnimationUtils.keyguardPatternViewEnterAnim(this, subCOUILockPatternView, autoConfigTextView2, view, null);
        }
        return new AnimatorSet();
    }

    @Override // com.oplus.systemui.subdisplay.security.IAnimation
    public Animator animationExit() {
        boolean zIsUnlock = SubBiometricHelper.getInstance(getContext()).isUnlock();
        SubCOUILockPatternView subCOUILockPatternView = this.colorLockPatternView;
        if (subCOUILockPatternView != null && this.tipTextView != null && this.cancelView != null) {
            subCOUILockPatternView.getClass();
            AutoConfigTextView autoConfigTextView = this.tipTextView;
            autoConfigTextView.getClass();
            View view = this.cancelView;
            view.getClass();
            return SubAnimationUtils.keyguardPatternViewExitAnim(zIsUnlock, this, subCOUILockPatternView, autoConfigTextView, view);
        }
        return new AnimatorSet();
    }

    public final AutoConfigTextView getTipTextView() {
        return this.tipTextView;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setPadding(0, 0, 0, 0);
        this.colorLockPatternView = (SubCOUILockPatternView) findViewById(R.id.colorLockPatternView);
        this.tipTextView = (AutoConfigTextView) findViewById(R.id.tv_info);
        this.cancelView = findViewById(R.id.cancel);
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardInputView
    public final void setPasswordEntryEnabled(boolean z, boolean z2) {
        SubCOUILockPatternView subCOUILockPatternView;
        if (z2 && (subCOUILockPatternView = this.colorLockPatternView) != null) {
            subCOUILockPatternView.clearPattern();
        }
        SubCOUILockPatternView subCOUILockPatternView2 = this.colorLockPatternView;
        if (subCOUILockPatternView2 != null) {
            subCOUILockPatternView2.setEnabled(z);
        }
    }

    public final void setTipTextView(AutoConfigTextView autoConfigTextView) {
        this.tipTextView = autoConfigTextView;
    }
}
