package com.android.systemui.statusbar.ui.viewmodel;

import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.pipeline.shared.ui.model.SystemInfoCombinedVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class KeyguardStatusBarViewModel$systemInfoCombinedVis$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        KeyguardStatusBarViewModel$systemInfoCombinedVis$2 keyguardStatusBarViewModel$systemInfoCombinedVis$2 = new KeyguardStatusBarViewModel$systemInfoCombinedVis$2(3, (Continuation) obj3);
        keyguardStatusBarViewModel$systemInfoCombinedVis$2.Z$0 = zBooleanValue;
        keyguardStatusBarViewModel$systemInfoCombinedVis$2.L$0 = (SystemEventAnimationState) obj2;
        return keyguardStatusBarViewModel$systemInfoCombinedVis$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        SystemEventAnimationState systemEventAnimationState = (SystemEventAnimationState) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new SystemInfoCombinedVisibilityModel(new VisibilityModel(z ? 0 : 4, systemEventAnimationState == SystemEventAnimationState.Idle), systemEventAnimationState);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
