package com.coui.animatekit.core.engine;

import android.util.Log;
import com.coui.animatekit.core.calculator.CalculateResult;
import com.coui.animatekit.core.calculator.SpringBlendState;
import com.coui.animatekit.core.calculator.SpringValueCalculator;
import com.coui.animatekit.core.calculator.ValueCalculator;
import com.coui.animatekit.core.context.IAnimationContext;
import com.coui.animatekit.core.handler.AnimationHandler;
import com.coui.animatekit.core.log.AnimateKitLog;
import com.coui.animatekit.core.log.AnimationLogFormatterKt;
import com.coui.animatekit.core.property.AnimatedSingleProperty;
import com.coui.animatekit.core.property.IAnimatedProperty;
import com.coui.animatekit.curve.IAnimCurve;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PropertyAnimator extends OplusAnimator implements AnimationHandler.AnimationFrameCallback {
    private static final Companion Companion = new Companion();

    @Deprecated
    private static final String LOG_TAG = "PropertyAnimator";
    private final AnimatedSingleProperty animatedProperty;
    public long animationStartTimeNanos;
    private ValueCalculator calculator;
    private Integer comboComponentIndex;
    private Integer continuationFromAnimatorId;
    public boolean continuationPreviousWasRunning;
    private SpringBlendState continuationSpringState;
    public float currentValue;
    public float currentVelocity;
    private final IAnimCurve curve;
    private AnimatedSingleProperty effectiveAnimatedProperty;
    public boolean isRunning;
    public long lastFrameTimeNanos;
    private Long logicEndThresholdNanos;
    private final AnimatorParams params;
    private Integer parentComboAnimatorId;
    private String parentComboPropertyName;
    private Integer parentComboTargetHash;
    private String parentComboTargetLabel;
    private SpringBlendState seededBlendState;
    private Long seededLastFrameTimeNanos;
    private Float seededVelocity;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public PropertyAnimator(AnimatedSingleProperty animatedSingleProperty, AnimatorParams animatorParams, IAnimCurve iAnimCurve) {
        this.animatedProperty = animatedSingleProperty;
        this.params = animatorParams;
        this.curve = iAnimCurve;
        Float startValue = animatorParams.getStartValue();
        this.currentValue = startValue != null ? startValue.floatValue() : animatedSingleProperty.getValue();
        this.currentVelocity = animatorParams.getStartVelocity();
        this.animationStartTimeNanos = -1L;
        this.lastFrameTimeNanos = -1L;
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public Pair<String, Object>[] animatorEndStructuredExtras() {
        Integer num = this.parentComboAnimatorId;
        return num == null ? new Pair[0] : new Pair[]{TuplesKt.to("parentComboAnimatorId", num), TuplesKt.to("parentComboPropertyName", this.parentComboPropertyName), TuplesKt.to("comboComponentIndex", this.comboComponentIndex), TuplesKt.to("parentComboTargetHash", this.parentComboTargetHash), TuplesKt.to("parentComboTargetLabel", this.parentComboTargetLabel)};
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public Pair<String, Object>[] animatorLogicEndStructuredExtras() {
        Pair<String, Object>[] pairArrAnimatorEndStructuredExtras = animatorEndStructuredExtras();
        Long l = this.logicEndThresholdNanos;
        return l == null ? pairArrAnimatorEndStructuredExtras : (Pair[]) ArraysKt___ArraysJvmKt.plus((Object[]) pairArrAnimatorEndStructuredExtras, (Object[]) new Pair[]{TuplesKt.to("logicEndThresholdNs", l), TuplesKt.to("value", Float.valueOf(this.currentValue)), TuplesKt.to(LauncherMessenger.KEY_VELOCITY, Float.valueOf(this.currentVelocity))});
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public void attachContext(IAnimationContext iAnimationContext) {
        super.attachContext(iAnimationContext);
        IAnimatedProperty iAnimatedPropertyReplaceProperty = iAnimationContext.replaceProperty(this.animatedProperty);
        this.effectiveAnimatedProperty = iAnimatedPropertyReplaceProperty instanceof AnimatedSingleProperty ? (AnimatedSingleProperty) iAnimatedPropertyReplaceProperty : null;
    }

    public final void bindComboContext(int i, String str, int i2, int i3, String str2) {
        this.parentComboAnimatorId = Integer.valueOf(i);
        this.parentComboPropertyName = str;
        this.comboComponentIndex = Integer.valueOf(i2);
        this.parentComboTargetHash = Integer.valueOf(i3);
        this.parentComboTargetLabel = str2;
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final void cancel(int i) {
        if (this.isRunning) {
            if (AnimateKitLog.INSTANCE.isDebug(LOG_TAG)) {
                Log.d(LOG_TAG, AnimationLogFormatterKt.buildStructuredEvent("propertyCancel", TuplesKt.to("targetHash", Integer.valueOf(getAnimatedProperty().getTarget().hashCode())), TuplesKt.to("propertyName", getAnimatedProperty().getName()), TuplesKt.to("animatorId", Integer.valueOf(hashCode())), TuplesKt.to("buildId", getDebugBuildId()), TuplesKt.to("builderId", getDebugBuilderId()), TuplesKt.to("builderClass", getDebugBuilderClass()), TuplesKt.to("scene", getDebugScene()), TuplesKt.to("parentComboAnimatorId", this.parentComboAnimatorId), TuplesKt.to("parentComboPropertyName", this.parentComboPropertyName), TuplesKt.to("comboComponentIndex", this.comboComponentIndex), TuplesKt.to("parentComboTargetHash", this.parentComboTargetHash), TuplesKt.to("parentComboTargetLabel", this.parentComboTargetLabel), TuplesKt.to("targetLabel", AnimationLogFormatterKt.targetLabelOf(getAnimatedProperty().getTarget())), TuplesKt.to("value", Float.valueOf(this.currentValue)), TuplesKt.to(LauncherMessenger.KEY_VELOCITY, Float.valueOf(this.currentVelocity)), TuplesKt.to("reasonCode", Integer.valueOf(i))));
            }
            this.isRunning = false;
            AnimationHandler.Companion.getInstance(null).removeAnimationFrameCallback(this);
            notifyEnd(i);
        }
    }

    public final SpringBlendState captureSpringBlendState() {
        return springBlendStateSnapshot$core_release();
    }

    @Override // com.coui.animatekit.core.handler.AnimationHandler.AnimationFrameCallback
    public final boolean doAnimationFrame(long j) {
        Object obj;
        String str;
        Long l;
        ValueCalculator valueCalculator = this.calculator;
        if (valueCalculator == null) {
            return true;
        }
        long j2 = 0;
        if (this.animationStartTimeNanos < 0) {
            this.animationStartTimeNanos = j;
        }
        long j3 = this.lastFrameTimeNanos;
        if (j3 < 0) {
            this.lastFrameTimeNanos = j;
        } else {
            long j4 = j - j3;
            this.lastFrameTimeNanos = j;
            if (j4 >= 0) {
                j2 = j4;
            }
        }
        CalculateResult calculateResultCalculate = valueCalculator.calculate(j2);
        this.currentValue = RangesKt___RangesKt.coerceIn(calculateResultCalculate.getValue(), this.params.getMinValue(), this.params.getMaxValue());
        this.currentVelocity = calculateResultCalculate.getVelocity();
        float f = this.currentValue;
        AnimatedSingleProperty animatedSingleProperty = this.effectiveAnimatedProperty;
        if (animatedSingleProperty == null) {
            animatedSingleProperty = this.animatedProperty;
        }
        animatedSingleProperty.setValue(f);
        long j5 = j - this.animationStartTimeNanos;
        if (!getLogicEndNotified() && (l = this.logicEndThresholdNanos) != null && j5 >= l.longValue()) {
            notifyLogicEnd();
        }
        AnimateKitLog animateKitLog = AnimateKitLog.INSTANCE;
        boolean zIsDebug = animateKitLog.isDebug(LOG_TAG);
        Object obj2 = LauncherMessenger.KEY_VELOCITY;
        if (zIsDebug) {
            SpringValueCalculator springValueCalculator = valueCalculator instanceof SpringValueCalculator ? (SpringValueCalculator) valueCalculator : null;
            SpringBlendState springBlendStateBlendStateSnapshot = springValueCalculator != null ? springValueCalculator.blendStateSnapshot() : null;
            Pair pair = TuplesKt.to("targetHash", Integer.valueOf(getAnimatedProperty().getTarget().hashCode()));
            Pair pair2 = TuplesKt.to("propertyName", getAnimatedProperty().getName());
            Pair pair3 = TuplesKt.to("animatorId", Integer.valueOf(hashCode()));
            Pair pair4 = TuplesKt.to("buildId", getDebugBuildId());
            Pair pair5 = TuplesKt.to("builderId", getDebugBuilderId());
            Pair pair6 = TuplesKt.to("builderClass", getDebugBuilderClass());
            Pair pair7 = TuplesKt.to("scene", getDebugScene());
            Pair pair8 = TuplesKt.to("parentComboAnimatorId", this.parentComboAnimatorId);
            Pair pair9 = TuplesKt.to("parentComboPropertyName", this.parentComboPropertyName);
            Pair pair10 = TuplesKt.to("comboComponentIndex", this.comboComponentIndex);
            Pair pair11 = TuplesKt.to("parentComboTargetHash", this.parentComboTargetHash);
            Pair pair12 = TuplesKt.to("parentComboTargetLabel", this.parentComboTargetLabel);
            Pair pair13 = TuplesKt.to("targetLabel", AnimationLogFormatterKt.targetLabelOf(getAnimatedProperty().getTarget()));
            SpringBlendState springBlendState = springBlendStateBlendStateSnapshot;
            Pair pair14 = TuplesKt.to("value", Float.valueOf(this.currentValue));
            obj = "value";
            Pair pair15 = TuplesKt.to(obj2, Float.valueOf(this.currentVelocity));
            obj2 = obj2;
            String strBuildStructuredEvent = AnimationLogFormatterKt.buildStructuredEvent("frameUpdate", pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, TuplesKt.to("response", springBlendState != null ? Float.valueOf(springBlendState.getCurrentResponse()) : null), TuplesKt.to("finalResponse", springBlendState != null ? Float.valueOf(springBlendState.getFinalResponse()) : null), TuplesKt.to("remainingBlendNs", springBlendState != null ? Long.valueOf(springBlendState.getRemainingBlendNanos()) : null), TuplesKt.to("elapsedNs", Long.valueOf(j5)));
            str = LOG_TAG;
            Log.d(str, strBuildStructuredEvent);
        } else {
            obj = "value";
            str = LOG_TAG;
        }
        if (!calculateResultCalculate.isFinished) {
            return false;
        }
        if (animateKitLog.isDebug(str)) {
            Log.d(str, AnimationLogFormatterKt.buildStructuredEvent("frameFinished", TuplesKt.to("targetHash", Integer.valueOf(getAnimatedProperty().getTarget().hashCode())), TuplesKt.to("propertyName", getAnimatedProperty().getName()), TuplesKt.to("animatorId", Integer.valueOf(hashCode())), TuplesKt.to("buildId", getDebugBuildId()), TuplesKt.to("builderId", getDebugBuilderId()), TuplesKt.to("builderClass", getDebugBuilderClass()), TuplesKt.to("scene", getDebugScene()), TuplesKt.to("parentComboAnimatorId", this.parentComboAnimatorId), TuplesKt.to("parentComboPropertyName", this.parentComboPropertyName), TuplesKt.to("comboComponentIndex", this.comboComponentIndex), TuplesKt.to("parentComboTargetHash", this.parentComboTargetHash), TuplesKt.to("parentComboTargetLabel", this.parentComboTargetLabel), TuplesKt.to("targetLabel", AnimationLogFormatterKt.targetLabelOf(getAnimatedProperty().getTarget())), TuplesKt.to(obj, Float.valueOf(this.currentValue)), TuplesKt.to(obj2, Float.valueOf(this.currentVelocity)), TuplesKt.to("elapsedNs", Long.valueOf(j5))));
        }
        this.isRunning = false;
        notifyEnd(0);
        return true;
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public IAnimatedProperty getAnimatedProperty() {
        AnimatedSingleProperty animatedSingleProperty = this.effectiveAnimatedProperty;
        return animatedSingleProperty != null ? animatedSingleProperty : this.animatedProperty;
    }

    public final float getCurrentValue() {
        return this.currentValue;
    }

    public final float getCurrentVelocity() {
        return this.currentVelocity;
    }

    public final IAnimCurve getCurve() {
        return this.curve;
    }

    public final AnimatorParams getParams() {
        return this.params;
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final boolean isRunning() {
        return this.isRunning;
    }

    public final void seedContinuation(float f, SpringBlendState springBlendState, long j) {
        this.params.setStartVelocity(f);
        this.seededVelocity = Float.valueOf(f);
        this.seededBlendState = springBlendState;
        Long lValueOf = Long.valueOf(j);
        if (lValueOf.longValue() < 0) {
            lValueOf = null;
        }
        this.seededLastFrameTimeNanos = lValueOf;
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final void skipToEnd() {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(this.params.getFinalValue(), this.params.getMinValue(), this.params.getMaxValue());
        this.currentValue = fCoerceIn;
        this.currentVelocity = 0.0f;
        AnimatedSingleProperty animatedSingleProperty = this.effectiveAnimatedProperty;
        if (animatedSingleProperty == null) {
            animatedSingleProperty = this.animatedProperty;
        }
        animatedSingleProperty.setValue(fCoerceIn);
        if (this.isRunning) {
            this.isRunning = false;
            AnimationHandler.Companion.getInstance(null).removeAnimationFrameCallback(this);
            notifyEnd(0);
        }
    }

    public final SpringBlendState springBlendStateSnapshot$core_release() {
        ValueCalculator valueCalculator = this.calculator;
        SpringValueCalculator springValueCalculator = valueCalculator instanceof SpringValueCalculator ? (SpringValueCalculator) valueCalculator : null;
        if (springValueCalculator != null) {
            return springValueCalculator.blendStateSnapshot();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x02aa A[PHI: r5
  0x02aa: PHI (r5v12 java.lang.String) = (r5v11 java.lang.String), (r5v13 java.lang.String), (r5v14 java.lang.String) binds: [B:87:0x02bb, B:84:0x02b2, B:80:0x02a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02c4  */
    @Override // com.coui.animatekit.core.engine.OplusAnimator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void start() {
        /*
            Method dump skipped, instructions count: 815
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.animatekit.core.engine.PropertyAnimator.start():void");
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final AnimatedSingleProperty getAnimatedProperty() {
        return this.animatedProperty;
    }
}
