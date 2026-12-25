package com.oplus.zoom.zoommenu;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Binder;
import android.util.Property;
import android.view.IWindow;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceSession;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.window.InputTransferToken;
import com.android.wm.shell.R;
import com.oplus.zoom.common.LogD;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomParameterHelper;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomFullBoundManager extends WindowlessWindowManager {
    private static final int EXPAND_ANIM_DURATION = 600;
    private static final int FADE_OUT_ANIM_DURATION = 150;
    private static final int OFFSET_TIME_FADE_OUT = 150;
    private static final int SHRINK_ANIM_DURATION = 250;
    private static final String TAG = "ZoomDecor";
    private Context mContext;
    private View mFull;
    private View mFullBound;
    private AnimatorSet mFullBoundAnimator;
    private boolean mIsExpand;
    private WindowManager.LayoutParams mLayoutParams;
    private SurfaceControl mLeash;
    private boolean mPendingRemove;
    private int mScreenHeight;
    private int mScreenWidth;
    SurfaceControl.Transaction mTransaction;
    private SurfaceControlViewHost mViewHost;
    private Rect mZoomPos;
    protected static final PathInterpolator FAST_OUT_SLOW_IN = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    protected static final PathInterpolator SHRINK_INTERPOLATOR = new PathInterpolator(0.17f, 0.0f, 0.83f, 1.0f);

    public ZoomFullBoundManager(Context context) {
        super(context.getResources().getConfiguration(), (SurfaceControl) null, (InputTransferToken) null);
        this.mContext = context;
        this.mTransaction = new SurfaceControl.Transaction();
    }

    private ValueAnimator buildExpandAnimation(boolean z) {
        int zoomCornerRadius = ZoomParameterHelper.getInstance().getZoomCornerRadius();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ZoomFullBoundManager$$ExternalSyntheticLambda0 zoomFullBoundManager$$ExternalSyntheticLambda0 = new ZoomFullBoundManager$$ExternalSyntheticLambda0();
        zoomFullBoundManager$$ExternalSyntheticLambda0.f$0 = this;
        zoomFullBoundManager$$ExternalSyntheticLambda0.f$1 = z;
        zoomFullBoundManager$$ExternalSyntheticLambda0.f$2 = zoomCornerRadius;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(zoomFullBoundManager$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.zoom.zoommenu.ZoomFullBoundManager.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (ZoomFullBoundManager.this.mPendingRemove) {
                    ZoomFullBoundManager.this.removeFullBoundInner();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (ZoomFullBoundManager.this.mFullBound == null || ZoomFullBoundManager.this.mFull == null) {
                    return;
                }
                ZoomFullBoundManager.this.mFullBound.setVisibility(0);
                ZoomFullBoundManager.this.mFull.setAlpha(1.0f);
                ZoomFullBoundManager.this.mFull.postInvalidate();
            }
        });
        if (z) {
            valueAnimatorOfFloat.setDuration(600L);
            valueAnimatorOfFloat.setInterpolator(FAST_OUT_SLOW_IN);
            return valueAnimatorOfFloat;
        }
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(SHRINK_INTERPOLATOR);
        return valueAnimatorOfFloat;
    }

    private ValueAnimator buildFadeOutAnimation() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mFull, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(150L);
        objectAnimatorOfFloat.setInterpolator(FAST_OUT_SLOW_IN);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.zoom.zoommenu.ZoomFullBoundManager.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (ZoomFullBoundManager.this.mFullBound == null || ZoomFullBoundManager.this.mFull == null || ZoomFullBoundManager.this.mIsExpand) {
                    return;
                }
                ZoomFullBoundManager.this.mFull.setAlpha(0.0f);
                ZoomFullBoundManager.this.mFull.postInvalidate();
            }
        });
        return objectAnimatorOfFloat;
    }

    private WindowManager.LayoutParams buildLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 2319, 16777272, -3);
        layoutParams.width = this.mScreenWidth;
        layoutParams.height = this.mScreenHeight;
        layoutParams.token = new Binder();
        layoutParams.setTitle("ZoomFullScreenView");
        layoutParams.privateFlags |= 536870976;
        return layoutParams;
    }

    private void cancelFullBoundAnim() {
        AnimatorSet animatorSet = this.mFullBoundAnimator;
        if (animatorSet == null || !animatorSet.isRunning()) {
            return;
        }
        this.mFullBoundAnimator.cancel();
        LogD.d("ZoomDecor", "startFullBoundAnim, cancel");
    }

    private void createFullBound(Rect rect) {
        if (this.mLeash == null || this.mViewHost == null) {
            this.mScreenHeight = ZoomDisplayController.getInstance().getScreenHeight();
            this.mScreenWidth = ZoomDisplayController.getInstance().getScreenWidth();
            this.mZoomPos = rect;
            this.mIsExpand = false;
            Context context = this.mContext;
            this.mViewHost = new SurfaceControlViewHost(context, context.getDisplay(), this, "ZoomFullBoundManager");
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.zoom_full_bound, (ViewGroup) null);
            this.mFullBound = viewInflate;
            View viewFindViewById = viewInflate.findViewById(R.id.full_bound);
            this.mFull = viewFindViewById;
            viewFindViewById.setBackgroundColor(Color.parseColor("#262660F5"));
            WindowManager.LayoutParams layoutParamsBuildLayoutParams = buildLayoutParams();
            this.mLayoutParams = layoutParamsBuildLayoutParams;
            this.mViewHost.setView(this.mFullBound, layoutParamsBuildLayoutParams);
            moveFullBound(rect);
            this.mTransaction.show(this.mLeash);
            this.mTransaction.apply();
            LogD.d("ZoomDecor", "createFullBound");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildExpandAnimation$0(boolean z, int i, ValueAnimator valueAnimator) {
        int iWidth;
        int iHeight;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (z) {
            iWidth = this.mZoomPos.width();
            int iHeight2 = this.mZoomPos.height();
            int i8 = i * 2;
            int i9 = this.mScreenWidth + i8;
            iHeight = this.mScreenHeight + i8;
            Rect rect = this.mZoomPos;
            i4 = -i;
            i7 = rect.left;
            i2 = rect.top;
            i5 = i9;
            i6 = iHeight2;
            i3 = i4;
        } else {
            int i10 = i * 2;
            iWidth = this.mScreenWidth + i10;
            int i11 = i10 + this.mScreenHeight;
            int iWidth2 = this.mZoomPos.width();
            iHeight = this.mZoomPos.height();
            i2 = -i;
            Rect rect2 = this.mZoomPos;
            int i12 = rect2.left;
            i3 = rect2.top;
            i4 = i12;
            i5 = iWidth2;
            i6 = i11;
            i7 = i2;
        }
        int i13 = (int) (((i5 - iWidth) * fFloatValue) + iWidth);
        int i14 = (int) (((iHeight - i6) * fFloatValue) + i6);
        int i15 = (int) (((i4 - i7) * fFloatValue) + i7);
        int i16 = (int) ((fFloatValue * (i3 - i2)) + i2);
        moveFullBound(new Rect(i15, i16, i13 + i15, i14 + i16));
    }

    private void moveFullBound(Rect rect) {
        if (this.mViewHost == null || this.mFull == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.width = rect.width();
        layoutParams.height = rect.height();
        layoutParams.leftMargin = rect.left;
        layoutParams.topMargin = rect.top;
        this.mFull.setLayoutParams(layoutParams);
        this.mViewHost.relayout(this.mLayoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFullBoundInner() {
        cancelFullBoundAnim();
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
        }
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl != null) {
            this.mTransaction.remove(surfaceControl);
            this.mTransaction.apply();
        }
        this.mViewHost = null;
        this.mLeash = null;
        this.mFullBound = null;
        this.mFull = null;
        this.mPendingRemove = false;
        LogD.d("ZoomDecor", "removeFullBoundInner");
    }

    private void startFullBoundAnim(boolean z) {
        if (this.mIsExpand == z) {
            return;
        }
        LogD.d("ZoomDecor", "startFullBoundAnim isExpand = " + z);
        this.mIsExpand = z;
        AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            animatorSet.play(buildExpandAnimation(true));
        } else {
            ValueAnimator valueAnimatorBuildExpandAnimation = buildExpandAnimation(false);
            ValueAnimator valueAnimatorBuildFadeOutAnimation = buildFadeOutAnimation();
            valueAnimatorBuildFadeOutAnimation.setStartDelay(150L);
            animatorSet.play(valueAnimatorBuildExpandAnimation).with(valueAnimatorBuildFadeOutAnimation);
        }
        cancelFullBoundAnim();
        this.mFullBoundAnimator = animatorSet;
        animatorSet.start();
    }

    public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(new SurfaceSession()).setColorLayer().setBufferSize(this.mScreenWidth, this.mScreenHeight).setFormat(3).setName("ZoomFullBound").setCallsite("ZoomFullBoundManager#attachToParentSurface").build();
        this.mLeash = surfaceControlBuild;
        return surfaceControlBuild;
    }

    public void hideFullBound() {
        if (this.mLeash == null || this.mViewHost == null) {
            return;
        }
        startFullBoundAnim(false);
    }

    public void removeFullBound() {
        AnimatorSet animatorSet = this.mFullBoundAnimator;
        if (animatorSet == null || !animatorSet.isRunning()) {
            removeFullBoundInner();
        } else {
            this.mPendingRemove = true;
        }
    }

    public void showFullBound(Rect rect) {
        if (this.mLeash == null || this.mViewHost == null) {
            createFullBound(rect);
        }
        this.mPendingRemove = false;
        startFullBoundAnim(true);
    }
}
