package com.android.systemui.screencapture.record.smallscreen.domain.interactor;

import com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel;
import com.android.systemui.screencapture.record.smallscreen.shared.model.SmallScreenRecordTargetsModel;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class RecordDetailsTargetInteractor$model$1 extends SuspendLambda implements Function3 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        RecordDetailsTargetInteractor$model$1 recordDetailsTargetInteractor$model$1 = new RecordDetailsTargetInteractor$model$1(3, (Continuation) obj3);
        recordDetailsTargetInteractor$model$1.L$0 = (List) obj;
        recordDetailsTargetInteractor$model$1.I$0 = iIntValue;
        return recordDetailsTargetInteractor$model$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        List list = (List) this.L$0;
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Integer numBoxInt = Boxing.boxInt(RangesKt___RangesKt.coerceIn(i, (ClosedRange) CollectionsKt__CollectionsKt.getIndices(list)));
        Integer num = ((RecordDetailsTargetModel) list.get(numBoxInt.intValue())).isSelectable() ? numBoxInt : null;
        if (num == null) {
            Iterator it = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    iIntValue = -1;
                    break;
                }
                if (((RecordDetailsTargetModel) it.next()) instanceof RecordDetailsTargetModel.EntireScreen) {
                    iIntValue = i2;
                    break;
                }
                i2++;
            }
        } else {
            iIntValue = num.intValue();
        }
        return new SmallScreenRecordTargetsModel(list, iIntValue);
    }
}
