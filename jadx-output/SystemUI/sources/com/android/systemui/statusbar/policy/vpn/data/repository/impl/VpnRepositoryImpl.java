package com.android.systemui.statusbar.policy.vpn.data.repository.impl;

import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.VpnManager;
import android.os.UserManager;
import android.util.SparseArray;
import com.android.internal.net.VpnConfig;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.vpn.data.repository.VpnRepository;
import com.android.systemui.statusbar.policy.vpn.shared.model.VpnState;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VpnRepositoryImpl implements VpnRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "VpnRepository";
    private final CoroutineDispatcher bgDispatcher;
    private final ConnectivityManager connectivityManager;
    private final StateFlow internalState;
    private final PackageManager packageManager;
    private final CoroutineScope scope;
    private final UserManager userManager;
    private final UserTracker userTracker;
    private final VpnManager vpnManager;
    private final StateFlow vpnState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public VpnRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, ConnectivityManager connectivityManager, UserManager userManager, UserTracker userTracker, VpnManager vpnManager, PackageManager packageManager) {
        this.scope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.connectivityManager = connectivityManager;
        this.userManager = userManager;
        this.userTracker = userTracker;
        this.vpnManager = vpnManager;
        this.packageManager = packageManager;
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.scan(FlowConflatedKt.conflatedCallbackFlow(new VpnRepositoryImpl$internalState$1(this, null)), new VpnInternalState(), new VpnRepositoryImpl$internalState$2(3, null)), coroutineDispatcher);
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowFlowOn, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new VpnInternalState());
        this.internalState = stateFlowStateIn;
        VpnRepositoryImpl$special$$inlined$map$1 vpnRepositoryImpl$special$$inlined$map$1 = new VpnRepositoryImpl$special$$inlined$map$1();
        vpnRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.vpnState = FlowKt.stateIn(FlowKt.distinctUntilChanged(vpnRepositoryImpl$special$$inlined$map$1), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new VpnState(false, false, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.systemui.statusbar.policy.vpn.shared.model.VpnState access$computeVpnState(com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl r8, java.util.Map r9) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            android.util.SparseArray r0 = r8.getCurrentVpns()
            com.android.systemui.settings.UserTracker r1 = r8.userTracker
            int r1 = r1.getUserId()
            android.os.UserManager r2 = r8.userManager
            android.content.pm.UserInfo r2 = r2.getUserInfo(r1)
            r3 = 1
            if (r2 == 0) goto L1b
            boolean r4 = r2.isRestricted()
            if (r4 != r3) goto L1b
            int r1 = r2.restrictedProfileParentId
        L1b:
            android.os.UserManager r2 = r8.userManager
            int[] r2 = r2.getProfileIdsWithDisabled(r1)
            r2.getClass()
            int r4 = r2.length
            r5 = 0
            r6 = r5
        L27:
            if (r6 >= r4) goto L36
            r7 = r2[r6]
            java.lang.Object r7 = r0.get(r7)
            if (r7 == 0) goto L33
            r2 = r3
            goto L37
        L33:
            int r6 = r6 + 1
            goto L27
        L36:
            r2 = r5
        L37:
            java.lang.Object r1 = r0.get(r1)
            com.android.internal.net.VpnConfig r1 = (com.android.internal.net.VpnConfig) r1
            if (r1 == 0) goto L62
            boolean r4 = r1.legacy
            if (r4 == 0) goto L44
            goto L62
        L44:
            android.content.pm.PackageManager r4 = r8.packageManager     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            java.lang.String r6 = r1.user     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            r7 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo(r6, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            android.os.Bundle r6 = r4.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            if (r6 == 0) goto L62
            boolean r6 = r4.isSystemApp()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            if (r6 != 0) goto L59
            goto L62
        L59:
            android.os.Bundle r4 = r4.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            java.lang.String r6 = "com.android.systemui.IS_BRANDED"
            boolean r4 = r4.getBoolean(r6, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            goto L63
        L62:
            r4 = r5
        L63:
            if (r1 == 0) goto L6a
            boolean r3 = getValidationStatus(r1, r9)
            goto Laf
        L6a:
            com.android.systemui.settings.UserTracker r1 = r8.userTracker
            int r1 = r1.getUserId()
            android.os.UserManager r6 = r8.userManager
            android.content.pm.UserInfo r6 = r6.getUserInfo(r1)
            if (r6 == 0) goto L80
            boolean r7 = r6.isRestricted()
            if (r7 != r3) goto L80
            int r1 = r6.restrictedProfileParentId
        L80:
            android.os.UserManager r8 = r8.userManager
            int[] r8 = r8.getEnabledProfileIds(r1)
            kotlin.sequences.Sequence r8 = kotlin.collections.ArraysKt___ArraysKt.asSequence(r8)
            com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl$$ExternalSyntheticLambda0 r1 = new com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl$$ExternalSyntheticLambda0
            r1.<init>(r5)
            r1.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlin.sequences.Sequence r8 = kotlin.sequences.SequencesKt___SequencesKt.mapNotNull(r8, r1)
            java.util.Iterator r8 = r8.iterator()
        L9c:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Laf
            java.lang.Object r0 = r8.next()
            com.android.internal.net.VpnConfig r0 = (com.android.internal.net.VpnConfig) r0
            boolean r0 = getValidationStatus(r0, r9)
            if (r0 != 0) goto L9c
            r3 = r5
        Laf:
            com.android.systemui.statusbar.policy.vpn.shared.model.VpnState r8 = new com.android.systemui.statusbar.policy.vpn.shared.model.VpnState
            r8.<init>(r2, r4, r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl.access$computeVpnState(com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl, java.util.Map):com.android.systemui.statusbar.policy.vpn.shared.model.VpnState");
    }

    private final SparseArray<VpnConfig> getCurrentVpns() {
        SparseArray<VpnConfig> sparseArray = new SparseArray<>();
        for (UserInfo userInfo : this.userManager.getUsers()) {
            VpnConfig vpnConfig = this.vpnManager.getVpnConfig(userInfo.id);
            if (vpnConfig != null) {
                sparseArray.put(userInfo.id, vpnConfig);
            }
        }
        return sparseArray;
    }

    public static boolean getValidationStatus(VpnConfig vpnConfig, Map map) {
        Object next;
        Iterator it = map.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((NetworkProperties) next).getInterfaceName(), vpnConfig.interfaze)) {
                break;
            }
        }
        NetworkProperties networkProperties = (NetworkProperties) next;
        if (networkProperties != null) {
            return networkProperties.isValidated;
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.policy.vpn.data.repository.VpnRepository
    public StateFlow getVpnState() {
        return this.vpnState;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NetworkProperties {
        private final String interfaceName;
        public final boolean isValidated;

        public /* synthetic */ NetworkProperties(int i, String str, boolean z) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z);
        }

        public static /* synthetic */ NetworkProperties copy$default(NetworkProperties networkProperties, String str, boolean z, int i) {
            if ((i & 1) != 0) {
                str = networkProperties.interfaceName;
            }
            if ((i & 2) != 0) {
                z = networkProperties.isValidated;
            }
            return networkProperties.copy(str, z);
        }

        public final String component1() {
            return this.interfaceName;
        }

        public final NetworkProperties copy(String str, boolean z) {
            return new NetworkProperties(str, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NetworkProperties)) {
                return false;
            }
            NetworkProperties networkProperties = (NetworkProperties) obj;
            return Intrinsics.areEqual(this.interfaceName, networkProperties.interfaceName) && this.isValidated == networkProperties.isValidated;
        }

        public final String getInterfaceName() {
            return this.interfaceName;
        }

        public final int hashCode() {
            String str = this.interfaceName;
            return Boolean.hashCode(this.isValidated) + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return "NetworkProperties(interfaceName=" + this.interfaceName + ", isValidated=" + this.isValidated + ")";
        }

        public NetworkProperties(String str, boolean z) {
            this.interfaceName = str;
            this.isValidated = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VpnInternalState {
        private final Map<Network, NetworkProperties> networkProperties;
        private final VpnState vpnState;

        public /* synthetic */ VpnInternalState() {
            this(MapsKt__MapsKt.emptyMap(), new VpnState(false, false, false));
        }

        public final Map<Network, NetworkProperties> component1() {
            return this.networkProperties;
        }

        public final VpnState component2() {
            return this.vpnState;
        }

        public final VpnInternalState copy(Map<Network, NetworkProperties> map, VpnState vpnState) {
            return new VpnInternalState(map, vpnState);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VpnInternalState)) {
                return false;
            }
            VpnInternalState vpnInternalState = (VpnInternalState) obj;
            return Intrinsics.areEqual(this.networkProperties, vpnInternalState.networkProperties) && Intrinsics.areEqual(this.vpnState, vpnInternalState.vpnState);
        }

        public final Map<Network, NetworkProperties> getNetworkProperties() {
            return this.networkProperties;
        }

        public final VpnState getVpnState() {
            return this.vpnState;
        }

        public final int hashCode() {
            return this.vpnState.hashCode() + (this.networkProperties.hashCode() * 31);
        }

        public String toString() {
            return "VpnInternalState(networkProperties=" + this.networkProperties + ", vpnState=" + this.vpnState + ")";
        }

        public VpnInternalState(Map<Network, NetworkProperties> map, VpnState vpnState) {
            this.networkProperties = map;
            this.vpnState = vpnState;
        }
    }
}
