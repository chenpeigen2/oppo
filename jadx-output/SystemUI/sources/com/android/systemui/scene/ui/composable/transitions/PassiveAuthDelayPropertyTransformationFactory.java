package com.android.systemui.scene.ui.composable.transitions;

import android.util.Log;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.TwoWayConverter;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.CustomPropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import com.android.compose.animation.scene.transformation.Transformation;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PassiveAuthDelayPropertyTransformationFactory implements Transformation.Factory {
    public final long delay;
    private final Function1 initialValue;
    private final Function1 targetValue;
    private final PropertyTransformation.Property transformedProperty;
    private final Function2 transitionProgressToValue;
    private final TwoWayConverter twoWayConverter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.ui.composable.transitions.PassiveAuthDelayPropertyTransformationFactory$create$1, reason: invalid class name */
    public final class AnonymousClass1 implements CustomPropertyTransformation {
        public Animatable propertyAnimatable;
        public /* synthetic */ PassiveAuthDelayPropertyTransformationFactory this$0;

        @Override // com.android.compose.animation.scene.transformation.CustomPropertyTransformation, com.android.compose.animation.scene.transformation.TransformedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
        public PropertyTransformation.Property getProperty() {
            return this.this$0.transformedProperty;
        }

        public final Animatable getPropertyAnimatable() {
            return this.propertyAnimatable;
        }

        public final void setPropertyAnimatable(Animatable animatable) {
            this.propertyAnimatable = animatable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v1, types: [T, androidx.compose.animation.core.Animatable] */
        /* JADX WARN: Type inference failed for: r3v2, types: [T, androidx.compose.animation.core.Animatable] */
        @Override // com.android.compose.animation.scene.transformation.CustomPropertyTransformation
        public final Object transform(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, CoroutineScope coroutineScope) {
            AnonymousClass1 anonymousClass1;
            PropertyTransformationScope propertyTransformationScope2;
            PassiveAuthDelayPropertyTransformationFactory passiveAuthDelayPropertyTransformationFactory = this.this$0;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ?? r11 = this.propertyAnimatable;
            ref$ObjectRef.element = r11;
            if (r11 == 0) {
                ?? animatable = new Animatable(passiveAuthDelayPropertyTransformationFactory.initialValue.invoke(propertyTransformationScope), passiveAuthDelayPropertyTransformationFactory.twoWayConverter, null, null, 12);
                ref$ObjectRef.element = animatable;
                this.propertyAnimatable = animatable;
                anonymousClass1 = this;
                propertyTransformationScope2 = propertyTransformationScope;
                BuildersKt.launch$default(coroutineScope, null, null, new PassiveAuthDelayPropertyTransformationFactory$create$1$transform$1(passiveAuthDelayPropertyTransformationFactory, ref$ObjectRef, propertyTransformationScope2, anonymousClass1, null), 3);
            } else {
                anonymousClass1 = this;
                propertyTransformationScope2 = propertyTransformationScope;
            }
            Object objInvoke = passiveAuthDelayPropertyTransformationFactory.transitionProgressToValue.invoke(propertyTransformationScope2, Float.valueOf(transition.getProgress()));
            Object value = ((Animatable) ref$ObjectRef.element).getValue();
            float fMin = transition.isInitiatedByUserInput() ? Math.min(((AnimationVector1D) passiveAuthDelayPropertyTransformationFactory.twoWayConverter.getConvertToVector().invoke(objInvoke)).getValue(), ((AnimationVector1D) passiveAuthDelayPropertyTransformationFactory.twoWayConverter.getConvertToVector().invoke(value)).getValue()) : ((AnimationVector1D) passiveAuthDelayPropertyTransformationFactory.twoWayConverter.getConvertToVector().invoke(value)).getValue();
            Object objInvoke2 = passiveAuthDelayPropertyTransformationFactory.twoWayConverter.getConvertFromVector().invoke(new AnimationVector1D(fMin));
            if (ToBouncerTransitionKt.getCanLog()) {
                Log.d("ToBouncerTransition", "computedValue for " + anonymousClass1.getProperty() + " = " + fMin + ", " + objInvoke2);
            }
            return objInvoke2;
        }
    }

    public PassiveAuthDelayPropertyTransformationFactory(long j, PropertyTransformation.Property property, Function1 function1, Function1 function12, TwoWayConverter twoWayConverter, Function2 function2) {
        this.delay = j;
        this.transformedProperty = property;
        this.initialValue = function1;
        this.targetValue = function12;
        this.twoWayConverter = twoWayConverter;
        this.transitionProgressToValue = function2;
    }

    @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
    public Transformation create() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
