package com.android.systemui.keyguard.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class KeyguardRootViewModel$zoomOutFromGlanceableHub$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ KeyguardRootViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardRootViewModel$zoomOutFromGlanceableHub$1(KeyguardRootViewModel keyguardRootViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardRootViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardRootViewModel$zoomOutFromGlanceableHub$1 keyguardRootViewModel$zoomOutFromGlanceableHub$1 = new KeyguardRootViewModel$zoomOutFromGlanceableHub$1(this.this$0, continuation);
        keyguardRootViewModel$zoomOutFromGlanceableHub$1.Z$0 = ((Boolean) obj).booleanValue();
        return keyguardRootViewModel$zoomOutFromGlanceableHub$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((KeyguardRootViewModel$zoomOutFromGlanceableHub$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!z) {
            return FlowKt.flowOf(Boxing.boxFloat(0.0f));
        }
        Flow flowMerge = FlowKt.merge(this.this$0.lockscreenToGlanceableHubTransitionViewModel.getZoomOut(), this.this$0.glanceableHubToLockscreenTransitionViewModel.getZoomOut(), this.this$0.aodToGlanceableHubTransitionViewModel.getZoomOut(), this.this$0.glanceableHubToAodTransitionViewModel.getZoomOut(), this.this$0.toLockscreenEndStateTransitionViewModel.getZoomOut(), this.this$0.toAodEndStateTransitionViewModel.getZoomOut());
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$2 = new KeyguardRootViewModel$special$$inlined$map$2(9);
        keyguardRootViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flowMerge;
        VarHandle.storeStoreFence();
        return keyguardRootViewModel$special$$inlined$map$2;
    }
}
