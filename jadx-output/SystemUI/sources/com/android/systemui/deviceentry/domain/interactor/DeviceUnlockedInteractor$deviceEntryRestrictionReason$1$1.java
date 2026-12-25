package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.keyguard.shared.model.AuthenticationFlags;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DeviceUnlockedInteractor$deviceEntryRestrictionReason$1$1 extends SuspendLambda implements Function5 {
    final /* synthetic */ boolean $trustEnabled;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;
    final /* synthetic */ DeviceUnlockedInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceUnlockedInteractor$deviceEntryRestrictionReason$1$1(DeviceUnlockedInteractor deviceUnlockedInteractor, boolean z, Continuation continuation) {
        super(5, continuation);
        this.this$0 = deviceUnlockedInteractor;
        this.$trustEnabled = z;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        DeviceUnlockedInteractor$deviceEntryRestrictionReason$1$1 deviceUnlockedInteractor$deviceEntryRestrictionReason$1$1 = new DeviceUnlockedInteractor$deviceEntryRestrictionReason$1$1(this.this$0, this.$trustEnabled, (Continuation) obj5);
        deviceUnlockedInteractor$deviceEntryRestrictionReason$1$1.L$0 = (AuthenticationFlags) obj;
        deviceUnlockedInteractor$deviceEntryRestrictionReason$1$1.Z$0 = zBooleanValue;
        deviceUnlockedInteractor$deviceEntryRestrictionReason$1$1.Z$1 = zBooleanValue2;
        deviceUnlockedInteractor$deviceEntryRestrictionReason$1$1.Z$2 = zBooleanValue3;
        return deviceUnlockedInteractor$deviceEntryRestrictionReason$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthenticationFlags authenticationFlags = (AuthenticationFlags) this.L$0;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.getDeviceEntryRestrictionReason(authenticationFlags, z, z2, this.$trustEnabled, z3);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
