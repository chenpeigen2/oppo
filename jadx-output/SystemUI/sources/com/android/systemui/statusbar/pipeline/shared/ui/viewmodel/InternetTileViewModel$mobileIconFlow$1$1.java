package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.SignalIcon;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class InternetTileViewModel$mobileIconFlow$1$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ InternetTileViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternetTileViewModel$mobileIconFlow$1$1(InternetTileViewModel internetTileViewModel, Continuation continuation) {
        super(4, continuation);
        this.this$0 = internetTileViewModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        InternetTileViewModel$mobileIconFlow$1$1 internetTileViewModel$mobileIconFlow$1$1 = new InternetTileViewModel$mobileIconFlow$1$1(this.this$0, (Continuation) obj4);
        internetTileViewModel$mobileIconFlow$1$1.L$0 = (NetworkNameModel) obj;
        internetTileViewModel$mobileIconFlow$1$1.L$1 = (SignalIconModel) obj2;
        internetTileViewModel$mobileIconFlow$1$1.L$2 = (CharSequence) obj3;
        return internetTileViewModel$mobileIconFlow$1$1.invokeSuspend(Unit.INSTANCE);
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
            CharSequence charSequenceAccess$mobileDataContentConcat = InternetTileViewModel.access$mobileDataContentConcat(this.this$0, networkNameModel.getName(), charSequence);
            return new InternetTileModel.Active(charSequenceAccess$mobileDataContentConcat, null, null, new SignalIcon(((SignalIconModel.CellularTypeIconModel) signalIconModel).toSignalDrawableState()), new ContentDescription.Loaded(charSequenceAccess$mobileDataContentConcat.toString()), new ContentDescription.Loaded(this.this$0.internetLabel), 6);
        }
        if (!(signalIconModel instanceof SignalIconModel.Satellite)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        SignalIconModel.Satellite satellite = (SignalIconModel.Satellite) signalIconModel;
        String strLoadContentDescription = ContentDescription.Companion.loadContentDescription(satellite.getIcon().getContentDescription(), this.this$0.context);
        return new InternetTileModel.Active(strLoadContentDescription, null, satellite.getIcon().getResId(), null, new ContentDescription.Loaded(strLoadContentDescription), new ContentDescription.Loaded(this.this$0.internetLabel), 10);
    }
}
