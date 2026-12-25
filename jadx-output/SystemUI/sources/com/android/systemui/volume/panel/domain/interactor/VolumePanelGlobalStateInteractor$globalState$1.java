package com.android.systemui.volume.panel.domain.interactor;

import com.android.systemui.volume.panel.shared.model.VolumePanelGlobalState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class VolumePanelGlobalStateInteractor$globalState$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VolumePanelGlobalStateInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumePanelGlobalStateInteractor$globalState$1(VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = volumePanelGlobalStateInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumePanelGlobalStateInteractor$globalState$1 volumePanelGlobalStateInteractor$globalState$1 = new VolumePanelGlobalStateInteractor$globalState$1(this.this$0, continuation);
        volumePanelGlobalStateInteractor$globalState$1.L$0 = obj;
        return volumePanelGlobalStateInteractor$globalState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumePanelGlobalStateInteractor$globalState$1) create((VolumePanelGlobalState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VolumePanelGlobalState volumePanelGlobalState = (VolumePanelGlobalState) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return volumePanelGlobalState;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (volumePanelGlobalState.isVisible) {
            VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor = this.this$0;
            this.L$0 = volumePanelGlobalState;
            this.label = 1;
            if (VolumePanelGlobalStateInteractor.access$awaitKeyguard(volumePanelGlobalStateInteractor, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return volumePanelGlobalState;
    }
}
