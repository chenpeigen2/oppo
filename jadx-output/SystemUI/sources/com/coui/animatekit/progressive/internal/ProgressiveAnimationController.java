package com.coui.animatekit.progressive.internal;

import android.view.View;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.coui.animatekit.core.AnimExtensionKt;
import com.coui.animatekit.core.ViewAnimExtensionKt;
import com.coui.animatekit.core.calculator.SpringBlendState;
import com.coui.animatekit.core.dsl.DefaultAnimationBuilder;
import com.coui.animatekit.core.dsl.PlayMode;
import com.coui.animatekit.core.engine.AnimatorParams;
import com.coui.animatekit.core.engine.OplusAnimator;
import com.coui.animatekit.core.engine.OplusAnimatorSet;
import com.coui.animatekit.core.engine.PropertyAnimator;
import com.coui.animatekit.core.log.AnimateKitLog;
import com.coui.animatekit.core.manager.AnimationRegistry;
import com.coui.animatekit.core.property.SingleProperty;
import com.coui.animatekit.curve.Curves;
import com.coui.animatekit.curve.IAnimCurve;
import com.coui.animatekit.progressive.HorizontalProgressiveConfig;
import com.coui.animatekit.progressive.ProgressiveCalculator;
import com.coui.animatekit.view.dsl.ViewDSLBuilder;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ProgressiveAnimationController {
    private final ProgressiveCalculator calculator;
    private HorizontalProgressiveConfig config;
    private OplusAnimator groupAnimator;
    public long groupToken;
    private AnimationRequest lastRequest;
    private final Function0 logEnabled;
    private final Function0 onClearGestureSession;
    private Function2 onTranslationXChanged;
    private final ProgressiveParameterSnapshot parameterSnapshot;
    private Function1 pendingReleaseOnEnd;
    private final ProgressiveProgressDriver progressDriver;
    public int progressLogicRefCount;
    private final ProgressiveGestureSession session;
    private final IdentityHashMap<View, ViewAnimState> viewStates = new IdentityHashMap<>();
    private final UnifiedAnimationState unifiedState = new UnifiedAnimationState();
    private final ProgressiveAnimationHost animationHost = new ProgressiveAnimationHost();
    private final int[] screenLocTmp = new int[2];
    private final ProgressiveAnimationController$viewSpringProperty$1 viewSpringProperty = new SingleProperty() { // from class: com.coui.animatekit.progressive.internal.ProgressiveAnimationController$viewSpringProperty$1
        {
            super("progressiveTranslationX");
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public float getMinChange() {
            return 0.5f;
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public float getValue(View view) {
            ViewAnimState viewAnimStateStateOf = this.this$0.stateOf(view);
            Float springValue = viewAnimStateStateOf.getSpringValue();
            if (springValue != null) {
                return springValue.floatValue();
            }
            return view.getTranslationX() - (viewAnimStateStateOf.getTargetOffsetX() != null ? r0.intValue() : r2.session.getLastOffsetX());
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public void setValue(View view, float f) {
            ProgressiveAnimationController progressiveAnimationController = this.this$0;
            progressiveAnimationController.stateOf(view).setSpringValue(Float.valueOf(f));
            progressiveAnimationController.applyViewTranslationX(view);
        }
    };
    private final ProgressiveAnimationController$unifiedSpringProperty$1 unifiedSpringProperty = new SingleProperty() { // from class: com.coui.animatekit.progressive.internal.ProgressiveAnimationController$unifiedSpringProperty$1
        {
            super("progressiveUnifiedTranslationX");
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public float getMinChange() {
            return 0.5f;
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public void setValue(UnifiedAnimationState unifiedAnimationState, float f) {
            unifiedAnimationState.setSpringValue(f);
            this.this$0.applyUnifiedTranslationX();
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public float getValue(UnifiedAnimationState unifiedAnimationState) {
            return unifiedAnimationState.getSpringValue();
        }
    };
    private final ProgressiveAnimationController$logicalOffsetProperty$1 logicalOffsetProperty = new ProgressiveAnimationController$logicalOffsetProperty$1("progressiveLogicalOffset");

    /* JADX WARN: Type inference failed for: r1v6, types: [com.coui.animatekit.progressive.internal.ProgressiveAnimationController$viewSpringProperty$1] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.coui.animatekit.progressive.internal.ProgressiveAnimationController$unifiedSpringProperty$1] */
    public ProgressiveAnimationController(HorizontalProgressiveConfig horizontalProgressiveConfig, ProgressiveGestureSession progressiveGestureSession, ProgressiveParameterSnapshot progressiveParameterSnapshot, ProgressiveProgressDriver progressiveProgressDriver, Function0 function0, Function0 function02) {
        this.config = horizontalProgressiveConfig;
        this.session = progressiveGestureSession;
        this.parameterSnapshot = progressiveParameterSnapshot;
        this.progressDriver = progressiveProgressDriver;
        this.logEnabled = function0;
        this.onClearGestureSession = function02;
        this.calculator = new ProgressiveCalculator(horizontalProgressiveConfig);
    }

    public static final void access$settleAndDeliver(ProgressiveAnimationController progressiveAnimationController, AnimationRequest animationRequest, boolean z) {
        progressiveAnimationController.groupAnimator = null;
        Function1 function1 = progressiveAnimationController.pendingReleaseOnEnd;
        progressiveAnimationController.pendingReleaseOnEnd = null;
        if (animationRequest.getGeneration() == progressiveAnimationController.session.getGeneration()) {
            progressiveAnimationController.settleInternal(animationRequest, z);
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z));
                return;
            }
            return;
        }
        ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
        boolean zBooleanValue = ((Boolean) progressiveAnimationController.logEnabled.invoke()).booleanValue();
        long generation = animationRequest.getGeneration();
        long generation2 = progressiveAnimationController.session.getGeneration();
        StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(generation, "settleStaleGeneration requestGen=", " current=");
        sbM.append(generation2);
        sbM.append(" canceled=");
        sbM.append(z);
        progressiveDebugLog.d(zBooleanValue, sbM.toString());
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
    }

    public static final PropertyAnimator findRunningViewSpring$walk(View view, OplusAnimator oplusAnimator) {
        if (oplusAnimator instanceof PropertyAnimator) {
            PropertyAnimator propertyAnimator = (PropertyAnimator) oplusAnimator;
            if (propertyAnimator.getAnimatedProperty().getTarget() != view || !Intrinsics.areEqual(propertyAnimator.getAnimatedProperty().getName(), "progressiveTranslationX")) {
                oplusAnimator = null;
            }
            return (PropertyAnimator) oplusAnimator;
        }
        if (oplusAnimator instanceof OplusAnimatorSet) {
            Iterator<T> it = ((OplusAnimatorSet) oplusAnimator).getChildren().iterator();
            while (it.hasNext()) {
                PropertyAnimator propertyAnimatorFindRunningViewSpring$walk = findRunningViewSpring$walk(view, (OplusAnimator) it.next());
                if (propertyAnimatorFindRunningViewSpring$walk != null) {
                    return propertyAnimatorFindRunningViewSpring$walk;
                }
            }
        }
        return null;
    }

    public final void applyUnifiedTranslationX() {
        float springValue = this.unifiedState.getSpringValue() + this.unifiedState.getTargetOffsetX();
        for (View view : this.unifiedState.getViews()) {
            ViewAnimState viewAnimStateStateOf = stateOf(view);
            viewAnimStateStateOf.setSpringValue(Float.valueOf(this.unifiedState.getSpringValue()));
            viewAnimStateStateOf.setTargetOffsetX(Integer.valueOf(this.unifiedState.getTargetOffsetX()));
            viewAnimStateStateOf.setDesiredTranslationX(this.unifiedState.getDesiredTranslationX());
            view.setTranslationX(springValue);
            Function2 function2 = this.onTranslationXChanged;
            if (function2 != null) {
                function2.invoke(view, Float.valueOf(springValue));
            }
        }
    }

    public final void applyViewTranslationX(View view) {
        ViewAnimState viewAnimStateStateOf = stateOf(view);
        Float springValue = viewAnimStateStateOf.getSpringValue();
        float fFloatValue = (springValue != null ? springValue.floatValue() : 0.0f) + (viewAnimStateStateOf.getTargetOffsetX() != null ? r0.intValue() : this.session.getLastOffsetX());
        view.setTranslationX(fFloatValue);
        Function2 function2 = this.onTranslationXChanged;
        if (function2 != null) {
            function2.invoke(view, Float.valueOf(fFloatValue));
        }
    }

    public final void cancelAll() {
        ProgressiveDebugLog.INSTANCE.d(((Boolean) this.logEnabled.invoke()).booleanValue(), "cancelAll running=" + isRunning() + " phase=" + this.session.getPhase() + " gen=" + this.session.getGeneration());
        AnimationRequest animationRequest = this.lastRequest;
        Function1 function1 = this.pendingReleaseOnEnd;
        this.pendingReleaseOnEnd = null;
        this.groupToken = this.groupToken + 1;
        OplusAnimator oplusAnimator = this.groupAnimator;
        this.groupAnimator = null;
        if (oplusAnimator != null && oplusAnimator.isRunning()) {
            oplusAnimator.cancel(1);
        }
        this.unifiedState.setAnimator(null);
        if (animationRequest != null && animationRequest.isRelease && animationRequest.getGeneration() == this.session.getGeneration()) {
            settleInternal(animationRequest, true);
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        }
    }

    public final void cancelRubberband(Collection<? extends View> collection) {
        ProgressiveDebugLog.INSTANCE.d(((Boolean) this.logEnabled.invoke()).booleanValue(), TextFieldBuffer$$ExternalSyntheticOutline0.m(collection.size(), this.session.getLastOffsetX(), "cancelRubberband views=", " parentOffset="));
        this.pendingReleaseOnEnd = null;
        this.groupToken++;
        OplusAnimator oplusAnimator = this.groupAnimator;
        this.groupAnimator = null;
        if (oplusAnimator != null && oplusAnimator.isRunning()) {
            oplusAnimator.cancel(1);
        }
        int lastOffsetX = this.session.getLastOffsetX();
        for (View view : collection) {
            ViewAnimState viewAnimStateStateOf = stateOf(view);
            viewAnimStateStateOf.setDesiredTranslationX(0.0f);
            viewAnimStateStateOf.setTargetOffsetX(Integer.valueOf(lastOffsetX));
            viewAnimStateStateOf.setSpringValue(Float.valueOf(-lastOffsetX));
            applyViewTranslationX(view);
        }
        this.session.setRubberbandOffset(0.0f);
        this.session.finishPhase();
    }

    public final void clearAllState() {
        this.pendingReleaseOnEnd = null;
        this.groupToken++;
        cancelAll();
        this.viewStates.clear();
        this.unifiedState.reset();
        this.progressDriver.logicalOffset = 0.0f;
        this.progressLogicRefCount = 0;
        this.lastRequest = null;
    }

    public final void dumpViewStates(String str, Collection<? extends View> collection) {
        if (((Boolean) this.logEnabled.invoke()).booleanValue()) {
            ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
            int size = collection.size();
            float logicalOffset = this.progressDriver.getLogicalOffset();
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(size, "viewStates[", str, "] n=", " logical=");
            sbM4621m.append(logicalOffset);
            progressiveDebugLog.d(true, sbM4621m.toString());
            for (View view : collection) {
                ViewAnimState viewAnimState = this.viewStates.get(view);
                Integer numValueOf = this.parameterSnapshot.getIndexByView().get(view);
                if (numValueOf == null) {
                    ProgressiveParameterSnapshot progressiveParameterSnapshot = this.parameterSnapshot;
                    numValueOf = Integer.valueOf(progressiveParameterSnapshot.parameterIndexOf(view, progressiveParameterSnapshot.triggerIndex));
                }
                int iIntValue = numValueOf.intValue();
                view.getLocationOnScreen(this.screenLocTmp);
                ProgressiveDebugLog progressiveDebugLog2 = ProgressiveDebugLog.INSTANCE;
                String strViewTag = progressiveDebugLog2.viewTag(view);
                float translationX = view.getTranslationX();
                Integer targetOffsetX = null;
                Float springValue = viewAnimState != null ? viewAnimState.getSpringValue() : null;
                if (viewAnimState != null) {
                    targetOffsetX = viewAnimState.getTargetOffsetX();
                }
                int[] iArr = this.screenLocTmp;
                int i = iArr[0];
                int i2 = iArr[1];
                int height = view.getHeight();
                StringBuilder sbM4621m2 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(iIntValue, "  ", strViewTag, " idx=", " tx=");
                sbM4621m2.append(translationX);
                sbM4621m2.append(" sv=");
                sbM4621m2.append(springValue);
                sbM4621m2.append(" to=");
                sbM4621m2.append(targetOffsetX);
                sbM4621m2.append(" left=");
                sbM4621m2.append(i);
                sbM4621m2.append(" top=");
                progressiveDebugLog2.d(true, Fragment$5$$ExternalSyntheticOutline0.m(sbM4621m2, i2, height, " h="));
            }
        }
    }

    public final View findAlignPeer(Collection collection, View view, int i) {
        Integer targetOffsetX;
        Integer num = this.parameterSnapshot.getIndexByView().get(view);
        if (num != null) {
            view.getLocationOnScreen(this.screenLocTmp);
            final int i2 = this.screenLocTmp[1];
            ArrayList arrayList = new ArrayList();
            for (Object obj : collection) {
                View view2 = (View) obj;
                ViewAnimState viewAnimState = this.viewStates.get(view2);
                if (view2 != view) {
                    if ((viewAnimState != null ? viewAnimState.getSpringValue() : null) != null && (targetOffsetX = viewAnimState.getTargetOffsetX()) != null && targetOffsetX.intValue() == i) {
                        arrayList.add(obj);
                    }
                }
            }
            for (final int iIntValue = num.intValue(); -1 < iIntValue; iIntValue--) {
                Sequence map = SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(arrayList), new Function1() { // from class: com.coui.animatekit.progressive.internal.ProgressiveAnimationController$findAlignPeer$findAt$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(View view3) {
                        Integer num2 = this.this$0.parameterSnapshot.getIndexByView().get(view3);
                        return Boolean.valueOf(num2 != null && num2.intValue() == iIntValue);
                    }
                }), new Function1() { // from class: com.coui.animatekit.progressive.internal.ProgressiveAnimationController$findAlignPeer$findAt$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Triple<View, Boolean, Integer> invoke(View view3) {
                        view3.getLocationOnScreen(this.this$0.screenLocTmp);
                        PropertyAnimator propertyAnimatorFindRunningViewSpring = this.this$0.findRunningViewSpring(view3);
                        boolean z = false;
                        if (propertyAnimatorFindRunningViewSpring != null && propertyAnimatorFindRunningViewSpring.isRunning) {
                            z = true;
                        }
                        return new Triple<>(view3, Boolean.valueOf(z), Integer.valueOf(Math.abs(this.this$0.screenLocTmp[1] - i2)));
                    }
                });
                ProgressiveAnimationController$findAlignPeer$findAt$$inlined$compareByDescending$1 progressiveAnimationController$findAlignPeer$findAt$$inlined$compareByDescending$1 = new ProgressiveAnimationController$findAlignPeer$findAt$$inlined$compareByDescending$1();
                ProgressiveAnimationController$findAlignPeer$findAt$$inlined$thenBy$1 progressiveAnimationController$findAlignPeer$findAt$$inlined$thenBy$1 = new ProgressiveAnimationController$findAlignPeer$findAt$$inlined$thenBy$1();
                progressiveAnimationController$findAlignPeer$findAt$$inlined$thenBy$1.$this_thenBy = progressiveAnimationController$findAlignPeer$findAt$$inlined$compareByDescending$1;
                VarHandle.storeStoreFence();
                Triple triple = (Triple) SequencesKt___SequencesKt.minWithOrNull(map, progressiveAnimationController$findAlignPeer$findAt$$inlined$thenBy$1);
                View view3 = triple != null ? (View) triple.getFirst() : null;
                if (view3 != null) {
                    return view3;
                }
            }
        }
        return null;
    }

    public final PropertyAnimator findRunningViewSpring(View view) {
        OplusAnimator oplusAnimator = this.groupAnimator;
        if (oplusAnimator != null) {
            return findRunningViewSpring$walk(view, oplusAnimator);
        }
        return null;
    }

    public final Function2 getOnTranslationXChanged() {
        return this.onTranslationXChanged;
    }

    public final boolean isRunning() {
        OplusAnimator oplusAnimator = this.groupAnimator;
        return oplusAnimator != null && oplusAnimator.isRunning();
    }

    public final void prepareAddedView(View view, int i, float f, Collection<? extends View> collection) {
        AnimationPhase phase = this.session.getPhase();
        AnimationPhase animationPhase = AnimationPhase.IDLE;
        if (phase == animationPhase) {
            View viewFindAlignPeer = isRunning() ? findAlignPeer(collection, view, i) : null;
            ViewAnimState viewAnimStateStateOf = stateOf(view);
            viewAnimStateStateOf.setTargetOffsetX(Integer.valueOf(i));
            viewAnimStateStateOf.setSpringValue(Float.valueOf(-i));
            viewAnimStateStateOf.setDesiredTranslationX(0.0f);
            viewAnimStateStateOf.setPendingAlignPeer(viewFindAlignPeer);
            if (view.getTranslationX() != 0.0f) {
                view.setTranslationX(0.0f);
                Function2 function2 = this.onTranslationXChanged;
                if (function2 != null) {
                    function2.invoke(view, Float.valueOf(0.0f));
                }
            }
            ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
            boolean zBooleanValue = ((Boolean) this.logEnabled.invoke()).booleanValue();
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("prepareAddedIdle ", progressiveDebugLog.viewTag(view), " peer=", viewFindAlignPeer != null ? progressiveDebugLog.viewTag(viewFindAlignPeer) : null, " to=");
            sbM.append(i);
            progressiveDebugLog.d(zBooleanValue, sbM.toString());
            return;
        }
        if (shouldUseUnified(this.session.getPhase().isRelease()) && !this.unifiedState.getViews().isEmpty()) {
            ViewAnimState viewAnimStateStateOf2 = stateOf(view);
            viewAnimStateStateOf2.setSpringValue(Float.valueOf(this.unifiedState.getSpringValue()));
            viewAnimStateStateOf2.setTargetOffsetX(Integer.valueOf(this.unifiedState.getTargetOffsetX()));
            viewAnimStateStateOf2.setDesiredTranslationX(this.unifiedState.getDesiredTranslationX());
            viewAnimStateStateOf2.setPendingAlignPeer(null);
            applyViewTranslationX(view);
            ProgressiveDebugLog progressiveDebugLog2 = ProgressiveDebugLog.INSTANCE;
            boolean zBooleanValue2 = ((Boolean) this.logEnabled.invoke()).booleanValue();
            String strViewTag = progressiveDebugLog2.viewTag(view);
            float springValue = this.unifiedState.getSpringValue();
            int targetOffsetX = this.unifiedState.getTargetOffsetX();
            StringBuilder sbM2 = ConstraintSet$$ExternalSyntheticOutline0.m("prepareAddedAlignUnified ", strViewTag, " sv=", springValue, " to=");
            sbM2.append(targetOffsetX);
            progressiveDebugLog2.d(zBooleanValue2, sbM2.toString());
            return;
        }
        View viewFindAlignPeer2 = findAlignPeer(collection, view, i);
        if (viewFindAlignPeer2 == null || (!isRunning() && this.session.getPhase() == animationPhase)) {
            ViewAnimState viewAnimStateStateOf3 = stateOf(view);
            viewAnimStateStateOf3.setTargetOffsetX(Integer.valueOf(i));
            viewAnimStateStateOf3.setSpringValue(Float.valueOf(view.getTranslationX() - i));
            viewAnimStateStateOf3.setDesiredTranslationX(f);
            viewAnimStateStateOf3.setPendingAlignPeer(null);
            ProgressiveDebugLog progressiveDebugLog3 = ProgressiveDebugLog.INSTANCE;
            boolean zBooleanValue3 = ((Boolean) this.logEnabled.invoke()).booleanValue();
            String strViewTag2 = progressiveDebugLog3.viewTag(view);
            ViewAnimState viewAnimState = this.viewStates.get(view);
            Float springValue2 = viewAnimState != null ? viewAnimState.getSpringValue() : null;
            progressiveDebugLog3.d(zBooleanValue3, "prepareAddedColdStart " + strViewTag2 + " sv=" + springValue2 + " to=" + i + " phase=" + this.session.getPhase());
            return;
        }
        ViewAnimState viewAnimStateStateOf4 = stateOf(viewFindAlignPeer2);
        ViewAnimState viewAnimStateStateOf5 = stateOf(view);
        Integer targetOffsetX2 = viewAnimStateStateOf4.getTargetOffsetX();
        if (targetOffsetX2 == null) {
            targetOffsetX2 = Integer.valueOf(i);
        }
        viewAnimStateStateOf5.setTargetOffsetX(targetOffsetX2);
        Float springValue3 = viewAnimStateStateOf4.getSpringValue();
        if (springValue3 == null) {
            springValue3 = Float.valueOf(view.getTranslationX() - i);
        }
        viewAnimStateStateOf5.setSpringValue(springValue3);
        viewAnimStateStateOf5.setDesiredTranslationX(viewAnimStateStateOf4.getDesiredTranslationX());
        viewAnimStateStateOf5.setPendingAlignPeer(viewFindAlignPeer2);
        applyViewTranslationX(view);
        ProgressiveDebugLog progressiveDebugLog4 = ProgressiveDebugLog.INSTANCE;
        boolean zBooleanValue4 = ((Boolean) this.logEnabled.invoke()).booleanValue();
        String strViewTag3 = progressiveDebugLog4.viewTag(view);
        String strViewTag4 = progressiveDebugLog4.viewTag(viewFindAlignPeer2);
        ViewAnimState viewAnimState2 = this.viewStates.get(view);
        Float springValue4 = viewAnimState2 != null ? viewAnimState2.getSpringValue() : null;
        ViewAnimState viewAnimState3 = this.viewStates.get(view);
        Integer targetOffsetX3 = viewAnimState3 != null ? viewAnimState3.getTargetOffsetX() : null;
        AnimationPhase phase2 = this.session.getPhase();
        StringBuilder sbM3 = ExifInterface$$ExternalSyntheticOutline1.m("prepareAddedAlignPeer ", strViewTag3, " peer=", strViewTag4, " sv=");
        sbM3.append(springValue4);
        sbM3.append(" to=");
        sbM3.append(targetOffsetX3);
        sbM3.append(" phase=");
        sbM3.append(phase2);
        progressiveDebugLog4.d(zBooleanValue4, sbM3.toString());
    }

    public final void rebuildGroupForCurrentPhase(Collection<? extends View> collection) {
        AnimationRequest animationRequest;
        AnimationPhase phase = this.session.getPhase();
        if (!phase.isRelease() && phase != AnimationPhase.DRAG && !phase.isRubberband()) {
            ProgressiveDebugLog.INSTANCE.d(((Boolean) this.logEnabled.invoke()).booleanValue(), "rebuildSkipped phase=" + phase + " active=" + collection.size());
            return;
        }
        AnimationRequest animationRequest2 = this.lastRequest;
        AnimationPhase animationPhase = AnimationPhase.RUBBERBAND_DRAG;
        if (animationRequest2 == null) {
            animationRequest = new AnimationRequest(phase, this.session.getLastOffsetX(), phase == animationPhase ? this.session.getRubberbandOffset() : 0.0f, phase.isRelease(), this.session.getReleaseVelocityPxPerSecond(), this.session.getLastOffsetX(), this.session.getGeneration());
        } else {
            animationRequest = animationRequest2;
        }
        AnimationRequest animationRequestCopy = animationRequest.copy(phase, this.session.getLastOffsetX(), phase == animationPhase ? this.session.getRubberbandOffset() : animationRequest.getDesiredTranslationX(), phase.isRelease(), this.session.getReleaseVelocityPxPerSecond(), animationRequest.progressFromOffset, this.session.getGeneration());
        Function1 function1 = this.pendingReleaseOnEnd;
        ProgressiveDebugLog.INSTANCE.d(((Boolean) this.logEnabled.invoke()).booleanValue(), "rebuildGroup phase=" + phase + " active=" + collection.size() + " logical=" + this.progressDriver.getLogicalOffset() + " hasOnEnd=" + (function1 != null));
        startGroup(collection, animationRequestCopy, function1);
    }

    public final void removeView(View view) {
        int iSkipToEndByTarget = AnimationRegistry.Companion.getDEFAULT().skipToEndByTarget(view, this.viewSpringProperty);
        if (view.getTranslationX() != 0.0f) {
            view.setTranslationX(0.0f);
            Function2 function2 = this.onTranslationXChanged;
            if (function2 != null) {
                function2.invoke(view, Float.valueOf(0.0f));
            }
        }
        this.viewStates.remove(view);
        ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
        progressiveDebugLog.d(((Boolean) this.logEnabled.invoke()).booleanValue(), KeyguardLogger$$ExternalSyntheticOutline0.m("removeView ", progressiveDebugLog.viewTag(view), " finishedAnimators=", iSkipToEndByTarget));
    }

    public final IAnimCurve.Spring resolveCurve(AnimationRequest animationRequest, int i, int i2, int i3) {
        boolean z = animationRequest.isRelease;
        ProgressiveCalculator progressiveCalculator = this.calculator;
        Pair<Float, Float> velocityAdjustedReleaseSpringParams = z ? progressiveCalculator.getVelocityAdjustedReleaseSpringParams(i, i2, animationRequest.getReleaseVelocity(), i3) : progressiveCalculator.getDragSpringParams(i, i2, i3);
        return Curves.spring(((Number) velocityAdjustedReleaseSpringParams.component1()).floatValue(), ((Number) velocityAdjustedReleaseSpringParams.component2()).floatValue(), z ? this.calculator.releaseBlendDurationMs() : animationRequest.getPhase() == AnimationPhase.DRAG ? 0L : this.calculator.dragBlendDurationMs());
    }

    public final void setOnTranslationXChanged(Function2 function2) {
        this.onTranslationXChanged = function2;
    }

    public final void settleInternal(AnimationRequest animationRequest, boolean z) {
        int iOrdinal = animationRequest.getPhase().ordinal();
        if (iOrdinal == 2) {
            if (!z) {
                this.unifiedState.setAnimator(null);
                this.groupAnimator = null;
                this.onClearGestureSession.invoke();
                this.viewStates.clear();
                this.unifiedState.reset();
            }
            this.session.finishPhase();
            ProgressiveDebugLog.INSTANCE.d(((Boolean) this.logEnabled.invoke()).booleanValue(), PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("settle RELEASE canceled=", " clearedSession=", z, !z));
            return;
        }
        if (iOrdinal != 4) {
            ProgressiveDebugLog.INSTANCE.d(((Boolean) this.logEnabled.invoke()).booleanValue(), "settle skip phase=" + animationRequest.getPhase() + " canceled=" + z);
            return;
        }
        if (!z) {
            this.unifiedState.setAnimator(null);
            this.groupAnimator = null;
        }
        this.session.setRubberbandOffset(0.0f);
        this.session.finishPhase();
        ProgressiveDebugLog.INSTANCE.d(((Boolean) this.logEnabled.invoke()).booleanValue(), "settle RUBBERBAND_RELEASE canceled=" + z);
    }

    public final boolean shouldUseUnified(boolean z) {
        HorizontalProgressiveConfig horizontalProgressiveConfig = this.config;
        return z ? horizontalProgressiveConfig.getReleaseResponseStep() == 0.0f : horizontalProgressiveConfig.getDragResponseStep() == 0.0f;
    }

    public final void skipRubberbandToEnd(Collection<? extends View> collection) {
        int lastOffsetX = this.session.getLastOffsetX();
        float f = -lastOffsetX;
        ProgressiveDebugLog.INSTANCE.d(((Boolean) this.logEnabled.invoke()).booleanValue(), "skipRubberbandToEnd views=" + collection.size() + " springFinal=" + f);
        AnimationRequest animationRequest = this.lastRequest;
        Function1 function1 = this.pendingReleaseOnEnd;
        this.pendingReleaseOnEnd = null;
        this.groupToken = this.groupToken + 1;
        OplusAnimator oplusAnimator = this.groupAnimator;
        this.groupAnimator = null;
        PropertyAnimator propertyAnimator = oplusAnimator instanceof PropertyAnimator ? (PropertyAnimator) oplusAnimator : null;
        AnimatorParams params = propertyAnimator != null ? propertyAnimator.getParams() : null;
        if (params != null) {
            params.setFinalValue(f);
        }
        if (oplusAnimator != null) {
            oplusAnimator.skipToEnd();
        }
        for (View view : collection) {
            ViewAnimState viewAnimStateStateOf = stateOf(view);
            viewAnimStateStateOf.setDesiredTranslationX(0.0f);
            viewAnimStateStateOf.setTargetOffsetX(Integer.valueOf(lastOffsetX));
            viewAnimStateStateOf.setSpringValue(Float.valueOf(f));
            snapViewTranslationXToZero(view);
        }
        this.unifiedState.setAnimator(null);
        this.groupAnimator = null;
        if ((animationRequest != null ? animationRequest.getPhase() : null) == AnimationPhase.RUBBERBAND_RELEASE && animationRequest.getGeneration() == this.session.getGeneration()) {
            settleInternal(animationRequest, false);
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        } else {
            this.session.setRubberbandOffset(0.0f);
            this.session.finishPhase();
        }
    }

    public final void skipToEnd(Collection<? extends View> collection) {
        ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
        boolean zBooleanValue = ((Boolean) this.logEnabled.invoke()).booleanValue();
        int size = collection.size();
        boolean zIsRunning = isRunning();
        AnimationPhase phase = this.session.getPhase();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("skipToEnd views=", size, " running=", " phase=", zIsRunning);
        sbM.append(phase);
        progressiveDebugLog.d(zBooleanValue, sbM.toString());
        AnimationRequest animationRequest = this.lastRequest;
        Function1 function1 = this.pendingReleaseOnEnd;
        this.pendingReleaseOnEnd = null;
        this.groupToken++;
        OplusAnimator oplusAnimator = this.groupAnimator;
        this.groupAnimator = null;
        if (oplusAnimator != null) {
            oplusAnimator.skipToEnd();
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            snapViewTranslationXToZero((View) it.next());
        }
        this.unifiedState.setAnimator(null);
        this.groupAnimator = null;
        if (animationRequest == null || !animationRequest.isRelease || animationRequest.getGeneration() != this.session.getGeneration()) {
            this.session.finishPhase();
            return;
        }
        settleInternal(animationRequest, false);
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public final void snapViewTranslationXToZero(View view) {
        if (view.getTranslationX() != 0.0f) {
            view.setTranslationX(0.0f);
            Function2 function2 = this.onTranslationXChanged;
            if (function2 != null) {
                function2.invoke(view, Float.valueOf(0.0f));
            }
        }
        ViewAnimState viewAnimStateStateOf = stateOf(view);
        viewAnimStateStateOf.setDesiredTranslationX(0.0f);
        viewAnimStateStateOf.setSpringValue(Float.valueOf(-(viewAnimStateStateOf.getTargetOffsetX() != null ? r0.intValue() : this.session.getLastOffsetX())));
    }

    public final void startGroup(Collection<? extends View> collection, final AnimationRequest animationRequest, Function1 function1) {
        Integer numValueOf;
        List<? extends View> list;
        PropertyAnimator propertyAnimatorFindRunningViewSpring;
        View view;
        List<? extends View> list2;
        Iterator it;
        int i;
        Float fValueOf;
        float translationX;
        Float springValue;
        if (animationRequest.getGeneration() != this.session.getGeneration()) {
            ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
            boolean zBooleanValue = ((Boolean) this.logEnabled.invoke()).booleanValue();
            long generation = animationRequest.getGeneration();
            long generation2 = this.session.getGeneration();
            AnimationPhase phase = animationRequest.getPhase();
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(generation, "startGroupIgnored staleGeneration request=", " current=");
            sbM.append(generation2);
            sbM.append(" phase=");
            sbM.append(phase);
            progressiveDebugLog.d(zBooleanValue, sbM.toString());
            return;
        }
        List<? extends View> list3 = CollectionsKt___CollectionsKt.toList(collection);
        this.session.setPhase(animationRequest.getPhase());
        this.lastRequest = animationRequest;
        this.pendingReleaseOnEnd = function1;
        final boolean zShouldUseUnified = shouldUseUnified(animationRequest.isRelease);
        ProgressiveDebugLog progressiveDebugLog2 = ProgressiveDebugLog.INSTANCE;
        boolean zBooleanValue2 = ((Boolean) this.logEnabled.invoke()).booleanValue();
        AnimationPhase phase2 = animationRequest.getPhase();
        int size = list3.size();
        int parentOffset = animationRequest.getParentOffset();
        float desiredTranslationX = animationRequest.getDesiredTranslationX();
        float springFinalValue = animationRequest.getSpringFinalValue();
        int parentOffset2 = animationRequest.getParentOffset();
        float releaseVelocity = animationRequest.getReleaseVelocity();
        int iCurrentTriggerIndex = this.parameterSnapshot.currentTriggerIndex();
        long generation3 = animationRequest.getGeneration();
        boolean z = function1 != null;
        StringBuilder sb = new StringBuilder("startGroup phase=");
        sb.append(phase2);
        sb.append(" unified=");
        sb.append(zShouldUseUnified);
        sb.append(" views=");
        RectList$$ExternalSyntheticOutline0.m(size, parentOffset, " parentOffset=", " desiredTx=", sb);
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, desiredTranslationX, " springFinal=", springFinalValue, " logicalEnd=");
        IconProvider$$ExternalSyntheticOutline0.m(releaseVelocity, parentOffset2, " releaseVel=", " triggerIndex=", sb);
        sb.append(iCurrentTriggerIndex);
        sb.append(" gen=");
        sb.append(generation3);
        sb.append(" hasOnEnd=");
        sb.append(z);
        progressiveDebugLog2.d(zBooleanValue2, sb.toString());
        if (list3.isEmpty()) {
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            this.groupAnimator = null;
            return;
        }
        final ProgressiveAnimationController progressiveAnimationController = this;
        final long j = progressiveAnimationController.groupToken + 1;
        progressiveAnimationController.groupToken = j;
        List<? extends View> list4 = list3;
        for (View view2 : list4) {
            ViewAnimState viewAnimStateStateOf = progressiveAnimationController.stateOf(view2);
            if (viewAnimStateStateOf.getSpringValue() == null) {
                viewAnimStateStateOf.setSpringValue(Float.valueOf(view2.getTranslationX() - animationRequest.getParentOffset()));
            }
            viewAnimStateStateOf.setTargetOffsetX(Integer.valueOf(animationRequest.getParentOffset()));
            viewAnimStateStateOf.setDesiredTranslationX(animationRequest.getDesiredTranslationX());
            AnimateKitLog.INSTANCE.debugCurve(view2, "targetOffsetX", animationRequest.getParentOffset());
            progressiveAnimationController.applyViewTranslationX(view2);
        }
        int iCurrentTriggerIndex2 = progressiveAnimationController.parameterSnapshot.currentTriggerIndex();
        List<? extends View> list5 = list3;
        Iterator it2 = list5.iterator();
        if (it2.hasNext()) {
            numValueOf = Integer.valueOf(Math.abs(progressiveAnimationController.parameterSnapshot.parameterIndexOf((View) it2.next(), iCurrentTriggerIndex2) - iCurrentTriggerIndex2));
            while (it2.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(Math.abs(progressiveAnimationController.parameterSnapshot.parameterIndexOf((View) it2.next(), iCurrentTriggerIndex2) - iCurrentTriggerIndex2));
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        final AnimationRequest animationRequest2 = animationRequest;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        final IAnimCurve.Spring springResolveCurve = progressiveAnimationController.resolveCurve(animationRequest2, iCurrentTriggerIndex2, iCurrentTriggerIndex2, iIntValue);
        HashMap map = new HashMap();
        final float parentOffset3 = animationRequest2.getParentOffset();
        ProgressiveDebugLog progressiveDebugLog3 = ProgressiveDebugLog.INSTANCE;
        boolean zBooleanValue3 = ((Boolean) progressiveAnimationController.logEnabled.invoke()).booleanValue();
        AnimationPhase phase3 = animationRequest2.getPhase();
        int size2 = list3.size();
        StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("curveSpan triggerIndex=", iCurrentTriggerIndex2, iIntValue, " maxDist=", " phase=");
        sbM2.append(phase3);
        sbM2.append(" views=");
        sbM2.append(size2);
        progressiveDebugLog3.d(zBooleanValue3, sbM2.toString());
        DefaultAnimationBuilder defaultAnimationBuilderCreateBuilder = AnimExtensionKt.createBuilder(progressiveAnimationController.animationHost);
        defaultAnimationBuilderCreateBuilder.setPlayMode(PlayMode.PARALLEL);
        if (zShouldUseUnified) {
            View viewRepresentativeProgressView = progressiveAnimationController.parameterSnapshot.representativeProgressView(list5);
            if (viewRepresentativeProgressView == null) {
                viewRepresentativeProgressView = (View) CollectionsKt___CollectionsKt.first((List) list3);
            }
            OplusAnimator oplusAnimator = progressiveAnimationController.groupAnimator;
            if (oplusAnimator == null || !oplusAnimator.isRunning() || progressiveAnimationController.unifiedState.getViews().isEmpty()) {
                ViewAnimState viewAnimState = progressiveAnimationController.viewStates.get(viewRepresentativeProgressView);
                translationX = (viewAnimState == null || (springValue = viewAnimState.getSpringValue()) == null) ? viewRepresentativeProgressView.getTranslationX() - animationRequest2.getParentOffset() : springValue.floatValue();
            } else {
                translationX = progressiveAnimationController.unifiedState.getSpringValue();
            }
            list = list3;
            progressiveAnimationController.unifiedState.setViews(list);
            progressiveAnimationController.unifiedState.setSpringValue(translationX);
            progressiveAnimationController.unifiedState.setTargetOffsetX(animationRequest2.getParentOffset());
            progressiveAnimationController.unifiedState.setDesiredTranslationX(animationRequest2.getDesiredTranslationX());
            progressiveAnimationController.applyUnifiedTranslationX();
            defaultAnimationBuilderCreateBuilder.animateTo(AnimExtensionKt.createBuilder(progressiveAnimationController.unifiedState), new Function1() { // from class: com.coui.animatekit.progressive.internal.ProgressiveAnimationController$startGroup$next$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(DefaultAnimationBuilder defaultAnimationBuilder) {
                    defaultAnimationBuilder.property(this.this$0.unifiedSpringProperty, animationRequest2.getSpringFinalValue(), springResolveCurve, (Function1) null);
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((DefaultAnimationBuilder) obj);
                    return Unit.INSTANCE;
                }
            });
        } else {
            list = list3;
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                View view3 = (View) it3.next();
                int iParameterIndexOf = progressiveAnimationController.parameterSnapshot.parameterIndexOf(view3, iCurrentTriggerIndex2);
                Integer numValueOf3 = Integer.valueOf(iParameterIndexOf);
                Object objResolveCurve = map.get(numValueOf3);
                if (objResolveCurve == null) {
                    objResolveCurve = progressiveAnimationController.resolveCurve(animationRequest2, iCurrentTriggerIndex2, iParameterIndexOf, iIntValue);
                    map.put(numValueOf3, objResolveCurve);
                }
                final IAnimCurve iAnimCurve = (IAnimCurve) objResolveCurve;
                ViewAnimState viewAnimStateStateOf2 = progressiveAnimationController.stateOf(view3);
                View pendingAlignPeer = viewAnimStateStateOf2.getPendingAlignPeer();
                viewAnimStateStateOf2.setPendingAlignPeer(null);
                if (pendingAlignPeer == null || (propertyAnimatorFindRunningViewSpring = progressiveAnimationController.findRunningViewSpring(pendingAlignPeer)) == null || !propertyAnimatorFindRunningViewSpring.isRunning) {
                    propertyAnimatorFindRunningViewSpring = null;
                }
                Float fValueOf2 = propertyAnimatorFindRunningViewSpring != null ? Float.valueOf(propertyAnimatorFindRunningViewSpring.getCurrentValue()) : viewAnimStateStateOf2.getSpringValue();
                Float fValueOf3 = propertyAnimatorFindRunningViewSpring != null ? Float.valueOf(propertyAnimatorFindRunningViewSpring.getCurrentVelocity()) : null;
                SpringBlendState springBlendStateCaptureSpringBlendState = propertyAnimatorFindRunningViewSpring != null ? propertyAnimatorFindRunningViewSpring.captureSpringBlendState() : null;
                long j2 = propertyAnimatorFindRunningViewSpring != null ? propertyAnimatorFindRunningViewSpring.lastFrameTimeNanos : -1L;
                if (propertyAnimatorFindRunningViewSpring != null && fValueOf2 != null) {
                    viewAnimStateStateOf2.setSpringValue(fValueOf2);
                    progressiveAnimationController.applyViewTranslationX(view3);
                }
                if (propertyAnimatorFindRunningViewSpring != null) {
                    ProgressiveDebugLog progressiveDebugLog4 = ProgressiveDebugLog.INSTANCE;
                    boolean zBooleanValue4 = ((Boolean) progressiveAnimationController.logEnabled.invoke()).booleanValue();
                    String strViewTag = progressiveDebugLog4.viewTag(view3);
                    String strViewTag2 = progressiveDebugLog4.viewTag(pendingAlignPeer);
                    if (springBlendStateCaptureSpringBlendState != null) {
                        view = view3;
                        fValueOf = Float.valueOf(springBlendStateCaptureSpringBlendState.getCurrentResponse());
                    } else {
                        view = view3;
                        fValueOf = null;
                    }
                    list2 = list;
                    it = it3;
                    i = iCurrentTriggerIndex2;
                    StringBuilder sbM3 = ExifInterface$$ExternalSyntheticOutline1.m("seedFromPeer ", strViewTag, " peer=", strViewTag2, " sv=");
                    sbM3.append(fValueOf2);
                    sbM3.append(" vel=");
                    sbM3.append(fValueOf3);
                    sbM3.append(" blendResp=");
                    sbM3.append(fValueOf);
                    sbM3.append(" frameTime=");
                    sbM3.append(j2);
                    progressiveDebugLog4.d(zBooleanValue4, sbM3.toString());
                } else {
                    view = view3;
                    list2 = list;
                    it = it3;
                    i = iCurrentTriggerIndex2;
                }
                progressiveAnimationController = this;
                final Float f = fValueOf3;
                final Float f2 = fValueOf2;
                final SpringBlendState springBlendState = springBlendStateCaptureSpringBlendState;
                final long j3 = j2;
                animationRequest2 = animationRequest;
                defaultAnimationBuilderCreateBuilder.animateTo(ViewAnimExtensionKt.viewCreateBuilder(view), new Function1() { // from class: com.coui.animatekit.progressive.internal.ProgressiveAnimationController$startGroup$next$1$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(ViewDSLBuilder viewDSLBuilder) {
                        if (f == null || f2 == null) {
                            viewDSLBuilder.property(progressiveAnimationController.viewSpringProperty, animationRequest2.getSpringFinalValue(), iAnimCurve, (Function1) null);
                            return;
                        }
                        ProgressiveAnimationController$viewSpringProperty$1 progressiveAnimationController$viewSpringProperty$1 = progressiveAnimationController.viewSpringProperty;
                        Float f3 = f2;
                        float springFinalValue2 = animationRequest2.getSpringFinalValue();
                        IAnimCurve iAnimCurve2 = iAnimCurve;
                        final Float f4 = f;
                        final SpringBlendState springBlendState2 = springBlendState;
                        final long j4 = j3;
                        viewDSLBuilder.property(progressiveAnimationController$viewSpringProperty$1, f3, springFinalValue2, iAnimCurve2, new Function1() { // from class: com.coui.animatekit.progressive.internal.ProgressiveAnimationController$startGroup$next$1$2$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(OplusAnimator oplusAnimator2) {
                                PropertyAnimator propertyAnimator = oplusAnimator2 instanceof PropertyAnimator ? (PropertyAnimator) oplusAnimator2 : null;
                                if (propertyAnimator != null) {
                                    propertyAnimator.seedContinuation(f4.floatValue(), springBlendState2, j4);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((OplusAnimator) obj);
                                return Unit.INSTANCE;
                            }
                        });
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((ViewDSLBuilder) obj);
                        return Unit.INSTANCE;
                    }
                });
                list = list2;
                it3 = it;
                iCurrentTriggerIndex2 = i;
            }
        }
        final List<? extends View> list6 = list;
        defaultAnimationBuilderCreateBuilder.animateTo(AnimExtensionKt.createBuilder(progressiveAnimationController.progressDriver), new Function1() { // from class: com.coui.animatekit.progressive.internal.ProgressiveAnimationController$startGroup$next$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(DefaultAnimationBuilder defaultAnimationBuilder) {
                ProgressiveAnimationController$logicalOffsetProperty$1 progressiveAnimationController$logicalOffsetProperty$1 = this.this$0.logicalOffsetProperty;
                float f3 = parentOffset3;
                IAnimCurve iAnimCurve2 = springResolveCurve;
                final ProgressiveAnimationController progressiveAnimationController2 = this.this$0;
                defaultAnimationBuilder.property(progressiveAnimationController$logicalOffsetProperty$1, f3, iAnimCurve2, new Function1() { // from class: com.coui.animatekit.progressive.internal.ProgressiveAnimationController$startGroup$next$1$3.1
                    {
                        super(1);
                    }

                    public final void invoke(OplusAnimator oplusAnimator2) {
                        ProgressiveAnimationController progressiveAnimationController3 = progressiveAnimationController2;
                        progressiveAnimationController3.progressLogicRefCount++;
                        ProgressiveAnimationController$bindProgressLogicRef$1 progressiveAnimationController$bindProgressLogicRef$1 = new ProgressiveAnimationController$bindProgressLogicRef$1();
                        progressiveAnimationController$bindProgressLogicRef$1.this$0 = progressiveAnimationController3;
                        VarHandle.storeStoreFence();
                        oplusAnimator2.addEndListener(progressiveAnimationController$bindProgressLogicRef$1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((OplusAnimator) obj);
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((DefaultAnimationBuilder) obj);
                return Unit.INSTANCE;
            }
        });
        defaultAnimationBuilderCreateBuilder.setOnEnd(new Function1() { // from class: com.coui.animatekit.progressive.internal.ProgressiveAnimationController$startGroup$next$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                long j4 = j;
                ProgressiveAnimationController progressiveAnimationController2 = progressiveAnimationController;
                if (j4 != progressiveAnimationController2.groupToken) {
                    ProgressiveDebugLog progressiveDebugLog5 = ProgressiveDebugLog.INSTANCE;
                    boolean zBooleanValue6 = ((Boolean) progressiveAnimationController2.logEnabled.invoke()).booleanValue();
                    long j5 = j;
                    long j6 = progressiveAnimationController.groupToken;
                    StringBuilder sbM4 = TimerSpan$$ExternalSyntheticOutline0.m(j5, "groupEndStale ignored token=", " current=");
                    sbM4.append(j6);
                    sbM4.append(" canceled=");
                    sbM4.append(zBooleanValue5);
                    progressiveDebugLog5.d(zBooleanValue6, sbM4.toString());
                } else {
                    ProgressiveDebugLog.INSTANCE.d(((Boolean) progressiveAnimationController2.logEnabled.invoke()).booleanValue(), "groupEnd phase=" + animationRequest.getPhase() + " canceled=" + zBooleanValue5 + " views=" + list6.size() + " gen=" + animationRequest.getGeneration());
                    if (animationRequest.isRelease) {
                        progressiveAnimationController.dumpViewStates(KeyguardLogger$$ExternalSyntheticOutline0.m("releaseEnd/canceled=", zBooleanValue5), list6);
                    }
                    if (!zBooleanValue5 && animationRequest.isRelease) {
                        List<View> list7 = list6;
                        ProgressiveAnimationController progressiveAnimationController3 = progressiveAnimationController;
                        Iterator<T> it4 = list7.iterator();
                        while (it4.hasNext()) {
                            progressiveAnimationController3.snapViewTranslationXToZero((View) it4.next());
                        }
                        if (zShouldUseUnified) {
                            List<View> views = progressiveAnimationController.unifiedState.getViews();
                            ProgressiveAnimationController progressiveAnimationController4 = progressiveAnimationController;
                            Iterator<T> it5 = views.iterator();
                            while (it5.hasNext()) {
                                progressiveAnimationController4.snapViewTranslationXToZero((View) it5.next());
                            }
                        }
                    }
                    ProgressiveAnimationController.access$settleAndDeliver(progressiveAnimationController, animationRequest, zBooleanValue5);
                }
                return Unit.INSTANCE;
            }
        });
        progressiveAnimationController.groupAnimator = defaultAnimationBuilderCreateBuilder.start(AnimationRegistry.Companion.getDEFAULT());
    }

    public final ViewAnimState stateOf(View view) {
        IdentityHashMap<View, ViewAnimState> identityHashMap = this.viewStates;
        ViewAnimState viewAnimState = identityHashMap.get(view);
        if (viewAnimState == null) {
            viewAnimState = new ViewAnimState();
            identityHashMap.put(view, viewAnimState);
        }
        return viewAnimState;
    }

    public final void syncOffset(Collection<? extends View> collection, int i) {
        for (View view : collection) {
            ViewAnimState viewAnimStateStateOf = stateOf(view);
            viewAnimStateStateOf.setTargetOffsetX(Integer.valueOf(i));
            float f = i;
            viewAnimStateStateOf.setSpringValue(Float.valueOf(view.getTranslationX() - f));
            AnimateKitLog.INSTANCE.debugCurve(view, "targetOffsetX", f);
        }
        if (shouldUseUnified(this.session.getPhase().isRelease())) {
            this.unifiedState.setTargetOffsetX(i);
            UnifiedAnimationState unifiedAnimationState = this.unifiedState;
            View view2 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) unifiedAnimationState.getViews());
            unifiedAnimationState.setSpringValue(view2 != null ? view2.getTranslationX() - i : 0.0f);
        }
        this.progressDriver.logicalOffset = i;
    }

    public final void updateConfig(HorizontalProgressiveConfig horizontalProgressiveConfig) {
        this.config = horizontalProgressiveConfig;
        this.calculator.updateConfig(horizontalProgressiveConfig);
    }
}
