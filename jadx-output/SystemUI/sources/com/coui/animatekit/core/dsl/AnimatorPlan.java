package com.coui.animatekit.core.dsl;

import com.coui.animatekit.core.engine.AnimatorParams;
import com.coui.animatekit.core.engine.ComboAnimator;
import com.coui.animatekit.core.engine.OplusAnimator;
import com.coui.animatekit.core.engine.PropertyAnimator;
import com.coui.animatekit.core.property.AnimatedComboProperty;
import com.coui.animatekit.core.property.AnimatedSingleProperty;
import com.coui.animatekit.curve.IAnimCurve;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class AnimatorPlan {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Combo extends AnimatorPlan {
        private final IAnimCurve animCurveOverride;
        private final Function1 buildAction;
        private final AnimatedComboProperty comboProperty;
        private final float[] finalValues;
        private final float[] initialValue;

        public Combo(AnimatedComboProperty animatedComboProperty, float[] fArr, float[] fArr2, IAnimCurve iAnimCurve, Function1 function1) {
            this.comboProperty = animatedComboProperty;
            this.initialValue = fArr;
            this.finalValues = fArr2;
            this.animCurveOverride = iAnimCurve;
            this.buildAction = function1;
        }

        @Override // com.coui.animatekit.core.dsl.AnimatorPlan
        public OplusAnimator createAnimator(IAnimCurve iAnimCurve) {
            IAnimCurve iAnimCurveAccess$resolveDslCurve = AnimationBuilderKt.access$resolveDslCurve(this.animCurveOverride, iAnimCurve);
            float[] values = this.initialValue;
            if (values == null) {
                values = this.comboProperty.getValues();
            }
            int componentCount = this.comboProperty.getComponentCount();
            AnimatorParams[] animatorParamsArr = new AnimatorParams[componentCount];
            for (int i = 0; i < componentCount; i++) {
                animatorParamsArr[i] = new AnimatorParams(this.finalValues[i], ArraysKt___ArraysKt.getOrNull(values, i));
            }
            ComboAnimator comboAnimator = new ComboAnimator(this.comboProperty, animatorParamsArr, iAnimCurveAccess$resolveDslCurve);
            Function1 function1 = this.buildAction;
            if (function1 != null) {
                function1.invoke(comboAnimator);
            }
            return comboAnimator;
        }

        public final IAnimCurve getAnimCurveOverride() {
            return this.animCurveOverride;
        }

        public final Function1 getBuildAction() {
            return this.buildAction;
        }

        public final AnimatedComboProperty getComboProperty() {
            return this.comboProperty;
        }

        public final float[] getFinalValues() {
            return this.finalValues;
        }

        public final float[] getInitialValue() {
            return this.initialValue;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Nested extends AnimatorPlan {
        private final Function1 buildAction;
        private final AnimationBuilder builder;

        public Nested(AnimationBuilder animationBuilder, Function1 function1) {
            this.builder = animationBuilder;
            this.buildAction = function1;
        }

        @Override // com.coui.animatekit.core.dsl.AnimatorPlan
        public OplusAnimator createAnimator(IAnimCurve iAnimCurve) {
            Function1 function1;
            if (this.builder.getCurve() == null) {
                this.builder.setCurve(iAnimCurve);
            }
            OplusAnimator oplusAnimatorBuildNestedRoot$core_release = this.builder.buildNestedRoot$core_release();
            if (oplusAnimatorBuildNestedRoot$core_release != null && (function1 = this.buildAction) != null) {
                function1.invoke(oplusAnimatorBuildNestedRoot$core_release);
            }
            return oplusAnimatorBuildNestedRoot$core_release;
        }

        public final Function1 getBuildAction() {
            return this.buildAction;
        }

        public final AnimationBuilder getBuilder() {
            return this.builder;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Single extends AnimatorPlan {
        private final IAnimCurve animCurveOverride;
        private final Function1 buildAction;
        public final float finalValue;
        private final Float initialValue;
        private final AnimatedSingleProperty property;

        public Single(AnimatedSingleProperty animatedSingleProperty, float f, Float f2, IAnimCurve iAnimCurve, Function1 function1) {
            this.property = animatedSingleProperty;
            this.finalValue = f;
            this.initialValue = f2;
            this.animCurveOverride = iAnimCurve;
            this.buildAction = function1;
        }

        @Override // com.coui.animatekit.core.dsl.AnimatorPlan
        public OplusAnimator createAnimator(IAnimCurve iAnimCurve) {
            IAnimCurve iAnimCurveAccess$resolveDslCurve = AnimationBuilderKt.access$resolveDslCurve(this.animCurveOverride, iAnimCurve);
            AnimatedSingleProperty animatedSingleProperty = this.property;
            Float f = this.initialValue;
            PropertyAnimator propertyAnimator = new PropertyAnimator(animatedSingleProperty, new AnimatorParams(this.finalValue, Float.valueOf(f != null ? f.floatValue() : animatedSingleProperty.getValue())), iAnimCurveAccess$resolveDslCurve);
            Function1 function1 = this.buildAction;
            if (function1 != null) {
                function1.invoke(propertyAnimator);
            }
            return propertyAnimator;
        }

        public final IAnimCurve getAnimCurveOverride() {
            return this.animCurveOverride;
        }

        public final Function1 getBuildAction() {
            return this.buildAction;
        }

        public final float getFinalValue() {
            return this.finalValue;
        }

        public final Float getInitialValue() {
            return this.initialValue;
        }

        public final AnimatedSingleProperty getProperty() {
            return this.property;
        }
    }

    public abstract OplusAnimator createAnimator(IAnimCurve iAnimCurve);
}
