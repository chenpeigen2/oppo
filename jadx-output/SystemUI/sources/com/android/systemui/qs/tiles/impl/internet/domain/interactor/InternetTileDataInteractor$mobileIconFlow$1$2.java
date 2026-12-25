package com.android.systemui.qs.tiles.impl.internet.domain.interactor;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileIconModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class InternetTileDataInteractor$mobileIconFlow$1$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ InternetTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternetTileDataInteractor$mobileIconFlow$1$2(InternetTileDataInteractor internetTileDataInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = internetTileDataInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        InternetTileDataInteractor$mobileIconFlow$1$2 internetTileDataInteractor$mobileIconFlow$1$2 = new InternetTileDataInteractor$mobileIconFlow$1$2(this.this$0, continuation);
        internetTileDataInteractor$mobileIconFlow$1$2.L$0 = obj;
        return internetTileDataInteractor$mobileIconFlow$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InternetTileDataInteractor$mobileIconFlow$1$2) create((Triple) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Triple triple = (Triple) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        NetworkNameModel networkNameModel = (NetworkNameModel) triple.component1();
        SignalIconModel signalIconModel = (SignalIconModel) triple.component2();
        CharSequence charSequence = (CharSequence) triple.component3();
        if (signalIconModel instanceof SignalIconModel.CellularTypeIconModel) {
            CharSequence charSequenceAccess$mobileDataContentConcat = InternetTileDataInteractor.access$mobileDataContentConcat(this.this$0, networkNameModel.getName(), charSequence);
            return new InternetTileModel.Active(charSequenceAccess$mobileDataContentConcat, null, new InternetTileIconModel.SignalLevel(signalIconModel.getLevel()), new ContentDescription.Loaded(charSequenceAccess$mobileDataContentConcat.toString()), new ContentDescription.Loaded(this.this$0.internetLabel), 2);
        }
        if (!(signalIconModel instanceof SignalIconModel.Satellite)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        SignalIconModel.Satellite satellite = (SignalIconModel.Satellite) signalIconModel;
        String strLoadContentDescription = ContentDescription.Companion.loadContentDescription(satellite.getIcon().getContentDescription(), this.this$0.context);
        return new InternetTileModel.Active(strLoadContentDescription, null, new InternetTileIconModel.Satellite(satellite.getIcon()), new ContentDescription.Loaded(strLoadContentDescription), new ContentDescription.Loaded(this.this$0.internetLabel), 2);
    }
}
