package com.android.systemui.statusbar.chips.ui.viewmodel;

import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class OngoingActivityChipsViewModel$incomingChipBundle$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;
    final /* synthetic */ OngoingActivityChipsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OngoingActivityChipsViewModel$incomingChipBundle$1(OngoingActivityChipsViewModel ongoingActivityChipsViewModel, Continuation continuation) {
        super(5, continuation);
        this.this$0 = ongoingActivityChipsViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        OngoingActivityChipsViewModel$incomingChipBundle$1 ongoingActivityChipsViewModel$incomingChipBundle$1 = new OngoingActivityChipsViewModel$incomingChipBundle$1(this.this$0, (Continuation) obj5);
        ongoingActivityChipsViewModel$incomingChipBundle$1.L$0 = (OngoingActivityChipModel) obj;
        ongoingActivityChipsViewModel$incomingChipBundle$1.L$1 = (OngoingActivityChipModel) obj2;
        ongoingActivityChipsViewModel$incomingChipBundle$1.L$2 = (OngoingActivityChipModel) obj3;
        ongoingActivityChipsViewModel$incomingChipBundle$1.L$3 = (List) obj4;
        return ongoingActivityChipsViewModel$incomingChipBundle$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OngoingActivityChipModel ongoingActivityChipModel = (OngoingActivityChipModel) this.L$0;
        OngoingActivityChipModel ongoingActivityChipModel2 = (OngoingActivityChipModel) this.L$1;
        OngoingActivityChipModel ongoingActivityChipModel3 = (OngoingActivityChipModel) this.L$2;
        List list = (List) this.L$3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        OngoingActivityChipsViewModel.access$logChips(this.this$0, new OngoingActivityChipModel.Inactive(3), ongoingActivityChipModel, ongoingActivityChipModel2, ongoingActivityChipModel3, list);
        return new OngoingActivityChipsViewModel.ChipBundle(ongoingActivityChipModel, ongoingActivityChipModel2, ongoingActivityChipModel3, list, 1);
    }
}
