package com.android.systemui.assist.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.metrics.LogMaker;
import android.os.Build;
import android.util.MathUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.material3.carousel.KeylinesKt$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.assist.AssistLogger;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.assist.AssistantSessionEvent;
import com.android.systemui.assist.ui.PerimeterPathGuide;
import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepositoryImpl;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DefaultUiController {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final AssistLogger mAssistLogger;
    public final Lazy mAssistManagerLazy;
    public final InvocationLightsView mInvocationLightsView;
    public final WindowManager.LayoutParams mLayoutParams;
    public final MetricsLogger mMetricsLogger;
    public final Optional mOptionalInvocationEffectGestureController;
    public final FrameLayout mRoot;
    public final WindowManager mWindowManager;
    public final PathInterpolator mProgressInterpolator = new PathInterpolator(0.83f, 0.0f, 0.84f, 1.0f);
    public boolean mAttached = false;
    public boolean mInvocationInProgress = false;
    public float mLastInvocationProgress = 0.0f;
    public ValueAnimator mInvocationAnimator = new ValueAnimator();

    static {
        String str = Build.TYPE;
        Locale locale = Locale.ROOT;
        if (str.toLowerCase(locale).contains("debug")) {
            return;
        }
        str.toLowerCase(locale).equals("eng");
    }

    public DefaultUiController(Context context, AssistLogger assistLogger, WindowManager windowManager, MetricsLogger metricsLogger, Lazy lazy, NavigationBarController navigationBarController, Optional<SqueezeEffectRepositoryImpl> optional) {
        this.mAssistLogger = assistLogger;
        FrameLayout frameLayout = new FrameLayout(context);
        this.mRoot = frameLayout;
        this.mWindowManager = windowManager;
        this.mMetricsLogger = metricsLogger;
        this.mAssistManagerLazy = lazy;
        this.mOptionalInvocationEffectGestureController = optional;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 0, 0, 2024, 808, -3);
        this.mLayoutParams = layoutParams;
        layoutParams.privateFlags = 64;
        layoutParams.gravity = 80;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.setTitle(LogUtil.TAG_ASSIST);
        InvocationLightsView invocationLightsView = (InvocationLightsView) LayoutInflater.from(context).inflate(R.layout.invocation_lights, (ViewGroup) frameLayout, false);
        this.mInvocationLightsView = invocationLightsView;
        invocationLightsView.setNavigationBarController(navigationBarController);
        frameLayout.addView(invocationLightsView);
    }

    public final void animateInvocationCompletion() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.mLastInvocationProgress, 1.0f);
        this.mInvocationAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setStartDelay(1L);
        this.mInvocationAnimator.setDuration(200L);
        ValueAnimator valueAnimator = this.mInvocationAnimator;
        DefaultUiController$$ExternalSyntheticLambda0 defaultUiController$$ExternalSyntheticLambda0 = new DefaultUiController$$ExternalSyntheticLambda0();
        defaultUiController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(defaultUiController$$ExternalSyntheticLambda0);
        this.mInvocationAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.assist.ui.DefaultUiController.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                DefaultUiController defaultUiController = DefaultUiController.this;
                defaultUiController.mInvocationInProgress = false;
                defaultUiController.mLastInvocationProgress = 0.0f;
                defaultUiController.hide();
            }
        });
        this.mInvocationAnimator.start();
    }

    public final void hide() {
        if (this.mOptionalInvocationEffectGestureController.isPresent() && ((SqueezeEffectRepositoryImpl) this.mOptionalInvocationEffectGestureController.get()).isGestureEffectEnabled()) {
            ((SqueezeEffectRepositoryImpl) this.mOptionalInvocationEffectGestureController.get()).hideGestureEffect();
            return;
        }
        if (this.mAttached) {
            this.mWindowManager.removeViewImmediate(this.mRoot);
            this.mAttached = false;
        }
        if (this.mInvocationAnimator.isRunning()) {
            this.mInvocationAnimator.cancel();
        }
        InvocationLightsView invocationLightsView = this.mInvocationLightsView;
        invocationLightsView.setVisibility(8);
        ArrayList arrayList = invocationLightsView.mAssistInvocationLights;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((EdgeLight) obj).setEndpoints(0.0f, 0.0f);
        }
        invocationLightsView.attemptUnregisterNavBarListener();
        this.mInvocationInProgress = false;
    }

    public final void logInvocationProgressMetrics(float f, boolean z) {
        AssistLogger assistLogger = this.mAssistLogger;
        if (!z && f > 0.0f) {
            assistLogger.reportAssistantInvocationEventFromLegacy(1, false, null, null);
            this.mMetricsLogger.write(new LogMaker(1716).setType(4).setSubtype((((AssistManager) this.mAssistManagerLazy.get()).mPhoneStateMonitor.getPhoneState() << 4) | 2));
        }
        ValueAnimator valueAnimator = this.mInvocationAnimator;
        if ((valueAnimator == null || !valueAnimator.isRunning()) && z && f == 0.0f) {
            assistLogger.reportAssistantSessionEvent(AssistantSessionEvent.ASSISTANT_SESSION_INVOCATION_CANCELLED);
            MetricsLogger.action(new LogMaker(1716).setType(5).setSubtype(1));
        }
    }

    public final void setProgressInternal(float f) {
        float interpolation = this.mProgressInterpolator.getInterpolation(f);
        InvocationLightsView invocationLightsView = this.mInvocationLightsView;
        if (interpolation == 0.0f) {
            invocationLightsView.setVisibility(8);
        } else {
            invocationLightsView.attemptRegisterNavBarListener();
            PerimeterPathGuide.RegionAttributes[] regionAttributesArr = invocationLightsView.mGuide.mRegions;
            float f2 = regionAttributesArr[7].normalizedLength;
            float fM = KeylinesKt$$ExternalSyntheticOutline0.m(f2, 0.6f, f2, 2.0f);
            float fLerp = MathUtils.lerp(0.0f, regionAttributesArr[0].normalizedLength / 4.0f, interpolation);
            float f3 = 1.0f - interpolation;
            float f4 = ((-f2) + fM) * f3;
            float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, fM, f3, invocationLightsView.mGuide.mRegions[0].normalizedLength);
            float f5 = f4 + fLerp;
            invocationLightsView.setLight(f4, f5, 0);
            float f6 = 2.0f * fLerp;
            invocationLightsView.setLight(f5, f4 + f6, 1);
            float f7 = fM2 - fLerp;
            invocationLightsView.setLight(fM2 - f6, f7, 2);
            invocationLightsView.setLight(f7, fM2, 3);
            invocationLightsView.setVisibility(0);
        }
        invocationLightsView.invalidate();
    }
}
