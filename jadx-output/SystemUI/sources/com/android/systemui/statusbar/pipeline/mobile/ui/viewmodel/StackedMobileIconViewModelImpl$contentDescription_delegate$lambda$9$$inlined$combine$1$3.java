package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ StackedMobileIconViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3(StackedMobileIconViewModelImpl stackedMobileIconViewModelImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = stackedMobileIconViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3 stackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3 = new StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3(this.this$0, (Continuation) obj3);
        stackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        stackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return stackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MobileContentDescription[] mobileContentDescriptionArr = (MobileContentDescription[]) objArr;
            ArrayList arrayList = new ArrayList(mobileContentDescriptionArr.length);
            int length = mobileContentDescriptionArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                MobileContentDescription mobileContentDescription = mobileContentDescriptionArr[i2];
                arrayList.add(mobileContentDescription != null ? mobileContentDescription.loadContentDescription(this.this$0.context) : null);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
            this.label = 1;
            if (flowCollector.emit(arrayList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
