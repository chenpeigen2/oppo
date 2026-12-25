package com.oplus.keyguard.security.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import com.android.systemui.R;
import com.coui.appcompat.passworddial.COUIPasswordDial;
import com.coui.appcompat.passworddial.PasswordUnlockGestureLayout;
import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.keyguard.security.widget.NumericKeyboardWidget;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class OplusKeyguardPinBaseInputView extends OplusKeyguardAbsKeyInputView {
    public boolean bypassPasswordDialGesture;
    public boolean fbePasswordDialFadeInActive;
    public int fbePasswordDialFadeInGeneration;
    private Runnable fbePasswordDialFadeInRunnable;
    private Runnable fbePasswordDialFadeInWatchdog;
    public boolean isBiometricPage;
    private View keyboardWidget;
    private ImageView kgdSecurityOk;
    private PasswordUnlockGestureLayout passwordUnlockGestureRoot;
    private View passwordUnlockPanel;
    private final Runnable whiteSwanPinLayoutRunnable;

    public OplusKeyguardPinBaseInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        OplusKeyguardPinBaseInputView$whiteSwanPinLayoutRunnable$1 oplusKeyguardPinBaseInputView$whiteSwanPinLayoutRunnable$1 = new OplusKeyguardPinBaseInputView$whiteSwanPinLayoutRunnable$1(0);
        oplusKeyguardPinBaseInputView$whiteSwanPinLayoutRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.whiteSwanPinLayoutRunnable = oplusKeyguardPinBaseInputView$whiteSwanPinLayoutRunnable$1;
    }

    public static final void access$restoreDefaultPinLayout(OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView) {
        View viewFindViewById = oplusKeyguardPinBaseInputView.findViewById(R.id.kgd_security_pin_content);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setPaddingRelative(viewFindViewById.getPaddingStart(), oplusKeyguardPinBaseInputView.getResources().getDimensionPixelSize(R.dimen.kgd_security_padding_top_lock_icon_area), viewFindViewById.getPaddingEnd(), oplusKeyguardPinBaseInputView.getResources().getDimensionPixelSize(R.dimen.kgd_security_padding_bottom));
        oplusKeyguardPinBaseInputView.setPinMessageAreaMinHeight(R.dimen.keyguard_message_area_height);
        oplusKeyguardPinBaseInputView.setViewTopMargin(R.id.colorSimpleLock, oplusKeyguardPinBaseInputView.getResources().getDimensionPixelSize(R.dimen.kgd_security_pin_simple_lock_margin_top));
        oplusKeyguardPinBaseInputView.setViewTopMargin(R.id.securityEditInputWidget, oplusKeyguardPinBaseInputView.getResources().getDimensionPixelSize(R.dimen.kgd_security_numeric_edit_input_widget_margin_top));
        View viewFindViewById2 = oplusKeyguardPinBaseInputView.findViewById(oplusKeyguardPinBaseInputView.getKeyboardWidgetId());
        if (viewFindViewById2 == null) {
            return;
        }
        oplusKeyguardPinBaseInputView.setViewTopMargin(oplusKeyguardPinBaseInputView.getKeyboardWidgetId(), oplusKeyguardPinBaseInputView.getResources().getDimensionPixelSize(oplusKeyguardPinBaseInputView.getKeyboardWidgetId() == R.id.numericKeygoard ? R.dimen.kgd_security_keyboard_margin_top : viewFindViewById2 instanceof COUIPasswordDial ? R.dimen.kgd_security_pin_dial_keyboard_margin_top : R.dimen.kgd_security_pin_keyboard_margin_top));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPinMessageAreaMinHeight(int i) {
        int dimensionPixelSize;
        View viewFindViewById = findViewById(R.id.kgd_security_pin_message_container);
        if (viewFindViewById == null || viewFindViewById.getMinimumHeight() == (dimensionPixelSize = getResources().getDimensionPixelSize(i))) {
            return;
        }
        viewFindViewById.setMinimumHeight(dimensionPixelSize);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    public final void cancelFbePasswordDialFadeIn(COUIPasswordDial cOUIPasswordDial) {
        if (this.fbePasswordDialFadeInActive) {
            this.fbePasswordDialFadeInActive = false;
            this.fbePasswordDialFadeInGeneration++;
            Runnable runnable = this.fbePasswordDialFadeInRunnable;
            if (runnable != null) {
                removeCallbacks(runnable);
            }
            this.fbePasswordDialFadeInRunnable = null;
            Runnable runnable2 = this.fbePasswordDialFadeInWatchdog;
            if (runnable2 != null) {
                removeCallbacks(runnable2);
            }
            this.fbePasswordDialFadeInWatchdog = null;
            ?? r2 = this.passwordUnlockPanel;
            if (r2 != 0) {
                cOUIPasswordDial = r2;
            }
            cOUIPasswordDial.animate().setListener(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    public final void cancelPendingFbePasswordDialFadeIn() {
        if (this.fbePasswordDialFadeInActive) {
            View view = this.keyboardWidget;
            COUIPasswordDial cOUIPasswordDial = view instanceof COUIPasswordDial ? (COUIPasswordDial) view : null;
            if (cOUIPasswordDial != null) {
                cancelFbePasswordDialFadeIn(cOUIPasswordDial);
                ?? r2 = this.passwordUnlockPanel;
                if (r2 != 0) {
                    cOUIPasswordDial = r2;
                }
                cOUIPasswordDial.animate().cancel();
                cOUIPasswordDial.setAlpha(1.0f);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 66 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEvent(keyEvent);
        }
        KgdLogUtil.i(OplusKeyguardAbsKeyInputView.TAG, "startCheckPassword, when KEYCODE_ENTER.");
        ImageView imageView = this.kgdSecurityOk;
        if (imageView != null) {
            return imageView.performClick();
        }
        return false;
    }

    public final boolean dispatchPasswordDialTouchEvent(MotionEvent motionEvent) {
        PasswordUnlockGestureLayout passwordUnlockGestureLayout = this.passwordUnlockGestureRoot;
        if (passwordUnlockGestureLayout != null) {
            return passwordUnlockGestureLayout.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.bypassPasswordDialGesture = this.isBiometricPage;
        }
        PasswordUnlockGestureLayout passwordUnlockGestureLayout = this.passwordUnlockGestureRoot;
        if (!this.bypassPasswordDialGesture || passwordUnlockGestureLayout == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        View.OnTouchListener touchBridge = passwordUnlockGestureLayout.getTouchBridge();
        passwordUnlockGestureLayout.setTouchBridge(null);
        if (motionEvent.getActionMasked() == 0) {
            KgdLogUtil.i(OplusKeyguardAbsKeyInputView.TAG, "bypass password dial touch bridge for biometric gesture");
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } finally {
            passwordUnlockGestureLayout.setTouchBridge(touchBridge);
        }
    }

    public abstract int getKeyboardWidgetId();

    public final ImageView getKgdSecurityOk() {
        return this.kgdSecurityOk;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.whiteSwanPinLayoutRunnable);
        post(this.whiteSwanPinLayoutRunnable);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        removeCallbacks(this.whiteSwanPinLayoutRunnable);
        post(this.whiteSwanPinLayoutRunnable);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.whiteSwanPinLayoutRunnable);
        cancelPendingFbePasswordDialFadeIn();
        super.onDetachedFromWindow();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.kgdSecurityOk = (ImageView) findViewById(R.id.iv_intput_next);
        View viewFindViewById = findViewById(getKeyboardWidgetId());
        this.keyboardWidget = viewFindViewById;
        if (viewFindViewById instanceof COUIPasswordDial) {
            COUIPasswordDial cOUIPasswordDial = (COUIPasswordDial) viewFindViewById;
            PasswordUnlockGestureLayout passwordUnlockGestureLayout = (PasswordUnlockGestureLayout) findViewById(R.id.password_unlock_gesture_root);
            View viewFindViewById2 = findViewById(R.id.password_unlock_panel);
            View viewFindViewById3 = findViewById(R.id.kgd_normal_navigation_widget);
            View viewFindViewById4 = findViewById(R.id.resetPasswordButton);
            View viewFindViewById5 = findViewById(R.id.securityEditInputWidget);
            this.passwordUnlockGestureRoot = passwordUnlockGestureLayout;
            this.passwordUnlockPanel = viewFindViewById2;
            cOUIPasswordDial.setVisibility(0);
            cOUIPasswordDial.setRightStyle(null, false);
            cOUIPasswordDial.bindUnlockGesture(passwordUnlockGestureLayout, viewFindViewById2, CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new View[]{viewFindViewById3, viewFindViewById4, viewFindViewById5}));
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView
    public void onStateChangedStart(OplusKsState oplusKsState, OplusKsState oplusKsState2) {
        super.onStateChangedStart(oplusKsState, oplusKsState2);
        if (oplusKsState2 != OplusKsState.STATE_NORMAL) {
            cancelPendingFbePasswordDialFadeIn();
        }
        this.isBiometricPage = oplusKsState2 == OplusKsState.STATE_BIOMETRIC;
    }

    public final void playPasswordDialEnterAnim() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        View view = this.keyboardWidget;
        COUIPasswordDial cOUIPasswordDial = view instanceof COUIPasswordDial ? (COUIPasswordDial) view : null;
        if (cOUIPasswordDial != null) {
            cancelFbePasswordDialFadeIn(cOUIPasswordDial);
            cOUIPasswordDial.animate().cancel();
            View view2 = this.passwordUnlockPanel;
            if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            cOUIPasswordDial.setAlpha(1.0f);
            View view3 = this.passwordUnlockPanel;
            if (view3 != null) {
                view3.setAlpha(1.0f);
            }
            cOUIPasswordDial.setVisibility(0);
            cOUIPasswordDial.enterAnimRequested = true;
            OplusKeyguardPinBaseInputView$whiteSwanPinLayoutRunnable$1 oplusKeyguardPinBaseInputView$whiteSwanPinLayoutRunnable$1 = new OplusKeyguardPinBaseInputView$whiteSwanPinLayoutRunnable$1(1);
            oplusKeyguardPinBaseInputView$whiteSwanPinLayoutRunnable$1.this$0 = cOUIPasswordDial;
            VarHandle.storeStoreFence();
            post(oplusKeyguardPinBaseInputView$whiteSwanPinLayoutRunnable$1);
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView
    public void resetPasswordText(boolean z, boolean z2, WrongAnimationType wrongAnimationType) {
        View view = this.keyboardWidget;
        if (view instanceof COUIPasswordDial) {
            ((COUIPasswordDial) view).setRightStyle(null, true);
        } else if (view instanceof NumericKeyboardWidget) {
            ((NumericKeyboardWidget) view).setRightStyle(null, true);
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView
    public void setPasswordEntryEnabled(boolean z, boolean z2) {
        View view = this.keyboardWidget;
        if (view != null) {
            view.setEnabled(z);
        }
    }

    public final void setViewTopMargin(int i, int i2) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null || marginLayoutParams.topMargin == i2) {
            return;
        }
        marginLayoutParams.topMargin = i2;
        viewFindViewById.setLayoutParams(marginLayoutParams);
    }

    public final void showPasswordDialExpandedImmediately() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        View view = this.keyboardWidget;
        COUIPasswordDial cOUIPasswordDial = view instanceof COUIPasswordDial ? (COUIPasswordDial) view : null;
        if (cOUIPasswordDial != null) {
            cancelFbePasswordDialFadeIn(cOUIPasswordDial);
            cOUIPasswordDial.animate().cancel();
            View view2 = this.passwordUnlockPanel;
            if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            cOUIPasswordDial.setAlpha(1.0f);
            View view3 = this.passwordUnlockPanel;
            if (view3 != null) {
                view3.setAlpha(1.0f);
            }
            cOUIPasswordDial.showExpandedImmediately();
        }
    }

    public final void showPasswordDialExpandedWithFadeIn() {
        if (KeyguardUtils.Companion.isSystemFbeMode(getContext())) {
            View view = this.keyboardWidget;
            COUIPasswordDial cOUIPasswordDial = view instanceof COUIPasswordDial ? (COUIPasswordDial) view : null;
            if (cOUIPasswordDial != null) {
                View view2 = this.passwordUnlockPanel;
                if (view2 == null) {
                    view2 = cOUIPasswordDial;
                }
                cancelFbePasswordDialFadeIn(cOUIPasswordDial);
                cOUIPasswordDial.animate().cancel();
                view2.animate().cancel();
                cOUIPasswordDial.showExpandedImmediately();
                cOUIPasswordDial.setVisibility(0);
                cOUIPasswordDial.setAlpha(1.0f);
                view2.setAlpha(0.0f);
                int i = this.fbePasswordDialFadeInGeneration + 1;
                this.fbePasswordDialFadeInGeneration = i;
                this.fbePasswordDialFadeInActive = true;
                OplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$1 oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$1 = new OplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$1(1);
                oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$1.this$0 = this;
                oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$1.$generation = i;
                oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$1.$passwordDial = cOUIPasswordDial;
                oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$1.$fadeTarget = view2;
                VarHandle.storeStoreFence();
                OplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$1 oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$12 = new OplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$1(0);
                oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$12.this$0 = this;
                oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$12.$generation = i;
                oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$12.$passwordDial = cOUIPasswordDial;
                oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$12.$fadeTarget = view2;
                VarHandle.storeStoreFence();
                this.fbePasswordDialFadeInRunnable = oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$1;
                this.fbePasswordDialFadeInWatchdog = oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$12;
                postDelayed(oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$1, 100L);
                postDelayed(oplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$12, 800L);
            }
        }
    }
}
