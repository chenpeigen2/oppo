package com.android.systemui.qs.tiles.impl.cell.domain.interactor;

import com.android.systemui.qs.tiles.impl.cell.domain.model.MobileDataTileModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MobileDataTileDataInteractor$tileData$1$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MobileDataTileDataInteractor$tileData$1$1 mobileDataTileDataInteractor$tileData$1$1 = new MobileDataTileDataInteractor$tileData$1$1(4, (Continuation) obj4);
        mobileDataTileDataInteractor$tileData$1$1.Z$0 = zBooleanValue;
        mobileDataTileDataInteractor$tileData$1$1.L$0 = (CharSequence) obj2;
        mobileDataTileDataInteractor$tileData$1$1.L$1 = (NetworkNameModel) obj3;
        return mobileDataTileDataInteractor$tileData$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CharSequence name = (CharSequence) this.L$0;
        NetworkNameModel networkNameModel = (NetworkNameModel) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (name == null) {
            name = networkNameModel.getName();
        }
        return new MobileDataTileModel(true, z, name);
    }
}
