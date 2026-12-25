package com.oplus.zoom.zoommenu;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemProperties;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import com.android.wm.shell.R;
import com.android.wm.shell.common.ShellExecutor;
import com.oplus.zoom.common.ZoomDCSManager;
import com.oplus.zoom.common.ZoomPositionInfo;
import com.oplus.zoom.ui.common.UiLogUtils;
import com.oplus.zoom.zoomstate.ZoomStateManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SimpleModeControlViewManager {
    private static final int HIDE_BUTTON_DELAY = 1500;
    private static final int HIDE_BUTTON_MSG = 100;
    private static final String TAG = "SimpleModeControlViewManager";
    private boolean mIsShow;
    private ZoomStateManager mStateManager;
    private SimpleModeControlView mView;
    private WindowManager mWm;
    private AnimatorSet mShowAnimSet = new AnimatorSet();
    private AnimatorSet mHideAnimSet = new AnimatorSet();
    private int mDelayTime = 0;
    private final SimpleModeButtonHandler mHandler = new SimpleModeButtonHandler();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SimpleModeButtonHandler extends Handler {
        public SimpleModeButtonHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 100) {
                return;
            }
            SimpleModeControlViewManager.this.removeSimpleModeControlView(true, false);
        }
    }

    public SimpleModeControlViewManager(ZoomStateManager zoomStateManager) {
        this.mStateManager = zoomStateManager;
    }

    private void hideSimpleButtonWithAnim(boolean z) {
        this.mShowAnimSet.cancel();
        this.mHandler.removeMessages(100);
        if (this.mView == null) {
            UiLogUtils.w(TAG, "mView == null");
            return;
        }
        if (this.mHideAnimSet.isRunning()) {
            UiLogUtils.w(TAG, "hide anim running");
            this.mHideAnimSet.cancel();
            return;
        }
        if (!z) {
            UiLogUtils.d(TAG, "hideSimpleButton no anim");
            this.mView.setVisibility(8);
            this.mWm.removeView(this.mView);
            this.mView = null;
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mView, (Property<SimpleModeControlView, Float>) View.ALPHA, 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mView, (Property<SimpleModeControlView, Float>) View.SCALE_X, 1.0f, 0.8f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mView, (Property<SimpleModeControlView, Float>) View.SCALE_Y, 1.0f, 0.8f);
        this.mHideAnimSet.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.zoom.zoommenu.SimpleModeControlViewManager.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (SimpleModeControlViewManager.this.mWm == null || SimpleModeControlViewManager.this.mView == null || !SimpleModeControlViewManager.this.mView.isAttachedToWindow()) {
                    return;
                }
                UiLogUtils.d(SimpleModeControlViewManager.TAG, "hideSimpleButton animationEnd, remove view");
                SimpleModeControlViewManager.this.mView.setVisibility(8);
                SimpleModeControlViewManager.this.mWm.removeView(SimpleModeControlViewManager.this.mView);
                SimpleModeControlViewManager.this.mView = null;
            }
        });
        this.mHideAnimSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        this.mHideAnimSet.setDuration(150L);
        this.mHideAnimSet.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        this.mHideAnimSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeSimpleModeControlView$3() {
        this.mStateManager.exitZoom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$showSimpleModeControlView$0(View view, MotionEvent motionEvent) {
        removeSimpleModeControlView(true, false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showSimpleModeControlView$1(View view) {
        removeSimpleModeControlView(false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$showSimpleModeControlView$2(View view, MotionEvent motionEvent) {
        removeSimpleModeControlView(false, true);
        return true;
    }

    private void showSimpleButtonWithAnim() {
        if (this.mView == null) {
            UiLogUtils.w(TAG, "mView == null");
            return;
        }
        if (this.mShowAnimSet.isRunning()) {
            UiLogUtils.w(TAG, "show anim running");
            this.mShowAnimSet.cancel();
            return;
        }
        this.mDelayTime = SystemProperties.getInt("persist.sys.zoom_tip_delaytime", HIDE_BUTTON_DELAY);
        SimpleModeButtonHandler simpleModeButtonHandler = this.mHandler;
        simpleModeButtonHandler.sendMessageDelayed(simpleModeButtonHandler.obtainMessage(100), this.mDelayTime);
        this.mShowAnimSet.playTogether(ObjectAnimator.ofFloat(this.mView, (Property<SimpleModeControlView, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.mView, (Property<SimpleModeControlView, Float>) View.SCALE_X, 0.8f, 1.0f), ObjectAnimator.ofFloat(this.mView, (Property<SimpleModeControlView, Float>) View.SCALE_Y, 0.8f, 1.0f));
        this.mShowAnimSet.setDuration(150L);
        this.mShowAnimSet.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f));
        this.mShowAnimSet.start();
    }

    public void removeSimpleModeControlView(boolean z, boolean z2) {
        if (this.mIsShow) {
            UiLogUtils.d(TAG, "removeSimpleModeControlView");
            if (z2) {
                ShellExecutor mainExecutor = this.mStateManager.getMainExecutor();
                SimpleModeControlViewManager$$ExternalSyntheticLambda3 simpleModeControlViewManager$$ExternalSyntheticLambda3 = new SimpleModeControlViewManager$$ExternalSyntheticLambda3();
                simpleModeControlViewManager$$ExternalSyntheticLambda3.f$0 = this;
                VarHandle.storeStoreFence();
                mainExecutor.execute(simpleModeControlViewManager$$ExternalSyntheticLambda3);
                ZoomDCSManager.getInstance().onZoomCloseWithType(this.mStateManager.getZoomTaskInfo().taskId, ZoomDCSManager.CLOSE_SIMPLE_MODE_BUTTON);
            }
            hideSimpleButtonWithAnim(z);
            this.mIsShow = false;
        }
    }

    public void showSimpleModeControlView(ZoomPositionInfo zoomPositionInfo, Context context) {
        if (this.mView != null) {
            UiLogUtils.d(TAG, "simpleModeControlView already exist");
            return;
        }
        this.mWm = (WindowManager) context.getSystemService("window");
        SimpleModeControlView simpleModeControlView = (SimpleModeControlView) LayoutInflater.from(context).inflate(R.layout.simple_mode_button, (ViewGroup) null);
        this.mView = simpleModeControlView;
        simpleModeControlView.initWindowParams(zoomPositionInfo, context);
        SimpleModeControlView simpleModeControlView2 = this.mView;
        SimpleModeControlViewManager$$ExternalSyntheticLambda0 simpleModeControlViewManager$$ExternalSyntheticLambda0 = new SimpleModeControlViewManager$$ExternalSyntheticLambda0(0);
        simpleModeControlViewManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        simpleModeControlView2.setOnTouchListener(simpleModeControlViewManager$$ExternalSyntheticLambda0);
        View buttonContent = this.mView.getButtonContent();
        SimpleModeControlViewManager$$ExternalSyntheticLambda1 simpleModeControlViewManager$$ExternalSyntheticLambda1 = new SimpleModeControlViewManager$$ExternalSyntheticLambda1();
        simpleModeControlViewManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        buttonContent.setOnClickListener(simpleModeControlViewManager$$ExternalSyntheticLambda1);
        View button = this.mView.getButton();
        SimpleModeControlViewManager$$ExternalSyntheticLambda0 simpleModeControlViewManager$$ExternalSyntheticLambda02 = new SimpleModeControlViewManager$$ExternalSyntheticLambda0(1);
        simpleModeControlViewManager$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        button.setOnTouchListener(simpleModeControlViewManager$$ExternalSyntheticLambda02);
        this.mView.setAlpha(0.0f);
        if (this.mWm == null || this.mView.isAttachedToWindow()) {
            return;
        }
        UiLogUtils.d(TAG, "showSimpleModeControlView");
        WindowManager windowManager = this.mWm;
        SimpleModeControlView simpleModeControlView3 = this.mView;
        windowManager.addView(simpleModeControlView3, simpleModeControlView3.getWindowParams());
        showSimpleButtonWithAnim();
        this.mIsShow = true;
    }
}
