package com.oplus.systemui.media.output;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputItemBgAnimator {
    public static final Companion Companion = new Companion();
    private AnimationHolder animationHolder = new AnimationHolder(0, 31);
    private final Context context;
    private final View mainContent;
    private final OplusMediaOutputSeekbar seekBar;
    private final Lazy seekBarSpringAnimator$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static COUISpringAnimation $r8$lambda$l6sQQ4YfxssbZwb2i7ubOFqBVMk(OplusMediaOutputItemBgAnimator oplusMediaOutputItemBgAnimator) {
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(COUIDynamicAnimation.ALPHA, oplusMediaOutputItemBgAnimator.seekBar);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(0.0f);
        cOUISpringForce.setResponse(0.3f);
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(0.00390625f);
        cOUISpringAnimation.setStartValue(0.0f);
        cOUISpringAnimation.setStartVelocity(0.0f);
        OplusMediaOutputItemBgAnimator$seekBarSpringAnimator$2$1$2 oplusMediaOutputItemBgAnimator$seekBarSpringAnimator$2$1$2 = new OplusMediaOutputItemBgAnimator$seekBarSpringAnimator$2$1$2();
        oplusMediaOutputItemBgAnimator$seekBarSpringAnimator$2$1$2.this$0 = oplusMediaOutputItemBgAnimator;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(oplusMediaOutputItemBgAnimator$seekBarSpringAnimator$2$1$2);
        OplusMediaOutputItemBgAnimator$seekBarSpringAnimator$2$1$3 oplusMediaOutputItemBgAnimator$seekBarSpringAnimator$2$1$3 = new OplusMediaOutputItemBgAnimator$seekBarSpringAnimator$2$1$3();
        oplusMediaOutputItemBgAnimator$seekBarSpringAnimator$2$1$3.this$0 = oplusMediaOutputItemBgAnimator;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(oplusMediaOutputItemBgAnimator$seekBarSpringAnimator$2$1$3);
        return cOUISpringAnimation;
    }

    public OplusMediaOutputItemBgAnimator(Context context, View view, OplusMediaOutputSeekbar oplusMediaOutputSeekbar) {
        this.context = context;
        this.mainContent = view;
        this.seekBar = oplusMediaOutputSeekbar;
        OplusMediaOutputItemBgAnimator$$ExternalSyntheticLambda0 oplusMediaOutputItemBgAnimator$$ExternalSyntheticLambda0 = new OplusMediaOutputItemBgAnimator$$ExternalSyntheticLambda0();
        oplusMediaOutputItemBgAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.seekBarSpringAnimator$delegate = LazyKt__LazyJVMKt.lazy(oplusMediaOutputItemBgAnimator$$ExternalSyntheticLambda0);
    }

    private final COUISpringAnimation getSeekBarSpringAnimator() {
        return (COUISpringAnimation) this.seekBarSpringAnimator$delegate.getValue();
    }

    public final AnimationHolder getAnimationHolder() {
        return this.animationHolder;
    }

    public final void setAnimationHolder(AnimationHolder animationHolder) {
        this.animationHolder = animationHolder;
    }

    public final void updateBackground(int i) {
        if (this.mainContent.getBackground() == null) {
            View view = this.mainContent;
            int itemBgColor = this.animationHolder.getItemBgColor();
            GradientDrawable gradientDrawable = (GradientDrawable) this.context.getResources().getDrawable(R.drawable.oplus_media_smooth_corners_gradient_drawable);
            gradientDrawable.setColor(itemBgColor);
            view.setBackground(gradientDrawable);
        }
        Animator bgAnimator = this.animationHolder.getBgAnimator();
        if (bgAnimator != null) {
            bgAnimator.cancel();
        }
        GradientDrawable gradientDrawable2 = (GradientDrawable) this.mainContent.getBackground();
        gradientDrawable2.setColor(this.animationHolder.getItemBgColor());
        if (this.animationHolder.getItemBgColor() == i) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.animationHolder.getItemBgColor()), Integer.valueOf(i));
        valueAnimatorOfObject.setInterpolator(new COUIInEaseInterpolator());
        this.animationHolder.setBgAnimator(valueAnimatorOfObject);
        valueAnimatorOfObject.setDuration(200L);
        OplusMediaOutputItemBgAnimator$updateBackground$1$1 oplusMediaOutputItemBgAnimator$updateBackground$1$1 = new OplusMediaOutputItemBgAnimator$updateBackground$1$1();
        oplusMediaOutputItemBgAnimator$updateBackground$1$1.this$0 = this;
        oplusMediaOutputItemBgAnimator$updateBackground$1$1.$background = gradientDrawable2;
        VarHandle.storeStoreFence();
        valueAnimatorOfObject.addUpdateListener(oplusMediaOutputItemBgAnimator$updateBackground$1$1);
        valueAnimatorOfObject.start();
    }

    public final void updateSeekbarVisibility(boolean z) {
        float f = z ? 1.0f : 0.0f;
        this.seekBar.setAlpha(this.animationHolder.getSeekBarAlpha());
        this.animationHolder.setSeekBarVisible(z);
        float seekBarAlpha = this.animationHolder.getSeekBarAlpha();
        OplusMediaOutputSeekbar oplusMediaOutputSeekbar = this.seekBar;
        if (seekBarAlpha == f) {
            oplusMediaOutputSeekbar.setVisibility(z ? 0 : 8);
        } else {
            oplusMediaOutputSeekbar.setVisibility(0);
            getSeekBarSpringAnimator().animateToFinalPosition(f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationHolder {
        private Animator bgAnimator;
        public int itemBgColor;
        public float seekBarAlpha;
        private COUISpringAnimation seekBarAnimation;
        public boolean seekBarVisible;

        public /* synthetic */ AnimationHolder(int i, int i2) {
            this((i2 & 1) != 0 ? 0 : i, 0.0f, false, null, null);
        }

        public final Animator component4() {
            return this.bgAnimator;
        }

        public final COUISpringAnimation component5() {
            return this.seekBarAnimation;
        }

        public final AnimationHolder copy(int i, float f, boolean z, Animator animator, COUISpringAnimation cOUISpringAnimation) {
            return new AnimationHolder(i, f, z, animator, cOUISpringAnimation);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimationHolder)) {
                return false;
            }
            AnimationHolder animationHolder = (AnimationHolder) obj;
            return this.itemBgColor == animationHolder.itemBgColor && Float.compare(this.seekBarAlpha, animationHolder.seekBarAlpha) == 0 && this.seekBarVisible == animationHolder.seekBarVisible && Intrinsics.areEqual(this.bgAnimator, animationHolder.bgAnimator) && Intrinsics.areEqual(this.seekBarAnimation, animationHolder.seekBarAnimation);
        }

        public final Animator getBgAnimator() {
            return this.bgAnimator;
        }

        public final int getItemBgColor() {
            return this.itemBgColor;
        }

        public final float getSeekBarAlpha() {
            return this.seekBarAlpha;
        }

        public final COUISpringAnimation getSeekBarAnimation() {
            return this.seekBarAnimation;
        }

        public final boolean getSeekBarVisible() {
            return this.seekBarVisible;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.seekBarAlpha, Integer.hashCode(this.itemBgColor) * 31, 31), 31, this.seekBarVisible);
            Animator animator = this.bgAnimator;
            int iHashCode = (iM + (animator == null ? 0 : animator.hashCode())) * 31;
            COUISpringAnimation cOUISpringAnimation = this.seekBarAnimation;
            return iHashCode + (cOUISpringAnimation != null ? cOUISpringAnimation.hashCode() : 0);
        }

        public final void setBgAnimator(Animator animator) {
            this.bgAnimator = animator;
        }

        public final void setItemBgColor(int i) {
            this.itemBgColor = i;
        }

        public final void setSeekBarAlpha(float f) {
            this.seekBarAlpha = f;
        }

        public final void setSeekBarAnimation(COUISpringAnimation cOUISpringAnimation) {
            this.seekBarAnimation = cOUISpringAnimation;
        }

        public final void setSeekBarVisible(boolean z) {
            this.seekBarVisible = z;
        }

        public String toString() {
            int i = this.itemBgColor;
            float f = this.seekBarAlpha;
            boolean z = this.seekBarVisible;
            Animator animator = this.bgAnimator;
            COUISpringAnimation cOUISpringAnimation = this.seekBarAnimation;
            StringBuilder sbM = NormalizedTouchData$$ExternalSyntheticOutline0.m(f, i, "AnimationHolder(itemBgColor=", ", seekBarAlpha=", ", seekBarVisible=");
            sbM.append(z);
            sbM.append(", bgAnimator=");
            sbM.append(animator);
            sbM.append(", seekBarAnimation=");
            sbM.append(cOUISpringAnimation);
            sbM.append(")");
            return sbM.toString();
        }

        public AnimationHolder(int i, float f, boolean z, Animator animator, COUISpringAnimation cOUISpringAnimation) {
            this.itemBgColor = i;
            this.seekBarAlpha = f;
            this.seekBarVisible = z;
            this.bgAnimator = animator;
            this.seekBarAnimation = cOUISpringAnimation;
        }
    }
}
