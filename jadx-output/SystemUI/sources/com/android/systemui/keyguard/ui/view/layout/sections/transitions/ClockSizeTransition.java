package com.android.systemui.keyguard.ui.view.layout.sections.transitions;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionListenerAdapter;
import android.transition.TransitionSet;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.R;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.google.android.material.math.MathUtils;
import com.oplus.channel.client.data.Action;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ClockSizeTransition extends TransitionSet {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClockFaceInTransition extends ClockFaceTransition {
        public final boolean isLargeClock;
        public final float smallClockMoveScale;
        public static final Companion Companion = new Companion();
        public static final Interpolator CLOCK_IN_INTERPOLATOR = Interpolators.LINEAR_OUT_SLOW_IN;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final Interpolator getCLOCK_IN_INTERPOLATOR() {
                return ClockFaceInTransition.CLOCK_IN_INTERPOLATOR;
            }
        }

        public ClockFaceInTransition(IntraBlueprintTransition.Config config, KeyguardClockViewModel keyguardClockViewModel, LogBuffer logBuffer) {
            super(config, keyguardClockViewModel, logBuffer);
            this.isLargeClock = ((Boolean) keyguardClockViewModel.isLargeClockVisible().getValue()).booleanValue();
            this.smallClockMoveScale = 0.3576017f;
            setDuration(167L);
            setStartDelay(133L);
            setInterpolator(CLOCK_IN_INTERPOLATOR);
            addTargets();
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.ClockFaceTransition
        public float getSmallClockMoveScale() {
            return this.smallClockMoveScale;
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.ClockFaceTransition
        public final boolean isLargeClock() {
            return this.isLargeClock;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClockFaceOutTransition extends ClockFaceTransition {
        public final boolean isLargeClock;
        public final float smallClockMoveScale;
        public static final Companion Companion = new Companion();
        public static final Interpolator CLOCK_OUT_INTERPOLATOR = Interpolators.LINEAR;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final Interpolator getCLOCK_OUT_INTERPOLATOR() {
                return ClockFaceOutTransition.CLOCK_OUT_INTERPOLATOR;
            }
        }

        public ClockFaceOutTransition(IntraBlueprintTransition.Config config, KeyguardClockViewModel keyguardClockViewModel, LogBuffer logBuffer) {
            super(config, keyguardClockViewModel, logBuffer);
            this.isLargeClock = !((Boolean) keyguardClockViewModel.isLargeClockVisible().getValue()).booleanValue();
            this.smallClockMoveScale = 0.13753878f;
            setDuration(133L);
            setInterpolator(CLOCK_OUT_INTERPOLATOR);
            addTargets();
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.ClockFaceTransition
        public float getSmallClockMoveScale() {
            return this.smallClockMoveScale;
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.ClockFaceTransition
        public final boolean isLargeClock() {
            return this.isLargeClock;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ClockFaceTransition extends VisibilityBoundsTransition {
        public static final /* synthetic */ int $r8$clinit = 0;
        private final KeyguardClockViewModel viewModel;

        public ClockFaceTransition(IntraBlueprintTransition.Config config, KeyguardClockViewModel keyguardClockViewModel, LogBuffer logBuffer) {
            super(logBuffer);
            this.viewModel = keyguardClockViewModel;
        }

        public final void addTargets() {
            if (!isLargeClock()) {
                Logger.i$default(getLogger(), "Adding small clock", null, 2, null);
                addTarget(ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_SMALL());
                if (((Boolean) this.viewModel.getShouldDateWeatherBeBelowSmallClock().getValue()).booleanValue()) {
                    return;
                }
                addTarget(R.id.date_smartspace_view);
                return;
            }
            ClockController clockController = (ClockController) this.viewModel.getCurrentClock().getValue();
            if (clockController != null) {
                Logger logger = getLogger();
                ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 clockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 = new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(0);
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, clockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0, null);
                logMessageObtain.setStr1(String.valueOf(clockController.getLargeClock().getLayout().getViews()));
                logger.getBuffer().commit(logMessageObtain);
                Iterator<T> it = clockController.getLargeClock().getLayout().getViews().iterator();
                while (it.hasNext()) {
                    addTarget((View) it.next());
                }
            } else {
                Logger.e$default(getLogger(), "No large clock set, falling back", null, 2, null);
                addTarget(ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_LARGE());
            }
            if (((Boolean) this.viewModel.getShouldDateWeatherBeBelowLargeClock().getValue()).booleanValue()) {
                addTarget(R.id.date_smartspace_view_large);
            } else {
                addTarget(R.id.date_smartspace_view);
            }
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.VisibilityBoundsTransition
        public boolean getCaptureSmartspace() {
            return !isLargeClock();
        }

        public abstract float getSmallClockMoveScale();

        public final KeyguardClockViewModel getViewModel() {
            return this.viewModel;
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.VisibilityBoundsTransition
        public void initTargets(VisibilityBoundsTransition.Target target, VisibilityBoundsTransition.Target target2) {
            if (target.isVisible == target2.isVisible) {
                return;
            }
            target.getBounds().set(target2.getBounds());
            if (isLargeClock()) {
                return;
            }
            if (target2.getSsBounds() == null || target.getSsBounds() == null) {
                Logger.e$default(getLogger(), "initTargets: smallClock received no smartspace bounds", null, 2, null);
                return;
            }
            Rect ssBounds = target2.getSsBounds();
            ssBounds.getClass();
            int i = ssBounds.top;
            target.getSsBounds().getClass();
            int iAbs = (int) Math.abs(getSmallClockMoveScale() * (i - r1.top));
            target.getBounds().top = target2.getBounds().top - iAbs;
            target.getBounds().bottom = target2.getBounds().bottom - iAbs;
        }

        public abstract boolean isLargeClock();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PredrawAnimationCallback implements ViewTreeObserver.OnPreDrawListener {
        private final WeakReference<ValueAnimator> animation;
        private final WeakReference<Function4> callback;

        public PredrawAnimationCallback(ValueAnimator valueAnimator, Function4 function4) {
            this.callback = new WeakReference<>(function4);
            this.animation = new WeakReference<>(valueAnimator);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            Function4 function4 = this.callback.get();
            if (function4 == null) {
                return true;
            }
            ValueAnimator valueAnimator = this.animation.get();
            function4.invoke("predraw", Float.valueOf(valueAnimator != null ? valueAnimator.getAnimatedFraction() : 1.0f), null, Boolean.FALSE);
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SmartspaceMoveTransition extends VisibilityBoundsTransition {
        public static final Companion Companion = new Companion();
        private final IntraBlueprintTransition.Config config;
        public final boolean isLargeClock;
        private final KeyguardClockViewModel viewModel;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public SmartspaceMoveTransition(IntraBlueprintTransition.Config config, KeyguardClockViewModel keyguardClockViewModel, LogBuffer logBuffer) {
            super(logBuffer);
            this.config = config;
            this.viewModel = keyguardClockViewModel;
            boolean zBooleanValue = ((Boolean) keyguardClockViewModel.isLargeClockVisible().getValue()).booleanValue();
            this.isLargeClock = zBooleanValue;
            setDuration(zBooleanValue ? 967L : 467L);
            setInterpolator(Interpolators.EMPHASIZED);
            if (((Boolean) keyguardClockViewModel.getShouldDateWeatherBeBelowSmallClock().getValue()).booleanValue() || !((Boolean) keyguardClockViewModel.getShouldDateWeatherBeBelowLargeClock().getValue()).booleanValue()) {
                addTarget(R.id.date_smartspace_view);
            }
            addTarget(R.id.bc_smartspace_view);
            addTarget(R.id.aod_notification_icon_container);
            addTarget(R.id.status_view_media_container);
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.VisibilityBoundsTransition
        public boolean getCaptureSmartspace() {
            return false;
        }

        public final IntraBlueprintTransition.Config getConfig() {
            return this.config;
        }

        public final KeyguardClockViewModel getViewModel() {
            return this.viewModel;
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.VisibilityBoundsTransition
        public void initTargets(VisibilityBoundsTransition.Target target, VisibilityBoundsTransition.Target target2) {
            if (target.isVisible == target2.isVisible) {
                return;
            }
            Logger logger = getLogger();
            ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 clockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 = new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(1);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, clockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0, null);
            logMessageObtain.setInt1(target2.getView().getId());
            logger.getBuffer().commit(logMessageObtain);
            if (target.isVisible) {
                target2.getBounds().set(target.getBounds());
            } else {
                target.getBounds().set(target2.getBounds());
            }
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.VisibilityBoundsTransition
        public void mutateTargets(VisibilityBoundsTransition.Target target, VisibilityBoundsTransition.Target target2) {
            if (target2.getView().getId() == R.id.date_smartspace_view) {
                target2.setVisible((((Boolean) this.viewModel.getHasCustomWeatherDataDisplay().getValue()).booleanValue() && this.isLargeClock) ? false : true);
                target2.setVisibility(target2.isVisible ? 0 : 8);
                target2.setAlpha(target2.isVisible ? 1.0f : 0.0f);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class VisibilityBoundsTransition extends Transition {
        private final Logger logger;
        public static final Companion Companion = new Companion();
        private static final String PROP_VISIBILITY = "ClockSizeTransition:Visibility";
        private static final String PROP_ALPHA = "ClockSizeTransition:Alpha";
        private static final String PROP_BOUNDS = "ClockSizeTransition:Bounds";
        private static final String SMARTSPACE_BOUNDS = "ClockSizeTransition:SSBounds";
        private static final String[] TRANSITION_PROPERTIES = {PROP_VISIBILITY, PROP_ALPHA, PROP_BOUNDS, SMARTSPACE_BOUNDS};

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Target {
            public static final Companion Companion = new Companion();
            public float alpha;
            private Rect bounds;
            public boolean isVisible;
            private Rect ssBounds;
            private View view;
            public int visibility;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Companion {
                public final Target fromEnd(TransitionValues transitionValues) {
                    int iIntValue = ((Integer) transitionValues.values.get(VisibilityBoundsTransition.PROP_VISIBILITY)).intValue();
                    boolean z = iIntValue == 0;
                    return new Target(transitionValues.view, iIntValue, z, z ? 1.0f : 0.0f, (Rect) transitionValues.values.get(VisibilityBoundsTransition.PROP_BOUNDS), (Rect) transitionValues.values.get(VisibilityBoundsTransition.SMARTSPACE_BOUNDS));
                }

                public final Target fromStart(TransitionValues transitionValues) {
                    int i;
                    boolean z;
                    float f;
                    int iIntValue = ((Integer) transitionValues.values.get(VisibilityBoundsTransition.PROP_VISIBILITY)).intValue();
                    boolean z2 = iIntValue == 0;
                    float fFloatValue = ((Float) transitionValues.values.get(VisibilityBoundsTransition.PROP_ALPHA)).floatValue();
                    if (z2) {
                        if (fFloatValue <= 0.0f) {
                            i = 4;
                            z = false;
                        } else {
                            i = iIntValue;
                            z = z2;
                        }
                        f = fFloatValue;
                    } else {
                        i = iIntValue;
                        z = z2;
                        f = 0.0f;
                    }
                    return new Target(transitionValues.view, i, z, f, (Rect) transitionValues.values.get(VisibilityBoundsTransition.PROP_BOUNDS), (Rect) transitionValues.values.get(VisibilityBoundsTransition.SMARTSPACE_BOUNDS));
                }
            }

            public Target(View view, int i, boolean z, float f, Rect rect, Rect rect2) {
                this.view = view;
                this.visibility = i;
                this.isVisible = z;
                this.alpha = f;
                this.bounds = rect;
                this.ssBounds = rect2;
            }

            public final View component1() {
                return this.view;
            }

            public final Rect component5() {
                return this.bounds;
            }

            public final Rect component6() {
                return this.ssBounds;
            }

            public final Target copy(View view, int i, boolean z, float f, Rect rect, Rect rect2) {
                return new Target(view, i, z, f, rect, rect2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Target)) {
                    return false;
                }
                Target target = (Target) obj;
                return Intrinsics.areEqual(this.view, target.view) && this.visibility == target.visibility && this.isVisible == target.isVisible && Float.compare(this.alpha, target.alpha) == 0 && Intrinsics.areEqual(this.bounds, target.bounds) && Intrinsics.areEqual(this.ssBounds, target.ssBounds);
            }

            public final float getAlpha() {
                return this.alpha;
            }

            public final Rect getBounds() {
                return this.bounds;
            }

            public final Rect getSsBounds() {
                return this.ssBounds;
            }

            public final View getView() {
                return this.view;
            }

            public final int getVisibility() {
                return this.visibility;
            }

            public final int hashCode() {
                int iM = EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.bounds, ChangeSize$$ExternalSyntheticOutline0.m(this.alpha, ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.visibility, this.view.hashCode() * 31, 31), 31, this.isVisible), 31), 31);
                Rect rect = this.ssBounds;
                return iM + (rect == null ? 0 : rect.hashCode());
            }

            public final void setAlpha(float f) {
                this.alpha = f;
            }

            public final void setBounds(Rect rect) {
                this.bounds = rect;
            }

            public final void setSsBounds(Rect rect) {
                this.ssBounds = rect;
            }

            public final void setView(View view) {
                this.view = view;
            }

            public final void setVisibility(int i) {
                this.visibility = i;
            }

            public final void setVisible(boolean z) {
                this.isVisible = z;
            }

            public String toString() {
                return "Target(view=" + this.view + ", visibility=" + this.visibility + ", isVisible=" + this.isVisible + ", alpha=" + this.alpha + ", bounds=" + this.bounds + ", ssBounds=" + this.ssBounds + ")";
            }
        }

        public VisibilityBoundsTransition(LogBuffer logBuffer) {
            String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            simpleName.getClass();
            this.logger = new Logger(logBuffer, simpleName);
        }

        public static final void createAnimator$assignAnimValues(VisibilityBoundsTransition visibilityBoundsTransition, Target target, Target target2, String str, float f, Integer num, boolean z) {
            visibilityBoundsTransition.mutateTargets(target, target2);
            Rect rect = new Rect((int) MathUtils.lerp(target.getBounds().left, target2.getBounds().left, f), (int) MathUtils.lerp(target.getBounds().top, target2.getBounds().top, f), (int) MathUtils.lerp(target.getBounds().right, target2.getBounds().right, f), (int) MathUtils.lerp(target.getBounds().bottom, target2.getBounds().bottom, f));
            float fLerp = MathUtils.lerp(target.getAlpha(), target2.getAlpha(), f);
            if (z) {
                Logger logger = visibilityBoundsTransition.logger;
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(6), null);
                logMessageObtain.setStr1(str);
                logMessageObtain.setStr2(String.valueOf(target2.getView()));
                logMessageObtain.setInt1((int) (f * 100.0f));
                logMessageObtain.setDouble1(fLerp);
                logMessageObtain.setInt2(num != null ? num.intValue() : 0);
                logMessageObtain.setStr3(String.valueOf(rect));
                logger.getBuffer().commit(logMessageObtain);
            }
            target2.getView().setVisibility(num != null ? num.intValue() : 0);
            target2.getView().setAlpha(fLerp);
            ClockSizeTransitionKt.setRect(target2.getView(), rect);
        }

        @Override // android.transition.Transition
        public void captureEndValues(TransitionValues transitionValues) {
            captureValues(transitionValues);
        }

        @Override // android.transition.Transition
        public void captureStartValues(TransitionValues transitionValues) {
            captureValues(transitionValues);
        }

        public final void captureValues(TransitionValues transitionValues) {
            View view = transitionValues.view;
            transitionValues.values.put(PROP_VISIBILITY, Integer.valueOf(view.getVisibility()));
            transitionValues.values.put(PROP_ALPHA, Float.valueOf(view.getAlpha()));
            transitionValues.values.put(PROP_BOUNDS, ClockSizeTransitionKt.getRect(view));
            if (getCaptureSmartspace()) {
                View view2 = (View) view.getParent();
                View viewFindViewById = view2.findViewById(R.id.bc_smartspace_view);
                if (viewFindViewById == null) {
                    viewFindViewById = view2.findViewById(R.id.keyguard_slice_view);
                }
                if (viewFindViewById != null) {
                    transitionValues.values.put(SMARTSPACE_BOUNDS, ClockSizeTransitionKt.getRect(viewFindViewById));
                    return;
                }
                Logger logger = this.logger;
                ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 clockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 = new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(2);
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, clockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0, null);
                logMessageObtain.setStr1(String.valueOf(view2));
                logger.getBuffer().commit(logMessageObtain);
            }
        }

        @Override // android.transition.Transition
        public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
            if (transitionValues == null || transitionValues2 == null) {
                Logger logger = this.logger;
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(3), null);
                logMessageObtain.setStr1(String.valueOf(transitionValues));
                logMessageObtain.setStr2(String.valueOf(transitionValues2));
                logger.getBuffer().commit(logMessageObtain);
                return null;
            }
            Target.Companion companion = Target.Companion;
            final Target targetFromStart = companion.fromStart(transitionValues);
            final Target targetFromEnd = companion.fromEnd(transitionValues2);
            initTargets(targetFromStart, targetFromEnd);
            mutateTargets(targetFromStart, targetFromEnd);
            if (targetFromStart.isVisible == targetFromEnd.isVisible && targetFromStart.getBounds().equals(targetFromEnd.getBounds())) {
                Logger logger2 = this.logger;
                LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.WARNING, new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(4), null);
                logMessageObtain2.setStr1(String.valueOf(targetFromEnd.getView()));
                logMessageObtain2.setInt1(targetFromStart.getVisibility());
                logMessageObtain2.setInt2(targetFromEnd.getVisibility());
                logMessageObtain2.setStr2(targetFromStart.getAlpha() + " -> " + targetFromEnd.getAlpha());
                logMessageObtain2.setStr3(targetFromStart.getBounds() + " -> " + targetFromEnd.getBounds());
                logger2.getBuffer().commit(logMessageObtain2);
                return null;
            }
            final boolean z = targetFromStart.isVisible && !targetFromEnd.isVisible;
            Logger logger3 = this.logger;
            LogMessage logMessageObtain3 = logger3.getBuffer().obtain(logger3.getTag(), LogLevel.INFO, new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(5), null);
            logMessageObtain3.setStr1(String.valueOf(targetFromEnd.getView()));
            logMessageObtain3.setInt1(targetFromStart.getVisibility());
            logMessageObtain3.setInt2(targetFromEnd.getVisibility());
            logMessageObtain3.setStr2(targetFromStart.getAlpha() + " -> " + targetFromEnd.getAlpha());
            logMessageObtain3.setStr3(targetFromStart.getBounds() + " -> " + targetFromEnd.getBounds());
            logger3.getBuffer().commit(logMessageObtain3);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.getClass();
            final PredrawAnimationCallback predrawAnimationCallback = new PredrawAnimationCallback(valueAnimatorOfFloat, new ClockSizeTransition$VisibilityBoundsTransition$createAnimator$7$predrawCallback$1(this, targetFromStart, targetFromEnd));
            addListener(new TransitionListenerAdapter() { // from class: com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition$VisibilityBoundsTransition$createAnimator$7$1
                @Override // android.transition.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                public final void onTransitionEnd(Transition transition) {
                    targetFromEnd.getView().getViewTreeObserver().removeOnPreDrawListener(predrawAnimationCallback);
                }

                @Override // android.transition.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                public final void onTransitionStart(Transition transition) {
                    targetFromEnd.getView().getViewTreeObserver().addOnPreDrawListener(predrawAnimationCallback);
                }
            });
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition$VisibilityBoundsTransition$createAnimator$7$listener$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ClockSizeTransition.VisibilityBoundsTransition visibilityBoundsTransition = this;
                    ClockSizeTransition.VisibilityBoundsTransition.Target target = targetFromStart;
                    ClockSizeTransition.VisibilityBoundsTransition.Target target2 = targetFromEnd;
                    ClockSizeTransition.VisibilityBoundsTransition.createAnimator$assignAnimValues(visibilityBoundsTransition, target, target2, "end", 1.0f, Integer.valueOf(target2.getVisibility()), true);
                    if (z) {
                        targetFromEnd.getView().setTranslationZ(0.0f);
                    }
                    targetFromEnd.getView().getViewTreeObserver().removeOnPreDrawListener(predrawAnimationCallback);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    ClockSizeTransition.VisibilityBoundsTransition visibilityBoundsTransition = this;
                    ClockSizeTransition.VisibilityBoundsTransition.Target target = targetFromStart;
                    ClockSizeTransition.VisibilityBoundsTransition.createAnimator$assignAnimValues(visibilityBoundsTransition, target, targetFromEnd, Action.LIFE_CIRCLE_VALUE_START, 0.0f, Integer.valueOf(target.getVisibility()), true);
                }
            });
            createAnimator$assignAnimValues(this, targetFromStart, targetFromEnd, "init", 0.0f, Integer.valueOf(targetFromStart.getVisibility()), true);
            return valueAnimatorOfFloat;
        }

        public abstract boolean getCaptureSmartspace();

        public final Logger getLogger() {
            return this.logger;
        }

        @Override // android.transition.Transition
        public String[] getTransitionProperties() {
            return TRANSITION_PROPERTIES;
        }

        public void initTargets(Target target, Target target2) {
        }

        public void mutateTargets(Target target, Target target2) {
        }
    }

    public ClockSizeTransition(IntraBlueprintTransition.Config config, KeyguardClockViewModel keyguardClockViewModel, LogBuffer logBuffer) {
        setOrdering(0);
        if (config.getType() != IntraBlueprintTransition.Type.SmartspaceVisibility) {
            addTransition(new ClockFaceOutTransition(config, keyguardClockViewModel, logBuffer));
            addTransition(new ClockFaceInTransition(config, keyguardClockViewModel, logBuffer));
        }
        addTransition(new SmartspaceMoveTransition(config, keyguardClockViewModel, logBuffer));
    }
}
