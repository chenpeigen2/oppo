package com.android.app.displaylib;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DisplayRepositoryImpl$mapElementsLazily$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Function1 $createValue;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRepositoryImpl$mapElementsLazily$1(Function1 function1, Continuation continuation) {
        super(3, continuation);
        this.$createValue = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DisplayRepositoryImpl$mapElementsLazily$1 displayRepositoryImpl$mapElementsLazily$1 = new DisplayRepositoryImpl$mapElementsLazily$1(this.$createValue, (Continuation) obj3);
        displayRepositoryImpl$mapElementsLazily$1.L$0 = (DisplayRepositoryImpl$mapElementsLazily$State) obj;
        displayRepositoryImpl$mapElementsLazily$1.L$1 = (Set) obj2;
        return displayRepositoryImpl$mapElementsLazily$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DisplayRepositoryImpl$mapElementsLazily$State displayRepositoryImpl$mapElementsLazily$State = (DisplayRepositoryImpl$mapElementsLazily$State) this.L$0;
        Set set = (Set) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (Intrinsics.areEqual(set, displayRepositoryImpl$mapElementsLazily$State.getPreviousSet())) {
            return displayRepositoryImpl$mapElementsLazily$State;
        }
        Set setMinus = SetsKt___SetsKt.minus((Set) displayRepositoryImpl$mapElementsLazily$State.getPreviousSet(), (Iterable) set);
        Set setMinus2 = SetsKt___SetsKt.minus(set, (Iterable) displayRepositoryImpl$mapElementsLazily$State.getPreviousSet());
        Map mutableMap = MapsKt__MapsKt.toMutableMap(displayRepositoryImpl$mapElementsLazily$State.getValueMap());
        Function1 function1 = this.$createValue;
        for (Object obj2 : setMinus2) {
            Object objInvoke = function1.invoke(obj2);
            if (objInvoke != null) {
                mutableMap.put(obj2, objInvoke);
            }
        }
        Iterator it = setMinus.iterator();
        while (it.hasNext()) {
            mutableMap.remove(it.next());
        }
        return new DisplayRepositoryImpl$mapElementsLazily$State(set, mutableMap, CollectionsKt___CollectionsKt.toSet(mutableMap.values()));
    }
}
