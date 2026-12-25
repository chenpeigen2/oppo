package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.KairosCoroutineScope;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BuildScopeImpl$buildEvents$inputNode$1$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $builder;
    final /* synthetic */ Ref$ObjectRef<Pair<Events, Object>> $emitterAndScope;
    final /* synthetic */ CoalescingMutableEvents $stopEmitter;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildScopeImpl$buildEvents$inputNode$1$2$1$1(Function2 function2, Ref$ObjectRef ref$ObjectRef, CoalescingMutableEvents coalescingMutableEvents, Continuation continuation) {
        super(2, continuation);
        this.$builder = function2;
        this.$emitterAndScope = ref$ObjectRef;
        this.$stopEmitter = coalescingMutableEvents;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BuildScopeImpl$buildEvents$inputNode$1$2$1$1(this.$builder, this.$emitterAndScope, this.$stopEmitter, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BuildScopeImpl$buildEvents$inputNode$1$2$1$1) create((KairosCoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2 function2 = this.$builder;
            Pair<Events, Object> pair = this.$emitterAndScope.element;
            Object second = (pair == null ? null : pair).getSecond();
            this.label = 1;
            if (function2.invoke(second, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        CoalescingMutableEvents coalescingMutableEvents = this.$stopEmitter;
        Unit unit = Unit.INSTANCE;
        coalescingMutableEvents.emit(unit);
        return unit;
    }
}
