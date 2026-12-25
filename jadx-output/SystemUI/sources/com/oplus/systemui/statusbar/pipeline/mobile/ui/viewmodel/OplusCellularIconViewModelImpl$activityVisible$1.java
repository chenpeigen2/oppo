package com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusCellularIconViewModelImpl$activityVisible$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ OplusCellularIconViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusCellularIconViewModelImpl$activityVisible$1(OplusCellularIconViewModelImpl oplusCellularIconViewModelImpl, Continuation continuation) {
        super(4, continuation);
        this.this$0 = oplusCellularIconViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        OplusCellularIconViewModelImpl$activityVisible$1 oplusCellularIconViewModelImpl$activityVisible$1 = new OplusCellularIconViewModelImpl$activityVisible$1(this.this$0, (Continuation) obj4);
        oplusCellularIconViewModelImpl$activityVisible$1.Z$0 = zBooleanValue;
        oplusCellularIconViewModelImpl$activityVisible$1.Z$1 = zBooleanValue2;
        oplusCellularIconViewModelImpl$activityVisible$1.L$0 = (WifiIcon) obj3;
        return oplusCellularIconViewModelImpl$activityVisible$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        WifiIcon wifiIcon = (WifiIcon) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean z3 = false;
        boolean z4 = CustomizeFeatureOption.sWlanIconAlwaysOn && OplusCellularIconViewModelImpl.access$isShowWifiIndicatorWhenEnabled(this.this$0) && z2;
        FeatureOption.INSTANCE.getClass();
        boolean z5 = FeatureOption.isExpRegion() && (wifiIcon instanceof WifiIcon.Visible) && !z4;
        OplusCellularIconViewModelImpl oplusCellularIconViewModelImpl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(" isWifiIndicatorWhenEnabled:", "OplusCellularIconViewModel-->", KeyguardLogger$$ExternalSyntheticOutline0.m("mobileActivityResId subId:", oplusCellularIconViewModelImpl.getSubscriptionId(), " dataConnected:", " mobileIsDefault: ", z), z2, z4));
        }
        if (z && ((FeatureOption.isExpRegion() || z2) && !z5)) {
            z3 = true;
        }
        return Boxing.boxBoolean(z3);
    }
}
