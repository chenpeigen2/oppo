package com.android.systemui.biometrics.data.repository;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.camera2.CameraManager;
import android.hardware.face.FaceManager;
import com.android.systemui.R;
import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.LockoutMode;
import com.android.systemui.biometrics.shared.model.LockoutModeKt;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.keyguard.shared.model.DevicePosture;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FacePropertyRepositoryImpl implements FacePropertyRepository {
    private final Context applicationContext;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final StateFlow cameraInfo;
    private final List<CameraInfo> cameraInfoList;
    private final CameraManager cameraManager;
    private String currentPhysicalCameraId;
    private final StateFlow defaultSensorLocation;
    private final Lazy displayStateRepositoryLazy;
    private final FaceManager faceManager;
    private final StateFlow sensorInfo;
    private final StateFlow sensorLocation;
    private final List<DevicePosture> supportedPostures;

    public FacePropertyRepositoryImpl(Context context, Executor executor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, FaceManager faceManager, CameraManager cameraManager, Lazy lazy, ConfigurationRepository configurationRepository) throws Resources.NotFoundException {
        this.applicationContext = context;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.faceManager = faceManager;
        this.cameraManager = cameraManager;
        this.displayStateRepositoryLazy = lazy;
        Flow flowOnEach = FlowKt.onEach(FlowConflatedKt.conflatedCallbackFlow(new FacePropertyRepositoryImpl$sensorInfo$1(this, null)), new FacePropertyRepositoryImpl$sensorInfo$2(2, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.sensorInfo = FlowKt.stateIn(flowOnEach, coroutineScope, companion.getEagerly(), null);
        ArrayList arrayList = new ArrayList();
        CameraInfo cameraInfoLoadCameraInfo = loadCameraInfo(R.string.config_protectedCameraId, R.string.config_protectedPhysicalCameraId, R.array.config_face_auth_props);
        if (cameraInfoLoadCameraInfo != null) {
            arrayList.add(cameraInfoLoadCameraInfo);
        }
        CameraInfo cameraInfoLoadCameraInfo2 = loadCameraInfo(R.string.config_protectedInnerCameraId, R.string.config_protectedInnerPhysicalCameraId, R.array.config_inner_face_auth_props);
        if (cameraInfoLoadCameraInfo2 != null) {
            arrayList.add(cameraInfoLoadCameraInfo2);
        }
        this.cameraInfoList = arrayList;
        this.cameraInfo = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new FacePropertyRepositoryImpl$cameraInfo$1(this, executor, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), !arrayList.isEmpty() ? (CameraInfo) arrayList.get(0) : null);
        int integer = context.getResources().getInteger(R.integer.config_face_auth_supported_posture);
        this.supportedPostures = integer == 0 ? DevicePosture.getEntries() : CollectionsKt__CollectionsJVMKt.listOf(DevicePosture.Companion.toPosture(integer));
        StateFlow cameraInfo = getCameraInfo();
        FacePropertyRepositoryImpl$special$$inlined$map$1 facePropertyRepositoryImpl$special$$inlined$map$1 = new FacePropertyRepositoryImpl$special$$inlined$map$1();
        facePropertyRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = cameraInfo;
        VarHandle.storeStoreFence();
        this.defaultSensorLocation = FlowKt.stateIn(facePropertyRepositoryImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.sensorLocation = FlowKt.stateIn(FlowKt.transformLatest(getSensorInfo(), new FacePropertyRepositoryImpl$special$$inlined$flatMapLatest$1(null, this, configurationRepository)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
    }

    public final Context getApplicationContext() {
        return this.applicationContext;
    }

    @Override // com.android.systemui.biometrics.data.repository.FacePropertyRepository
    public StateFlow getCameraInfo() {
        return this.cameraInfo;
    }

    @Override // com.android.systemui.biometrics.data.repository.FacePropertyRepository
    public Object getLockoutMode(int i, Continuation continuation) {
        FaceManager faceManager;
        if (getSensorInfo().getValue() == null || (faceManager = this.faceManager) == null) {
            return LockoutMode.NONE;
        }
        Object value = getSensorInfo().getValue();
        value.getClass();
        return LockoutModeKt.toLockoutMode(faceManager.getLockoutModeForUser(((FaceSensorInfo) value).getId(), i));
    }

    @Override // com.android.systemui.biometrics.data.repository.FacePropertyRepository
    public StateFlow getSensorInfo() {
        return this.sensorInfo;
    }

    @Override // com.android.systemui.biometrics.data.repository.FacePropertyRepository
    public StateFlow getSensorLocation() {
        return this.sensorLocation;
    }

    @Override // com.android.systemui.biometrics.data.repository.FacePropertyRepository
    public List<DevicePosture> getSupportedPostures() {
        return this.supportedPostures;
    }

    public final CameraInfo loadCameraInfo(int i, int i2, int i3) throws Resources.NotFoundException {
        String string = this.applicationContext.getString(i);
        if (string.length() == 0) {
            return null;
        }
        String string2 = this.applicationContext.getString(i2);
        int[] intArray = this.applicationContext.getResources().getIntArray(i3);
        return new CameraInfo(string, string2, intArray.length >= 2 ? new Point(intArray[0], intArray[1]) : null);
    }
}
