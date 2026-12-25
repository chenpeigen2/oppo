package com.android.compose.animation.scene.transformation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.util.MathHelpersKt;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementMatcher;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SeekSharedElementToValueUntilReleaseKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.transformation.SeekSharedElementToValueUntilReleaseKt$seekSharedElementToAlphaUntilRelease$2, reason: invalid class name */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function3 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(3, MathHelpersKt.class, "lerp", "lerp(FFF)F", 1);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return Float.valueOf(MathHelpersKt.lerp(((Number) obj).floatValue(), ((Number) obj2).floatValue(), ((Number) obj3).floatValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.transformation.SeekSharedElementToValueUntilReleaseKt$seekSharedElementToOffsetUntilRelease$2, reason: invalid class name and case insensitive filesystem */
    final /* synthetic */ class C11522 extends FunctionReferenceImpl implements Function3 {
        public static final C11522 INSTANCE = new C11522();

        public C11522() {
            super(3, OffsetKt.class, "lerp", "lerp-Wko1d7g(JJF)J", 1);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return Offset.m2828boximpl(OffsetKt.m2844lerpWko1d7g(((Offset) obj).packedValue, ((Offset) obj2).packedValue, ((Number) obj3).floatValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.transformation.SeekSharedElementToValueUntilReleaseKt$seekSharedElementToSizeUntilRelease$2, reason: invalid class name and case insensitive filesystem */
    final /* synthetic */ class C11532 extends FunctionReferenceImpl implements Function3 {
        public static final C11532 INSTANCE = new C11532();

        public C11532() {
            super(3, com.android.compose.ui.util.MathHelpersKt.class, "lerp", "lerp-e0twbBA(JJF)J", 1);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return IntSize.m4573boximpl(com.android.compose.ui.util.MathHelpersKt.m5116lerpe0twbBA(((IntSize) obj).packedValue, ((IntSize) obj2).packedValue, ((Number) obj3).floatValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.transformation.SeekSharedElementToValueUntilReleaseKt$seekSharedElementToValueUntilRelease$1, reason: invalid class name */
    public final class AnonymousClass1 implements Transformation.Factory {
        public /* synthetic */ Function1 $animationSpec;
        public /* synthetic */ Function3 $lerp;
        public /* synthetic */ PropertyTransformation.Property $property;
        public /* synthetic */ TwoWayConverter $typeConverter;
        public /* synthetic */ Object $undefinedValue;
        public /* synthetic */ Function3 $value;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.compose.animation.scene.transformation.SeekSharedElementToValueUntilReleaseKt$seekSharedElementToValueUntilRelease$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00601 implements CustomSharedPropertyTransformation {
            public /* synthetic */ Function1 $animationSpec;
            public /* synthetic */ Function3 $lerp;
            public /* synthetic */ TwoWayConverter $typeConverter;
            public /* synthetic */ Object $undefinedValue;
            public /* synthetic */ Function3 $value;
            public Object lastFromValue;
            public Object lastToValue;
            public Object lastValue;
            public PropertyTransformation.Property property;
            public Object seekValue;
            public Animatable triggerAnimatable;

            @Override // com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation, com.android.compose.animation.scene.transformation.SharedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
            public PropertyTransformation.Property getProperty() {
                return this.property;
            }

            @Override // com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation
            public final Object transform(PropertyTransformationScope propertyTransformationScope, ElementKey elementKey, TransitionState.Transition transition, CoroutineScope coroutineScope, Object obj, Object obj2) {
                Object value;
                Object obj3 = this.$undefinedValue;
                if (transition.isUserInputOngoing()) {
                    if (!Intrinsics.areEqual(this.lastFromValue, obj) || !Intrinsics.areEqual(this.lastToValue, obj2)) {
                        this.lastFromValue = obj;
                        this.lastToValue = obj2;
                        Object objInvoke = this.$value.invoke(propertyTransformationScope, obj, obj2);
                        this.seekValue = objInvoke;
                        if (Intrinsics.areEqual(objInvoke, obj3)) {
                            Path$$ExternalSyntheticBUOutline0.m((Object) Ripple_androidKt$$ExternalSyntheticOutline0.m(this.seekValue, "seekValue of ", " is not supported"));
                            return null;
                        }
                    }
                    value = this.$lerp.invoke(obj, this.seekValue, Float.valueOf(transition.getProgress()));
                } else {
                    AnimationSpec animationSpec = (AnimationSpec) this.$animationSpec.invoke(propertyTransformationScope.getMotionScheme());
                    TransitionState.Transition.ChangeScene changeScene = transition instanceof TransitionState.Transition.ChangeScene ? (TransitionState.Transition.ChangeScene) transition : null;
                    if (changeScene == null) {
                        Path$$ExternalSyntheticBUOutline0.m$1("Overlays are not supported yet");
                        return null;
                    }
                    if (Intrinsics.areEqual(changeScene.getCurrentScene(), changeScene.getToScene())) {
                        obj = obj2;
                    }
                    Animatable animatable = this.triggerAnimatable;
                    if (animatable != null) {
                        if (!Intrinsics.areEqual(animatable.getTargetValue(), obj)) {
                            BuildersKt.launch$default(coroutineScope, null, null, new SeekSharedElementToValueUntilReleaseKt$seekSharedElementToValueUntilRelease$1$1$trigger$1(animatable, obj, animationSpec, null), 3);
                        }
                        value = animatable.getValue();
                    } else {
                        Object obj4 = this.lastValue;
                        if (Intrinsics.areEqual(obj4, obj3)) {
                            obj4 = null;
                        }
                        Animatable animatable2 = new Animatable(obj4 == null ? obj : obj4, this.$typeConverter, null, null, 12);
                        BuildersKt.launch$default(coroutineScope, null, null, new SeekSharedElementToValueUntilReleaseKt$seekSharedElementToValueUntilRelease$1$1$trigger$2(animatable2, obj, animationSpec, null), 3);
                        this.triggerAnimatable = animatable2;
                        value = animatable2.getValue();
                    }
                }
                this.lastValue = value;
                return value;
            }
        }

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public final Transformation create() {
            PropertyTransformation.Property property = this.$property;
            Object obj = this.$undefinedValue;
            Function1 function1 = this.$animationSpec;
            Function3 function3 = this.$value;
            Function3 function32 = this.$lerp;
            TwoWayConverter twoWayConverter = this.$typeConverter;
            C00601 c00601 = new C00601();
            c00601.$undefinedValue = obj;
            c00601.$animationSpec = function1;
            c00601.$value = function3;
            c00601.$lerp = function32;
            c00601.$typeConverter = twoWayConverter;
            c00601.property = property;
            c00601.seekValue = obj;
            c00601.lastFromValue = obj;
            c00601.lastToValue = obj;
            c00601.lastValue = obj;
            VarHandle.storeStoreFence();
            return c00601;
        }
    }

    public static final void seekSharedElementToAlphaUntilRelease(TransitionBuilder transitionBuilder, ElementMatcher elementMatcher, Function1 function1, Function3 function3) {
        seekSharedElementToValueUntilRelease(transitionBuilder, elementMatcher, PropertyTransformation.Property.Alpha.INSTANCE, Float.valueOf(Float.MIN_VALUE), VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE), AnonymousClass2.INSTANCE, function3, function1);
    }

    public static final void seekSharedElementToOffsetUntilRelease(TransitionBuilder transitionBuilder, ElementMatcher elementMatcher, Function1 function1, Function3 function3) {
        PropertyTransformation.Property.Offset offset = PropertyTransformation.Property.Offset.INSTANCE;
        Offset.Companion companion = Offset.Companion;
        seekSharedElementToValueUntilRelease(transitionBuilder, elementMatcher, offset, Offset.m2828boximpl(companion.m2842getUnspecifiedF1C5BW0()), VectorConvertersKt.getVectorConverter(companion), C11522.INSTANCE, function3, function1);
    }

    public static final void seekSharedElementToSizeUntilRelease(TransitionBuilder transitionBuilder, ElementMatcher elementMatcher, Function1 function1, Function3 function3) {
        PropertyTransformation.Property.Size size = PropertyTransformation.Property.Size.INSTANCE;
        IntSize.Companion companion = IntSize.Companion;
        seekSharedElementToValueUntilRelease(transitionBuilder, elementMatcher, size, IntSize.m4573boximpl(companion.m4577getZeroYbymL2g()), VectorConvertersKt.getVectorConverter(companion), C11532.INSTANCE, function3, function1);
    }

    public static final void seekSharedElementToValueUntilRelease(TransitionBuilder transitionBuilder, ElementMatcher elementMatcher, PropertyTransformation.Property property, Object obj, TwoWayConverter twoWayConverter, Function3 function3, Function3 function32, Function1 function1) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$property = property;
        anonymousClass1.$undefinedValue = obj;
        anonymousClass1.$animationSpec = function1;
        anonymousClass1.$value = function32;
        anonymousClass1.$lerp = function3;
        anonymousClass1.$typeConverter = twoWayConverter;
        VarHandle.storeStoreFence();
        transitionBuilder.transformation(elementMatcher, anonymousClass1);
    }
}
