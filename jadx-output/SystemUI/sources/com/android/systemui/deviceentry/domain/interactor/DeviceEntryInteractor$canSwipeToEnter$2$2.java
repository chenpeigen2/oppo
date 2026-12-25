package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.shared.model.DeviceUnlockSource;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DeviceEntryInteractor$canSwipeToEnter$2$2 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        DeviceEntryInteractor$canSwipeToEnter$2$2 deviceEntryInteractor$canSwipeToEnter$2$2 = new DeviceEntryInteractor$canSwipeToEnter$2$2(5, (Continuation) obj5);
        deviceEntryInteractor$canSwipeToEnter$2$2.Z$0 = zBooleanValue;
        deviceEntryInteractor$canSwipeToEnter$2$2.Z$1 = zBooleanValue2;
        deviceEntryInteractor$canSwipeToEnter$2$2.L$0 = (DeviceUnlockStatus) obj3;
        deviceEntryInteractor$canSwipeToEnter$2$2.Z$2 = zBooleanValue3;
        return deviceEntryInteractor$canSwipeToEnter$2$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DeviceUnlockSource deviceUnlockSource;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        DeviceUnlockStatus deviceUnlockStatus = (DeviceUnlockStatus) this.L$0;
        boolean z3 = this.Z$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((z && z2) || !(!deviceUnlockStatus.isUnlocked || (deviceUnlockSource = deviceUnlockStatus.getDeviceUnlockSource()) == null || deviceUnlockSource.getDismissesLockscreen())) && !z3);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
