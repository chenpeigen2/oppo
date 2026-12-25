package com.android.systemui.lowlightclock;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.TextClock;
import android.widget.TextView;
import com.android.app.animation.Interpolators;
import com.android.dream.lowlight.LowLightTransitionCoordinator;
import com.android.internal.util.Preconditions;
import com.android.systemui.R;
import com.android.systemui.lowlightclock.ChargingStatusProvider;
import com.android.systemui.statusbar.CrossFadeHelper;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LowLightClockDreamServiceImpl implements LowLightTransitionCoordinator.LowLightExitListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "LowLightClockDreamService";
    private Animator animationIn;
    private Animator animationOut;
    private final LowLightClockAnimationProvider animationProvider;
    private final ChargingStatusProvider chargingStatusProvider;
    public TextView chargingStatusTextView;
    private final DreamServiceDelegate delegate;
    private final Lazy displayController$delegate;
    private final LowLightTransitionCoordinator lowLightTransitionCoordinator;
    public TextClock textClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        LowLightClockDreamServiceImpl create(DreamServiceDelegate dreamServiceDelegate);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lowlightclock.LowLightClockDreamServiceImpl$onAttachedToWindow$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 {
        public /* synthetic */ LowLightClockDreamServiceImpl $tmp0;
    }

    public LowLightClockDreamServiceImpl(DreamServiceDelegate dreamServiceDelegate, ChargingStatusProvider chargingStatusProvider, LowLightClockAnimationProvider lowLightClockAnimationProvider, LowLightTransitionCoordinator lowLightTransitionCoordinator, Optional<Provider> optional) {
        this.delegate = dreamServiceDelegate;
        this.chargingStatusProvider = chargingStatusProvider;
        this.animationProvider = lowLightClockAnimationProvider;
        this.lowLightTransitionCoordinator = lowLightTransitionCoordinator;
        LowLightClockDreamServiceImpl$$ExternalSyntheticLambda0 lowLightClockDreamServiceImpl$$ExternalSyntheticLambda0 = new LowLightClockDreamServiceImpl$$ExternalSyntheticLambda0();
        lowLightClockDreamServiceImpl$$ExternalSyntheticLambda0.f$0 = optional;
        VarHandle.storeStoreFence();
        this.displayController$delegate = LazyKt__LazyJVMKt.lazy(lowLightClockDreamServiceImpl$$ExternalSyntheticLambda0);
    }

    private final LowLightDisplayController getDisplayController() {
        if (this.displayController$delegate.getValue() == null) {
            return null;
        }
        Status$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final void onAttachedToWindow() {
        this.delegate.setInteractive(false);
        this.delegate.setFullscreen(true);
        this.delegate.setContentView(R.layout.low_light_clock_dream);
        View viewFindViewById = this.delegate.findViewById(R.id.low_light_text_clock);
        viewFindViewById.getClass();
        this.textClock = (TextClock) viewFindViewById;
        View viewFindViewById2 = this.delegate.findViewById(R.id.charging_status_text_view);
        viewFindViewById2.getClass();
        this.chargingStatusTextView = (TextView) viewFindViewById2;
        ChargingStatusProvider chargingStatusProvider = this.chargingStatusProvider;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        Preconditions.checkState(chargingStatusProvider.mCallback == null, "ChargingStatusProvider already started!");
        chargingStatusProvider.mCallback = anonymousClass1;
        ChargingStatusProvider.ChargingStatusCallback chargingStatusCallback = new ChargingStatusProvider.ChargingStatusCallback();
        chargingStatusCallback.this$0 = chargingStatusProvider;
        VarHandle.storeStoreFence();
        chargingStatusProvider.mChargingStatusCallback = chargingStatusCallback;
        chargingStatusProvider.mKeyguardUpdateMonitor.registerCallback(chargingStatusCallback);
        chargingStatusProvider.reportStatusToCallback();
        this.lowLightTransitionCoordinator.setLowLightExitListener(this);
    }

    @Override // com.android.dream.lowlight.LowLightTransitionCoordinator.LowLightExitListener
    public Animator onBeforeExitLowLight() {
        LowLightClockAnimationProvider lowLightClockAnimationProvider = this.animationProvider;
        View[] viewArr = new View[2];
        TextClock textClock = this.textClock;
        if (textClock == null) {
            textClock = null;
        }
        viewArr[0] = textClock;
        TextView textView = this.chargingStatusTextView;
        viewArr[1] = textView != null ? textView : null;
        Animator animatorProvideAnimationOut = lowLightClockAnimationProvider.provideAnimationOut(viewArr);
        this.animationOut = animatorProvideAnimationOut;
        animatorProvideAnimationOut.start();
        return this.animationOut;
    }

    public final void onDetachedFromWindow() {
        Animator animator = this.animationOut;
        if (animator != null) {
            animator.cancel();
        }
        ChargingStatusProvider chargingStatusProvider = this.chargingStatusProvider;
        chargingStatusProvider.mCallback = null;
        ChargingStatusProvider.ChargingStatusCallback chargingStatusCallback = chargingStatusProvider.mChargingStatusCallback;
        if (chargingStatusCallback != null) {
            chargingStatusProvider.mKeyguardUpdateMonitor.removeCallback(chargingStatusCallback);
            chargingStatusProvider.mChargingStatusCallback = null;
        }
        this.lowLightTransitionCoordinator.setLowLightExitListener(null);
    }

    public final void onDreamingStarted() {
        LowLightClockAnimationProvider lowLightClockAnimationProvider = this.animationProvider;
        View[] viewArr = new View[2];
        TextClock textClock = this.textClock;
        if (textClock == null) {
            textClock = null;
        }
        viewArr[0] = textClock;
        TextView textView = this.chargingStatusTextView;
        viewArr[1] = textView != null ? textView : null;
        lowLightClockAnimationProvider.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i = 0; i < 2; i++) {
            View view = viewArr[i];
            if (view != null) {
                CrossFadeHelper.fadeOut(view, 0.0f, false);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
                objectAnimatorOfFloat.setStartDelay(lowLightClockAnimationProvider.mAlphaAnimationInStartDelayMillis);
                objectAnimatorOfFloat.setDuration(lowLightClockAnimationProvider.mAlphaAnimationDurationMillis);
                objectAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, lowLightClockAnimationProvider.mYTranslationAnimationInStartOffset, 0.0f);
                objectAnimatorOfFloat2.setDuration(lowLightClockAnimationProvider.mYTranslationAnimationInDurationMillis);
                objectAnimatorOfFloat2.setInterpolator(Interpolators.EMPHASIZED);
                animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            }
        }
        this.animationIn = animatorSet;
        animatorSet.start();
        getDisplayController();
        this.delegate.setScreenBrightness(0.0f);
    }

    public final void onWakeUp() {
        Animator animator = this.animationIn;
        if (animator != null) {
            animator.cancel();
        }
        LowLightClockAnimationProvider lowLightClockAnimationProvider = this.animationProvider;
        View[] viewArr = new View[2];
        TextClock textClock = this.textClock;
        if (textClock == null) {
            textClock = null;
        }
        viewArr[0] = textClock;
        TextView textView = this.chargingStatusTextView;
        viewArr[1] = textView != null ? textView : null;
        Animator animatorProvideAnimationOut = lowLightClockAnimationProvider.provideAnimationOut(viewArr);
        this.animationOut = animatorProvideAnimationOut;
        animatorProvideAnimationOut.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.lowlightclock.LowLightClockDreamServiceImpl.onWakeUp.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                ((DreamServiceDelegateImpl) LowLightClockDreamServiceImpl.this.delegate).finish();
            }
        });
        Animator animator2 = this.animationOut;
        if (animator2 != null) {
            animator2.start();
        }
    }
}
