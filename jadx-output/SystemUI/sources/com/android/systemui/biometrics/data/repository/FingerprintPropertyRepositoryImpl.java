package com.android.systemui.biometrics.data.repository;

import android.annotation.RequiresPermission;
import android.hardware.biometrics.SensorLocationInternal;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import com.android.systemui.biometrics.shared.model.FingerprintSensorTypeKt;
import com.android.systemui.biometrics.shared.model.PeripheralFingerprintSensorLocationKt;
import com.android.systemui.biometrics.shared.model.SensorStrengthKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FingerprintPropertyRepositoryImpl implements FingerprintPropertyRepository {
    public static final Companion Companion = new Companion();
    private static final FingerprintSensorPropertiesInternal DEFAULT_PROPS;
    private static final String TAG = "FingerprintPropertyRepositoryImpl";
    private static final FingerprintSensorPropertiesInternal UNINITIALIZED_PROPS;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final FingerprintManager fingerprintManager;
    private final StateFlow peripheralSensorLocation;
    private final Flow propertiesInitialized;

    @RequiresPermission("android.permission.USE_BIOMETRIC_INTERNAL")
    private final StateFlow props;
    private final Flow sensorId;
    private final StateFlow sensorLocations;
    private final StateFlow sensorType;
    private final StateFlow strength;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    static {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        SensorLocationInternal sensorLocationInternal = SensorLocationInternal.DEFAULT;
        UNINITIALIZED_PROPS = new FingerprintSensorPropertiesInternal(-2, 0, 0, listEmptyList, 0, false, true, CollectionsKt__CollectionsJVMKt.listOf(sensorLocationInternal));
        DEFAULT_PROPS = new FingerprintSensorPropertiesInternal(-1, 0, 0, CollectionsKt__CollectionsKt.emptyList(), 0, false, true, CollectionsKt__CollectionsJVMKt.listOf(sensorLocationInternal));
    }

    public FingerprintPropertyRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, FingerprintManager fingerprintManager) {
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.fingerprintManager = fingerprintManager;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new FingerprintPropertyRepositoryImpl$props$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowConflatedCallbackFlow, coroutineScope, companion.getEagerly(), UNINITIALIZED_PROPS);
        this.props = stateFlowStateIn;
        int i = 0;
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$1 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(i);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.sensorId = fingerprintPropertyRepositoryImpl$special$$inlined$map$1;
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$12 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(2);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.strength = FlowKt.stateIn(fingerprintPropertyRepositoryImpl$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), SensorStrengthKt.toSensorStrength(((FingerprintSensorPropertiesInternal) stateFlowStateIn.getValue()).sensorStrength));
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$13 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(3);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.sensorType = FlowKt.stateIn(fingerprintPropertyRepositoryImpl$special$$inlined$map$13, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), FingerprintSensorTypeKt.toSensorType(((FingerprintSensorPropertiesInternal) stateFlowStateIn.getValue()).sensorType));
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$14 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(4);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$14.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.peripheralSensorLocation = FlowKt.stateIn(fingerprintPropertyRepositoryImpl$special$$inlined$map$14, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), PeripheralFingerprintSensorLocationKt.toPeripheralFingerprintSensorLocation(((FingerprintSensorPropertiesInternal) stateFlowStateIn.getValue()).getLocation().getPhysicalSensorLocation()));
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$15 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(5);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$15.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        SharingStarted eagerly = companion.getEagerly();
        List allLocations = ((FingerprintSensorPropertiesInternal) stateFlowStateIn.getValue()).getAllLocations();
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(allLocations, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity < 16 ? 16 : iMapCapacity);
        for (Object obj : allLocations) {
            linkedHashMap.put(((SensorLocationInternal) obj).displayId, obj);
        }
        this.sensorLocations = FlowKt.stateIn(fingerprintPropertyRepositoryImpl$special$$inlined$map$15, coroutineScope, eagerly, linkedHashMap);
        StateFlow stateFlow = this.props;
        FingerprintPropertyRepositoryImpl$special$$inlined$map$6 fingerprintPropertyRepositoryImpl$special$$inlined$map$6 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$6(i);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$6.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        Flow flowOnStart = FlowKt.onStart(fingerprintPropertyRepositoryImpl$special$$inlined$map$6, new FingerprintPropertyRepositoryImpl$propertiesInitialized$2(this, null));
        Flow sensorId = getSensorId();
        int i2 = 1;
        FingerprintPropertyRepositoryImpl$special$$inlined$map$6 fingerprintPropertyRepositoryImpl$special$$inlined$map$62 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$6(i2);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$62.$this_unsafeTransform$inlined = sensorId;
        VarHandle.storeStoreFence();
        Flow flowOnStart2 = FlowKt.onStart(fingerprintPropertyRepositoryImpl$special$$inlined$map$62, new FingerprintPropertyRepositoryImpl$propertiesInitialized$4(this, null));
        StateFlow sensorLocations = getSensorLocations();
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$16 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(6);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$16.$this_unsafeTransform$inlined = sensorLocations;
        VarHandle.storeStoreFence();
        Flow flowOnStart3 = FlowKt.onStart(fingerprintPropertyRepositoryImpl$special$$inlined$map$16, new FingerprintPropertyRepositoryImpl$propertiesInitialized$6(this, null));
        StateFlow sensorType = getSensorType();
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$17 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(7);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$17.$this_unsafeTransform$inlined = sensorType;
        VarHandle.storeStoreFence();
        Flow flowOnStart4 = FlowKt.onStart(fingerprintPropertyRepositoryImpl$special$$inlined$map$17, new FingerprintPropertyRepositoryImpl$propertiesInitialized$8(this, null));
        StateFlow strength = getStrength();
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$18 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(i2);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$18.$this_unsafeTransform$inlined = strength;
        VarHandle.storeStoreFence();
        this.propertiesInitialized = FlowKt.distinctUntilChanged(FlowKt.combine(flowOnStart, flowOnStart2, flowOnStart3, flowOnStart4, FlowKt.onStart(fingerprintPropertyRepositoryImpl$special$$inlined$map$18, new FingerprintPropertyRepositoryImpl$propertiesInitialized$10(this, null)), new FingerprintPropertyRepositoryImpl$propertiesInitialized$11(null)));
    }

    @Override // com.android.systemui.biometrics.data.repository.FingerprintPropertyRepository
    public StateFlow getPeripheralSensorLocation() {
        return this.peripheralSensorLocation;
    }

    @Override // com.android.systemui.biometrics.data.repository.FingerprintPropertyRepository
    public Flow getPropertiesInitialized() {
        return this.propertiesInitialized;
    }

    @Override // com.android.systemui.biometrics.data.repository.FingerprintPropertyRepository
    public Flow getSensorId() {
        return this.sensorId;
    }

    @Override // com.android.systemui.biometrics.data.repository.FingerprintPropertyRepository
    public StateFlow getSensorLocations() {
        return this.sensorLocations;
    }

    @Override // com.android.systemui.biometrics.data.repository.FingerprintPropertyRepository
    public StateFlow getSensorType() {
        return this.sensorType;
    }

    @Override // com.android.systemui.biometrics.data.repository.FingerprintPropertyRepository
    public StateFlow getStrength() {
        return this.strength;
    }
}
