package com.android.systemui.qs.tiles.impl.cell.domain.interactor;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MobileDataTileDataInteractor$mobileDescriptionFlow$1$1$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ MobileDataTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileDataTileDataInteractor$mobileDescriptionFlow$1$1$1(MobileDataTileDataInteractor mobileDataTileDataInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = mobileDataTileDataInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        MobileDataTileDataInteractor$mobileDescriptionFlow$1$1$1 mobileDataTileDataInteractor$mobileDescriptionFlow$1$1$1 = new MobileDataTileDataInteractor$mobileDescriptionFlow$1$1$1(this.this$0, (Continuation) obj4);
        mobileDataTileDataInteractor$mobileDescriptionFlow$1$1$1.L$0 = (NetworkNameModel) obj;
        mobileDataTileDataInteractor$mobileDescriptionFlow$1$1$1.L$1 = (SignalIconModel) obj2;
        mobileDataTileDataInteractor$mobileDescriptionFlow$1$1$1.L$2 = (CharSequence) obj3;
        return mobileDataTileDataInteractor$mobileDescriptionFlow$1$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NetworkNameModel networkNameModel = (NetworkNameModel) this.L$0;
        SignalIconModel signalIconModel = (SignalIconModel) this.L$1;
        CharSequence charSequence = (CharSequence) this.L$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (signalIconModel instanceof SignalIconModel.CellularTypeIconModel) {
            return MobileDataTileDataInteractor.access$mobileDataContentConcat(this.this$0, networkNameModel.getName(), charSequence);
        }
        if (!(signalIconModel instanceof SignalIconModel.Satellite)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        ContentDescription contentDescription = ((SignalIconModel.Satellite) signalIconModel).getIcon().getContentDescription();
        if (contentDescription != null) {
            return ContentDescription.Companion.loadContentDescription(contentDescription, this.this$0.context);
        }
        return null;
    }
}
