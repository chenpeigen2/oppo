package com.oplus.systemui.subdisplay.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.systemui.R;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardWindowViewController;
import com.oplus.systemui.subdisplay.security.IAnimation;
import com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardContinueView;
import com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardInputView;
import com.oplus.systemui.subdisplay.security.SubAnimationUtils;
import com.oplus.systemui.subdisplay.security.SubLockViewHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubDisplayKeyguardWindowView extends FrameLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SubDisplayKeyguardWindowView";
    private View activeView;
    private KeyguardSecurityCallback callback;
    private View inputPasswordButton;
    private EffectiveAnimationView lockView;
    private SubDisplayKeyguardWindowViewController.InteractionEventHandler mInteractionEventHandler;
    private final Lazy subLockViewHelper$delegate;
    private SubDisplayKeyguardTipView tipView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static Unit $r8$lambda$wlMNNqeYB7Ot5oQmjaecnz6IRT0(SubDisplayKeyguardWindowView subDisplayKeyguardWindowView) {
        subDisplayKeyguardWindowView.removeView(subDisplayKeyguardWindowView.tipView);
        return Unit.INSTANCE;
    }

    public SubDisplayKeyguardWindowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        SubDisplayKeyguardWindowView$$ExternalSyntheticLambda0 subDisplayKeyguardWindowView$$ExternalSyntheticLambda0 = new SubDisplayKeyguardWindowView$$ExternalSyntheticLambda0(0);
        subDisplayKeyguardWindowView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.subLockViewHelper$delegate = LazyKt__LazyJVMKt.lazy(subDisplayKeyguardWindowView$$ExternalSyntheticLambda0);
    }

    private final SubLockViewHelper getSubLockViewHelper() {
        return (SubLockViewHelper) this.subLockViewHelper$delegate.getValue();
    }

    public final Animator animationEnter() {
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[2];
        EffectiveAnimationView effectiveAnimationView = this.lockView;
        animatorArr[0] = effectiveAnimationView != null ? SubAnimationUtils.bgAndLockViewAnimationEnter(this, effectiveAnimationView) : null;
        KeyEvent.Callback callback = this.activeView;
        IAnimation iAnimation = callback instanceof IAnimation ? (IAnimation) callback : null;
        animatorArr[1] = iAnimation != null ? iAnimation.animationEnter() : null;
        animatorSet.playTogether(animatorArr);
        return animatorSet;
    }

    public final Animator animationExit(Function0 function0) {
        Animator animatorBgAndLockViewAnimationExit;
        View view = this.activeView;
        long j = (!(view instanceof OplusSubDisplayKeyguardInputView) || (view instanceof OplusSubDisplayKeyguardContinueView)) ? 0L : 100L;
        AnimatorSet animatorSet = new AnimatorSet();
        int i = 2;
        Animator[] animatorArr = new Animator[2];
        EffectiveAnimationView effectiveAnimationView = this.lockView;
        if (effectiveAnimationView != null) {
            SubDisplayKeyguardWindowView$$ExternalSyntheticLambda0 subDisplayKeyguardWindowView$$ExternalSyntheticLambda0 = new SubDisplayKeyguardWindowView$$ExternalSyntheticLambda0(i);
            subDisplayKeyguardWindowView$$ExternalSyntheticLambda0.f$0 = function0;
            VarHandle.storeStoreFence();
            animatorBgAndLockViewAnimationExit = SubAnimationUtils.bgAndLockViewAnimationExit(this, effectiveAnimationView, j, subDisplayKeyguardWindowView$$ExternalSyntheticLambda0);
        } else {
            animatorBgAndLockViewAnimationExit = null;
        }
        animatorArr[0] = animatorBgAndLockViewAnimationExit;
        KeyEvent.Callback callback = this.activeView;
        IAnimation iAnimation = callback instanceof IAnimation ? (IAnimation) callback : null;
        animatorArr[1] = iAnimation != null ? iAnimation.animationExit() : null;
        animatorSet.playTogether(animatorArr);
        return animatorSet;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sb = new StringBuilder("SubDisplayKeyguardWindowView-->");
            sb.append("dispatchKeyEvent " + keyEvent + " event?.action" + (keyEvent != null ? Integer.valueOf(keyEvent.getAction()) : null) + " event?.keyCode " + (keyEvent != null ? Integer.valueOf(keyEvent.getKeyCode()) : null));
            Log.d("SystemUi--Keyguard", sb.toString());
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SubDisplayKeyguardWindowViewController.InteractionEventHandler interactionEventHandler = this.mInteractionEventHandler;
        if (interactionEventHandler != null) {
            ((SubDisplayKeyguardWindowViewController.AnonymousClass1) interactionEventHandler).dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final View getActiveView() {
        return this.activeView;
    }

    public final KeyguardSecurityCallback getCallback() {
        return this.callback;
    }

    public final View getInputPasswordButton() {
        return this.inputPasswordButton;
    }

    public final EffectiveAnimationView getLockView() {
        return this.lockView;
    }

    public final SubDisplayKeyguardWindowViewController.InteractionEventHandler getMInteractionEventHandler() {
        return this.mInteractionEventHandler;
    }

    public final SubDisplayKeyguardTipView getTipView() {
        return this.tipView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void keyguardViewToTipView() {
        Animator animatorAnimationExit;
        Animator animatorFadeInAnim;
        final View view = this.activeView;
        if (!(view instanceof OplusSubDisplayKeyguardInputView) || (view instanceof OplusSubDisplayKeyguardContinueView)) {
            return;
        }
        Animator animator = null;
        IAnimation iAnimation = view instanceof IAnimation ? (IAnimation) view : null;
        if (iAnimation == null || (animatorAnimationExit = iAnimation.animationExit()) == null) {
            animatorAnimationExit = null;
        } else {
            animatorAnimationExit.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardWindowView$keyguardViewToTipView$keyguardViewAnim$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    this.this$0.removeView(view);
                }
            });
        }
        removeView(this.tipView);
        addView(this.tipView);
        SubDisplayKeyguardTipView subDisplayKeyguardTipView = this.tipView;
        this.activeView = subDisplayKeyguardTipView;
        if (subDisplayKeyguardTipView != null) {
            subDisplayKeyguardTipView.setVisibility(4);
        }
        View view2 = this.activeView;
        SubDisplayKeyguardTipView subDisplayKeyguardTipView2 = view2 instanceof SubDisplayKeyguardTipView ? (SubDisplayKeyguardTipView) view2 : null;
        if (subDisplayKeyguardTipView2 != null && (animatorFadeInAnim = subDisplayKeyguardTipView2.fadeInAnim()) != null) {
            animatorFadeInAnim.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardWindowView$keyguardViewToTipView$tipViewAnim$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator2) {
                    View activeView = this.this$0.getActiveView();
                    if (activeView != null) {
                        activeView.setVisibility(0);
                    }
                }
            });
            animatorFadeInAnim.setStartDelay(100L);
            animator = animatorFadeInAnim;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animatorAnimationExit, animator);
        animatorSet.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        SubLockViewHelper subLockViewHelper = getSubLockViewHelper();
        if (subLockViewHelper != null) {
            subLockViewHelper.onAttachedToWindow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SubLockViewHelper subLockViewHelper = getSubLockViewHelper();
        if (subLockViewHelper != null) {
            subLockViewHelper.onDetachedFromWindow();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        SubDisplayKeyguardTipView subDisplayKeyguardTipView = (SubDisplayKeyguardTipView) LayoutInflater.from(getContext()).inflate(R.layout.sub_display_keyguard_tip_view, (ViewGroup) null);
        this.tipView = subDisplayKeyguardTipView;
        this.inputPasswordButton = subDisplayKeyguardTipView != null ? subDisplayKeyguardTipView.findViewById(R.id.input_password_button) : null;
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) findViewById(R.id.lav_lock_view);
        this.lockView = effectiveAnimationView;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.setZ(1.0f);
        }
        setBackgroundColor(new SubKeyguardBgColorUtils(this).getDefaultColor(getContext()));
    }

    public final void setActiveView(View view) {
        this.activeView = view;
    }

    public final void setCallback(KeyguardSecurityCallback keyguardSecurityCallback) {
        this.callback = keyguardSecurityCallback;
    }

    public final void setMInteractionEventHandler(SubDisplayKeyguardWindowViewController.InteractionEventHandler interactionEventHandler) {
        this.mInteractionEventHandler = interactionEventHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void tipViewToKeyguardView(Function0 function0) {
        View view = this.activeView;
        if (view instanceof SubDisplayKeyguardTipView) {
            SubDisplayKeyguardWindowView$$ExternalSyntheticLambda0 subDisplayKeyguardWindowView$$ExternalSyntheticLambda0 = new SubDisplayKeyguardWindowView$$ExternalSyntheticLambda0(1);
            subDisplayKeyguardWindowView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            Animator animatorFadeOutAnim = ((SubDisplayKeyguardTipView) view).fadeOutAnim(subDisplayKeyguardWindowView$$ExternalSyntheticLambda0);
            removeView(this.activeView);
            if (function0 != null) {
                function0.invoke();
            }
            View view2 = this.activeView;
            if (view2 != 0) {
                ViewParent parent = view2.getParent();
                if (parent != null) {
                    KgdLogUtil.i(TAG, "tipViewToKeyguardView activeView parent is not null");
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(view2);
                    }
                }
                addView(view2);
                AnimatorSet animatorSet = new AnimatorSet();
                Animator[] animatorArr = new Animator[2];
                animatorArr[0] = animatorFadeOutAnim;
                IAnimation iAnimation = view2 instanceof IAnimation ? (IAnimation) view2 : null;
                animatorArr[1] = iAnimation != null ? iAnimation.animationEnter() : null;
                animatorSet.playTogether(animatorArr);
                animatorSet.start();
            }
        }
    }
}
