package com.effects.lingguang;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Log;
import com.effects.lingguang.sysfx.SysFXAnimatorSet;
import com.innopeaktech.olivelink.server.OliveLink;
import java.lang.invoke.VarHandle;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class LingguangAnimator {
    private static final String TAG = "LingguangAnimator";
    SysFXAnimatorSet mAnimations;
    ValueAnimator mBarActivationAlpha;
    ValueAnimator mBarActivationOffsetY;
    ValueAnimator mBarDeactivationAlpha;
    ValueAnimator mBarEntranceAlpha;
    ValueAnimator mBarEntranceAlpha2;
    ValueAnimator mBarEntranceBend;
    ValueAnimator mBarEntranceOffsetY;
    ValueAnimator mBarGlowActivationAlpha;
    ValueAnimator mBarGlowBend;
    ValueAnimator mBarGlowDeactivationAlpha;
    ValueAnimator mBarGlowEntranceAlpha;
    ValueAnimator mBarGlowEntranceAlpha2;
    LingguangManager mDestination;
    ValueAnimator mGradientActivationAlpha;
    ValueAnimator mGradientDeactivationAlpha;
    public float[] mAnimationUpdates = new float[AnimatableValues.COUNT.ordinal()];
    Vector<AnimatorListenerAdapter> mListeners = new Vector<>();
    AnimationTargets animTargets = new AnimationTargets();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    enum AnimatableValues {
        GradientScaleX,
        GradientScaleY,
        GradientOffsetX,
        GradientOffsetY,
        GradientAlpha,
        BarGlowScaleX,
        BarGlowScaleY,
        BarGlowOffsetX,
        BarGlowOffsetY,
        BarGlowAlpha,
        BarScaleX,
        BarScaleY,
        BarOffsetX,
        BarOffsetY,
        BarAlpha,
        BendAmount,
        COUNT
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class AnimationTargets {
        public OliveLink.Scalar<Float> barActivationAlphaEnd;
        public OliveLink.Scalar<Float> barActivationAlphaMid;
        public OliveLink.Scalar<Float> barActivationAlphaStart;
        public OliveLink.Scalar<Float> barActivationDuration;
        public OliveLink.Scalar<Float> barActivationTransformYEnd;
        public OliveLink.Scalar<Float> barActivationTransformYStart;
        public OliveLink.Scalar<Float> barDeactivationDuration;
        public OliveLink.Scalar<Float> barEntranceAlphaEnd;
        public OliveLink.Scalar<Float> barEntranceAlphaMid;
        public OliveLink.Scalar<Float> barEntranceAlphaStart;
        public OliveLink.Scalar<Float> barEntranceTransformYEnd;
        public OliveLink.Scalar<Float> barEntranceTransformYStart;
        public OliveLink.Scalar<Float> barGlowActivationAlphaEnd;
        public OliveLink.Scalar<Float> barGlowActivationAlphaMid;
        public OliveLink.Scalar<Float> barGlowActivationAlphaStart;
        public OliveLink.Scalar<Float> barGlowEntranceAlphaEnd;
        public OliveLink.Scalar<Float> barGlowEntranceAlphaMid;
        public OliveLink.Scalar<Float> barGlowEntranceAlphaStart;
        public OliveLink.Scalar<Float> bendTargetEnd;
        public OliveLink.Scalar<Float> bendTargetStart;
        public AtomicBoolean dirty = new AtomicBoolean(true);
        public OliveLink.Scalar<Float> fadeInDuration;
        public OliveLink.Scalar<Float> fadeOutDuration;
        public OliveLink.Scalar<Float> gradientActivationAlphaEnd;
        public OliveLink.Scalar<Float> gradientActivationAlphaMid;
        public OliveLink.Scalar<Float> gradientActivationAlphaStart;
        public OliveLink.Scalar<Float> gradientTransformYEnd;
        public OliveLink.Scalar<Float> gradientTransformYStart;

        public AnimationTargets() {
        }
    }

    public LingguangAnimator() {
        this.mAnimations = new SysFXAnimatorSet();
        this.mAnimations = new SysFXAnimatorSet();
        InitializeValues();
        CreateAnimations();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$0(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.BarOffsetY.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue() * (-1.0f));
        animDataUpdate(AnimatableValues.BarGlowOffsetY.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue() * (-1.0f));
        animDataUpdate(AnimatableValues.GradientOffsetY.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue() * (-1.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$1(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.BendAmount.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$10(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.BarGlowAlpha.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$11(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.GradientAlpha.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$12(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.GradientAlpha.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$13(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.BendAmount.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$2(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.BarAlpha.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$3(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.BarGlowAlpha.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$4(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.BarAlpha.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$5(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.BarGlowAlpha.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$6(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.BarOffsetY.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue() * (-1.0f));
        animDataUpdate(AnimatableValues.BarGlowOffsetY.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue() * (-1.0f));
        animDataUpdate(AnimatableValues.GradientOffsetY.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue() * (-1.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$7(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.BarAlpha.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$8(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.BarGlowAlpha.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createValueAnimators$9(ValueAnimator valueAnimator) {
        animDataUpdate(AnimatableValues.BarAlpha.ordinal(), valueAnimator, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public void CreateAnimations() {
        this.mAnimations.reset();
        if (this.mAnimations.mAnimatorSet.getListeners() == null) {
            for (int i = 0; i < this.mListeners.size(); i++) {
                this.mAnimations.mAnimatorSet.addListener(this.mListeners.elementAt(i));
            }
        }
        createValueAnimators();
    }

    public void Initialize(LingguangManager lingguangManager, Context context, OliveLink.Server server) {
        initializeOliveLink(context, server);
        updateAnimations();
        this.mDestination = lingguangManager;
        lingguangManager.updateAnimations(this.mAnimationUpdates, true);
    }

    public void InitializeValues() {
        this.mAnimationUpdates[AnimatableValues.GradientScaleX.ordinal()] = 1.0f;
        this.mAnimationUpdates[AnimatableValues.GradientScaleY.ordinal()] = 1.0f;
        this.mAnimationUpdates[AnimatableValues.GradientOffsetX.ordinal()] = 0.0f;
        this.mAnimationUpdates[AnimatableValues.GradientOffsetY.ordinal()] = 0.0f;
        this.mAnimationUpdates[AnimatableValues.GradientAlpha.ordinal()] = 0.0f;
        this.mAnimationUpdates[AnimatableValues.BarGlowScaleX.ordinal()] = 1.0f;
        this.mAnimationUpdates[AnimatableValues.BarGlowScaleY.ordinal()] = 1.0f;
        this.mAnimationUpdates[AnimatableValues.BarGlowOffsetX.ordinal()] = 0.0f;
        this.mAnimationUpdates[AnimatableValues.BarGlowOffsetY.ordinal()] = 0.0f;
        this.mAnimationUpdates[AnimatableValues.BarGlowAlpha.ordinal()] = 0.0f;
        this.mAnimationUpdates[AnimatableValues.BarScaleX.ordinal()] = 0.5f;
        this.mAnimationUpdates[AnimatableValues.BarScaleY.ordinal()] = 1.0f;
        this.mAnimationUpdates[AnimatableValues.BarOffsetX.ordinal()] = 0.0f;
        this.mAnimationUpdates[AnimatableValues.BarOffsetY.ordinal()] = 0.0f;
        this.mAnimationUpdates[AnimatableValues.BarAlpha.ordinal()] = 0.0f;
        this.mAnimationUpdates[AnimatableValues.BendAmount.ordinal()] = 0.001f;
    }

    public void addListener(AnimatorListenerAdapter animatorListenerAdapter) {
        this.mAnimations.mAnimatorSet.addListener(animatorListenerAdapter);
        this.mListeners.add(animatorListenerAdapter);
    }

    public void animDataUpdate(int i, ValueAnimator valueAnimator, float f) {
        if (checkAnimationActive(valueAnimator)) {
            float[] fArr = this.mAnimationUpdates;
            if (fArr[i] != f) {
                fArr[i] = f;
                boolean z = i == AnimatableValues.BarGlowOffsetY.ordinal() || i == AnimatableValues.BendAmount.ordinal();
                LingguangManager lingguangManager = this.mDestination;
                if (lingguangManager != null) {
                    lingguangManager.updateAnimations(this.mAnimationUpdates, z);
                }
            }
        }
    }

    public boolean checkAnimationActive(ValueAnimator valueAnimator) {
        if (valueAnimator.isStarted()) {
            return true;
        }
        return !valueAnimator.isStarted() && valueAnimator.getAnimatedFraction() > 0.0f && valueAnimator.getAnimatedFraction() < 1.0f;
    }

    public void clearListeners() {
        if (this.mAnimations.mAnimatorSet.getListeners() != null) {
            this.mAnimations.mAnimatorSet.getListeners().clear();
        }
        this.mListeners.clear();
    }

    public void createValueAnimators() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(new float[0]);
        this.mBarEntranceOffsetY = valueAnimatorOfFloat;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda0 = new LingguangAnimator$$ExternalSyntheticLambda0(0);
        lingguangAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda0);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 0.0f);
        this.mBarEntranceBend = valueAnimatorOfFloat2;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda02 = new LingguangAnimator$$ExternalSyntheticLambda0(9);
        lingguangAnimator$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda02);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(new float[0]);
        this.mBarEntranceAlpha = valueAnimatorOfFloat3;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda03 = new LingguangAnimator$$ExternalSyntheticLambda0(10);
        lingguangAnimator$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat3.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda03);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(new float[0]);
        this.mBarGlowEntranceAlpha = valueAnimatorOfFloat4;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda04 = new LingguangAnimator$$ExternalSyntheticLambda0(11);
        lingguangAnimator$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat4.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda04);
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(new float[0]);
        this.mBarEntranceAlpha2 = valueAnimatorOfFloat5;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda05 = new LingguangAnimator$$ExternalSyntheticLambda0(12);
        lingguangAnimator$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat5.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda05);
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(new float[0]);
        this.mBarGlowEntranceAlpha2 = valueAnimatorOfFloat6;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda06 = new LingguangAnimator$$ExternalSyntheticLambda0(13);
        lingguangAnimator$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat6.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda06);
        ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(new float[0]);
        this.mBarActivationOffsetY = valueAnimatorOfFloat7;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda07 = new LingguangAnimator$$ExternalSyntheticLambda0(1);
        lingguangAnimator$$ExternalSyntheticLambda07.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat7.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda07);
        ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(new float[0]);
        this.mBarActivationAlpha = valueAnimatorOfFloat8;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda08 = new LingguangAnimator$$ExternalSyntheticLambda0(2);
        lingguangAnimator$$ExternalSyntheticLambda08.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat8.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda08);
        ValueAnimator valueAnimatorOfFloat9 = ValueAnimator.ofFloat(new float[0]);
        this.mBarGlowActivationAlpha = valueAnimatorOfFloat9;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda09 = new LingguangAnimator$$ExternalSyntheticLambda0(3);
        lingguangAnimator$$ExternalSyntheticLambda09.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat9.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda09);
        ValueAnimator valueAnimatorOfFloat10 = ValueAnimator.ofFloat(new float[0]);
        this.mBarDeactivationAlpha = valueAnimatorOfFloat10;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda010 = new LingguangAnimator$$ExternalSyntheticLambda0(4);
        lingguangAnimator$$ExternalSyntheticLambda010.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat10.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda010);
        ValueAnimator valueAnimatorOfFloat11 = ValueAnimator.ofFloat(new float[0]);
        this.mBarGlowDeactivationAlpha = valueAnimatorOfFloat11;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda011 = new LingguangAnimator$$ExternalSyntheticLambda0(5);
        lingguangAnimator$$ExternalSyntheticLambda011.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat11.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda011);
        ValueAnimator valueAnimatorOfFloat12 = ValueAnimator.ofFloat(new float[0]);
        this.mGradientActivationAlpha = valueAnimatorOfFloat12;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda012 = new LingguangAnimator$$ExternalSyntheticLambda0(6);
        lingguangAnimator$$ExternalSyntheticLambda012.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat12.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda012);
        ValueAnimator valueAnimatorOfFloat13 = ValueAnimator.ofFloat(new float[0]);
        this.mGradientDeactivationAlpha = valueAnimatorOfFloat13;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda013 = new LingguangAnimator$$ExternalSyntheticLambda0(7);
        lingguangAnimator$$ExternalSyntheticLambda013.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat13.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda013);
        ValueAnimator valueAnimatorOfFloat14 = ValueAnimator.ofFloat(new float[0]);
        this.mBarGlowBend = valueAnimatorOfFloat14;
        LingguangAnimator$$ExternalSyntheticLambda0 lingguangAnimator$$ExternalSyntheticLambda014 = new LingguangAnimator$$ExternalSyntheticLambda0(8);
        lingguangAnimator$$ExternalSyntheticLambda014.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat14.addUpdateListener(lingguangAnimator$$ExternalSyntheticLambda014);
        this.mAnimations.mAnimatorSet.play(this.mBarEntranceAlpha).with(this.mBarGlowEntranceAlpha).with(this.mBarEntranceOffsetY).with(this.mBarEntranceBend);
        this.mAnimations.mAnimatorSet.play(this.mBarEntranceAlpha2).after(this.mBarEntranceAlpha);
        this.mAnimations.mAnimatorSet.play(this.mBarGlowEntranceAlpha2).with(this.mBarEntranceAlpha2);
        this.mAnimations.mAnimatorSet.play(this.mBarActivationAlpha).after(this.mBarEntranceAlpha2);
        this.mAnimations.mAnimatorSet.play(this.mBarGlowBend).with(this.mBarActivationAlpha).with(this.mBarActivationOffsetY).with(this.mBarGlowActivationAlpha).with(this.mGradientActivationAlpha);
        this.mAnimations.mAnimatorSet.play(this.mGradientDeactivationAlpha).after(this.mGradientActivationAlpha);
        this.mAnimations.mAnimatorSet.play(this.mBarGlowDeactivationAlpha).with(this.mGradientDeactivationAlpha).with(this.mBarDeactivationAlpha);
    }

    public void initializeOliveLink(Context context, OliveLink.Server server) {
        AnimationTargets animationTargets = this.animTargets;
        Float fValueOf = Float.valueOf(500.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        Float fValueOf3 = Float.valueOf(2000.0f);
        Float fValueOf4 = Float.valueOf(10.0f);
        animationTargets.fadeInDuration = server.createScalar("fadeInDuration", fValueOf, fValueOf2, fValueOf3, fValueOf4, "第一阶段前半部分动效时长");
        this.animTargets.fadeOutDuration = server.createScalar("fadeOutDuration", Float.valueOf(250.0f), fValueOf2, fValueOf3, fValueOf4, "第一阶段后半部分动效时长");
        AnimationTargets animationTargets2 = this.animTargets;
        Float fValueOf5 = Float.valueOf(1.0f);
        Float fValueOf6 = Float.valueOf(0.01f);
        animationTargets2.barEntranceTransformYStart = server.createScalar("uv_barEntranceTransformYStart", fValueOf2, fValueOf2, fValueOf5, fValueOf6, "引导栏在第一阶段开始时的纵向位置偏移");
        AnimationTargets animationTargets3 = this.animTargets;
        Float fValueOf7 = Float.valueOf(0.07f);
        animationTargets3.barEntranceTransformYEnd = server.createScalar("uv_barEntranceTransformYEnd", fValueOf7, fValueOf2, fValueOf5, fValueOf6, "引导栏在第一阶段结束时的纵向位置偏移");
        AnimationTargets animationTargets4 = this.animTargets;
        Float fValueOf8 = Float.valueOf(0.65f);
        animationTargets4.barEntranceAlphaStart = server.createScalar("barEntranceAlphaStart", fValueOf8, fValueOf2, fValueOf5, fValueOf6, "引导栏在第一阶段开始时的透明度");
        AnimationTargets animationTargets5 = this.animTargets;
        Float fValueOf9 = Float.valueOf(0.9f);
        animationTargets5.barEntranceAlphaMid = server.createScalar("barEntranceAlphaMid", fValueOf9, fValueOf2, fValueOf5, fValueOf6, "引导栏在第一阶段中间的透明度");
        this.animTargets.barEntranceAlphaEnd = server.createScalar("barEntranceAlphaEnd", fValueOf8, fValueOf2, fValueOf5, fValueOf6, "引导栏在第一阶段结束时的透明度");
        this.animTargets.barGlowEntranceAlphaStart = server.createScalar("barGlowEntranceAlphaStart", fValueOf2, fValueOf2, fValueOf5, fValueOf6, "引导栏发光在第一阶段开始时的透明度");
        this.animTargets.barGlowEntranceAlphaMid = server.createScalar("barGlowEntranceAlphaMid", fValueOf9, fValueOf2, fValueOf5, fValueOf6, "引导栏发光在第一阶段中间的透明度");
        this.animTargets.barGlowEntranceAlphaEnd = server.createScalar("barGlowEntranceAlphaEnd", fValueOf2, fValueOf2, fValueOf5, fValueOf6, "引导栏发光在第一阶段结束时的透明度");
        this.animTargets.barActivationDuration = server.createScalar("barActivationDuration", Float.valueOf(400.0f), fValueOf2, fValueOf3, fValueOf4, "第二阶段前半部分动效时长");
        this.animTargets.barDeactivationDuration = server.createScalar("barDeactivationDuration", Float.valueOf(750.0f), fValueOf2, fValueOf3, fValueOf4, "第二阶段后半部分动效时长");
        AnimationTargets animationTargets6 = this.animTargets;
        Float fValueOf10 = Float.valueOf(0.001f);
        animationTargets6.barActivationTransformYStart = server.createScalar("uv_barActivationTransformYStart", fValueOf7, fValueOf2, fValueOf5, fValueOf10, "引导栏在第二阶段开始时的纵向位置偏移");
        this.animTargets.barActivationTransformYEnd = server.createScalar("uv_barActivationTransformYEnd", Float.valueOf(0.15f), fValueOf2, fValueOf5, fValueOf10, "引导栏在第二阶段结束时的纵向位置偏移");
        this.animTargets.barActivationAlphaStart = server.createScalar("barActivationAlphaStart", fValueOf8, fValueOf2, fValueOf5, fValueOf6, "引导栏发光在第二阶段开始时的透明度");
        AnimationTargets animationTargets7 = this.animTargets;
        Float fValueOf11 = Float.valueOf(0.7f);
        animationTargets7.barActivationAlphaMid = server.createScalar("barActivationAlphaMid", fValueOf11, fValueOf2, fValueOf5, fValueOf6, "引导栏发光在第二阶段中间的透明度");
        this.animTargets.barActivationAlphaEnd = server.createScalar("barActivationAlphaEnd", fValueOf2, fValueOf2, fValueOf5, fValueOf6, "引导栏发光在第二阶段结束时的透明度");
        this.animTargets.barGlowActivationAlphaStart = server.createScalar("barGlowActivationAlphaStart", fValueOf2, fValueOf2, fValueOf5, fValueOf6, "引导栏发光在第二阶段开始时的透明度");
        this.animTargets.barGlowActivationAlphaMid = server.createScalar("barGlowActivationAlphaMid", fValueOf11, fValueOf2, fValueOf5, fValueOf6, "引导栏发光在第二阶段中间的透明度");
        this.animTargets.barGlowActivationAlphaEnd = server.createScalar("barGlowActivationAlphaEnd", fValueOf2, fValueOf2, fValueOf5, fValueOf6, "引导栏发光在第二阶段结束时的透明度");
        this.animTargets.gradientActivationAlphaStart = server.createScalar("gradientActivationAlphaStart", fValueOf2, fValueOf2, fValueOf5, fValueOf6, "背景光晕在第二阶段开始时的透明度");
        this.animTargets.gradientActivationAlphaMid = server.createScalar("gradientActivationAlphaMid", fValueOf9, fValueOf2, fValueOf5, fValueOf6, "背景光晕在第二阶段中间的透明度");
        this.animTargets.gradientActivationAlphaEnd = server.createScalar("gradientActivationAlphaEnd", fValueOf2, fValueOf2, fValueOf5, fValueOf6, "背景光晕在第二阶段结束时的透明度");
        this.animTargets.gradientTransformYStart = server.createScalar("uv_gradientTransformYStart", Float.valueOf(0.015f), fValueOf2, fValueOf5, fValueOf10, "背景光晕在第二阶段开始时的纵向位置偏移");
        this.animTargets.gradientTransformYEnd = server.createScalar("uv_gradientTransformYEnd", Float.valueOf(0.3f), fValueOf2, fValueOf5, fValueOf10, "背景光晕在第二阶段结束时的纵向位置偏移");
        AnimationTargets animationTargets8 = this.animTargets;
        Float fValueOf12 = Float.valueOf(0.0015f);
        Float fValueOf13 = Float.valueOf(-0.1f);
        Float fValueOf14 = Float.valueOf(0.1f);
        Float fValueOf15 = Float.valueOf(0.002f);
        animationTargets8.bendTargetStart = server.createScalar("uv_bendTargetStart", fValueOf12, fValueOf13, fValueOf14, fValueOf15, "导航栏在第二阶段开始时在基础弯曲程度上增加的弯曲程度");
        this.animTargets.bendTargetEnd = server.createScalar("uv_bendTargetEnd", Float.valueOf(0.035f), fValueOf13, fValueOf14, fValueOf15, "导航栏在第二阶段结束时在基础弯曲程度上增加的弯曲程度");
        LingguangAnimator$$ExternalSyntheticLambda14 lingguangAnimator$$ExternalSyntheticLambda14 = new LingguangAnimator$$ExternalSyntheticLambda14();
        lingguangAnimator$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        server.registerChangeListener(context, lingguangAnimator$$ExternalSyntheticLambda14);
        onOliveLinkPropertyChanged(context, this.animTargets.fadeInDuration);
        onOliveLinkPropertyChanged(context, this.animTargets.fadeOutDuration);
        onOliveLinkPropertyChanged(context, this.animTargets.barEntranceTransformYStart);
        onOliveLinkPropertyChanged(context, this.animTargets.barEntranceTransformYEnd);
        onOliveLinkPropertyChanged(context, this.animTargets.barEntranceAlphaStart);
        onOliveLinkPropertyChanged(context, this.animTargets.barEntranceAlphaMid);
        onOliveLinkPropertyChanged(context, this.animTargets.barEntranceAlphaEnd);
        onOliveLinkPropertyChanged(context, this.animTargets.barGlowEntranceAlphaStart);
        onOliveLinkPropertyChanged(context, this.animTargets.barGlowEntranceAlphaMid);
        onOliveLinkPropertyChanged(context, this.animTargets.barGlowEntranceAlphaEnd);
        onOliveLinkPropertyChanged(context, this.animTargets.barActivationDuration);
        onOliveLinkPropertyChanged(context, this.animTargets.barDeactivationDuration);
        onOliveLinkPropertyChanged(context, this.animTargets.barActivationTransformYStart);
        onOliveLinkPropertyChanged(context, this.animTargets.barActivationTransformYEnd);
        onOliveLinkPropertyChanged(context, this.animTargets.barActivationAlphaStart);
        onOliveLinkPropertyChanged(context, this.animTargets.barActivationAlphaMid);
        onOliveLinkPropertyChanged(context, this.animTargets.barActivationAlphaEnd);
        onOliveLinkPropertyChanged(context, this.animTargets.barGlowActivationAlphaStart);
        onOliveLinkPropertyChanged(context, this.animTargets.barGlowActivationAlphaMid);
        onOliveLinkPropertyChanged(context, this.animTargets.barGlowActivationAlphaEnd);
        onOliveLinkPropertyChanged(context, this.animTargets.gradientActivationAlphaStart);
        onOliveLinkPropertyChanged(context, this.animTargets.gradientActivationAlphaMid);
        onOliveLinkPropertyChanged(context, this.animTargets.gradientActivationAlphaEnd);
        onOliveLinkPropertyChanged(context, this.animTargets.gradientTransformYStart);
        onOliveLinkPropertyChanged(context, this.animTargets.gradientTransformYEnd);
        onOliveLinkPropertyChanged(context, this.animTargets.bendTargetStart);
        onOliveLinkPropertyChanged(context, this.animTargets.bendTargetEnd);
    }

    public void onOliveLinkPropertyChanged(Object obj, Object obj2) {
        AnimationTargets animationTargets = this.animTargets;
        if (obj2 == animationTargets.fadeInDuration || obj2 == animationTargets.fadeOutDuration || obj2 == animationTargets.barEntranceTransformYStart || obj2 == animationTargets.barEntranceTransformYEnd || obj2 == animationTargets.barEntranceAlphaStart || obj2 == animationTargets.barEntranceAlphaMid || obj2 == animationTargets.barEntranceAlphaEnd || obj2 == animationTargets.barGlowEntranceAlphaStart || obj2 == animationTargets.barGlowEntranceAlphaMid || obj2 == animationTargets.barGlowEntranceAlphaEnd || obj2 == animationTargets.barActivationDuration || obj2 == animationTargets.barDeactivationDuration || obj2 == animationTargets.barActivationTransformYStart || obj2 == animationTargets.barActivationTransformYEnd || obj2 == animationTargets.barActivationAlphaStart || obj2 == animationTargets.barActivationAlphaMid || obj2 == animationTargets.barActivationAlphaEnd || obj2 == animationTargets.barGlowActivationAlphaStart || obj2 == animationTargets.barGlowActivationAlphaMid || obj2 == animationTargets.barGlowActivationAlphaEnd || obj2 == animationTargets.gradientActivationAlphaStart || obj2 == animationTargets.gradientActivationAlphaMid || obj2 == animationTargets.gradientActivationAlphaEnd || obj2 == animationTargets.gradientTransformYStart || obj2 == animationTargets.gradientTransformYEnd || obj2 == animationTargets.bendTargetStart || obj2 == animationTargets.bendTargetEnd) {
            updateAnimations();
            this.animTargets.dirty.set(true);
        }
    }

    public void release() {
        this.mAnimationUpdates = null;
        this.mAnimations.release();
        this.mAnimations = null;
        this.animTargets = null;
        this.mBarEntranceOffsetY.cancel();
        this.mBarEntranceAlpha.cancel();
        this.mBarGlowEntranceAlpha.cancel();
        this.mBarEntranceAlpha2.cancel();
        this.mBarGlowEntranceAlpha2.cancel();
        this.mBarEntranceBend.cancel();
        this.mBarActivationOffsetY.cancel();
        this.mBarActivationAlpha.cancel();
        this.mBarDeactivationAlpha.cancel();
        this.mBarGlowActivationAlpha.cancel();
        this.mBarGlowDeactivationAlpha.cancel();
        this.mGradientActivationAlpha.cancel();
        this.mGradientDeactivationAlpha.cancel();
        this.mBarGlowBend.cancel();
        this.mBarEntranceOffsetY = null;
        this.mBarEntranceAlpha = null;
        this.mBarGlowEntranceAlpha = null;
        this.mBarEntranceAlpha2 = null;
        this.mBarGlowEntranceAlpha2 = null;
        this.mBarEntranceBend = null;
        this.mBarActivationOffsetY = null;
        this.mBarActivationAlpha = null;
        this.mBarDeactivationAlpha = null;
        this.mBarGlowActivationAlpha = null;
        this.mBarGlowDeactivationAlpha = null;
        this.mGradientActivationAlpha = null;
        this.mGradientDeactivationAlpha = null;
        this.mBarGlowBend = null;
        this.mDestination = null;
    }

    public void setCurrentFraction(int i, float f) {
        if (this.mAnimations.mAnimatorSet.isStarted()) {
            this.mAnimations.mAnimatorSet.cancel();
        }
        Log.i(TAG, "Set current fraction " + f);
        this.mAnimations.setCurrentFraction(f, false);
    }

    public void startEffect(int i) {
        if (this.mAnimations.mAnimatorSet.isStarted()) {
            this.mAnimations.mAnimatorSet.cancel();
        }
        this.mAnimations.mAnimatorSet.start();
    }

    public void updateAnimations() {
        this.mBarEntranceOffsetY.setDuration(((Float) this.animTargets.fadeInDuration.get()).longValue());
        this.mBarEntranceOffsetY.setFloatValues(((Float) this.animTargets.barEntranceTransformYStart.get()).floatValue(), ((Float) this.animTargets.barEntranceTransformYEnd.get()).floatValue());
        this.mBarEntranceBend.setDuration(((Float) this.animTargets.fadeOutDuration.get()).longValue() + ((Float) this.animTargets.fadeInDuration.get()).longValue());
        this.mBarEntranceAlpha.setDuration(((Float) this.animTargets.fadeInDuration.get()).longValue());
        this.mBarEntranceAlpha.setFloatValues(((Float) this.animTargets.barEntranceAlphaStart.get()).floatValue(), ((Float) this.animTargets.barEntranceAlphaMid.get()).floatValue());
        this.mBarGlowEntranceAlpha.setDuration(((Float) this.animTargets.fadeInDuration.get()).longValue());
        this.mBarGlowEntranceAlpha.setFloatValues(((Float) this.animTargets.barGlowEntranceAlphaStart.get()).floatValue(), ((Float) this.animTargets.barGlowEntranceAlphaMid.get()).floatValue());
        this.mBarEntranceAlpha2.setDuration(((Float) this.animTargets.fadeOutDuration.get()).longValue());
        this.mBarEntranceAlpha2.setFloatValues(((Float) this.animTargets.barEntranceAlphaMid.get()).floatValue(), ((Float) this.animTargets.barEntranceAlphaEnd.get()).floatValue());
        this.mBarGlowEntranceAlpha2.setDuration(((Float) this.animTargets.fadeOutDuration.get()).longValue());
        this.mBarGlowEntranceAlpha2.setFloatValues(((Float) this.animTargets.barGlowEntranceAlphaMid.get()).floatValue(), ((Float) this.animTargets.barGlowEntranceAlphaEnd.get()).floatValue());
        this.mBarActivationOffsetY.setDuration(((Float) this.animTargets.barDeactivationDuration.get()).longValue() + ((Float) this.animTargets.barActivationDuration.get()).longValue());
        this.mBarActivationOffsetY.setFloatValues(((Float) this.animTargets.barActivationTransformYStart.get()).floatValue(), ((Float) this.animTargets.barActivationTransformYEnd.get()).floatValue());
        this.mBarActivationAlpha.setDuration(((Float) this.animTargets.barActivationDuration.get()).longValue());
        this.mBarActivationAlpha.setFloatValues(((Float) this.animTargets.barActivationAlphaStart.get()).floatValue(), ((Float) this.animTargets.barActivationAlphaMid.get()).floatValue());
        this.mBarDeactivationAlpha.setDuration(((Float) this.animTargets.barDeactivationDuration.get()).longValue());
        this.mBarDeactivationAlpha.setFloatValues(((Float) this.animTargets.barActivationAlphaMid.get()).floatValue(), ((Float) this.animTargets.barActivationAlphaEnd.get()).floatValue());
        this.mBarGlowActivationAlpha.setDuration(((Float) this.animTargets.barActivationDuration.get()).longValue());
        this.mBarGlowActivationAlpha.setFloatValues(((Float) this.animTargets.barGlowActivationAlphaStart.get()).floatValue(), ((Float) this.animTargets.barGlowActivationAlphaMid.get()).floatValue());
        this.mBarGlowDeactivationAlpha.setDuration(((Float) this.animTargets.barDeactivationDuration.get()).longValue());
        this.mBarGlowDeactivationAlpha.setFloatValues(((Float) this.animTargets.barGlowActivationAlphaMid.get()).floatValue(), ((Float) this.animTargets.barGlowActivationAlphaEnd.get()).floatValue());
        this.mGradientActivationAlpha.setDuration(((Float) this.animTargets.barActivationDuration.get()).longValue());
        this.mGradientActivationAlpha.setFloatValues(((Float) this.animTargets.gradientActivationAlphaStart.get()).floatValue(), ((Float) this.animTargets.gradientActivationAlphaMid.get()).floatValue());
        this.mGradientDeactivationAlpha.setDuration(((Float) this.animTargets.barDeactivationDuration.get()).longValue());
        this.mGradientDeactivationAlpha.setFloatValues(((Float) this.animTargets.gradientActivationAlphaMid.get()).floatValue(), ((Float) this.animTargets.gradientActivationAlphaEnd.get()).floatValue());
        this.mBarGlowBend.setDuration(((Float) this.animTargets.barDeactivationDuration.get()).longValue() + ((Float) this.animTargets.barActivationDuration.get()).longValue());
        this.mBarGlowBend.setFloatValues(((Float) this.animTargets.bendTargetStart.get()).floatValue(), ((Float) this.animTargets.bendTargetEnd.get()).floatValue());
    }
}
