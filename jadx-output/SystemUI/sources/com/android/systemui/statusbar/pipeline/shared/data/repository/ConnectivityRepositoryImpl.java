package com.android.systemui.statusbar.pipeline.shared.data.repository;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.EthernetNetworkSpecifier;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkSpecifier;
import android.net.TelephonyNetworkSpecifier;
import android.net.TransportInfo;
import android.net.vcn.VcnTransportInfo;
import android.net.vcn.VcnUtils;
import android.net.wifi.WifiInfo;
import android.os.Handler;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityInputLogger;
import com.android.systemui.statusbar.pipeline.shared.data.model.ConnectivitySlot;
import com.android.systemui.statusbar.pipeline.shared.data.model.ConnectivitySlots;
import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ConnectivityRepositoryImpl implements ConnectivityRepository, Dumpable {
    public static final Companion Companion = new Companion();
    public static final String HIDDEN_ICONS_TUNABLE_KEY = "icon_blacklist";
    private static final String OPLUS_WIFI_SHARED_ETHERNET_INTERFACE = "eth9";
    private static final String TAG = "ConnectivityRepository";
    private final Handler bgHandler;
    private final ConnectivityManager connectivityManager;
    private final ConnectivitySlots connectivitySlots;
    private final SharedFlow constrainedNetworkCapabilities;

    @SuppressLint({"MissingPermission"})
    private final StateFlow defaultConnections;
    private final Set<ConnectivitySlot> defaultHiddenIcons;
    private final SharedFlow defaultNetworkCapabilities;
    private final StateFlow forceHiddenSlots;

    @SuppressLint({"MissingPermission"})
    private final StateFlow resolvedConnections;
    private final StateFlow vcnSubId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final Set access$toSlotSet(Companion companion, List list, ConnectivitySlots connectivitySlots) {
            companion.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!StringsKt__StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                ConnectivitySlot slotFromName = connectivitySlots.getSlotFromName((String) obj2);
                if (slotFromName != null) {
                    arrayList2.add(slotFromName);
                }
            }
            return CollectionsKt___CollectionsKt.toSet(arrayList2);
        }

        public static /* synthetic */ void getDEFAULT_HIDDEN_ICONS_RESOURCE$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
        }

        public static /* synthetic */ void getHIDDEN_ICONS_TUNABLE_KEY$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
        }

        public static WifiInfo getMainWifiInfo(NetworkCapabilities networkCapabilities, ConnectivityManager connectivityManager) {
            if (!networkCapabilities.hasTransport(0) && !networkCapabilities.hasTransport(1)) {
                return null;
            }
            TransportInfo transportInfo = networkCapabilities.getTransportInfo();
            if (transportInfo instanceof VcnTransportInfo) {
                return VcnUtils.getWifiInfoFromVcnCaps(connectivityManager, networkCapabilities);
            }
            if (transportInfo instanceof WifiInfo) {
                return (WifiInfo) transportInfo;
            }
            return null;
        }

        public final int getDEFAULT_HIDDEN_ICONS_RESOURCE$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            return R.array.config_statusBarIconsToExclude;
        }

        public final WifiInfo getMainOrUnderlyingWifiInfo(NetworkCapabilities networkCapabilities, ConnectivityManager connectivityManager) {
            WifiInfo mainWifiInfo;
            WifiInfo mainWifiInfo2 = getMainWifiInfo(networkCapabilities, connectivityManager);
            if (mainWifiInfo2 != null) {
                return mainWifiInfo2;
            }
            networkCapabilities.hasTransport(0);
            List underlyingNetworks = networkCapabilities.getUnderlyingNetworks();
            if (underlyingNetworks != null) {
                Iterator it = underlyingNetworks.iterator();
                while (it.hasNext()) {
                    NetworkCapabilities networkCapabilities2 = connectivityManager.getNetworkCapabilities((Network) it.next());
                    if (networkCapabilities2 != null) {
                        ConnectivityRepositoryImpl.Companion.getClass();
                        mainWifiInfo = getMainWifiInfo(networkCapabilities2, connectivityManager);
                    } else {
                        mainWifiInfo = null;
                    }
                    if (mainWifiInfo != null) {
                        return mainWifiInfo;
                    }
                }
            }
            return null;
        }
    }

    public ConnectivityRepositoryImpl(ConnectivityManager connectivityManager, ConnectivitySlots connectivitySlots, Handler handler, Context context, DumpManager dumpManager, ConnectivityInputLogger connectivityInputLogger, CoroutineScope coroutineScope, TunerService tunerService) {
        this.connectivityManager = connectivityManager;
        this.connectivitySlots = connectivitySlots;
        this.bgHandler = handler;
        dumpManager.registerNormalDumpable(TAG, this);
        Set<ConnectivitySlot> setAccess$toSlotSet = Companion.access$toSlotSet(Companion, ArraysKt___ArraysJvmKt.asList(context.getResources().getStringArray(R.array.config_statusBarIconsToExclude)), connectivitySlots);
        this.defaultHiddenIcons = setAccess$toSlotSet;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new ConnectivityRepositoryImpl$forceHiddenSlots$1(tunerService, connectivityInputLogger, this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.forceHiddenSlots = FlowKt.stateIn(flowConflatedCallbackFlow, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), setAccess$toSlotSet);
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new ConnectivityRepositoryImpl$defaultNetworkCapabilities$1(this, connectivityInputLogger, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.defaultNetworkCapabilities = stateFlowStateIn;
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new ConnectivityRepositoryImpl$constrainedNetworkCapabilities$1(this, connectivityInputLogger, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.constrainedNetworkCapabilities = stateFlowStateIn2;
        ConnectivityRepositoryImpl$special$$inlined$map$1 connectivityRepositoryImpl$special$$inlined$map$1 = new ConnectivityRepositoryImpl$special$$inlined$map$1(0);
        connectivityRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateIn;
        connectivityRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.vcnSubId = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(connectivityRepositoryImpl$special$$inlined$map$1), new ConnectivityRepositoryImpl$vcnSubId$2(connectivityInputLogger, null)), coroutineScope, companion.getEagerly(), null);
        ConnectivityRepositoryImpl$special$$inlined$map$1 connectivityRepositoryImpl$special$$inlined$map$12 = new ConnectivityRepositoryImpl$special$$inlined$map$1(1);
        connectivityRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowStateIn;
        connectivityRepositoryImpl$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.defaultConnections = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(connectivityRepositoryImpl$special$$inlined$map$12), new ConnectivityRepositoryImpl$defaultConnections$2(connectivityInputLogger, null)), coroutineScope, companion.getEagerly(), new DefaultConnectionModel((DefaultConnectionModel.Wifi) null, (DefaultConnectionModel.Mobile) null, (DefaultConnectionModel.CarrierMerged) null, (DefaultConnectionModel.Ethernet) null, false, 63));
        this.resolvedConnections = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.combine(stateFlowStateIn, stateFlowStateIn2, new ConnectivityRepositoryImpl$resolvedConnections$1(this, null))), new ConnectivityRepositoryImpl$resolvedConnections$2(connectivityInputLogger, null)), coroutineScope, companion.getEagerly(), new DefaultConnectionModel((DefaultConnectionModel.Wifi) null, (DefaultConnectionModel.Mobile) null, (DefaultConnectionModel.CarrierMerged) null, (DefaultConnectionModel.Ethernet) null, false, 63));
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("defaultHiddenIcons=" + this.defaultHiddenIcons);
    }

    public final DefaultConnectionModel getConnectionModel(NetworkCapabilities networkCapabilities, NetworkCapabilities networkCapabilities2) {
        if (networkCapabilities == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "ConnectivityRepository-->networkCapabilities is null");
            }
            if (networkCapabilities2 == null) {
                return new DefaultConnectionModel(new DefaultConnectionModel.Wifi(false), new DefaultConnectionModel.Mobile(false), new DefaultConnectionModel.CarrierMerged(false), new DefaultConnectionModel.Ethernet(false, false), false, 32);
            }
            return new DefaultConnectionModel(new DefaultConnectionModel.Wifi(false), new DefaultConnectionModel.Mobile(networkCapabilities2.hasTransport(10)), new DefaultConnectionModel.CarrierMerged(false), new DefaultConnectionModel.Ethernet(false, false), networkCapabilities2.hasCapability(16), 32);
        }
        WifiInfo mainOrUnderlyingWifiInfo = Companion.getMainOrUnderlyingWifiInfo(networkCapabilities, this.connectivityManager);
        boolean z = networkCapabilities.hasTransport(1) || mainOrUnderlyingWifiInfo != null;
        int i = -1;
        if (networkCapabilities.hasTransport(0)) {
            NetworkSpecifier networkSpecifier = networkCapabilities.getNetworkSpecifier();
            int subscriptionId = networkSpecifier instanceof TelephonyNetworkSpecifier ? ((TelephonyNetworkSpecifier) networkSpecifier).getSubscriptionId() : -1;
            i = ((networkCapabilities.hasTransport(4) || networkCapabilities.hasTransport(10)) && subscriptionId == -1) ? Integer.MAX_VALUE : subscriptionId;
        }
        boolean z2 = !z;
        boolean z3 = networkCapabilities.hasTransport(10);
        boolean z4 = mainOrUnderlyingWifiInfo != null && mainOrUnderlyingWifiInfo.isCarrierMerged();
        boolean zHasTransport = networkCapabilities.hasTransport(3);
        boolean zHasCapability = networkCapabilities.hasCapability(16);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            NetworkSpecifier networkSpecifier2 = networkCapabilities.getNetworkSpecifier();
            EthernetNetworkSpecifier ethernetNetworkSpecifier = networkSpecifier2 instanceof EthernetNetworkSpecifier ? (EthernetNetworkSpecifier) networkSpecifier2 : null;
            boolean zAreEqual = Intrinsics.areEqual(ethernetNetworkSpecifier != null ? ethernetNetworkSpecifier.getInterfaceName() : null, OPLUS_WIFI_SHARED_ETHERNET_INTERFACE);
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("defaultConnections isWifiDefault:", " isMobileDefault:", " isCarrierMergedDefault:", z, z2);
            KeyguardLogger$$ExternalSyntheticOutline0.m(" isEthernetDefault:", " isOplusWifiShare:", sbM, z4, zHasTransport);
            Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(" isValidated:", "ConnectivityRepository-->", sbM, zAreEqual, zHasCapability));
        }
        DefaultConnectionModel.Wifi wifi = new DefaultConnectionModel.Wifi(z);
        if (z && !z3) {
            z = false;
        }
        DefaultConnectionModel.Mobile mobile = new DefaultConnectionModel.Mobile(z);
        DefaultConnectionModel.CarrierMerged carrierMerged = new DefaultConnectionModel.CarrierMerged(z4);
        NetworkSpecifier networkSpecifier3 = networkCapabilities.getNetworkSpecifier();
        EthernetNetworkSpecifier ethernetNetworkSpecifier2 = networkSpecifier3 instanceof EthernetNetworkSpecifier ? (EthernetNetworkSpecifier) networkSpecifier3 : null;
        return new DefaultConnectionModel(wifi, mobile, carrierMerged, new DefaultConnectionModel.Ethernet(zHasTransport, Intrinsics.areEqual(ethernetNetworkSpecifier2 != null ? ethernetNetworkSpecifier2.getInterfaceName() : null, OPLUS_WIFI_SHARED_ETHERNET_INTERFACE)), zHasCapability, new DefaultConnectionModel.CellularSubId(i));
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository
    public StateFlow getDefaultConnections() {
        return this.defaultConnections;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository
    public StateFlow getForceHiddenSlots() {
        return this.forceHiddenSlots;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository
    public StateFlow getResolvedConnections() {
        return this.resolvedConnections;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository
    public StateFlow getVcnSubId() {
        return this.vcnSubId;
    }
}
