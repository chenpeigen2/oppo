package com.oplus.systemui.aod.sensor.backlight;

import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusPanoramicAODLightController$setDelayedBrightness$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ OplusPanoramicAODLightController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusPanoramicAODLightController$setDelayedBrightness$1(OplusPanoramicAODLightController oplusPanoramicAODLightController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusPanoramicAODLightController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusPanoramicAODLightController$setDelayedBrightness$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusPanoramicAODLightController$setDelayedBrightness$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.delaySettingBrightnessJob = 1;
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        OplusPanoramicAODLightController oplusPanoramicAODLightController = this.this$0;
        oplusPanoramicAODLightController.waitDelayFinish = false;
        oplusPanoramicAODLightController.setDozeBrightness(oplusPanoramicAODLightController.getLatestBrightnessEvent());
        OplusPanoramicAODLightController oplusPanoramicAODLightController2 = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("setDelayedBrightness:: event=", oplusPanoramicAODLightController2.getLatestBrightnessEvent().values[0], "OplusAODLightController-->", "SystemUi--Aod");
        }
        this.this$0.delaySettingBrightnessJob = 0;
        return Unit.INSTANCE;
    }
}
