package com.android.systemui.volume.panel.ui.viewmodel;

import com.android.systemui.util.kotlin.DisposableHandleExtKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelViewModel$special$$inlined$launchAndDispose$default$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ VolumePanelViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumePanelViewModel$special$$inlined$launchAndDispose$default$1(VolumePanelViewModel volumePanelViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = volumePanelViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VolumePanelViewModel$special$$inlined$launchAndDispose$default$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumePanelViewModel$special$$inlined$launchAndDispose$default$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.dumpManager.registerNormalDumpable("VolumePanelViewModel", this.this$0);
            VolumePanelViewModel volumePanelViewModel = this.this$0;
            VolumePanelViewModel$1$1 volumePanelViewModel$1$1 = new VolumePanelViewModel$1$1();
            volumePanelViewModel$1$1.this$0 = volumePanelViewModel;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (DisposableHandleExtKt.awaitCancellationThenDispose(volumePanelViewModel$1$1, this) == coroutine_suspended) {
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
