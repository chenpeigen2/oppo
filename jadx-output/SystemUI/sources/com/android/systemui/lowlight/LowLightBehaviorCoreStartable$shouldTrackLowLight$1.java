package com.android.systemui.lowlight;

import android.os.UserHandle;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class LowLightBehaviorCoreStartable$shouldTrackLowLight$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ LowLightBehaviorCoreStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LowLightBehaviorCoreStartable$shouldTrackLowLight$1(LowLightBehaviorCoreStartable lowLightBehaviorCoreStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lowLightBehaviorCoreStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LowLightBehaviorCoreStartable$shouldTrackLowLight$1 lowLightBehaviorCoreStartable$shouldTrackLowLight$1 = new LowLightBehaviorCoreStartable$shouldTrackLowLight$1(this.this$0, continuation);
        lowLightBehaviorCoreStartable$shouldTrackLowLight$1.Z$0 = ((Boolean) obj).booleanValue();
        return lowLightBehaviorCoreStartable$shouldTrackLowLight$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((LowLightBehaviorCoreStartable$shouldTrackLowLight$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        if (z) {
            return BooleanFlowOperators.anyOf(this.this$0.isLowLight, this.this$0.lowLightSettingsInteractor.getAllowLowLightBehaviorWhenLocked() ? BooleanFlowOperators.not(this.this$0.userLockedInteractor.isUserUnlocked(UserHandle.CURRENT)) : FlowKt.flowOf(Boxing.boxBoolean(false)));
        }
        return FlowKt.flowOf(Boxing.boxBoolean(false));
    }
}
