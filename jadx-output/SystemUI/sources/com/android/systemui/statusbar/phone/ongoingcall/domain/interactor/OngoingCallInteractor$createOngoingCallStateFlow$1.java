package com.android.systemui.statusbar.phone.ongoingcall.domain.interactor;

import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class OngoingCallInteractor$createOngoingCallStateFlow$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OngoingCallInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OngoingCallInteractor$createOngoingCallStateFlow$1(OngoingCallInteractor ongoingCallInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = ongoingCallInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        OngoingCallInteractor$createOngoingCallStateFlow$1 ongoingCallInteractor$createOngoingCallStateFlow$1 = new OngoingCallInteractor$createOngoingCallStateFlow$1(this.this$0, (Continuation) obj3);
        ongoingCallInteractor$createOngoingCallStateFlow$1.L$0 = (ActiveNotificationModel) obj;
        ongoingCallInteractor$createOngoingCallStateFlow$1.Z$0 = zBooleanValue;
        return ongoingCallInteractor$createOngoingCallStateFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActiveNotificationModel activeNotificationModel = (ActiveNotificationModel) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return OngoingCallInteractor.access$deriveOngoingCallState(this.this$0, activeNotificationModel, z);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
