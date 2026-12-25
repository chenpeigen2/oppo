package com.android.systemui.display.domain.interactor;

import com.android.app.displaylib.DisplayRepository;
import com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class ConnectedDisplayInteractorImpl$pendingDisplay$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ConnectedDisplayInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectedDisplayInteractorImpl$pendingDisplay$1(ConnectedDisplayInteractorImpl connectedDisplayInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = connectedDisplayInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ConnectedDisplayInteractorImpl$pendingDisplay$1 connectedDisplayInteractorImpl$pendingDisplay$1 = new ConnectedDisplayInteractorImpl$pendingDisplay$1(this.this$0, (Continuation) obj3);
        connectedDisplayInteractorImpl$pendingDisplay$1.L$0 = (DisplayRepository.PendingDisplay) obj;
        connectedDisplayInteractorImpl$pendingDisplay$1.Z$0 = zBooleanValue;
        return connectedDisplayInteractorImpl$pendingDisplay$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DisplayRepository.PendingDisplay pendingDisplay = (DisplayRepository.PendingDisplay) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (pendingDisplay == null || z) {
            return null;
        }
        this.this$0.getClass();
        ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1 connectedDisplayInteractorImpl$toInteractorPendingDisplay$1 = new ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1();
        connectedDisplayInteractorImpl$toInteractorPendingDisplay$1.$this_toInteractorPendingDisplay = pendingDisplay;
        DisplayRepositoryImpl$pendingDisplay$1$1 displayRepositoryImpl$pendingDisplay$1$1 = (DisplayRepositoryImpl$pendingDisplay$1$1) pendingDisplay;
        connectedDisplayInteractorImpl$toInteractorPendingDisplay$1.id = displayRepositoryImpl$pendingDisplay$1$1.getId();
        connectedDisplayInteractorImpl$toInteractorPendingDisplay$1.connectionType = displayRepositoryImpl$pendingDisplay$1$1.getConnectionType();
        VarHandle.storeStoreFence();
        return connectedDisplayInteractorImpl$toInteractorPendingDisplay$1;
    }
}
