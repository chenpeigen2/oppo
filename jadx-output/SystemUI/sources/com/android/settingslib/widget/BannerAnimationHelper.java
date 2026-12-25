package com.android.settingslib.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.OneShotPreDrawListener;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BannerAnimationHelper {
    private final View bannerView;
    private final View contentView;
    private final Context context;
    public float currentProgress = 1.0f;
    private final BannerAnimationHelper$heightProperty$1 heightProperty = new FloatPropertyCompat() { // from class: com.android.settingslib.widget.BannerAnimationHelper$heightProperty$1
        {
            super("viewHeight");
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            return ((View) obj).getLayoutParams().height;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            this.this$0.updateFrameLogic((int) f);
        }
    };
    public int initialBottomMargin;
    public int initialTopMargin;
    public int measuredFullHeight;
    private SpringAnimation springAnim;
    public int targetWidth;

    /* renamed from: $r8$lambda$Ur3bTLJq9P5MrmGPf-srACYm-lg, reason: not valid java name */
    public static void m5402$r8$lambda$Ur3bTLJq9P5MrmGPfsrACYmlg(BannerAnimationHelper bannerAnimationHelper, boolean z, Function0 function0) {
        bannerAnimationHelper.bannerView.setLayerType(0, null);
        if (z) {
            bannerAnimationHelper.restoreState();
            ViewGroup.LayoutParams layoutParams = bannerAnimationHelper.bannerView.getLayoutParams();
            layoutParams.height = -2;
            layoutParams.width = -1;
            bannerAnimationHelper.contentView.setAlpha(1.0f);
            bannerAnimationHelper.contentView.setTranslationY(0.0f);
            bannerAnimationHelper.bannerView.setAlpha(1.0f);
        } else {
            bannerAnimationHelper.bannerView.setVisibility(8);
            bannerAnimationHelper.bannerView.setAlpha(1.0f);
        }
        function0.invoke();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.settingslib.widget.BannerAnimationHelper$heightProperty$1] */
    public BannerAnimationHelper(Context context, View view, View view2) {
        this.context = context;
        this.bannerView = view;
        this.contentView = view2;
    }

    public final void animate(boolean z, Function0 function0) {
        float height;
        float f;
        SpringAnimation springAnimation = this.springAnim;
        if (springAnimation != null && springAnimation.mRunning) {
            springAnimation.cancel();
        }
        this.bannerView.setHasTransientState(true);
        this.bannerView.setLayerType(2, null);
        restoreState();
        Object parent = this.bannerView.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            this.bannerView.setVisibility(z ? 0 : 8);
            function0.invoke();
            return;
        }
        if (view.getWidth() == 0 && this.bannerView.isAttachedToWindow()) {
            BannerAnimationHelper$$ExternalSyntheticLambda0 bannerAnimationHelper$$ExternalSyntheticLambda0 = new BannerAnimationHelper$$ExternalSyntheticLambda0();
            bannerAnimationHelper$$ExternalSyntheticLambda0.f$0 = this;
            bannerAnimationHelper$$ExternalSyntheticLambda0.f$1 = z;
            bannerAnimationHelper$$ExternalSyntheticLambda0.f$2 = function0;
            VarHandle.storeStoreFence();
            OneShotPreDrawListener.add(view, bannerAnimationHelper$$ExternalSyntheticLambda0);
            return;
        }
        Object parent2 = view.getParent();
        View view2 = parent2 instanceof View ? (View) parent2 : null;
        int width = (view2 == null || view2.getWidth() <= 0) ? view.getWidth() > 0 ? view.getWidth() : this.context.getResources().getDisplayMetrics().widthPixels : view2.getWidth();
        this.targetWidth = width;
        this.targetWidth = width - (view.getPaddingEnd() + view.getPaddingStart());
        ViewGroup.LayoutParams layoutParams = this.bannerView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i = this.targetWidth - (marginLayoutParams != null ? marginLayoutParams.leftMargin + marginLayoutParams.rightMargin : 0);
        if (i < 0) {
            i = 0;
        }
        this.bannerView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = this.bannerView.getMeasuredHeight();
        this.measuredFullHeight = measuredHeight;
        if (measuredHeight == 0) {
            function0.invoke();
            return;
        }
        if (z) {
            float f2 = measuredHeight;
            if (marginLayoutParams != null) {
                this.initialTopMargin = marginLayoutParams.topMargin;
                this.initialBottomMargin = marginLayoutParams.bottomMargin;
                marginLayoutParams.height = 0;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.bottomMargin = 0;
                this.bannerView.setLayoutParams(marginLayoutParams);
            }
            this.bannerView.setVisibility(0);
            this.contentView.setAlpha(0.0f);
            this.contentView.setTranslationY(-(this.measuredFullHeight / 8.0f));
            f = f2;
            height = 0.0f;
        } else {
            if (this.bannerView.getHeight() > 0) {
                height = this.bannerView.getHeight();
                if (marginLayoutParams != null && this.initialTopMargin == 0) {
                    this.initialTopMargin = marginLayoutParams.topMargin;
                    this.initialBottomMargin = marginLayoutParams.bottomMargin;
                }
            } else {
                height = this.measuredFullHeight;
                this.bannerView.getLayoutParams().height = this.measuredFullHeight;
                this.bannerView.requestLayout();
                if (marginLayoutParams != null) {
                    this.initialTopMargin = marginLayoutParams.topMargin;
                    this.initialBottomMargin = marginLayoutParams.bottomMargin;
                }
            }
            f = 0.0f;
        }
        ViewGroup.LayoutParams layoutParams2 = this.contentView.getLayoutParams();
        layoutParams2.height = this.measuredFullHeight;
        this.contentView.setLayoutParams(layoutParams2);
        updateFrameLogic((int) height);
        float f3 = this.measuredFullHeight * 0.02f;
        SpringAnimation springAnimation2 = new SpringAnimation(this.heightProperty, this.bannerView);
        SpringForce springForce = new SpringForce(f);
        springForce.setStiffness(350.0f);
        springForce.setDampingRatio(z ? 0.8f : 1.0f);
        springAnimation2.setSpring(springForce);
        springAnimation2.setStartValue(height);
        springAnimation2.setMinValue(0.0f);
        if (f3 < 1.0f) {
            f3 = 1.0f;
        }
        springAnimation2.setMinimumVisibleChange(f3);
        BannerAnimationHelper$$ExternalSyntheticLambda1 bannerAnimationHelper$$ExternalSyntheticLambda1 = new BannerAnimationHelper$$ExternalSyntheticLambda1();
        bannerAnimationHelper$$ExternalSyntheticLambda1.f$0 = this;
        bannerAnimationHelper$$ExternalSyntheticLambda1.f$1 = z;
        bannerAnimationHelper$$ExternalSyntheticLambda1.f$2 = function0;
        VarHandle.storeStoreFence();
        springAnimation2.addEndListener(bannerAnimationHelper$$ExternalSyntheticLambda1);
        this.springAnim = springAnimation2;
        springAnimation2.start();
    }

    public final void cancel() {
        SpringAnimation springAnimation = this.springAnim;
        if (springAnimation != null && springAnimation.mRunning) {
            springAnimation.cancel();
        }
        restoreState();
    }

    public final float getCurrentProgress() {
        return this.currentProgress;
    }

    public final void restoreState() {
        int i;
        ViewGroup.LayoutParams layoutParams = this.bannerView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null && ((i = this.initialTopMargin) != 0 || this.initialBottomMargin != 0)) {
            marginLayoutParams.topMargin = i;
            marginLayoutParams.bottomMargin = this.initialBottomMargin;
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
            this.bannerView.setLayoutParams(marginLayoutParams);
        }
        this.contentView.getLayoutParams().height = -2;
        this.contentView.requestLayout();
    }

    public final void updateFrameLogic(int i) {
        int i2 = this.measuredFullHeight;
        float f = i2 == 0 ? 0.0f : i / i2;
        this.currentProgress = f;
        this.bannerView.setAlpha(f <= 0.05f ? 0.0f : 1.0f);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.bannerView.getLayoutParams();
        marginLayoutParams.height = i;
        int i3 = this.initialTopMargin;
        if (i3 > 0) {
            int i4 = (int) (i3 * f);
            if (i4 < 0) {
                i4 = 0;
            }
            marginLayoutParams.topMargin = i4;
        }
        int i5 = this.initialBottomMargin;
        if (i5 > 0) {
            int i6 = (int) (i5 * f);
            if (i6 < 0) {
                i6 = 0;
            }
            marginLayoutParams.bottomMargin = i6;
        }
        marginLayoutParams.width = -1;
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.rightMargin = 0;
        float f2 = this.context.getResources().getDisplayMetrics().density * 28.0f * 2.0f;
        float f3 = i;
        if (f3 > f2 || f2 <= 0.0f) {
            this.bannerView.setScaleX(1.0f);
        } else {
            this.bannerView.setScaleX(((f3 / f2) * 0.1f) + 0.9f);
        }
        this.bannerView.setLayoutParams(marginLayoutParams);
        this.contentView.setAlpha(f < 0.25f ? 0.0f : RangesKt___RangesKt.coerceIn((f - 0.25f) / 0.7f, 0.0f, 1.0f));
        float f4 = this.measuredFullHeight / 8.0f;
        this.contentView.setTranslationY(f < 0.25f ? -f4 : (f4 * RangesKt___RangesKt.coerceIn((f - 0.25f) / 0.75f, 0.0f, 1.0f)) + (-f4));
    }
}
