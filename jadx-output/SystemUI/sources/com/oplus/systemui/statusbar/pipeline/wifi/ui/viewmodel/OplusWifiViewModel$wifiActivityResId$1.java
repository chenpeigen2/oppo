package com.oplus.systemui.statusbar.pipeline.wifi.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import com.oplus.systemui.statusbar.pipeline.wifi.data.OplusWifiIconSets;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class OplusWifiViewModel$wifiActivityResId$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        OplusWifiViewModel$wifiActivityResId$1 oplusWifiViewModel$wifiActivityResId$1 = new OplusWifiViewModel$wifiActivityResId$1(4, (Continuation) obj4);
        oplusWifiViewModel$wifiActivityResId$1.Z$0 = zBooleanValue;
        oplusWifiViewModel$wifiActivityResId$1.L$0 = (DataActivityModel) obj2;
        oplusWifiViewModel$wifiActivityResId$1.Z$1 = zBooleanValue2;
        return oplusWifiViewModel$wifiActivityResId$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        DataActivityModel dataActivityModel = (DataActivityModel) this.L$0;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxInt(!z ? 0 : (dataActivityModel.getHasActivityIn() && dataActivityModel.getHasActivityOut()) ? OplusWifiIconSets.INSTANCE.mapWifiSmallIconRes(R.drawable.stat_signal_activity_wifi_inout, z2) : dataActivityModel.getHasActivityIn() ? OplusWifiIconSets.INSTANCE.mapWifiSmallIconRes(R.drawable.stat_signal_activity_wifi_in, z2) : dataActivityModel.getHasActivityOut() ? OplusWifiIconSets.INSTANCE.mapWifiSmallIconRes(R.drawable.stat_signal_activity_wifi_out, z2) : OplusWifiIconSets.INSTANCE.mapWifiSmallIconRes(R.drawable.stat_signal_activity_wifi_none, z2));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
