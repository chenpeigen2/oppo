package com.android.systemui.biometrics.domain.interactor;

import android.content.Context;
import android.hardware.biometrics.SensorLocationInternal;
import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepository;
import com.android.systemui.biometrics.shared.model.FingerprintSensorInfo;
import com.android.systemui.biometrics.shared.model.FingerprintSensorType;
import com.android.systemui.biometrics.shared.model.PeripheralFingerprintSensorLocation;
import com.android.systemui.biometrics.shared.model.SensorStrength;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.shared.customization.data.SensorLocation;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FingerprintPropertyInteractor {
    public static final Companion Companion = new Companion();
    private static final String EMPTY_DISPLAY_ID = "";
    private final CoroutineScope applicationScope;
    private final ConfigurationInteractor configurationInteractor;
    private final Context context;
    private final Flow isPeripheralFps;
    private final Flow isSideFps;
    private final StateFlow isUdfps;
    private final StateFlow peripheralSensorLocation;
    private final Flow propertiesInitialized;
    private final FingerprintPropertyRepository repository;
    private final StateFlow sensorInfo;
    private final StateFlow sensorLocation;
    private final StateFlow sensorLocations;
    private final StateFlow uniqueDisplayId;
    private final StateFlow unscaledSensorLocation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public static final StateFlow access$combineStates(Companion companion, StateFlow stateFlow, StateFlow stateFlow2, CoroutineScope coroutineScope, Function2 function2) {
            companion.getClass();
            return FlowKt.stateIn(FlowKt.combine(stateFlow, stateFlow2, new FingerprintPropertyInteractor$Companion$combineStates$1(function2, null)), coroutineScope, SharingStarted.Companion.getEagerly(), function2.invoke(stateFlow.getValue(), stateFlow2.getValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor$isPeripheralFps$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.L$0 = (FingerprintSensorType) obj;
            anonymousClass1.L$1 = (PeripheralFingerprintSensorLocation) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FingerprintSensorType fingerprintSensorType = (FingerprintSensorType) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            fingerprintSensorType.getClass();
            return Boxing.boxBoolean(fingerprintSensorType == FingerprintSensorType.STANDALONE);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor$isSideFps$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C12101 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C12101 c12101 = new C12101(3, (Continuation) obj3);
            c12101.L$0 = (FingerprintSensorType) obj;
            c12101.L$1 = (PeripheralFingerprintSensorLocation) obj2;
            return c12101.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FingerprintSensorType fingerprintSensorType = (FingerprintSensorType) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            fingerprintSensorType.getClass();
            return Boxing.boxBoolean(fingerprintSensorType == FingerprintSensorType.POWER_BUTTON);
        }
    }

    public FingerprintPropertyInteractor(CoroutineScope coroutineScope, Context context, FingerprintPropertyRepository fingerprintPropertyRepository, ConfigurationInteractor configurationInteractor, DisplayStateInteractor displayStateInteractor) {
        this.applicationScope = coroutineScope;
        this.context = context;
        this.repository = fingerprintPropertyRepository;
        this.configurationInteractor = configurationInteractor;
        this.propertiesInitialized = fingerprintPropertyRepository.getPropertiesInitialized();
        StateFlow sensorType = fingerprintPropertyRepository.getSensorType();
        FingerprintPropertyInteractor$special$$inlined$map$1 fingerprintPropertyInteractor$special$$inlined$map$1 = new FingerprintPropertyInteractor$special$$inlined$map$1();
        fingerprintPropertyInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = sensorType;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.isUdfps = FlowKt.stateIn(fingerprintPropertyInteractor$special$$inlined$map$1, coroutineScope, companion.getEagerly(), Boolean.valueOf(((FingerprintSensorType) fingerprintPropertyRepository.getSensorType().getValue()).isUdfps()));
        this.isSideFps = FlowKt.combine(fingerprintPropertyRepository.getSensorType(), fingerprintPropertyRepository.getPeripheralSensorLocation(), new C12101(3, null));
        this.isPeripheralFps = FlowKt.combine(fingerprintPropertyRepository.getSensorType(), fingerprintPropertyRepository.getPeripheralSensorLocation(), new AnonymousClass1(3, null));
        this.peripheralSensorLocation = fingerprintPropertyRepository.getPeripheralSensorLocation();
        Flow displayChanges = displayStateInteractor.getDisplayChanges();
        FingerprintPropertyInteractor$special$$inlined$map$2 fingerprintPropertyInteractor$special$$inlined$map$2 = new FingerprintPropertyInteractor$special$$inlined$map$2();
        fingerprintPropertyInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = displayChanges;
        fingerprintPropertyInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.filterNotNull(fingerprintPropertyInteractor$special$$inlined$map$2)), coroutineScope, companion.getEagerly(), "");
        this.uniqueDisplayId = stateFlowStateIn;
        Companion companion2 = Companion;
        final int i = 0;
        StateFlow stateFlowAccess$combineStates = Companion.access$combineStates(companion2, fingerprintPropertyRepository.getSensorLocations(), stateFlowStateIn, coroutineScope, new Function2() { // from class: com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        Map map = (Map) obj;
                        return (SensorLocationInternal) map.getOrDefault((String) obj2, map.getOrDefault("", SensorLocationInternal.DEFAULT));
                    default:
                        SensorLocationInternal sensorLocationInternal = (SensorLocationInternal) obj;
                        return new SensorLocation(sensorLocationInternal.sensorLocationX, sensorLocationInternal.sensorLocationY, ((Float) obj2).floatValue(), sensorLocationInternal.sensorRadius);
                }
            }
        });
        this.unscaledSensorLocation = stateFlowAccess$combineStates;
        this.sensorInfo = FlowKt.stateIn(FlowKt.combine(fingerprintPropertyRepository.getSensorType(), fingerprintPropertyRepository.getStrength(), FingerprintPropertyInteractor$sensorInfo$3.INSTANCE), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new FingerprintSensorInfo((FingerprintSensorType) fingerprintPropertyRepository.getSensorType().getValue(), (SensorStrength) fingerprintPropertyRepository.getStrength().getValue()));
        this.sensorLocations = fingerprintPropertyRepository.getSensorLocations();
        StateFlow stateFlowMo5564getScaleForResolution = configurationInteractor.mo5564getScaleForResolution();
        final int i2 = 1;
        this.sensorLocation = Companion.access$combineStates(companion2, stateFlowAccess$combineStates, stateFlowMo5564getScaleForResolution, coroutineScope, new Function2() { // from class: com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        Map map = (Map) obj;
                        return (SensorLocationInternal) map.getOrDefault((String) obj2, map.getOrDefault("", SensorLocationInternal.DEFAULT));
                    default:
                        SensorLocationInternal sensorLocationInternal = (SensorLocationInternal) obj;
                        return new SensorLocation(sensorLocationInternal.sensorLocationX, sensorLocationInternal.sensorLocationY, ((Float) obj2).floatValue(), sensorLocationInternal.sensorRadius);
                }
            }
        });
    }

    public final StateFlow getPeripheralSensorLocation() {
        return this.peripheralSensorLocation;
    }

    public final Flow getPropertiesInitialized() {
        return this.propertiesInitialized;
    }

    public final float getScaleFactor() {
        return this.configurationInteractor.getScaleForResolution();
    }

    public final StateFlow getSensorInfo() {
        return this.sensorInfo;
    }

    public final StateFlow getSensorLocation() {
        return this.sensorLocation;
    }

    public final StateFlow getSensorLocations() {
        return this.sensorLocations;
    }

    public final Flow isPeripheralFps() {
        return this.isPeripheralFps;
    }

    public final Flow isSideFps() {
        return this.isSideFps;
    }

    public final StateFlow isUdfps() {
        return this.isUdfps;
    }
}
