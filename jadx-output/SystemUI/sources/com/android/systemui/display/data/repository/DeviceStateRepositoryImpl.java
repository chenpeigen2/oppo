package com.android.systemui.display.data.repository;

import android.R;
import android.content.Context;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import com.android.systemui.display.data.repository.DeviceStateRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceStateRepositoryImpl implements DeviceStateRepository {
    private final Context context;
    private final DeviceStateManager deviceStateManager;
    private final List<IdsPerDeviceState> deviceStateMap;
    private final StateFlow state;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IdsPerDeviceState {
        private final DeviceStateRepository.DeviceState deviceState;
        private final Set<Integer> ids;

        public IdsPerDeviceState(Set<Integer> set, DeviceStateRepository.DeviceState deviceState) {
            this.ids = set;
            this.deviceState = deviceState;
        }

        public final Set<Integer> component1() {
            return this.ids;
        }

        public final DeviceStateRepository.DeviceState component2() {
            return this.deviceState;
        }

        public final IdsPerDeviceState copy(Set<Integer> set, DeviceStateRepository.DeviceState deviceState) {
            return new IdsPerDeviceState(set, deviceState);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IdsPerDeviceState)) {
                return false;
            }
            IdsPerDeviceState idsPerDeviceState = (IdsPerDeviceState) obj;
            return Intrinsics.areEqual(this.ids, idsPerDeviceState.ids) && this.deviceState == idsPerDeviceState.deviceState;
        }

        public final DeviceStateRepository.DeviceState getDeviceState() {
            return this.deviceState;
        }

        public final Set<Integer> getIds() {
            return this.ids;
        }

        public final int hashCode() {
            return this.deviceState.hashCode() + (this.ids.hashCode() * 31);
        }

        public String toString() {
            return "IdsPerDeviceState(ids=" + this.ids + ", deviceState=" + this.deviceState + ")";
        }
    }

    public DeviceStateRepositoryImpl(Context context, DeviceStateManager deviceStateManager, CoroutineScope coroutineScope, Executor executor) {
        this.context = context;
        this.deviceStateManager = deviceStateManager;
        this.state = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new DeviceStateRepositoryImpl$state$1(this, executor, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), DeviceStateRepository.DeviceState.UNKNOWN);
        List<Pair> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Integer.valueOf(R.array.config_longPressVibePattern), DeviceStateRepository.DeviceState.FOLDED), TuplesKt.to(Integer.valueOf(R.array.config_mobile_hotspot_provision_app), DeviceStateRepository.DeviceState.HALF_FOLDED), TuplesKt.to(Integer.valueOf(R.array.config_serialPorts), DeviceStateRepository.DeviceState.UNFOLDED), TuplesKt.to(Integer.valueOf(R.array.config_system_condition_providers), DeviceStateRepository.DeviceState.REAR_DISPLAY), TuplesKt.to(Integer.valueOf(R.array.config_disableApkUnlessMatchedSku_skus_list), DeviceStateRepository.DeviceState.CONCURRENT_DISPLAY)});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        for (Pair pair : listListOf) {
            arrayList.add(new IdsPerDeviceState(ArraysKt___ArraysKt.toSet(this.context.getResources().getIntArray(((Number) pair.getFirst()).intValue())), (DeviceStateRepository.DeviceState) pair.getSecond()));
        }
        this.deviceStateMap = arrayList;
    }

    public static final DeviceStateRepository.DeviceState access$deviceStateToPosture(DeviceStateRepositoryImpl deviceStateRepositoryImpl, int i) {
        Object next;
        Iterator it = deviceStateRepositoryImpl.deviceStateManager.getSupportedDeviceStates().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((DeviceState) next).getIdentifier() == i) {
                break;
            }
        }
        DeviceState deviceState = (DeviceState) next;
        return deviceState != null ? deviceState.hasProperties(new int[]{16, 1001}) ? DeviceStateRepository.DeviceState.REAR_DISPLAY_OUTER_DEFAULT : deviceState.hasProperty(16) ? DeviceStateRepository.DeviceState.REAR_DISPLAY : deviceState.hasProperty(17) ? DeviceStateRepository.DeviceState.CONCURRENT_DISPLAY : deviceState.hasProperty(11) ? DeviceStateRepository.DeviceState.FOLDED : deviceState.hasProperties(new int[]{12, 2}) ? DeviceStateRepository.DeviceState.HALF_FOLDED : deviceState.hasProperty(12) ? DeviceStateRepository.DeviceState.UNFOLDED : DeviceStateRepository.DeviceState.UNKNOWN : DeviceStateRepository.DeviceState.UNKNOWN;
    }

    public final Context getContext() {
        return this.context;
    }

    public final DeviceStateManager getDeviceStateManager() {
        return this.deviceStateManager;
    }

    @Override // com.android.systemui.display.data.repository.DeviceStateRepository
    public StateFlow getState() {
        return this.state;
    }
}
