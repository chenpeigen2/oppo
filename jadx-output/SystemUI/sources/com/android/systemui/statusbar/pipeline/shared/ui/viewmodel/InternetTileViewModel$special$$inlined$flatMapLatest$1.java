package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.InternetTileViewModel;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class InternetTileViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ InternetTileViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternetTileViewModel$special$$inlined$flatMapLatest$1(InternetTileViewModel internetTileViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = internetTileViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InternetTileViewModel$special$$inlined$flatMapLatest$1 internetTileViewModel$special$$inlined$flatMapLatest$1 = new InternetTileViewModel$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        internetTileViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        internetTileViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return internetTileViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        String str;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String strSubstring = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj2;
            WifiIcon wifiIconFromModel = WifiIcon.Companion.fromModel(wifiNetworkModel, this.this$0.context, true);
            if ((wifiNetworkModel instanceof WifiNetworkModel.Active) && (wifiIconFromModel instanceof WifiIcon.Visible)) {
                InternetTileViewModel.Companion companion = InternetTileViewModel.Companion;
                String ssid = ((WifiNetworkModel.Active) wifiNetworkModel).getSsid();
                companion.getClass();
                if (ssid != null) {
                    int length = ssid.length();
                    if (length > 1 && ssid.charAt(0) == '\"') {
                        int i2 = length - 1;
                        if (ssid.charAt(i2) == '\"') {
                            strSubstring = ssid.substring(1, i2);
                            str = strSubstring;
                            WifiIcon.Visible visible = (WifiIcon.Visible) wifiIconFromModel;
                            flowFlowOf = FlowKt.flowOf(new InternetTileModel.Active(str, null, null, QSTileImpl.ResourceIcon.get(visible.getIcon().getResId().intValue()), visible.getContentDescription(), new ContentDescription.Loaded(CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.this$0.internetLabel, ",", str)), 6));
                        }
                    }
                    str = ssid;
                    WifiIcon.Visible visible2 = (WifiIcon.Visible) wifiIconFromModel;
                    flowFlowOf = FlowKt.flowOf(new InternetTileModel.Active(str, null, null, QSTileImpl.ResourceIcon.get(visible2.getIcon().getResId().intValue()), visible2.getContentDescription(), new ContentDescription.Loaded(CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.this$0.internetLabel, ",", str)), 6));
                } else {
                    str = strSubstring;
                    WifiIcon.Visible visible22 = (WifiIcon.Visible) wifiIconFromModel;
                    flowFlowOf = FlowKt.flowOf(new InternetTileModel.Active(str, null, null, QSTileImpl.ResourceIcon.get(visible22.getIcon().getResId().intValue()), visible22.getContentDescription(), new ContentDescription.Loaded(CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.this$0.internetLabel, ",", str)), 6));
                }
            } else {
                flowFlowOf = this.this$0.notConnectedFlow;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
