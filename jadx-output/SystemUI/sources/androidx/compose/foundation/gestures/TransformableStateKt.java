package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TransformableStateKt {
    private static final AnimationData ZeroAnimationVelocity = new AnimationData(0.0f, 0.0f, Offset.Companion.m2843getZeroF1C5BW0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.TransformableStateKt$stopTransformation$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((TransformScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    @Deprecated
    public static final TransformableState TransformableState(Function3 function3) {
        TransformableStateKt$$ExternalSyntheticLambda0 transformableStateKt$$ExternalSyntheticLambda0 = new TransformableStateKt$$ExternalSyntheticLambda0(0);
        transformableStateKt$$ExternalSyntheticLambda0.f$0 = function3;
        VarHandle.storeStoreFence();
        return TransformableState(transformableStateKt$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, androidx.compose.foundation.gestures.AnimationData] */
    /* renamed from: animateBy-jlnHOkQ, reason: not valid java name */
    public static final Object m339animateByjlnHOkQ(TransformableState transformableState, float f, long j, float f2, AnimationSpec animationSpec, AnimationSpec animationSpec2, AnimationSpec animationSpec3, long j2, Continuation continuation) {
        if (f <= 0.0f) {
            InlineClassHelperKt.throwIllegalArgumentException("zoom value should be greater than 0");
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = new AnimationData(1.0f, 0.0f, Offset.Companion.m2843getZeroF1C5BW0());
        Object objTransform = transformableState.transform(MutatePriority.Default, new TransformableStateKt$animateBy$4(ref$ObjectRef, new AnimationData(f, f2, j), new DelegatingAnimationSpec(animationSpec, animationSpec2, animationSpec3), j2, null), continuation);
        return objTransform == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objTransform : Unit.INSTANCE;
    }

    /* renamed from: animatePanBy-umk_asQ, reason: not valid java name */
    public static final Object m340animatePanByumk_asQ(TransformableState transformableState, long j, AnimationSpec animationSpec, long j2, Continuation continuation) {
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.element = Offset.Companion.m2843getZeroF1C5BW0();
        Object objTransform = transformableState.transform(MutatePriority.Default, new TransformableStateKt$animatePanBy$3(ref$LongRef, j, animationSpec, j2, null), continuation);
        return objTransform == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objTransform : Unit.INSTANCE;
    }

    /* renamed from: animateRotateBy-Fgt4K4Q, reason: not valid java name */
    public static final Object m341animateRotateByFgt4K4Q(TransformableState transformableState, float f, AnimationSpec animationSpec, long j, Continuation continuation) {
        Object objTransform = transformableState.transform(MutatePriority.Default, new TransformableStateKt$animateRotateBy$3(new Ref$FloatRef(), f, animationSpec, j, null), continuation);
        return objTransform == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objTransform : Unit.INSTANCE;
    }

    /* renamed from: animateZoomBy-Fgt4K4Q, reason: not valid java name */
    public static final Object m342animateZoomByFgt4K4Q(TransformableState transformableState, float f, AnimationSpec animationSpec, long j, Continuation continuation) {
        if (f <= 0.0f) {
            InlineClassHelperKt.throwIllegalArgumentException("zoom value should be greater than 0");
        }
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        Object objTransform = transformableState.transform(MutatePriority.Default, new TransformableStateKt$animateZoomBy$4(ref$FloatRef, f, animationSpec, j, null), continuation);
        return objTransform == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objTransform : Unit.INSTANCE;
    }

    /* renamed from: panBy-DUneCvk, reason: not valid java name */
    public static final Object m343panByDUneCvk(TransformableState transformableState, long j, long j2, Continuation continuation) {
        Object objTransform = transformableState.transform(MutatePriority.Default, new TransformableStateKt$panBy$3(j2, j, null), continuation);
        return objTransform == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objTransform : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    @kotlin.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.gestures.TransformableState rememberTransformableState(kotlin.jvm.functions.Function3 r4, androidx.compose.runtime.Composer r5, int r6) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "androidx.compose.foundation.gestures.rememberTransformableState (TransformableState.kt:189)"
            r2 = 1681419281(0x64386c11, float:1.3607952E22)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r6, r0, r1)
        Lf:
            r0 = r6 & 14
            r0 = r0 ^ 6
            r1 = 1
            r2 = 0
            r3 = 4
            if (r0 <= r3) goto L1e
            boolean r0 = r5.changed(r4)
            if (r0 != 0) goto L22
        L1e:
            r6 = r6 & 6
            if (r6 != r3) goto L24
        L22:
            r6 = r1
            goto L25
        L24:
            r6 = r2
        L25:
            java.lang.Object r0 = r5.rememberedValue()
            if (r6 != 0) goto L33
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r0 != r6) goto L40
        L33:
            androidx.compose.foundation.gestures.TransformableStateKt$$ExternalSyntheticLambda0 r0 = new androidx.compose.foundation.gestures.TransformableStateKt$$ExternalSyntheticLambda0
            r0.<init>(r1)
            r0.f$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r0)
        L40:
            kotlin.jvm.functions.Function4 r0 = (kotlin.jvm.functions.Function4) r0
            androidx.compose.foundation.gestures.TransformableState r4 = rememberTransformableState(r0, r5, r2)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L4f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TransformableStateKt.rememberTransformableState(kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):androidx.compose.foundation.gestures.TransformableState");
    }

    /* renamed from: rotateBy-Rg1IO4c, reason: not valid java name */
    public static final Object m344rotateByRg1IO4c(TransformableState transformableState, float f, long j, Continuation continuation) {
        Object objTransform = transformableState.transform(MutatePriority.Default, new TransformableStateKt$rotateBy$3(j, f, null), continuation);
        return objTransform == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objTransform : Unit.INSTANCE;
    }

    public static final Object stopTransformation(TransformableState transformableState, MutatePriority mutatePriority, Continuation continuation) {
        Object objTransform = transformableState.transform(mutatePriority, new AnonymousClass2(2, null), continuation);
        return objTransform == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objTransform : Unit.INSTANCE;
    }

    /* renamed from: zoomBy-Rg1IO4c, reason: not valid java name */
    public static final Object m345zoomByRg1IO4c(TransformableState transformableState, float f, long j, Continuation continuation) {
        Object objTransform = transformableState.transform(MutatePriority.Default, new TransformableStateKt$zoomBy$3(j, f, null), continuation);
        return objTransform == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objTransform : Unit.INSTANCE;
    }

    public static final TransformableState TransformableState(Function4 function4) {
        return new DefaultTransformableState(function4);
    }

    public static final TransformableState rememberTransformableState(Function4 function4, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-963411216, i, -1, "androidx.compose.foundation.gestures.rememberTransformableState (TransformableState.kt:210)");
        }
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function4, composer, i & 14);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            TransformableStateKt$$ExternalSyntheticLambda0 transformableStateKt$$ExternalSyntheticLambda0 = new TransformableStateKt$$ExternalSyntheticLambda0(2);
            transformableStateKt$$ExternalSyntheticLambda0.f$0 = stateRememberUpdatedState;
            VarHandle.storeStoreFence();
            objRememberedValue = TransformableState(transformableStateKt$$ExternalSyntheticLambda0);
            composer.updateRememberedValue(objRememberedValue);
        }
        TransformableState transformableState = (TransformableState) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return transformableState;
    }
}
