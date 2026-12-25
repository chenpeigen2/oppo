package androidx.compose.material3;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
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
/* loaded from: classes5.dex */
public final class SliderKt$rangeSliderPressDragModifier$1 implements PointerInputEventHandler {
    public /* synthetic */ MutableInteractionSource $endInteractionSource;
    public /* synthetic */ MutableInteractionSource $startInteractionSource;
    public /* synthetic */ RangeSliderState $state;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ RangeSliderLogic $rangeSliderLogic;
        final /* synthetic */ RangeSliderState $state;
        final /* synthetic */ PointerInputScope $this_pointerInput;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C00301 extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ CoroutineScope $$this$coroutineScope;
            final /* synthetic */ RangeSliderLogic $rangeSliderLogic;
            final /* synthetic */ RangeSliderState $state;
            float F$0;
            float F$1;
            long J$0;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ DragInteraction.Start $interaction;
                final /* synthetic */ MutableInteractionSource $interactionSource;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(MutableInteractionSource mutableInteractionSource, DragInteraction.Start start, Continuation continuation) {
                    super(2, continuation);
                    this.$interactionSource = mutableInteractionSource;
                    this.$interaction = start;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$interactionSource, this.$interaction, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableInteractionSource mutableInteractionSource = this.$interactionSource;
                        DragInteraction.Start start = this.$interaction;
                        this.label = 1;
                        if (((MutableInteractionSourceImpl) mutableInteractionSource).emit(start, this) == coroutine_suspended) {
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

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ DragInteraction $finishInteraction;
                final /* synthetic */ MutableInteractionSource $interactionSource;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(MutableInteractionSource mutableInteractionSource, DragInteraction dragInteraction, Continuation continuation) {
                    super(2, continuation);
                    this.$interactionSource = mutableInteractionSource;
                    this.$finishInteraction = dragInteraction;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$interactionSource, this.$finishInteraction, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableInteractionSource mutableInteractionSource = this.$interactionSource;
                        DragInteraction dragInteraction = this.$finishInteraction;
                        this.label = 1;
                        if (((MutableInteractionSourceImpl) mutableInteractionSource).emit(dragInteraction, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00301(RangeSliderState rangeSliderState, RangeSliderLogic rangeSliderLogic, CoroutineScope coroutineScope, Continuation continuation) {
                super(2, continuation);
                this.$state = rangeSliderState;
                this.$rangeSliderLogic = rangeSliderLogic;
                this.$$this$coroutineScope = coroutineScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00301 c00301 = new C00301(this.$state, this.$rangeSliderLogic, this.$$this$coroutineScope, continuation);
                c00301.L$0 = obj;
                return c00301;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00301) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|137|(1:(1:(1:(12:7|151|8|9|88|(1:90)(1:91)|92|93|122|(1:124)|125|126)(2:12|13))(8:14|153|15|16|157|47|(3:49|145|50)(1:54)|(5:(7:64|139|65|66|(15:(1:69)|147|70|143|71|72|155|73|74|(1:76)(1:79)|80|(1:82)(1:83)|84|(9:87|88|(0)(0)|92|93|122|(0)|125|126)|86)(6:99|(1:(1:121))(6:(1:107)|149|111|112|(1:114)(1:117)|118)|122|(0)|125|126)|98|24)(0)|129|(2:(1:132)|133)|(1:135)|136)(4:62|44|(1:46)(9:157|47|(0)(0)|(1:56)|(0)(0)|129|(0)|(0)|136)|86)))(3:19|20|21))(3:25|26|(2:28|86))|29|(1:31)(1:32)|33|(1:(1:36)(1:37))(3:38|(2:40|36)|37)|41|141|42|43|44|(0)(0)|86|(1:(0))) */
            /* JADX WARN: Code restructure failed: missing block: B:127:0x02b6, code lost:
            
                r0 = th;
             */
            /* JADX WARN: Code restructure failed: missing block: B:128:0x02b7, code lost:
            
                r4 = r2;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:124:0x029e  */
            /* JADX WARN: Removed duplicated region for block: B:131:0x02c2  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x02ed  */
            /* JADX WARN: Removed duplicated region for block: B:157:0x012d A[EXC_TOP_SPLITTER, PHI: r2 r5 r6 r9 r11 r12 r13 r14 r15 r16
  0x012d: PHI (r2v16 float) = (r2v15 float), (r2v42 float) binds: [B:45:0x0129, B:16:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r5v10 kotlin.jvm.internal.Ref$BooleanRef) = (r5v9 kotlin.jvm.internal.Ref$BooleanRef), (r5v38 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:45:0x0129, B:16:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r6v5 androidx.compose.ui.input.pointer.AwaitPointerEventScope) = 
  (r6v4 androidx.compose.ui.input.pointer.AwaitPointerEventScope)
  (r6v11 androidx.compose.ui.input.pointer.AwaitPointerEventScope)
 binds: [B:45:0x0129, B:16:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r9v5 long) = (r9v4 long), (r9v19 long) binds: [B:45:0x0129, B:16:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r11v14 androidx.compose.foundation.interaction.MutableInteractionSource) = 
  (r11v13 androidx.compose.foundation.interaction.MutableInteractionSource)
  (r11v17 androidx.compose.foundation.interaction.MutableInteractionSource)
 binds: [B:45:0x0129, B:16:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r12v7 float) = (r12v6 float), (r12v14 float) binds: [B:45:0x0129, B:16:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r13v3 androidx.compose.ui.input.pointer.PointerInputChange) = 
  (r13v2 androidx.compose.ui.input.pointer.PointerInputChange)
  (r13v5 androidx.compose.ui.input.pointer.PointerInputChange)
 binds: [B:45:0x0129, B:16:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r14v5 androidx.compose.foundation.interaction.PressInteraction$Press) = 
  (r14v4 androidx.compose.foundation.interaction.PressInteraction$Press)
  (r14v9 androidx.compose.foundation.interaction.PressInteraction$Press)
 binds: [B:45:0x0129, B:16:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r15v3 java.lang.Object) = (r15v2 java.lang.Object), (r15v10 java.lang.Object) binds: [B:45:0x0129, B:16:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r16v3 char) = (r16v2 char), (r16v5 char) binds: [B:45:0x0129, B:16:0x0055] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:46:0x012b  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x013b  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x014d  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0168  */
            /* JADX WARN: Removed duplicated region for block: B:90:0x0210 A[Catch: all -> 0x002c, TryCatch #7 {all -> 0x002c, blocks: (B:8:0x0024, B:88:0x0202, B:90:0x0210, B:92:0x021b, B:91:0x0216), top: B:151:0x0024 }] */
            /* JADX WARN: Removed duplicated region for block: B:91:0x0216 A[Catch: all -> 0x002c, TryCatch #7 {all -> 0x002c, blocks: (B:8:0x0024, B:88:0x0202, B:90:0x0210, B:92:0x021b, B:91:0x0216), top: B:151:0x0024 }] */
            /* JADX WARN: Removed duplicated region for block: B:99:0x0241  */
            /* JADX WARN: Type inference failed for: r2v0, types: [int] */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v13, types: [kotlin.jvm.internal.Ref$BooleanRef] */
            /* JADX WARN: Type inference failed for: r2v46 */
            /* JADX WARN: Type inference failed for: r2v47 */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0129 -> B:157:0x012d). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r22) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 768
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1.AnonymousClass1.C00301.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PointerInputScope pointerInputScope, RangeSliderState rangeSliderState, RangeSliderLogic rangeSliderLogic, Continuation continuation) {
            super(2, continuation);
            this.$this_pointerInput = pointerInputScope;
            this.$state = rangeSliderState;
            this.$rangeSliderLogic = rangeSliderLogic;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_pointerInput, this.$state, this.$rangeSliderLogic, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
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
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                PointerInputScope pointerInputScope = this.$this_pointerInput;
                C00301 c00301 = new C00301(this.$state, this.$rangeSliderLogic, coroutineScope, null);
                this.label = 1;
                if (ForEachGestureKt.awaitEachGesture(pointerInputScope, c00301, this) == coroutine_suspended) {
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
        RangeSliderState rangeSliderState = this.$state;
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass1(pointerInputScope, rangeSliderState, new RangeSliderLogic(rangeSliderState, this.$startInteractionSource, this.$endInteractionSource), null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
