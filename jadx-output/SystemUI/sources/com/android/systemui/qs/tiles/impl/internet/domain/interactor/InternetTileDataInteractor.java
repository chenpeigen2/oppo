package com.android.systemui.qs.tiles.impl.internet.domain.interactor;

import android.content.Context;
import android.os.UserHandle;
import android.text.Html;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.AirplaneModeRepository;
import com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileIconModel;
import com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.text.StringsKt___StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetTileDataInteractor implements QSTileDataInteractor {
    private static final Companion Companion = new Companion();
    private static final InternetTileModel.Inactive NOT_CONNECTED_NETWORKS_UNAVAILABLE = new InternetTileModel.Inactive((CharSequence) null, new Text.Resource(R.string.quick_settings_networks_unavailable), new InternetTileIconModel.ResourceId(R.drawable.ic_qs_no_internet_unavailable), new ContentDescription.Resource(R.string.quick_settings_networks_unavailable), 1);
    private final ConnectivityRepository connectivityRepository;
    private final Context context;
    private final Flow ethernetIconFlow;
    private final String internetLabel;
    private final Flow mobileDataContentName;
    private final Flow mobileIconFlow;
    private final StateFlow notConnectedFlow;
    private final CoroutineScope scope;
    private final Flow wifiIconFlow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final InternetTileModel.Inactive getNOT_CONNECTED_NETWORKS_UNAVAILABLE() {
            return InternetTileDataInteractor.NOT_CONNECTED_NETWORKS_UNAVAILABLE;
        }

        public final String removeDoubleQuotes(String str) {
            Character chLastOrNull;
            if (str == null) {
                return null;
            }
            Character chFirstOrNull = StringsKt___StringsKt.firstOrNull(str);
            return (chFirstOrNull != null && chFirstOrNull.charValue() == '\"' && (chLastOrNull = StringsKt___StringsKt.lastOrNull(str)) != null && chLastOrNull.charValue() == '\"') ? LayoutNode$$ExternalSyntheticOutline0.m(1, 1, str) : str;
        }

        public final Text toText(ContentDescription contentDescription) {
            if (contentDescription instanceof ContentDescription.Loaded) {
                return new Text.Loaded(((ContentDescription.Loaded) contentDescription).getDescription());
            }
            if (contentDescription instanceof ContentDescription.Resource) {
                return new Text.Resource(((ContentDescription.Resource) contentDescription).getRes());
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
    }

    public InternetTileDataInteractor(Context context, CoroutineScope coroutineScope, AirplaneModeRepository airplaneModeRepository, ConnectivityRepository connectivityRepository, EthernetInteractor ethernetInteractor, MobileIconsInteractor mobileIconsInteractor, MobileContextProvider mobileContextProvider, WifiInteractor wifiInteractor) {
        this.context = context;
        this.scope = coroutineScope;
        this.connectivityRepository = connectivityRepository;
        this.internetLabel = context.getString(R.string.quick_settings_internet_label);
        this.wifiIconFlow = FlowKt.transformLatest(wifiInteractor.getWifiNetwork(), new InternetTileDataInteractor$special$$inlined$flatMapLatest$1(this, null));
        this.mobileDataContentName = FlowKt.transformLatest(mobileIconsInteractor.getActiveDataIconInteractor(), new InternetTileDataInteractor$special$$inlined$flatMapLatest$2(null, mobileContextProvider, this));
        this.mobileIconFlow = FlowKt.transformLatest(mobileIconsInteractor.getActiveDataIconInteractor(), new InternetTileDataInteractor$special$$inlined$flatMapLatest$3(this, null));
        this.ethernetIconFlow = FlowKt.transformLatest(ethernetInteractor.getIcon(), new InternetTileDataInteractor$special$$inlined$flatMapLatest$4(this, null));
        this.notConnectedFlow = FlowKt.stateIn(FlowKt.combine(wifiInteractor.getAreNetworksAvailable(), airplaneModeRepository.isAirplaneMode(), new InternetTileDataInteractor$notConnectedFlow$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), NOT_CONNECTED_NETWORKS_UNAVAILABLE);
    }

    public static final CharSequence access$mobileDataContentConcat(InternetTileDataInteractor internetTileDataInteractor, String str, CharSequence charSequence) {
        internetTileDataInteractor.getClass();
        return charSequence == null ? str != null ? str : "" : str == null ? Html.fromHtml(charSequence.toString(), 0) : Html.fromHtml(internetTileDataInteractor.context.getString(R.string.mobile_carrier_text_format, str, charSequence), 0);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(false);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        return FlowKt.transformLatest(this.connectivityRepository.getResolvedConnections(), new InternetTileDataInteractor$tileData$$inlined$flatMapLatest$1(this, null));
    }
}
