package com.android.systemui.qs.tiles.impl.internet.domain.interactor;

import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class InternetTileDataInteractor$mobileIconFlow$1$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        InternetTileDataInteractor$mobileIconFlow$1$1 internetTileDataInteractor$mobileIconFlow$1$1 = new InternetTileDataInteractor$mobileIconFlow$1$1(4, (Continuation) obj4);
        internetTileDataInteractor$mobileIconFlow$1$1.L$0 = (NetworkNameModel) obj;
        internetTileDataInteractor$mobileIconFlow$1$1.L$1 = (SignalIconModel) obj2;
        internetTileDataInteractor$mobileIconFlow$1$1.L$2 = (CharSequence) obj3;
        return internetTileDataInteractor$mobileIconFlow$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NetworkNameModel networkNameModel = (NetworkNameModel) this.L$0;
        SignalIconModel signalIconModel = (SignalIconModel) this.L$1;
        CharSequence charSequence = (CharSequence) this.L$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new Triple(networkNameModel, signalIconModel, charSequence);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
