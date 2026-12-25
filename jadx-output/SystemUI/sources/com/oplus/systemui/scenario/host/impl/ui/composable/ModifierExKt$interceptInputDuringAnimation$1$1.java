package com.oplus.systemui.scenario.host.impl.ui.composable;

import androidx.compose.runtime.State;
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
/* loaded from: classes8.dex */
public final class ModifierExKt$interceptInputDuringAnimation$1$1 implements PointerInputEventHandler {
    public /* synthetic */ State $currentTransition$delegate;
    public /* synthetic */ String $label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.scenario.host.impl.ui.composable.ModifierExKt$interceptInputDuringAnimation$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ State $currentTransition$delegate;
        final /* synthetic */ String $label;
        final /* synthetic */ PointerInputScope $this_pointerInput;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.scenario.host.impl.ui.composable.ModifierExKt$interceptInputDuringAnimation$1$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C08831 extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ State $currentTransition$delegate;
            final /* synthetic */ String $label;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08831(String str, State state, Continuation continuation) {
                super(2, continuation);
                this.$label = str;
                this.$currentTransition$delegate = state;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C08831 c08831 = new C08831(this.$label, this.$currentTransition$delegate, continuation);
                c08831.L$0 = obj;
                return c08831;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08831) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            /* JADX WARN: Removed duplicated region for block: B:11:0x0029 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:12:0x002a). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = r8.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r0
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r8.label
                    r3 = 0
                    r4 = 1
                    if (r2 == 0) goto L1a
                    if (r2 != r4) goto L14
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L2a
                L14:
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                    return r3
                L1a:
                    kotlin.ResultKt.throwOnFailure(r9)
                L1d:
                    androidx.compose.ui.input.pointer.PointerEventPass r9 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                    r8.L$0 = r0
                    r8.label = r4
                    java.lang.Object r9 = r0.awaitPointerEvent(r9, r8)
                    if (r9 != r1) goto L2a
                    return r1
                L2a:
                    androidx.compose.ui.input.pointer.PointerEvent r9 = (androidx.compose.ui.input.pointer.PointerEvent) r9
                    androidx.compose.runtime.State r2 = r8.$currentTransition$delegate
                    java.lang.Object r2 = r2.getValue()
                    androidx.compose.animation.core.Transition r2 = (androidx.compose.animation.core.Transition) r2
                    java.lang.Object r2 = r2.getCurrentState()
                    androidx.compose.runtime.State r5 = r8.$currentTransition$delegate
                    java.lang.Object r5 = r5.getValue()
                    androidx.compose.animation.core.Transition r5 = (androidx.compose.animation.core.Transition) r5
                    java.lang.Object r5 = r5.getTargetState()
                    boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
                    if (r2 != 0) goto L1d
                    java.util.List r2 = r9.getChanges()
                    java.lang.Iterable r2 = (java.lang.Iterable) r2
                    boolean r5 = r2 instanceof java.util.Collection
                    if (r5 == 0) goto L5e
                    r5 = r2
                    java.util.Collection r5 = (java.util.Collection) r5
                    boolean r5 = r5.isEmpty()
                    if (r5 == 0) goto L5e
                    goto L1d
                L5e:
                    java.util.Iterator r2 = r2.iterator()
                L62:
                    boolean r5 = r2.hasNext()
                    if (r5 == 0) goto L1d
                    java.lang.Object r5 = r2.next()
                    androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
                    boolean r5 = androidx.compose.ui.input.pointer.PointerEventKt.changedToDown(r5)
                    if (r5 == 0) goto L62
                    java.lang.String r2 = r8.$label
                    java.lang.String r5 = "interceptInputDuringAnimation: "
                    r6 = 8
                    java.lang.String r7 = "QuickSettings"
                    com.oplusos.systemui.common.util.LogUtil.i$default(r7, r2, r5, r3, r6)
                    java.util.List r9 = r9.getChanges()
                    java.lang.Iterable r9 = (java.lang.Iterable) r9
                    java.util.Iterator r9 = r9.iterator()
                L89:
                    boolean r2 = r9.hasNext()
                    if (r2 == 0) goto L1d
                    java.lang.Object r2 = r9.next()
                    androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
                    r2.consume()
                    goto L89
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.ui.composable.ModifierExKt$interceptInputDuringAnimation$1$1.AnonymousClass1.C08831.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PointerInputScope pointerInputScope, String str, State state, Continuation continuation) {
            super(2, continuation);
            this.$this_pointerInput = pointerInputScope;
            this.$label = str;
            this.$currentTransition$delegate = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$this_pointerInput, this.$label, this.$currentTransition$delegate, continuation);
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
                C08831 c08831 = new C08831(this.$label, this.$currentTransition$delegate, null);
                this.label = 1;
                if (pointerInputScope.awaitPointerEventScope(c08831, this) == coroutine_suspended) {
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
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass1(pointerInputScope, this.$label, this.$currentTransition$delegate, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
