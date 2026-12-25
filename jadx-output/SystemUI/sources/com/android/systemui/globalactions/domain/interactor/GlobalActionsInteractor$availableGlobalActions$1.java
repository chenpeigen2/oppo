package com.android.systemui.globalactions.domain.interactor;

import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.globalactions.shared.model.GlobalActionType;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class GlobalActionsInteractor$availableGlobalActions$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ GlobalActionsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalActionsInteractor$availableGlobalActions$1(GlobalActionsInteractor globalActionsInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = globalActionsInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        GlobalActionsInteractor$availableGlobalActions$1 globalActionsInteractor$availableGlobalActions$1 = new GlobalActionsInteractor$availableGlobalActions$1(this.this$0, (Continuation) obj3);
        globalActionsInteractor$availableGlobalActions$1.Z$0 = zBooleanValue;
        globalActionsInteractor$availableGlobalActions$1.L$0 = (DeviceUnlockStatus) obj2;
        return globalActionsInteractor$availableGlobalActions$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        DeviceUnlockStatus deviceUnlockStatus = (DeviceUnlockStatus) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        List<GlobalActionType> possibleGlobalActions = this.this$0.repository.getPossibleGlobalActions();
        GlobalActionsInteractor globalActionsInteractor = this.this$0;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : possibleGlobalActions) {
            GlobalActionType globalActionType = (GlobalActionType) obj2;
            boolean z2 = false;
            boolean z3 = !deviceUnlockStatus.isUnlocked && globalActionsInteractor.repository.getLockedDeviceStateBlockList().contains(globalActionType);
            if (!z && globalActionsInteractor.repository.getUnprovisionedDeviceStateBlockList().contains(globalActionType)) {
                z2 = true;
            }
            if (!z3 && !z2) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
