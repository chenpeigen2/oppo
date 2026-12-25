package com.oplus.systemui.statusbar.pipeline.battery.domain.interactor;

import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.pipeline.battery.data.model.ChargeStateModel;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class StatBatteryIconInteractorImpl$chargeState$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StatBatteryIconInteractorImpl$chargeState$1 statBatteryIconInteractorImpl$chargeState$1 = new StatBatteryIconInteractorImpl$chargeState$1(3, (Continuation) obj3);
        statBatteryIconInteractorImpl$chargeState$1.L$0 = (ChargeStateModel) obj;
        statBatteryIconInteractorImpl$chargeState$1.Z$0 = zBooleanValue;
        return statBatteryIconInteractorImpl$chargeState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChargeStateModel chargeStateModel = (ChargeStateModel) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("wirelessChargingReverse:", " reverseChargeEnabled:", "StatBatteryIconInteractorImpl-->", chargeStateModel.getWirelessChargingReverse(), z));
        }
        return chargeStateModel.copy(chargeStateModel.charging, chargeStateModel.pluggedInWireless, chargeStateModel.superVoocCharging, chargeStateModel.wirelessVoocCharging, chargeStateModel.heatStateActive, chargeStateModel.getWirelessChargingReverse() && z, chargeStateModel.chargerWattage, chargeStateModel.voocSpecialColorShow);
    }
}
