package com.android.systemui.display.ui.viewmodel;

import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ConnectingDisplayViewModel$enableForMirroring$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ConnectedDisplayInteractor.PendingDisplay $this_enableForMirroring;
    int label;
    final /* synthetic */ ConnectingDisplayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectingDisplayViewModel$enableForMirroring$2(ConnectingDisplayViewModel connectingDisplayViewModel, ConnectedDisplayInteractor.PendingDisplay pendingDisplay, Continuation continuation) {
        super(2, continuation);
        this.this$0 = connectingDisplayViewModel;
        this.$this_enableForMirroring = pendingDisplay;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ConnectingDisplayViewModel$enableForMirroring$2(this.this$0, this.$this_enableForMirroring, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConnectingDisplayViewModel$enableForMirroring$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ConnectingDisplayViewModel connectingDisplayViewModel = this.this$0;
            ConnectedDisplayInteractor.PendingDisplay pendingDisplay = this.$this_enableForMirroring;
            this.label = 1;
            if (ConnectingDisplayViewModel.access$applyConnectionChoice(connectingDisplayViewModel, pendingDisplay, true, this) == coroutine_suspended) {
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
