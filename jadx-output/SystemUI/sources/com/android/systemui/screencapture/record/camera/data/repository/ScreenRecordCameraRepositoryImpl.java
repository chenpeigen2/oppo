package com.android.systemui.screencapture.record.camera.data.repository;

import android.util.Size;
import android.view.Surface;
import com.android.systemui.screencapture.record.camera.shared.model.CameraState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordCameraRepositoryImpl implements ScreenRecordCameraRepository {
    private final StateFlow cameraSubjectBounds;
    private final StateFlow isBackgroundColorAvailable;
    private final StateFlow isConnected;
    private final Flow errors = FlowKt.emptyFlow();
    private final StateFlow state = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(CameraState.Unavailable));

    public ScreenRecordCameraRepositoryImpl() {
        Boolean bool = Boolean.FALSE;
        this.isConnected = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool));
        this.cameraSubjectBounds = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(null));
        this.isBackgroundColorAvailable = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool));
    }

    @Override // com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository
    public StateFlow getCameraSubjectBounds() {
        return this.cameraSubjectBounds;
    }

    @Override // com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository
    public Flow getErrors() {
        return this.errors;
    }

    @Override // com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository
    public StateFlow getState() {
        return this.state;
    }

    @Override // com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository
    public StateFlow isBackgroundColorAvailable() {
        return this.isBackgroundColorAvailable;
    }

    @Override // com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository
    public Object isBackgroundColorSupported(Continuation continuation) {
        return Boxing.boxBoolean(false);
    }

    @Override // com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository
    public Object isCameraSupported(Continuation continuation) {
        return Boxing.boxBoolean(false);
    }

    @Override // com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository
    public StateFlow isConnected() {
        return this.isConnected;
    }

    @Override // com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository
    public Object isOnTapSupported(Continuation continuation) {
        return Boxing.boxBoolean(false);
    }

    @Override // com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository
    public Object onTap(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository
    public Object prepareStream(String str, int i, Continuation continuation) {
        return null;
    }

    @Override // com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository
    public Object setBackgroundColor(int i, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository
    public Object startStream(Surface surface, Size size, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository
    public Object stopStream(Continuation continuation) {
        return Unit.INSTANCE;
    }
}
