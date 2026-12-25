package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel;
import com.android.systemui.bouncer.ui.viewmodel.PatternDotViewModel;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PatternBouncerKt$PatternBouncer$4$3$1 implements PointerInputEventHandler {
    public /* synthetic */ MutableState $gridCoordinates$delegate;
    public /* synthetic */ State $isAnimationEnabled$delegate;
    public /* synthetic */ Map $lineFadeOutAnimatables;
    public /* synthetic */ MutableFloatState $scale$delegate;
    public /* synthetic */ CoroutineScope $scope;
    public /* synthetic */ PatternBouncerViewModel $viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.composable.PatternBouncerKt$PatternBouncer$4$3$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MutableState $gridCoordinates$delegate;
        final /* synthetic */ State $isAnimationEnabled$delegate;
        final /* synthetic */ Map<PatternDotViewModel, Animatable> $lineFadeOutAnimatables;
        final /* synthetic */ MutableFloatState $scale$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ PointerInputScope $this_pointerInput;
        final /* synthetic */ PatternBouncerViewModel $viewModel;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.ui.composable.PatternBouncerKt$PatternBouncer$4$3$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C01461 extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ MutableState $gridCoordinates$delegate;
            final /* synthetic */ State $isAnimationEnabled$delegate;
            final /* synthetic */ Map<PatternDotViewModel, Animatable> $lineFadeOutAnimatables;
            final /* synthetic */ MutableFloatState $scale$delegate;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ PatternBouncerViewModel $viewModel;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01461(PatternBouncerViewModel patternBouncerViewModel, Map map, State state, CoroutineScope coroutineScope, MutableFloatState mutableFloatState, MutableState mutableState, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = patternBouncerViewModel;
                this.$lineFadeOutAnimatables = map;
                this.$isAnimationEnabled$delegate = state;
                this.$scope = coroutineScope;
                this.$scale$delegate = mutableFloatState;
                this.$gridCoordinates$delegate = mutableState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01461 c01461 = new C01461(this.$viewModel, this.$lineFadeOutAnimatables, this.$isAnimationEnabled$delegate, this.$scope, this.$scale$delegate, this.$gridCoordinates$delegate, continuation);
                c01461.L$0 = obj;
                return c01461;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01461) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            /* JADX WARN: Removed duplicated region for block: B:11:0x005d A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005b -> B:12:0x005e). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r22) {
                /*
                    Method dump skipped, instructions count: 268
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PatternBouncerKt$PatternBouncer$4$3$1.AnonymousClass1.C01461.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PointerInputScope pointerInputScope, PatternBouncerViewModel patternBouncerViewModel, Map map, State state, CoroutineScope coroutineScope, MutableFloatState mutableFloatState, MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.$this_pointerInput = pointerInputScope;
            this.$viewModel = patternBouncerViewModel;
            this.$lineFadeOutAnimatables = map;
            this.$isAnimationEnabled$delegate = state;
            this.$scope = coroutineScope;
            this.$scale$delegate = mutableFloatState;
            this.$gridCoordinates$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$this_pointerInput, this.$viewModel, this.$lineFadeOutAnimatables, this.$isAnimationEnabled$delegate, this.$scope, this.$scale$delegate, this.$gridCoordinates$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PointerInputScope pointerInputScope = this.$this_pointerInput;
                C01461 c01461 = new C01461(this.$viewModel, this.$lineFadeOutAnimatables, this.$isAnimationEnabled$delegate, this.$scope, this.$scale$delegate, this.$gridCoordinates$delegate, null);
                this.label = 1;
                if (pointerInputScope.awaitPointerEventScope(c01461, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass1(pointerInputScope, this.$viewModel, this.$lineFadeOutAnimatables, this.$isAnimationEnabled$delegate, this.$scope, this.$scale$delegate, this.$gridCoordinates$delegate, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
