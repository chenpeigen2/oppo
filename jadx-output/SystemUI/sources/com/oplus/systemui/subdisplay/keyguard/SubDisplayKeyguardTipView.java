package com.oplus.systemui.subdisplay.keyguard;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.oplus.systemui.subdisplay.security.AutoConfigCOUIButton;
import com.oplus.systemui.subdisplay.security.AutoConfigTextView;
import com.oplus.systemui.subdisplay.security.IAnimation;
import com.oplus.systemui.subdisplay.security.OplusSubDisplayBouncerController;
import com.oplus.systemui.subdisplay.security.SubAnimationUtils;
import com.oplus.systemui.subdisplay.security.SubBiometricHelper;
import com.oplus.systemui.subdisplay.security.SubKeyguardForbidTipController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubDisplayKeyguardTipView extends FrameLayout implements IAnimation {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SubDisplayKeyguardTipView";
    private AutoConfigCOUIButton inputPasswordButton;
    private final SubDisplayKeyguardTipView$keyguardTipsCallback$1 keyguardTipsCallback;
    private OplusSubDisplayBouncerController subDisplayBouncerController;
    private AutoConfigTextView tvDescription;
    private AutoConfigTextView tvInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SubDisplayKeyguardTipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        SubDisplayKeyguardTipView$keyguardTipsCallback$1 subDisplayKeyguardTipView$keyguardTipsCallback$1 = new SubDisplayKeyguardTipView$keyguardTipsCallback$1();
        subDisplayKeyguardTipView$keyguardTipsCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardTipsCallback = subDisplayKeyguardTipView$keyguardTipsCallback$1;
    }

    public static final void access$updateTips(SubDisplayKeyguardTipView subDisplayKeyguardTipView, String str, String str2) {
        AutoConfigTextView autoConfigTextView;
        AutoConfigTextView autoConfigTextView2;
        if (!TextUtils.isEmpty(str) && (autoConfigTextView2 = subDisplayKeyguardTipView.tvInfo) != null) {
            autoConfigTextView2.setText(str);
        }
        if (TextUtils.isEmpty(str2) || (autoConfigTextView = subDisplayKeyguardTipView.tvDescription) == null) {
            return;
        }
        autoConfigTextView.setText(str2);
    }

    @Override // com.oplus.systemui.subdisplay.security.IAnimation
    public Animator animationEnter() {
        return SubAnimationUtils.keyguardTipViewEnterAnim(this, null);
    }

    @Override // com.oplus.systemui.subdisplay.security.IAnimation
    public Animator animationExit() {
        return SubAnimationUtils.keyguardTipViewExitAnim(SubBiometricHelper.getInstance(getContext()).isUnlock(), this, null);
    }

    public final Animator fadeInAnim() {
        return SubAnimationUtils.animatorAlpha(this, 0.0f, 1.0f, 300L, null);
    }

    public final Animator fadeOutAnim(Function0 function0) {
        return SubAnimationUtils.animatorAlpha(this, 1.0f, 0.0f, 300L, function0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        SubKeyguardForbidTipController.Companion.getInstance(getContext()).addCallback(this.keyguardTipsCallback);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AutoConfigCOUIButton autoConfigCOUIButton = this.inputPasswordButton;
        if (autoConfigCOUIButton != null) {
            autoConfigCOUIButton.setText(getContext().getResources().getString(R.string.keyguard_unlock_with_password));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SubKeyguardForbidTipController.Companion.getInstance(getContext()).removeCallback(this.keyguardTipsCallback);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.tvInfo = (AutoConfigTextView) findViewById(R.id.tv_info);
        this.tvDescription = (AutoConfigTextView) findViewById(R.id.tv_description);
        AutoConfigCOUIButton autoConfigCOUIButton = (AutoConfigCOUIButton) findViewById(R.id.input_password_button);
        this.inputPasswordButton = autoConfigCOUIButton;
        if (autoConfigCOUIButton != null) {
            autoConfigCOUIButton.setTextSize(0, getContext().getResources().getDimension(R.dimen.keyguard_privacy_input_password_button_text_size));
        }
    }

    public final void subDisplayBouncerController(OplusSubDisplayBouncerController oplusSubDisplayBouncerController) {
        this.subDisplayBouncerController = oplusSubDisplayBouncerController;
    }

    public SubDisplayKeyguardTipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ SubDisplayKeyguardTipView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public SubDisplayKeyguardTipView(Context context) {
        this(context, null, 0, 6, null);
    }
}
