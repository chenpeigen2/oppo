package com.android.app.displaylib;

import com.android.app.displaylib.DisplayEvent;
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
final class DisplayRepositoryImpl$enabledDisplayIds$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DisplayRepositoryImpl$enabledDisplayIds$1 displayRepositoryImpl$enabledDisplayIds$1 = new DisplayRepositoryImpl$enabledDisplayIds$1(3, (Continuation) obj3);
        displayRepositoryImpl$enabledDisplayIds$1.L$0 = (Set) obj;
        displayRepositoryImpl$enabledDisplayIds$1.L$1 = (DisplayEvent) obj2;
        return displayRepositoryImpl$enabledDisplayIds$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set set = (Set) this.L$0;
        DisplayEvent displayEvent = (DisplayEvent) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int displayId = displayEvent.getDisplayId();
        if (displayEvent instanceof DisplayEvent.Removed) {
            return SetsKt___SetsKt.minus((Set<? extends Integer>) set, Boxing.boxInt(displayId));
        }
        if ((displayEvent instanceof DisplayEvent.Added) || (displayEvent instanceof DisplayEvent.Changed)) {
            return SetsKt___SetsKt.plus((Set<? extends Integer>) set, Boxing.boxInt(displayId));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
