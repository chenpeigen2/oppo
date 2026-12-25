package com.oplus.systemui.notification.headsup.windowframe;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.Log;
import android.util.Property;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.notification.OplusPhysicsInterpolator;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.oplus.systemui.notification.blur.NotificationBlurMixColorParams;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout;
import com.oplus.systemui.statusbar.notification.stack.OplusExpandableViewStateExImpl;
import com.oplusos.systemui.common.olivelink.Spring;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HeadsUpStateAnimator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "HeadsUpAnimator2";
    private final AnimationProperties animationProperties;
    private final Context context;
    private final HeadsUpLayout headsUpLayout;
    private LogBuffer logger;
    public int mGoToFullShadeAppearingTranslation;
    public float mHeadsUpAppearStartAboveScreen;
    private final ExpandableViewState tmpState = new ExpandableViewState();
    private final AnimationFilter animationFilter = new AnimationFilter();
    private final HashSet<Animator> animatorSet = new HashSet<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.headsup.windowframe.HeadsUpStateAnimator$1, reason: invalid class name */
    public final class AnonymousClass1 extends AnimationProperties {
        public /* synthetic */ HeadsUpStateAnimator this$0;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.this$0.animationFilter;
        }

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final AnimatorListenerAdapter getAnimationFinishListener(Property property) {
            return this.this$0.getGlobalAnimationFinishedListener();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public HeadsUpStateAnimator(Context context, HeadsUpLayout headsUpLayout, LogBuffer logBuffer) {
        this.context = context;
        this.headsUpLayout = headsUpLayout;
        this.logger = logBuffer;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.animationProperties = anonymousClass1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AnimatorListenerAdapter getGlobalAnimationFinishedListener() {
        return new AnimatorListenerAdapter() { // from class: com.oplus.systemui.notification.headsup.windowframe.HeadsUpStateAnimator.getGlobalAnimationFinishedListener.1
            public boolean mWasCancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mWasCancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                HeadsUpStateAnimator.this.animatorSet.remove(animator);
                if (!HeadsUpStateAnimator.this.animatorSet.isEmpty() || this.mWasCancelled) {
                    return;
                }
                HeadsUpStateAnimator.this.headsUpLayout.runAnimationFinishedRunnables();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                this.mWasCancelled = false;
                HeadsUpStateAnimator.this.animatorSet.add(animator);
            }
        };
    }

    @VisibleForTesting
    public static /* synthetic */ void getMGoToFullShadeAppearingTranslation$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getMHeadsUpAppearStartAboveScreen$annotations() {
    }

    public final int getMGoToFullShadeAppearingTranslation() {
        return this.mGoToFullShadeAppearingTranslation;
    }

    public final float getMHeadsUpAppearStartAboveScreen() {
        return this.mHeadsUpAppearStartAboveScreen;
    }

    public final void setMGoToFullShadeAppearingTranslation(int i) {
        this.mGoToFullShadeAppearingTranslation = i;
    }

    public final void setMHeadsUpAppearStartAboveScreen(float f) {
        this.mHeadsUpAppearStartAboveScreen = f;
    }

    public final void startAnimationForEvents(List<HeadsUpLayout.AnimationEvent> list) {
        this.animationFilter.reset();
        AnimationFilter animationFilter = this.animationFilter;
        animationFilter.animateHeight = true;
        animationFilter.animateTopInset = true;
        animationFilter.animateY = true;
        animationFilter.animateZ = true;
        for (HeadsUpLayout.AnimationEvent animationEvent : list) {
            ExpandableView mChangingView = animationEvent.getMChangingView();
            if (mChangingView != null) {
                this.animationProperties.duration = animationEvent.getLength();
                if (animationEvent.getAnimationType() == 11) {
                    this.tmpState.copyFrom(mChangingView.getViewState());
                    boolean headsUpFromBottom = animationEvent.getHeadsUpFromBottom();
                    ExpandableViewState expandableViewState = this.tmpState;
                    if (headsUpFromBottom) {
                        expandableViewState.setYTranslation(0.0f, "HeadsUpAnimator2.processAnimationEvents.1");
                    } else {
                        expandableViewState.setYTranslation(Math.min(-expandableViewState.height, 0.0f), "HeadsUpAnimator2.processAnimationEvents.2");
                    }
                    this.tmpState.applyToView(mChangingView);
                } else if (animationEvent.getAnimationType() == 12 || animationEvent.getAnimationType() == 13) {
                    this.tmpState.copyFrom(mChangingView.getViewState());
                } else if (animationEvent.getAnimationType() == 9) {
                    mChangingView.getViewState().setYTranslation(mChangingView.getTranslationY(), "HeadsUpAnimator2.processAnimationEvents.3");
                    ExifInterface$$ExternalSyntheticOutline1.m(mChangingView.getViewState().height, "processAnimationEvents: ", TAG);
                } else if (animationEvent.getAnimationType() == 10) {
                    AnimationFilter animationFilter2 = this.animationFilter;
                    animationFilter2.animateAlpha = true;
                    animationFilter2.animateTopInset = true;
                    Log.d(TAG, "processAnimationEvents: " + mChangingView.getViewState().height);
                    mChangingView.getViewState().setYTranslation(mChangingView.getTranslationY(), "HeadsUpAnimator2.processAnimationEvents.4");
                } else if (animationEvent.getAnimationType() == 18) {
                    mChangingView.getViewState().setYTranslation(mChangingView.getTranslationY(), "HeadsUpAnimator2.processAnimationEvents.materialColor");
                }
                AnimationProperties animationProperties = this.animationProperties;
                if (animationEvent.getAnimationType() == 18) {
                    Spring springResolveHeadsUpTransitionSpring = NotificationBlurMixColorParams.INSTANCE.resolveHeadsUpTransitionSpring();
                    animationProperties.setCustomInterpolator(OplusExpandableViewStateExImpl.Companion.getANIMATION_COLOR_TRANSITION_PROPERTY().getProperty(), new OplusPhysicsInterpolator(springResolveHeadsUpTransitionSpring.bounce(), springResolveHeadsUpTransitionSpring.response(), null));
                } else {
                    animationProperties.removeCustomInterpolator(OplusExpandableViewStateExImpl.Companion.getANIMATION_COLOR_TRANSITION_PROPERTY().getProperty());
                }
                mChangingView.getViewState().animateTo(mChangingView, this.animationProperties);
            }
        }
    }
}
