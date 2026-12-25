package com.android.systemui.display.data.repository;

import com.android.systemui.display.data.repository.DisplaysWithDecorationsRepositoryImpl;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DisplaysWithDecorationsRepositoryImpl$displayIdsWithSystemDecorations$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DisplaysWithDecorationsRepositoryImpl$displayIdsWithSystemDecorations$2 displaysWithDecorationsRepositoryImpl$displayIdsWithSystemDecorations$2 = new DisplaysWithDecorationsRepositoryImpl$displayIdsWithSystemDecorations$2(3, (Continuation) obj3);
        displaysWithDecorationsRepositoryImpl$displayIdsWithSystemDecorations$2.L$0 = (Set) obj;
        displaysWithDecorationsRepositoryImpl$displayIdsWithSystemDecorations$2.L$1 = (DisplaysWithDecorationsRepositoryImpl.Event) obj2;
        return displaysWithDecorationsRepositoryImpl$displayIdsWithSystemDecorations$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set set = (Set) this.L$0;
        DisplaysWithDecorationsRepositoryImpl.Event event = (DisplaysWithDecorationsRepositoryImpl.Event) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (event instanceof DisplaysWithDecorationsRepositoryImpl.Event.Add) {
            return SetsKt___SetsKt.plus((Set<? extends Integer>) set, Boxing.boxInt(event.getDisplayId()));
        }
        if (event instanceof DisplaysWithDecorationsRepositoryImpl.Event.Remove) {
            return SetsKt___SetsKt.minus((Set<? extends Integer>) set, Boxing.boxInt(event.getDisplayId()));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
