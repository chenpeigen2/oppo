package com.android.systemui.education.domain.interactor;

import com.android.systemui.education.data.model.EduDeviceConnectionTime;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyboardTouchpadEduInteractor$start$1$invokeSuspend$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ KeyboardTouchpadEduInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardTouchpadEduInteractor$start$1$invokeSuspend$$inlined$flatMapLatest$1(KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = keyboardTouchpadEduInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyboardTouchpadEduInteractor$start$1$invokeSuspend$$inlined$flatMapLatest$1 keyboardTouchpadEduInteractor$start$1$invokeSuspend$$inlined$flatMapLatest$1 = new KeyboardTouchpadEduInteractor$start$1$invokeSuspend$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        keyboardTouchpadEduInteractor$start$1$invokeSuspend$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        keyboardTouchpadEduInteractor$start$1$invokeSuspend$$inlined$flatMapLatest$1.L$1 = obj2;
        return keyboardTouchpadEduInteractor$start$1$invokeSuspend$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            EduDeviceConnectionTime eduDeviceConnectionTime = (EduDeviceConnectionTime) obj2;
            ArrayList arrayList = new ArrayList();
            if (eduDeviceConnectionTime.getTouchpadFirstConnectionTime() != null) {
                arrayList.add(this.this$0.contextualEducationInteractor.getBackGestureModelFlow());
                arrayList.add(this.this$0.contextualEducationInteractor.getHomeGestureModelFlow());
                arrayList.add(this.this$0.contextualEducationInteractor.getOverviewGestureModelFlow());
            }
            if (eduDeviceConnectionTime.getKeyboardFirstConnectionTime() != null) {
                arrayList.add(this.this$0.contextualEducationInteractor.getAllAppsGestureModelFlow());
            }
            Flow flowMerge = FlowKt.merge(arrayList);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowMerge, this) == coroutine_suspended) {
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
