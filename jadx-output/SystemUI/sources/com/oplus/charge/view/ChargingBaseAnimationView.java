package com.oplus.charge.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.ViewParent;
import android.widget.ImageView;
import com.oplus.charge.util.ChargeLogUtil;
import com.oplus.charge.util.ChargeUtil;
import com.oplus.charge.view.OplusAnimationDrawable;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ChargingBaseAnimationView extends ImageView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public String TAG;
    public final ChargingBaseAnimationView$$ExternalSyntheticLambda0 mFadeOutEndRunnable;
    public OplusAnimationDrawable mFadeinAnimationDrawable;
    public final AnonymousClass1 mFadeinListener;
    public OplusAnimationDrawable mFadeoutAnimationDrawable;
    public final AnonymousClass1 mFadeoutListener;
    public OplusAnimationDrawable mLoopAnimationDrawable;
    public final AnonymousClass1 mLoopListener;
    public boolean mMayStartFadeinAnimation;
    public boolean mNeedForceUpdate;
    public final ChargingBaseAnimationView$$ExternalSyntheticLambda0 mResetChargeStateRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.charge.view.ChargingBaseAnimationView$1, reason: invalid class name */
    public final class AnonymousClass1 implements OplusAnimationDrawable.OnAnimationDrawableListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ChargingBaseAnimationView this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        private final void onAnimationDrawableEnd$com$oplus$charge$view$ChargingBaseAnimationView$2() {
        }

        private final void onAnimationDrawableStop$com$oplus$charge$view$ChargingBaseAnimationView$1() {
        }

        private final void onAnimationDrawableStop$com$oplus$charge$view$ChargingBaseAnimationView$2() {
        }

        @Override // com.oplus.charge.view.OplusAnimationDrawable.OnAnimationDrawableListener
        public final void onAnimationDrawableEnd() {
            switch (this.$r8$classId) {
                case 0:
                    ChargingBaseAnimationView chargingBaseAnimationView = this.this$0;
                    int i = ChargingBaseAnimationView.$r8$clinit;
                    ChargeLogUtil.i(chargingBaseAnimationView.TAG, "stopFadeinAnimation");
                    OplusAnimationDrawable oplusAnimationDrawable = chargingBaseAnimationView.mFadeinAnimationDrawable;
                    if (oplusAnimationDrawable != null) {
                        oplusAnimationDrawable.stop();
                        chargingBaseAnimationView.setImageDrawable(null);
                        chargingBaseAnimationView.mFadeinAnimationDrawable = null;
                    }
                    chargingBaseAnimationView.startLoopAnimation();
                    break;
                case 1:
                    break;
                default:
                    ChargingBaseAnimationView chargingBaseAnimationView2 = this.this$0;
                    ChargeLogUtil.i(chargingBaseAnimationView2.TAG, "FadeoutListener, onAnimationDrawableEnd");
                    chargingBaseAnimationView2.removeCallbacks(chargingBaseAnimationView2.mFadeOutEndRunnable);
                    chargingBaseAnimationView2.onFadeoutAnimationEnd();
                    break;
            }
        }

        @Override // com.oplus.charge.view.OplusAnimationDrawable.OnAnimationDrawableListener
        public final void onAnimationDrawableStart() {
            switch (this.$r8$classId) {
                case 0:
                    ViewParent parent = this.this$0.getParent();
                    if (parent instanceof ChargingSiphonAnimLayout) {
                        ((ChargingSiphonAnimLayout) parent).showChargingAnimLayout();
                        break;
                    }
                    break;
                case 1:
                    ChargingBaseAnimationView chargingBaseAnimationView = this.this$0;
                    ChargeLogUtil.i(chargingBaseAnimationView.TAG, "LoopListener, oAnimationDrawableStart");
                    ViewParent parent2 = chargingBaseAnimationView.getParent();
                    if (parent2 instanceof ChargingSiphonAnimLayout) {
                        ((ChargingSiphonAnimLayout) parent2).showChargingAnimLayout();
                        break;
                    }
                    break;
                default:
                    ChargingBaseAnimationView chargingBaseAnimationView2 = this.this$0;
                    ChargeLogUtil.i(chargingBaseAnimationView2.TAG, "FadeoutListener, onAnimationDrawableStart");
                    if (chargingBaseAnimationView2.mFadeoutAnimationDrawable != null) {
                        chargingBaseAnimationView2.postDelayed(chargingBaseAnimationView2.mFadeOutEndRunnable, (chargingBaseAnimationView2.mFadeoutAnimationDrawable.getOptions().getFrames() * r0.getOptions().getDuration()) + 10);
                        break;
                    }
                    break;
            }
        }

        @Override // com.oplus.charge.view.OplusAnimationDrawable.OnAnimationDrawableListener
        public final void onAnimationDrawableStop() {
            switch (this.$r8$classId) {
                case 0:
                case 1:
                    break;
                default:
                    ChargeLogUtil.i(this.this$0.TAG, "FadeoutListener, onAnimationDrawableStop");
                    break;
            }
        }
    }

    public ChargingBaseAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i = 0;
        ChargingBaseAnimationView$$ExternalSyntheticLambda0 chargingBaseAnimationView$$ExternalSyntheticLambda0 = new ChargingBaseAnimationView$$ExternalSyntheticLambda0(i);
        chargingBaseAnimationView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mResetChargeStateRunnable = chargingBaseAnimationView$$ExternalSyntheticLambda0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFadeinListener = anonymousClass1;
        int i2 = 1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(i2);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLoopListener = anonymousClass12;
        AnonymousClass1 anonymousClass13 = new AnonymousClass1(2);
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFadeoutListener = anonymousClass13;
        this.TAG = "ChargingBaseAnimationView";
        this.mMayStartFadeinAnimation = true;
        this.mNeedForceUpdate = false;
        new Handler(Looper.getMainLooper());
        ChargingBaseAnimationView$$ExternalSyntheticLambda0 chargingBaseAnimationView$$ExternalSyntheticLambda02 = new ChargingBaseAnimationView$$ExternalSyntheticLambda0(i2);
        chargingBaseAnimationView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mFadeOutEndRunnable = chargingBaseAnimationView$$ExternalSyntheticLambda02;
    }

    public final void cancelAnimation() {
        OplusAnimationDrawable oplusAnimationDrawable = this.mLoopAnimationDrawable;
        boolean z = oplusAnimationDrawable != null && oplusAnimationDrawable.isRunning();
        ChargeLogUtil.i(this.TAG, "cancelAnimation isLoopAnimRunning=" + z);
        if (!z) {
            onFadeoutAnimationEnd();
            return;
        }
        OplusAnimationDrawable.Options fadeoutAnimationOptions = getFadeoutAnimationOptions();
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (!FlavorOneFeatureOption.isFlavorOneDevice() && fadeoutAnimationOptions != null && fadeoutAnimationOptions.getFrames() != 0 && this.mFadeoutAnimationDrawable == null) {
            OplusAnimationDrawable oplusAnimationDrawable2 = new OplusAnimationDrawable(getContext(), fadeoutAnimationOptions);
            this.mFadeoutAnimationDrawable = oplusAnimationDrawable2;
            oplusAnimationDrawable2.setOnAnimationDrawableListener(this.mFadeoutListener);
            setImageDrawable(this.mFadeoutAnimationDrawable);
            this.mFadeoutAnimationDrawable.start();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(ChargeUtil.getChargeInterpolator());
        ChargingBaseAnimationView$$ExternalSyntheticLambda2 chargingBaseAnimationView$$ExternalSyntheticLambda2 = new ChargingBaseAnimationView$$ExternalSyntheticLambda2();
        chargingBaseAnimationView$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(chargingBaseAnimationView$$ExternalSyntheticLambda2);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.charge.view.ChargingBaseAnimationView.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                ChargingBaseAnimationView.this.setVisibility(8);
                ChargingBaseAnimationView.this.onFadeoutAnimationEnd();
            }
        });
        valueAnimatorOfFloat.start();
    }

    public OplusAnimationDrawable.Options getFadeinAnimationOptions() {
        return null;
    }

    public OplusAnimationDrawable.Options getFadeoutAnimationOptions() {
        return null;
    }

    public OplusAnimationDrawable.Options getLoopAnimationOptions() {
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void onFadeoutAnimationEnd() {
        ChargeLogUtil.i(this.TAG, "onFadeoutAnimationEnd");
        setVisibility(8);
        stopAllAnimation();
        ViewParent parent = getParent();
        ChargeLogUtil.i(this.TAG, "viewParent: " + parent);
        if (parent instanceof ChargingSiphonAnimLayout) {
            ChargingSiphonAnimLayout chargingSiphonAnimLayout = (ChargingSiphonAnimLayout) parent;
            if (chargingSiphonAnimLayout.mHandler.hasCallbacks(chargingSiphonAnimLayout.mCancelAnimationRunnable)) {
                return;
            }
            chargingSiphonAnimLayout.mHandler.postDelayed(chargingSiphonAnimLayout.mCancelAnimationRunnable, 0L);
        }
    }

    public void setNeedForceUpdate(boolean z) {
        ChargeLogUtil.i(this.TAG, "setNeedForceUpdate: update = " + z);
        this.mNeedForceUpdate = z;
        OplusAnimationDrawable oplusAnimationDrawable = this.mLoopAnimationDrawable;
        if (oplusAnimationDrawable != null && oplusAnimationDrawable.isRunning() && this.mNeedForceUpdate) {
            this.mLoopAnimationDrawable.stop();
            startLoopAnimation();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        if (getVisibility() != i) {
            super.setVisibility(i);
        }
    }

    public final void startAnimation() {
        ChargeLogUtil.i(this.TAG, "startAnimation");
        setVisibility(0);
        if (!this.mMayStartFadeinAnimation) {
            startLoopAnimation();
            return;
        }
        ChargeLogUtil.i(this.TAG, "startFadeinAnimation");
        OplusAnimationDrawable.Options fadeinAnimationOptions = getFadeinAnimationOptions();
        if (fadeinAnimationOptions == null || fadeinAnimationOptions.getFrames() == 0) {
            startLoopAnimation();
        } else {
            OplusAnimationDrawable oplusAnimationDrawable = new OplusAnimationDrawable(getContext(), fadeinAnimationOptions);
            this.mFadeinAnimationDrawable = oplusAnimationDrawable;
            oplusAnimationDrawable.setOnAnimationDrawableListener(this.mFadeinListener);
            setImageDrawable(this.mFadeinAnimationDrawable);
            this.mFadeinAnimationDrawable.start();
        }
        this.mMayStartFadeinAnimation = false;
    }

    public final void startLoopAnimation() {
        ChargeLogUtil.i(this.TAG, "startLoopAnimation mNeedForceUpdate = " + this.mNeedForceUpdate);
        OplusAnimationDrawable.Options loopAnimationOptions = getLoopAnimationOptions();
        if (loopAnimationOptions == null || loopAnimationOptions.getFrames() == 0) {
            return;
        }
        if (this.mLoopAnimationDrawable == null || this.mNeedForceUpdate) {
            OplusAnimationDrawable oplusAnimationDrawable = new OplusAnimationDrawable(getContext(), loopAnimationOptions);
            this.mLoopAnimationDrawable = oplusAnimationDrawable;
            oplusAnimationDrawable.setOnAnimationDrawableListener(this.mLoopListener);
            this.mNeedForceUpdate = false;
        }
        OplusAnimationDrawable oplusAnimationDrawable2 = this.mLoopAnimationDrawable;
        if (oplusAnimationDrawable2 != null) {
            setImageDrawable(oplusAnimationDrawable2);
            this.mLoopAnimationDrawable.start();
        }
    }

    public final void stopAllAnimation() {
        ChargeLogUtil.i(this.TAG, "stopAllAnimation");
        ChargeLogUtil.i(this.TAG, "stopFadeinAnimation");
        OplusAnimationDrawable oplusAnimationDrawable = this.mFadeinAnimationDrawable;
        if (oplusAnimationDrawable != null) {
            oplusAnimationDrawable.stop();
            setImageDrawable(null);
            this.mFadeinAnimationDrawable = null;
        }
        ChargeLogUtil.i(this.TAG, "stopLoopAnimation");
        OplusAnimationDrawable oplusAnimationDrawable2 = this.mLoopAnimationDrawable;
        if (oplusAnimationDrawable2 != null) {
            oplusAnimationDrawable2.stop();
            setImageDrawable(null);
            this.mLoopAnimationDrawable = null;
        }
        ChargeLogUtil.i(this.TAG, "stopFadeoutAnimation");
        OplusAnimationDrawable oplusAnimationDrawable3 = this.mFadeoutAnimationDrawable;
        if (oplusAnimationDrawable3 != null) {
            oplusAnimationDrawable3.stop();
            setImageDrawable(null);
            this.mFadeoutAnimationDrawable = null;
        }
    }

    public ChargingBaseAnimationView(Context context) {
        this(context, null);
    }
}
