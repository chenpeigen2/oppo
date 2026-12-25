package com.android.systemui.qs.tiles.impl.wifi.domain.interactor;

import android.content.Context;
import android.os.UserHandle;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.AirplaneModeRepository;
import com.android.systemui.statusbar.pipeline.shared.ui.model.WifiToggleState;
import com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon;
import com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiTileIconModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.text.StringsKt___StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WifiTileDataInteractor implements QSTileDataInteractor {
    private static final Companion Companion = new Companion();
    private final Context context;
    private final Flow notConnectedDescriptionFlow;
    private final WifiInteractor wifiInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String removeDoubleQuotes(String str) {
            Character chLastOrNull;
            if (str == null) {
                return null;
            }
            Character chFirstOrNull = StringsKt___StringsKt.firstOrNull(str);
            return (chFirstOrNull != null && chFirstOrNull.charValue() == '\"' && (chLastOrNull = StringsKt___StringsKt.lastOrNull(str)) != null && chLastOrNull.charValue() == '\"') ? LayoutNode$$ExternalSyntheticOutline0.m(1, 1, str) : str;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.wifi.domain.interactor.WifiTileDataInteractor$tileData$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function5 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(5, continuation);
        }

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = WifiTileDataInteractor.this.new AnonymousClass1((Continuation) obj5);
            anonymousClass1.L$0 = (WifiToggleState) obj;
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.L$1 = (WifiNetworkModel) obj3;
            anonymousClass1.L$2 = (CharSequence) obj4;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WifiToggleState wifiToggleState = (WifiToggleState) this.L$0;
            boolean z = this.Z$0;
            WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) this.L$1;
            CharSequence charSequence = (CharSequence) this.L$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (wifiToggleState == WifiToggleState.Pausing) {
                return new WifiTileModel.Inactive(new WifiTileIconModel(R.drawable.vd_wifi), charSequence);
            }
            if (wifiToggleState == WifiToggleState.Scanning) {
                return new WifiTileModel.Active(new WifiTileIconModel(R.drawable.ic_wifi_connecting), WifiTileDataInteractor.this.context.getString(R.string.quick_settings_scanning_for_wifi));
            }
            if (!z) {
                return new WifiTileModel.Inactive(new WifiTileIconModel(R.drawable.ic_wifi_off), null);
            }
            WifiIcon wifiIconFromModel = WifiIcon.Companion.fromModel(wifiNetworkModel, WifiTileDataInteractor.this.context, true);
            if (!(wifiNetworkModel instanceof WifiNetworkModel.Active) || !(wifiIconFromModel instanceof WifiIcon.Visible)) {
                return new WifiTileModel.Inactive(new WifiTileIconModel(R.drawable.vd_wifi), charSequence);
            }
            return new WifiTileModel.Active(new WifiTileIconModel(((WifiIcon.Visible) wifiIconFromModel).getIcon().getResId().intValue()), WifiTileDataInteractor.Companion.removeDoubleQuotes(((WifiNetworkModel.Active) wifiNetworkModel).getSsid()));
        }
    }

    public WifiTileDataInteractor(Context context, AirplaneModeRepository airplaneModeRepository, WifiInteractor wifiInteractor) {
        this.context = context;
        this.wifiInteractor = wifiInteractor;
        this.notConnectedDescriptionFlow = FlowKt.combine(wifiInteractor.getAreNetworksAvailable(), airplaneModeRepository.isAirplaneMode(), new WifiTileDataInteractor$notConnectedDescriptionFlow$1(this, null));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    public final WifiInteractor getWifiInteractor() {
        return this.wifiInteractor;
    }

    public final Flow tileData() {
        return FlowKt.combine(this.wifiInteractor.getWifiToggleState(), this.wifiInteractor.isEnabled(), this.wifiInteractor.getWifiNetwork(), this.notConnectedDescriptionFlow, new AnonymousClass1(null));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        return tileData();
    }
}
