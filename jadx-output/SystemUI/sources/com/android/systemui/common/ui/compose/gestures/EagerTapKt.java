package com.android.systemui.common.ui.compose.gestures;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class EagerTapKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.ui.compose.gestures.EagerTapKt$detectEagerTapGestures$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0 $doubleTapEnabled;
        final /* synthetic */ MutableInteractionSource $interactionSource;
        final /* synthetic */ Function1 $onDoubleTap;
        final /* synthetic */ Function0 $onTap;
        final /* synthetic */ PointerInputScope $this_detectEagerTapGestures;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.common.ui.compose.gestures.EagerTapKt$detectEagerTapGestures$2$1, reason: invalid class name */
        final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ Function0 $doubleTapEnabled;
            final /* synthetic */ MutableInteractionSource $interactionSource;
            final /* synthetic */ Function1 $onDoubleTap;
            final /* synthetic */ Function0 $onTap;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            boolean Z$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(MutableInteractionSource mutableInteractionSource, Function0 function0, Function0 function02, Function1 function1, Continuation continuation) {
                super(2, continuation);
                this.$interactionSource = mutableInteractionSource;
                this.$doubleTapEnabled = function0;
                this.$onTap = function02;
                this.$onDoubleTap = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$interactionSource, this.$doubleTapEnabled, this.$onTap, this.$onDoubleTap, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00b4 A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #2 {all -> 0x0059, blocks: (B:21:0x0055, B:36:0x00b0, B:38:0x00b4, B:32:0x0080), top: B:71:0x000f }] */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00f7 A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #1 {all -> 0x0047, blocks: (B:16:0x0042, B:44:0x00f3, B:46:0x00f7, B:40:0x00ca, B:25:0x005f, B:31:0x0072, B:28:0x0066), top: B:71:0x000f }] */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0135 A[Catch: all -> 0x002e, TRY_LEAVE, TryCatch #3 {all -> 0x002e, blocks: (B:9:0x0029, B:51:0x0131, B:53:0x0135), top: B:74:0x0029 }] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0155  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0159  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x016b  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0180  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x0192  */
            /* JADX WARN: Type inference failed for: r6v0 */
            /* JADX WARN: Type inference failed for: r6v1 */
            /* JADX WARN: Type inference failed for: r6v13 */
            /* JADX WARN: Type inference failed for: r6v14 */
            /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.foundation.interaction.PressInteraction$Press] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 419
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.ui.compose.gestures.EagerTapKt.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PointerInputScope pointerInputScope, MutableInteractionSource mutableInteractionSource, Function0 function0, Function1 function1, Function0 function02, Continuation continuation) {
            super(2, continuation);
            this.$this_detectEagerTapGestures = pointerInputScope;
            this.$interactionSource = mutableInteractionSource;
            this.$doubleTapEnabled = function0;
            this.$onTap = function02;
            this.$onDoubleTap = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$this_detectEagerTapGestures, this.$interactionSource, this.$doubleTapEnabled, this.$onDoubleTap, this.$onTap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PointerInputScope pointerInputScope = this.$this_detectEagerTapGestures;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$interactionSource, this.$doubleTapEnabled, this.$onTap, this.$onDoubleTap, null);
                this.label = 1;
                if (ForEachGestureKt.awaitEachGesture(pointerInputScope, anonymousClass1, this) == coroutine_suspended) {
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

    public static final Object detectEagerTapGestures(PointerInputScope pointerInputScope, MutableInteractionSource mutableInteractionSource, Function0 function0, Function1 function1, Function0 function02, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(pointerInputScope, mutableInteractionSource, function0, function1, function02, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
