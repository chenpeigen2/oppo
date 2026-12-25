package com.android.systemui.biometrics.ui.viewmodel;

import com.android.keyguard.logging.DeviceEntryIconLogger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DeviceEntryUdfpsTouchOverlayViewModel$shouldHandleTouches$1 extends SuspendLambda implements Function6 {
    final /* synthetic */ DeviceEntryIconLogger $logger;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    /* synthetic */ boolean Z$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryUdfpsTouchOverlayViewModel$shouldHandleTouches$1(DeviceEntryIconLogger deviceEntryIconLogger, Continuation continuation) {
        super(6, continuation);
        this.$logger = deviceEntryIconLogger;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue5 = ((Boolean) obj5).booleanValue();
        DeviceEntryUdfpsTouchOverlayViewModel$shouldHandleTouches$1 deviceEntryUdfpsTouchOverlayViewModel$shouldHandleTouches$1 = new DeviceEntryUdfpsTouchOverlayViewModel$shouldHandleTouches$1(this.$logger, (Continuation) obj6);
        deviceEntryUdfpsTouchOverlayViewModel$shouldHandleTouches$1.Z$0 = zBooleanValue;
        deviceEntryUdfpsTouchOverlayViewModel$shouldHandleTouches$1.Z$1 = zBooleanValue2;
        deviceEntryUdfpsTouchOverlayViewModel$shouldHandleTouches$1.Z$2 = zBooleanValue3;
        deviceEntryUdfpsTouchOverlayViewModel$shouldHandleTouches$1.Z$3 = zBooleanValue4;
        deviceEntryUdfpsTouchOverlayViewModel$shouldHandleTouches$1.Z$4 = zBooleanValue5;
        return deviceEntryUdfpsTouchOverlayViewModel$shouldHandleTouches$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        boolean z4 = this.Z$3;
        boolean z5 = this.Z$4;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean z6 = (z && !z3) || z2 || z4 || z5;
        this.$logger.logDeviceEntryUdfpsTouchOverlayShouldHandleTouches(z6, z, z5, z2, z3);
        return Boxing.boxBoolean(z6);
    }
}
