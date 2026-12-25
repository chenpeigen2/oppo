package com.android.systemui.communal.posturing.domain.interactor;

import com.android.systemui.communal.posturing.shared.model.PosturedState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class PosturingInteractor$postured$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PosturingInteractor$postured$1 posturingInteractor$postured$1 = new PosturingInteractor$postured$1(3, (Continuation) obj3);
        posturingInteractor$postured$1.L$0 = (PosturedState) obj;
        posturingInteractor$postured$1.L$1 = (PosturedState) obj2;
        return posturingInteractor$postured$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PosturedState posturedState = (PosturedState) this.L$0;
        PosturedState posturedState2 = (PosturedState) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Boolean boolAsBoolean = PosturingInteractorKt.asBoolean(posturedState2);
        return Boxing.boxBoolean((boolAsBoolean == null && (boolAsBoolean = PosturingInteractorKt.asBoolean(posturedState)) == null) ? false : boolAsBoolean.booleanValue());
    }
}
