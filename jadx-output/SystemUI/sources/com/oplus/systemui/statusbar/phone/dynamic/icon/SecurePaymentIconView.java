package com.oplus.systemui.statusbar.phone.dynamic.icon;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.EmbossMaskFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.android.systemui.Dependency;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.oplus.systemui.statusbar.phone.dynamic.DynamicIcon;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.IconSource;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SecurePaymentIconView extends OplusStatusBarIconView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int mCircleAlpha;
    public ValueAnimator mCircleFadeAnimator;
    public Drawable mContentDrawable;
    public float mDarkIntensity;
    public final int mDiameter;
    public boolean mDoCircleFadeAnimation;
    public boolean mDoCircleRotateAnimation;
    public boolean mDoRiskRecoveryAnimation;
    public Drawable mFillingRiskDrawable;
    public int mHeight;
    public int mIconTint;
    public int mLayoutLeft;
    public int mMode;
    public float mNoRiskSymbolScale;
    public Paint mPaint;
    public int mPaintColor;
    public Path mPath;
    public final Interpolator mPathInterpolator;
    public RectF mRectF;
    public int mRiskDetection;
    public float mRiskSymbolScale;
    public float mRotateAngle;
    public float mRotateRadian;
    public float mRotationX;
    public float mRotationY;
    public int mShieldAlpha;
    public Drawable mShieldDrawable;
    public long mStartTime;
    public ValueAnimator mSymbolScaleAnimator;
    public final ArrayList mTintArea;
    public int mWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.dynamic.icon.SecurePaymentIconView$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ SecurePaymentIconView this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            SecurePaymentIconView securePaymentIconView = this.this$0;
            if (securePaymentIconView.mDoRiskRecoveryAnimation) {
                securePaymentIconView.mNoRiskSymbolScale = fFloatValue;
            } else {
                int i = securePaymentIconView.mMode;
                if (i == 2) {
                    securePaymentIconView.mRiskSymbolScale = fFloatValue;
                } else if (i == 3) {
                    securePaymentIconView.mNoRiskSymbolScale = fFloatValue;
                }
            }
            securePaymentIconView.postInvalidate();
        }
    }

    public SecurePaymentIconView(Context context, String str, boolean z) {
        super(context, str, z);
        this.mPathInterpolator = new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f);
        this.mTintArea = new ArrayList();
        this.mMode = 0;
        this.mIconTint = -1;
        this.mLayoutLeft = -1;
        this.mDiameter = 19;
        this.mRotateRadian = 0.0f;
        this.mRotateAngle = 0.0f;
        this.mDoCircleRotateAnimation = false;
        this.mDoCircleFadeAnimation = false;
        this.mDoRiskRecoveryAnimation = false;
        this.mCircleAlpha = 255;
        this.mRiskSymbolScale = 0.0f;
        this.mNoRiskSymbolScale = 0.0f;
        this.mShieldAlpha = 178;
        this.mRiskDetection = 0;
        init$3$1();
    }

    @Override // com.oplus.systemui.statusbar.phone.dynamic.icon.OplusStatusBarIconView
    public final void applyDynamicIcon(DynamicIcon dynamicIcon, boolean z) {
        super.applyDynamicIcon(dynamicIcon, z);
        if ((dynamicIcon.getIconSource() instanceof IconSource.StateLinkIconSource) && dynamicIcon.getVisible() && !getBlocked()) {
            switch (((IconSource.StateLinkIconSource) dynamicIcon.getIconSource()).getIconState()) {
                case 1000:
                    this.mStartTime = System.currentTimeMillis();
                    this.mCircleAlpha = 255;
                    this.mShieldAlpha = 178;
                    this.mMode = 1;
                    this.mRiskDetection = 1;
                    this.mDoCircleRotateAnimation = true;
                    invalidate();
                    break;
                case 1001:
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", "startRiskDiscoveryAnimation()");
                    }
                    clearAnimations();
                    this.mMode = 2;
                    this.mRiskSymbolScale = 0.0f;
                    this.mNoRiskSymbolScale = 0.0f;
                    this.mDoRiskRecoveryAnimation = false;
                    this.mCircleFadeAnimator.start();
                    break;
                case 1002:
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", "startRiskRecoveryAnimation()");
                    }
                    clearAnimations();
                    this.mDoRiskRecoveryAnimation = true;
                    this.mRiskSymbolScale = 1.0f;
                    this.mNoRiskSymbolScale = 0.0f;
                    this.mSymbolScaleAnimator.start();
                    break;
                case 1004:
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", "startNoRiskDiscoveryAnimation()");
                    }
                    clearAnimations();
                    this.mMode = 3;
                    this.mRiskSymbolScale = 0.0f;
                    this.mNoRiskSymbolScale = 0.0f;
                    this.mDoRiskRecoveryAnimation = false;
                    this.mCircleFadeAnimator.start();
                    break;
            }
        }
    }

    public final void clearAnimations() {
        if (this.mCircleFadeAnimator.isRunning()) {
            this.mCircleFadeAnimator.cancel();
        }
        if (this.mSymbolScaleAnimator.isRunning()) {
            this.mSymbolScaleAnimator.cancel();
        }
    }

    @Override // com.oplus.systemui.statusbar.phone.dynamic.icon.OplusStatusBarIconView, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ int getSlotTag() {
        return super.getSlotTag();
    }

    public final void init$3$1() {
        int i = this.mDiameter;
        float f = i - 3;
        this.mRectF = new RectF(3.0f, 3.0f, f, f);
        float f2 = (i / 2.0f) + 0.0f;
        this.mRotationX = f2;
        this.mRotationY = f2;
        this.mPath = new Path();
        this.mPaint = new Paint();
        float f3 = this.mRotationX;
        final int i2 = 0;
        final int i3 = 1;
        this.mPaint.setMaskFilter(new EmbossMaskFilter(new float[]{f3, f3, 200.0f}, 0.7f, 5.0f, 2.0f));
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(3.0f);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setDither(true);
        this.mShieldDrawable = getContext().getDrawable(R.drawable.stat_high_light_payment_outline);
        this.mFillingRiskDrawable = getContext().getDrawable(R.drawable.stat_high_light_payment_risk);
        this.mContentDrawable = getContext().getDrawable(R.drawable.stat_high_light_payment_safe);
        this.mHeight = this.mShieldDrawable.getIntrinsicHeight();
        this.mWidth = this.mShieldDrawable.getIntrinsicWidth();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mSymbolScaleAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.mSymbolScaleAnimator.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.systemui.statusbar.phone.dynamic.icon.SecurePaymentIconView.1
            public final /* synthetic */ SecurePaymentIconView this$0;

            {
                this.this$0 = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                switch (i2) {
                    case 0:
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", "onAnimationCancel");
                        }
                        SecurePaymentIconView securePaymentIconView = this.this$0;
                        if (securePaymentIconView.mDoRiskRecoveryAnimation) {
                            securePaymentIconView.mDoRiskRecoveryAnimation = false;
                            securePaymentIconView.mMode = 3;
                        }
                        securePaymentIconView.postInvalidate();
                        break;
                    default:
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", "onAnimationCancel");
                        }
                        SecurePaymentIconView securePaymentIconView2 = this.this$0;
                        securePaymentIconView2.mDoCircleFadeAnimation = false;
                        securePaymentIconView2.mCircleAlpha = 0;
                        securePaymentIconView2.mShieldAlpha = 255;
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                switch (i2) {
                    case 0:
                        if (LogUtil.getNormalDebug()) {
                            StringBuilder sb = new StringBuilder("mSymbolScaleAnimator onAnimationEnd 22 mMode=");
                            sb.append(this.this$0.mMode);
                            sb.append(", mDoRiskRecoveryAnimation=");
                            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", sb, this.this$0.mDoRiskRecoveryAnimation);
                        }
                        SecurePaymentIconView securePaymentIconView = this.this$0;
                        if (securePaymentIconView.mDoRiskRecoveryAnimation) {
                            securePaymentIconView.mDoRiskRecoveryAnimation = false;
                            securePaymentIconView.mMode = 3;
                        }
                        securePaymentIconView.postInvalidate();
                        break;
                    default:
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", "mCircleFadeAnimator onAnimationEnd");
                        }
                        SecurePaymentIconView securePaymentIconView2 = this.this$0;
                        securePaymentIconView2.mDoCircleFadeAnimation = false;
                        securePaymentIconView2.mSymbolScaleAnimator.start();
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                switch (i2) {
                    case 0:
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", "mSymbolScaleAnimator onAnimationStart");
                            break;
                        }
                        break;
                    default:
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", "mCircleFadeAnimator onAnimationStart");
                        }
                        SecurePaymentIconView securePaymentIconView = this.this$0;
                        securePaymentIconView.mDoCircleFadeAnimation = true;
                        securePaymentIconView.mDoCircleRotateAnimation = false;
                        break;
                }
            }
        });
        ValueAnimator valueAnimator = this.mSymbolScaleAnimator;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(anonymousClass2);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.mCircleFadeAnimator = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(200L);
        this.mCircleFadeAnimator.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.systemui.statusbar.phone.dynamic.icon.SecurePaymentIconView.1
            public final /* synthetic */ SecurePaymentIconView this$0;

            {
                this.this$0 = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                switch (i3) {
                    case 0:
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", "onAnimationCancel");
                        }
                        SecurePaymentIconView securePaymentIconView = this.this$0;
                        if (securePaymentIconView.mDoRiskRecoveryAnimation) {
                            securePaymentIconView.mDoRiskRecoveryAnimation = false;
                            securePaymentIconView.mMode = 3;
                        }
                        securePaymentIconView.postInvalidate();
                        break;
                    default:
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", "onAnimationCancel");
                        }
                        SecurePaymentIconView securePaymentIconView2 = this.this$0;
                        securePaymentIconView2.mDoCircleFadeAnimation = false;
                        securePaymentIconView2.mCircleAlpha = 0;
                        securePaymentIconView2.mShieldAlpha = 255;
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                switch (i3) {
                    case 0:
                        if (LogUtil.getNormalDebug()) {
                            StringBuilder sb = new StringBuilder("mSymbolScaleAnimator onAnimationEnd 22 mMode=");
                            sb.append(this.this$0.mMode);
                            sb.append(", mDoRiskRecoveryAnimation=");
                            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", sb, this.this$0.mDoRiskRecoveryAnimation);
                        }
                        SecurePaymentIconView securePaymentIconView = this.this$0;
                        if (securePaymentIconView.mDoRiskRecoveryAnimation) {
                            securePaymentIconView.mDoRiskRecoveryAnimation = false;
                            securePaymentIconView.mMode = 3;
                        }
                        securePaymentIconView.postInvalidate();
                        break;
                    default:
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", "mCircleFadeAnimator onAnimationEnd");
                        }
                        SecurePaymentIconView securePaymentIconView2 = this.this$0;
                        securePaymentIconView2.mDoCircleFadeAnimation = false;
                        securePaymentIconView2.mSymbolScaleAnimator.start();
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                switch (i3) {
                    case 0:
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", "mSymbolScaleAnimator onAnimationStart");
                            break;
                        }
                        break;
                    default:
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_STATUSBAR, "SecurePaymentIconView", "mCircleFadeAnimator onAnimationStart");
                        }
                        SecurePaymentIconView securePaymentIconView = this.this$0;
                        securePaymentIconView.mDoCircleFadeAnimation = true;
                        securePaymentIconView.mDoCircleRotateAnimation = false;
                        break;
                }
            }
        });
        ValueAnimator valueAnimator2 = this.mCircleFadeAnimator;
        SecurePaymentIconView$$ExternalSyntheticLambda0 securePaymentIconView$$ExternalSyntheticLambda0 = new SecurePaymentIconView$$ExternalSyntheticLambda0();
        securePaymentIconView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(securePaymentIconView$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.AnimatedImageView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((DarkIconDispatcher) Dependency.sDependency.getDependencyInner(DarkIconDispatcher.class)).addDarkReceiver(this);
    }

    @Override // com.oplus.systemui.statusbar.phone.dynamic.icon.OplusStatusBarIconView, com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public final void onDarkChanged(ArrayList arrayList, float f, int i) {
        boolean z = (i == this.mIconTint && f == this.mDarkIntensity && this.mTintArea.equals(arrayList)) ? false : true;
        this.mIconTint = i;
        this.mDarkIntensity = f;
        this.mTintArea.clear();
        this.mTintArea.addAll(arrayList);
        if (z && isAttachedToWindow()) {
            int tint = DarkIconDispatcher.getTint(this.mTintArea, this, this.mIconTint);
            this.mPaintColor = tint;
            Drawable drawable = this.mShieldDrawable;
            if (drawable == null || this.mContentDrawable == null) {
                return;
            }
            drawable.setTintList(ColorStateList.valueOf(tint));
            postInvalidate();
        }
    }

    @Override // com.android.systemui.statusbar.AnimatedImageView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((DarkIconDispatcher) Dependency.sDependency.getDependencyInner(DarkIconDispatcher.class)).removeDarkReceiver(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00d2  */
    @Override // com.oplus.systemui.statusbar.phone.dynamic.icon.OplusStatusBarIconView, android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r13) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.dynamic.icon.SecurePaymentIconView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int[] locationOnScreen;
        super.onLayout(z, i, i2, i3, i4);
        if (this.mRiskDetection == 0 || (locationOnScreen = getLocationOnScreen()) == null || locationOnScreen.length <= 0) {
            return;
        }
        int i5 = this.mLayoutLeft;
        int i6 = locationOnScreen[0];
        if (i5 != i6) {
            this.mLayoutLeft = i6;
            int tint = DarkIconDispatcher.getTint(this.mTintArea, this, this.mIconTint);
            this.mPaintColor = tint;
            Drawable drawable = this.mShieldDrawable;
            if (drawable == null || this.mContentDrawable == null) {
                return;
            }
            drawable.setTintList(ColorStateList.valueOf(tint));
            postInvalidate();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (getBlocked()) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(this.mWidth, this.mHeight);
        }
    }

    @Override // com.oplus.systemui.statusbar.phone.dynamic.icon.OplusStatusBarIconView, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ void setVisibleState(int i) {
        super.setVisibleState(i);
    }

    public SecurePaymentIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPathInterpolator = new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f);
        this.mTintArea = new ArrayList();
        this.mMode = 0;
        this.mIconTint = -1;
        this.mLayoutLeft = -1;
        this.mDiameter = 19;
        this.mRotateRadian = 0.0f;
        this.mRotateAngle = 0.0f;
        this.mDoCircleRotateAnimation = false;
        this.mDoCircleFadeAnimation = false;
        this.mDoRiskRecoveryAnimation = false;
        this.mCircleAlpha = 255;
        this.mRiskSymbolScale = 0.0f;
        this.mNoRiskSymbolScale = 0.0f;
        this.mShieldAlpha = 178;
        this.mRiskDetection = 0;
        init$3$1();
    }
}
