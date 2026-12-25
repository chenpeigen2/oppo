package com.android.systemui.keyguard.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.keyguard.shared.model.BiometricUnlockMode;
import com.android.systemui.keyguard.shared.model.BiometricUnlockModel;
import com.android.systemui.scene.shared.model.Scenes;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardWakeDirectlyToGoneInteractor$canWakeDirectlyToGone_delegate$lambda$3$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardWakeDirectlyToGoneInteractor$canWakeDirectlyToGone_delegate$lambda$3$$inlined$combine$1$3 keyguardWakeDirectlyToGoneInteractor$canWakeDirectlyToGone_delegate$lambda$3$$inlined$combine$1$3 = new KeyguardWakeDirectlyToGoneInteractor$canWakeDirectlyToGone_delegate$lambda$3$$inlined$combine$1$3(3, (Continuation) obj3);
        keyguardWakeDirectlyToGoneInteractor$canWakeDirectlyToGone_delegate$lambda$3$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        keyguardWakeDirectlyToGoneInteractor$canWakeDirectlyToGone_delegate$lambda$3$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return keyguardWakeDirectlyToGoneInteractor$canWakeDirectlyToGone_delegate$lambda$3$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = false;
            boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
            boolean zBooleanValue2 = ((Boolean) objArr[1]).booleanValue();
            BiometricUnlockModel biometricUnlockModel = (BiometricUnlockModel) objArr[2];
            boolean zBooleanValue3 = ((Boolean) objArr[3]).booleanValue();
            DeviceUnlockStatus deviceUnlockStatus = (DeviceUnlockStatus) objArr[4];
            SceneKey sceneKey = (SceneKey) objArr[5];
            boolean zBooleanValue4 = ((Boolean) objArr[6]).booleanValue();
            boolean zIsWakeAndDismiss = BiometricUnlockMode.Companion.isWakeAndDismiss(biometricUnlockModel.getMode());
            boolean z2 = Intrinsics.areEqual(sceneKey, Scenes.Dream) && deviceUnlockStatus.isUnlocked;
            if (deviceUnlockStatus.isUnlocked && (!zBooleanValue4 || !zBooleanValue || zBooleanValue2 || zIsWakeAndDismiss || zBooleanValue3 || z2)) {
                z = true;
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(z);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
            this.label = 1;
            if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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
