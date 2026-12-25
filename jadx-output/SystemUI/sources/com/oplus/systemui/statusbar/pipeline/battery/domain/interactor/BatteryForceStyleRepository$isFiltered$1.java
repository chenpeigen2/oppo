package com.oplus.systemui.statusbar.pipeline.battery.domain.interactor;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class BatteryForceStyleRepository$isFiltered$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        BatteryForceStyleRepository$isFiltered$1 batteryForceStyleRepository$isFiltered$1 = new BatteryForceStyleRepository$isFiltered$1(3, (Continuation) obj3);
        batteryForceStyleRepository$isFiltered$1.Z$0 = zBooleanValue;
        batteryForceStyleRepository$isFiltered$1.Z$1 = zBooleanValue2;
        return batteryForceStyleRepository$isFiltered$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            StringBuilder sb = new StringBuilder("BatteryForceStyleRepository-->");
            sb.append("isPanelExpanded: " + z2 + ", isKeyguardShowing: " + z);
            Log.d("SystemUi--Statusbar", sb.toString());
        }
        return Boxing.boxBoolean(z || z2);
    }
}
