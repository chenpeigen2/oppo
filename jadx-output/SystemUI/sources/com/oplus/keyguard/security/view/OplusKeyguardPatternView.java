package com.oplus.keyguard.security.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.R;
import com.oplus.keyguard.security.anim.OplusKsBaseSwitchable;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusKeyguardPatternView extends OplusKeyguardInputView {
    public static final Companion Companion = new Companion();
    private View colorLockPatternView;
    private KeyboardKeyUpListener keyboardKeyUpListener;
    private final Rect mLockPatternScreenBounds;
    private final int[] mTmpPosition;
    private final Runnable whiteSwanPatternLayoutRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public OplusKeyguardPatternView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        OplusKeyguardPatternView$whiteSwanPatternLayoutRunnable$1 oplusKeyguardPatternView$whiteSwanPatternLayoutRunnable$1 = new OplusKeyguardPatternView$whiteSwanPatternLayoutRunnable$1();
        oplusKeyguardPatternView$whiteSwanPatternLayoutRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.whiteSwanPatternLayoutRunnable = oplusKeyguardPatternView$whiteSwanPatternLayoutRunnable$1;
        this.mTmpPosition = new int[2];
        this.mLockPatternScreenBounds = new Rect();
    }

    @Override // com.android.keyguard.KeyguardInputView
    public boolean disallowInterceptTouch(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View view = this.colorLockPatternView;
            if (view != null) {
                view.getLocationOnScreen(this.mTmpPosition);
            }
            Rect rect = this.mLockPatternScreenBounds;
            int[] iArr = this.mTmpPosition;
            int i = iArr[0];
            int i2 = i - 40;
            int i3 = iArr[1] - 40;
            View view2 = this.colorLockPatternView;
            int width = i + (view2 != null ? view2.getWidth() : 0) + 40;
            int i4 = this.mTmpPosition[1];
            View view3 = this.colorLockPatternView;
            rect.set(i2, i3, width, i4 + (view3 != null ? view3.getHeight() : 0) + 40);
        }
        return this.mLockPatternScreenBounds.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyboardKeyUpListener keyboardKeyUpListener;
        if (keyEvent == null || keyEvent.getAction() != 1 || (keyboardKeyUpListener = this.keyboardKeyUpListener) == null) {
            return false;
        }
        return OplusKeyguardPatternViewController.access$onKeyUp(((OplusKeyguardPatternViewController$keyboardKeyUpListener$2$1) keyboardKeyUpListener).this$0, keyEvent.getKeyCode());
    }

    public final KeyboardKeyUpListener getKeyboardKeyUpListener() {
        return this.keyboardKeyUpListener;
    }

    public OplusKsSwitchable getSwitchable() {
        return new OplusKsBaseSwitchable(this, findViewById(R.id.keyguardMessageWidget), (View) null, (View) null, this.colorLockPatternView, findViewById(R.id.kgd_normal_navigation_widget), findViewById(R.id.forgetPasswordButton), findViewById(R.id.showPasswordButton), findViewById(R.id.resetPasswordButton), getBackView(), getOlockView(), getOlockInputTpisView(), getOlockForgetHelpButton(), findViewById(R.id.secure_lock_device_tips), 512);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.whiteSwanPatternLayoutRunnable);
        post(this.whiteSwanPatternLayoutRunnable);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        removeCallbacks(this.whiteSwanPatternLayoutRunnable);
        post(this.whiteSwanPatternLayoutRunnable);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.whiteSwanPatternLayoutRunnable);
        super.onDetachedFromWindow();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setDefaultFocusHighlightEnabled(false);
        this.colorLockPatternView = findViewById(R.id.colorLockPatternView);
    }

    public final void setKeyboardKeyUpListener(KeyboardKeyUpListener keyboardKeyUpListener) {
        this.keyboardKeyUpListener = keyboardKeyUpListener;
    }
}
