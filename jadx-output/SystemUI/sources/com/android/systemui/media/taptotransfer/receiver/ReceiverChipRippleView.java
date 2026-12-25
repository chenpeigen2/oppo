package com.android.systemui.media.taptotransfer.receiver;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import com.android.systemui.surfaceeffects.core.ripple.RippleShader;
import com.android.systemui.surfaceeffects.view.ripple.RippleView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ReceiverChipRippleView extends RippleView {
    private static final String COLLAPSE = "collapse";
    public static final Companion Companion = new Companion();
    private static final String EXPAND = "expand";
    private static final String EXPAND_TO_FULL = "expand to full";
    public boolean isStarted;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.taptotransfer.receiver.ReceiverChipRippleView$expandRipple$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MediaTttReceiverLogger $logger;
        public /* synthetic */ Runnable $onAnimationEnd;
        public /* synthetic */ ReceiverChipRippleView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.$logger.logRippleAnimationEnd(this.this$0.getId(), ReceiverChipRippleView.EXPAND);
            Runnable runnable = this.$onAnimationEnd;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.taptotransfer.receiver.ReceiverChipRippleView$expandToFull$1, reason: invalid class name and case insensitive filesystem */
    public final class C14641 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ float $startingPercentage;
        public /* synthetic */ ReceiverChipRippleView this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            long currentPlayTime = valueAnimator.getCurrentPlayTime();
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ReceiverChipRippleView receiverChipRippleView = this.this$0;
            Companion companion = ReceiverChipRippleView.Companion;
            RippleShader rippleShader = receiverChipRippleView.getRippleShader();
            float f = this.$startingPercentage;
            rippleShader.setRawProgress(((1.0f - f) * fFloatValue) + f);
            this.this$0.getRippleShader().setDistortionStrength(1.0f - this.this$0.getRippleShader().getRawProgress());
            this.this$0.getRippleShader().setPixelDensity(1.0f - this.this$0.getRippleShader().getRawProgress());
            this.this$0.getRippleShader().setTime(currentPlayTime);
            this.this$0.invalidate();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.taptotransfer.receiver.ReceiverChipRippleView$expandToFull$2, reason: invalid class name */
    public final class AnonymousClass2 extends AnimatorListenerAdapter {
        public final /* synthetic */ MediaTttReceiverLogger $logger;
        public final /* synthetic */ Runnable $onAnimationEnd;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ ReceiverChipRippleView this$0;

        public /* synthetic */ AnonymousClass2(Runnable runnable, ReceiverChipRippleView receiverChipRippleView, MediaTttReceiverLogger mediaTttReceiverLogger, int i) {
            this.$r8$classId = i;
            this.$onAnimationEnd = runnable;
            this.this$0 = receiverChipRippleView;
            this.$logger = mediaTttReceiverLogger;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    onAnimationEnd(animator);
                    break;
                default:
                    onAnimationEnd(animator);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    ReceiverChipRippleView receiverChipRippleView = this.this$0;
                    MediaTttReceiverLogger mediaTttReceiverLogger = this.$logger;
                    receiverChipRippleView.setVisibility(8);
                    mediaTttReceiverLogger.logRippleAnimationEnd(receiverChipRippleView.getId(), ReceiverChipRippleView.EXPAND_TO_FULL);
                    Runnable runnable = this.$onAnimationEnd;
                    if (runnable != null) {
                        runnable.run();
                    }
                    this.this$0.isStarted = false;
                    break;
                default:
                    ReceiverChipRippleView receiverChipRippleView2 = this.this$0;
                    MediaTttReceiverLogger mediaTttReceiverLogger2 = this.$logger;
                    receiverChipRippleView2.setVisibility(8);
                    mediaTttReceiverLogger2.logRippleAnimationEnd(receiverChipRippleView2.getId(), ReceiverChipRippleView.COLLAPSE);
                    Runnable runnable2 = this.$onAnimationEnd;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    this.this$0.isStarted = false;
                    break;
            }
        }
    }

    public ReceiverChipRippleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setupShader(RippleShader.RippleShape.CIRCLE);
        RippleShader rippleShader = getRippleShader();
        rippleShader.getBaseRingFadeParams().setFadeOutStart(1.0f);
        rippleShader.getBaseRingFadeParams().setFadeOutEnd(1.0f);
        rippleShader.getCenterFillFadeParams().setFadeInStart(0.0f);
        rippleShader.getCenterFillFadeParams().setFadeInEnd(0.0f);
        rippleShader.getCenterFillFadeParams().setFadeOutStart(1.0f);
        rippleShader.getCenterFillFadeParams().setFadeOutEnd(1.0f);
        setSparkleStrength(0.0f);
        this.isStarted = false;
    }

    public final void collapseRipple(MediaTttReceiverLogger mediaTttReceiverLogger, Runnable runnable) {
        if (this.isStarted) {
            setDuration(333L);
            getAnimator().removeAllListeners();
            getAnimator().addListener(new AnonymousClass2(runnable, this, mediaTttReceiverLogger, 1));
            getAnimator().reverse();
            mediaTttReceiverLogger.logRippleAnimationStart(getId(), COLLAPSE);
        }
    }

    public final void expandRipple(MediaTttReceiverLogger mediaTttReceiverLogger, Runnable runnable) {
        setDuration(333L);
        this.isStarted = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$logger = mediaTttReceiverLogger;
        anonymousClass1.this$0 = this;
        anonymousClass1.$onAnimationEnd = runnable;
        VarHandle.storeStoreFence();
        startRipple(anonymousClass1);
        mediaTttReceiverLogger.logRippleAnimationStart(getId(), EXPAND);
    }

    public final void expandToFull(float f, MediaTttReceiverLogger mediaTttReceiverLogger, Runnable runnable) {
        if (this.isStarted) {
            getAnimator().removeAllListeners();
            getAnimator().removeAllUpdateListeners();
            RippleShader rippleShader = getRippleShader();
            rippleShader.getBaseRingFadeParams().setFadeOutStart(0.3f);
            rippleShader.getBaseRingFadeParams().setFadeOutEnd(1.0f);
            rippleShader.getCenterFillFadeParams().setFadeInStart(0.0f);
            rippleShader.getCenterFillFadeParams().setFadeInEnd(0.0f);
            rippleShader.getCenterFillFadeParams().setFadeOutStart(rippleShader.getBaseRingFadeParams().getFadeInEnd());
            rippleShader.getCenterFillFadeParams().setFadeOutEnd(1.0f);
            float fPow = 1.0f - ((float) Math.pow(1.0f - (getRippleShader().getRippleSize().getCurrentHeight() / f), 0.3333333333333333d));
            getAnimator().setDuration(1000L);
            ValueAnimator animator = getAnimator();
            C14641 c14641 = new C14641();
            c14641.this$0 = this;
            c14641.$startingPercentage = fPow;
            VarHandle.storeStoreFence();
            animator.addUpdateListener(c14641);
            getAnimator().addListener(new AnonymousClass2(runnable, this, mediaTttReceiverLogger, 0));
            getAnimator().start();
            mediaTttReceiverLogger.logRippleAnimationStart(getId(), EXPAND_TO_FULL);
        }
    }
}
