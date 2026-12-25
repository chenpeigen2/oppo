package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import android.content.Context;
import android.text.Html;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel;
import com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class InternetTileViewModel {
    public static final Companion Companion = new Companion();
    private static final InternetTileModel.Inactive NOT_CONNECTED_NETWORKS_UNAVAILABLE = new InternetTileModel.Inactive((CharSequence) null, new Text.Resource(R.string.quick_settings_networks_unavailable), Integer.valueOf(R.drawable.ic_qs_no_internet_unavailable), (QSTile.Icon) null, new ContentDescription.Resource(R.string.quick_settings_networks_unavailable), 9);
    private final Flow activeModelProvider;
    private final Context context;
    private final Flow ethernetIconFlow;
    private final String internetLabel;
    private final Flow mobileDataContentName;
    private final Flow mobileIconFlow;
    private final StateFlow notConnectedFlow;
    private final StateFlow tileModel;
    private final Flow wifiIconFlow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final InternetTileModel.Inactive getNOT_CONNECTED_NETWORKS_UNAVAILABLE() {
            return InternetTileViewModel.NOT_CONNECTED_NETWORKS_UNAVAILABLE;
        }
    }

    public InternetTileViewModel(AirplaneModeInteractor airplaneModeInteractor, ConnectivityRepository connectivityRepository, EthernetInteractor ethernetInteractor, MobileIconsInteractor mobileIconsInteractor, MobileContextProvider mobileContextProvider, WifiInteractor wifiInteractor, Context context, CoroutineScope coroutineScope) {
        this.context = context;
        this.internetLabel = context.getString(R.string.quick_settings_internet_label);
        this.wifiIconFlow = FlowKt.transformLatest(wifiInteractor.getWifiNetwork(), new InternetTileViewModel$special$$inlined$flatMapLatest$1(this, null));
        this.mobileDataContentName = FlowKt.transformLatest(mobileIconsInteractor.getActiveDataIconInteractor(), new InternetTileViewModel$special$$inlined$flatMapLatest$2(null, mobileContextProvider, this));
        this.mobileIconFlow = FlowKt.transformLatest(mobileIconsInteractor.getActiveDataIconInteractor(), new InternetTileViewModel$special$$inlined$flatMapLatest$3(this, null));
        this.ethernetIconFlow = FlowKt.transformLatest(ethernetInteractor.getIcon(), new InternetTileViewModel$special$$inlined$flatMapLatest$4(this, null));
        Flow flowCombine = FlowKt.combine(wifiInteractor.getAreNetworksAvailable(), airplaneModeInteractor.isAirplaneMode(), new InternetTileViewModel$notConnectedFlow$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowCombine, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), NOT_CONNECTED_NETWORKS_UNAVAILABLE);
        this.notConnectedFlow = stateFlowStateIn;
        Flow flowTransformLatest = FlowKt.transformLatest(connectivityRepository.getResolvedConnections(), new InternetTileViewModel$special$$inlined$flatMapLatest$5(this, null));
        this.activeModelProvider = flowTransformLatest;
        this.tileModel = FlowKt.stateIn(flowTransformLatest, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), stateFlowStateIn.getValue());
    }

    public static final CharSequence access$mobileDataContentConcat(InternetTileViewModel internetTileViewModel, String str, CharSequence charSequence) {
        internetTileViewModel.getClass();
        return charSequence == null ? str != null ? str : "" : str == null ? Html.fromHtml(charSequence.toString(), 0) : Html.fromHtml(internetTileViewModel.context.getString(R.string.mobile_carrier_text_format, str, charSequence), 0);
    }

    public final StateFlow getTileModel() {
        return this.tileModel;
    }
}
