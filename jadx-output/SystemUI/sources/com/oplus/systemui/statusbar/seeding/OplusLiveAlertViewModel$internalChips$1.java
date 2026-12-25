package com.oplus.systemui.statusbar.seeding;

import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.oplus.systemui.statusbar.seeding.LiveAlertChipModel;
import com.oplus.systemui.statusbar.seeding.OplusLiveAlertViewModel;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusLiveAlertViewModel$internalChips$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        OplusLiveAlertViewModel$internalChips$1 oplusLiveAlertViewModel$internalChips$1 = new OplusLiveAlertViewModel$internalChips$1(4, (Continuation) obj4);
        oplusLiveAlertViewModel$internalChips$1.L$0 = (OngoingActivityChipModel) obj;
        oplusLiveAlertViewModel$internalChips$1.L$1 = (OngoingActivityChipModel) obj2;
        oplusLiveAlertViewModel$internalChips$1.L$2 = (OngoingActivityChipModel) obj3;
        return oplusLiveAlertViewModel$internalChips$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OngoingActivityChipModel ongoingActivityChipModel = (OngoingActivityChipModel) this.L$0;
        OngoingActivityChipModel ongoingActivityChipModel2 = (OngoingActivityChipModel) this.L$1;
        OngoingActivityChipModel ongoingActivityChipModel3 = (OngoingActivityChipModel) this.L$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LiveAlertChipModel.ScreenRecordChipModel(OplusLiveAlertViewModel.OplusChipType.ScreenRecord, ongoingActivityChipModel));
        arrayList.add(new LiveAlertChipModel.ShareToAppChipModel(OplusLiveAlertViewModel.OplusChipType.ShareToApp, ongoingActivityChipModel2));
        arrayList.add(new LiveAlertChipModel.CastToOtherDeviceChipModel(OplusLiveAlertViewModel.OplusChipType.CastToOtherDevice, ongoingActivityChipModel3));
        return arrayList;
    }
}
