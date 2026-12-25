package com.android.systemui.deviceentry.data.repository;

import android.hardware.face.FaceManager;
import android.os.SystemClock;
import com.android.systemui.deviceentry.shared.model.FaceDetectionStatus;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryFaceAuthRepositoryImpl$detectionCallback$1 implements FaceManager.FaceDetectionCallback {
    public /* synthetic */ DeviceEntryFaceAuthRepositoryImpl this$0;

    public final void onFaceDetected(int i, int i2, boolean z) {
        this.this$0._isDetectRunning.setValue(Boolean.FALSE);
        this.this$0.faceAuthLogger.faceDetected();
        this.this$0._detectionStatus.setValue(new FaceDetectionStatus(i, i2, z, SystemClock.elapsedRealtime()));
    }
}
