package com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import com.android.systemui.statusbar.pipeline.wifi.shared.WifiConstants;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class WifiViewModel$wifiIcon$1 extends SuspendLambda implements Function6 {
    final /* synthetic */ ConnectivityConstants $connectivityConstants;
    final /* synthetic */ WifiConstants $wifiConstants;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;
    final /* synthetic */ WifiViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiViewModel$wifiIcon$1(WifiViewModel wifiViewModel, WifiConstants wifiConstants, ConnectivityConstants connectivityConstants, Continuation continuation) {
        super(6, continuation);
        this.this$0 = wifiViewModel;
        this.$wifiConstants = wifiConstants;
        this.$connectivityConstants = connectivityConstants;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        ((Boolean) obj5).booleanValue();
        WifiViewModel$wifiIcon$1 wifiViewModel$wifiIcon$1 = new WifiViewModel$wifiIcon$1(this.this$0, this.$wifiConstants, this.$connectivityConstants, (Continuation) obj6);
        wifiViewModel$wifiIcon$1.Z$0 = zBooleanValue;
        wifiViewModel$wifiIcon$1.Z$1 = zBooleanValue2;
        wifiViewModel$wifiIcon$1.Z$2 = zBooleanValue3;
        wifiViewModel$wifiIcon$1.L$0 = (WifiNetworkModel) obj4;
        return wifiViewModel$wifiIcon$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
    
        if (com.oplusos.systemui.common.feature.FeatureOption.isTablet() == false) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            boolean r0 = r9.Z$0
            boolean r1 = r9.Z$1
            boolean r2 = r9.Z$2
            java.lang.Object r3 = r9.L$0
            com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel r3 = (com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel) r3
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r9.label
            r5 = 0
            if (r4 != 0) goto La4
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = 8
            java.lang.String r4 = "WifiViewModel"
            java.lang.String r6 = "Statusbar"
            if (r0 == 0) goto L8c
            if (r2 != 0) goto L8c
            boolean r7 = r3 instanceof com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel.CarrierMerged
            if (r7 == 0) goto L24
            goto L8c
        L24:
            com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon$Companion r0 = com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon.Companion
            com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModel r2 = r9.this$0
            android.content.Context r2 = com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModel.access$getContext$p(r2)
            r7 = 0
            com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon r0 = r0.fromModel(r3, r2, r7)
            com.android.systemui.statusbar.OplusStatusBarDependencyInstance r2 = com.android.systemui.statusbar.OplusStatusBarDependencyInstance.INSTANCE
            com.android.systemui.statusbar.OplusStatusBarDependencyEx r2 = r2.getOplusStatusBarDependencyEx()
            com.android.systemui.statusbar.pipeline.OplusWifiSignalEx r2 = r2.getOplusWifiSignalEx()
            boolean r2 = r2.isShowWifiIndicatorWhenEnabled()
            com.android.systemui.statusbar.pipeline.wifi.shared.WifiConstants r3 = r9.$wifiConstants
            boolean r3 = r3.getAlwaysShowIconIfEnabled()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "wifiIcon icon:"
            r7.<init>(r8)
            r7.append(r0)
            java.lang.String r8 = " isDefault:"
            r7.append(r8)
            r7.append(r1)
            java.lang.String r8 = " alwaysShowIconIfEnabled:"
            r7.append(r8)
            java.lang.String r8 = " isShowWifiIndicatorWhenEnabled:"
            java.lang.String r3 = com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r7, r3, r8, r2)
            com.oplusos.systemui.common.util.LogUtil.i$default(r6, r4, r3, r5, r10)
            if (r1 == 0) goto L69
            goto L8b
        L69:
            com.android.systemui.statusbar.pipeline.wifi.shared.WifiConstants r10 = r9.$wifiConstants
            boolean r10 = r10.getAlwaysShowIconIfEnabled()
            if (r10 != 0) goto L8b
            if (r2 == 0) goto L74
            goto L8b
        L74:
            com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants r9 = r9.$connectivityConstants
            boolean r9 = r9.getHasDataCapabilities()
            if (r9 != 0) goto L88
            com.oplusos.systemui.common.feature.FeatureOption r9 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r9.getClass()
            boolean r9 = com.oplusos.systemui.common.feature.FeatureOption.isTablet()
            if (r9 != 0) goto L88
            goto L8b
        L88:
            com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon$Hidden r9 = com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon.Hidden.INSTANCE
            return r9
        L8b:
            return r0
        L8c:
            java.lang.String r9 = " isForceHidden:"
            java.lang.String r1 = " wifiNetwork:"
            java.lang.String r7 = "wifiIcon isEnabled:"
            java.lang.StringBuilder r9 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r7, r9, r1, r0, r2)
            r9.append(r3)
            java.lang.String r9 = r9.toString()
            com.oplusos.systemui.common.util.LogUtil.i$default(r6, r4, r9, r5, r10)
            com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon$Hidden r9 = com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon.Hidden.INSTANCE
            return r9
        La4:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModel$wifiIcon$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
