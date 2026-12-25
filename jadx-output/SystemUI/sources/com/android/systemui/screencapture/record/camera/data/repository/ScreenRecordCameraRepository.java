package com.android.systemui.screencapture.record.camera.data.repository;

import android.util.Size;
import android.view.Surface;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ScreenRecordCameraRepository {
    StateFlow getCameraSubjectBounds();

    Flow getErrors();

    StateFlow getState();

    StateFlow isBackgroundColorAvailable();

    Object isBackgroundColorSupported(Continuation continuation);

    Object isCameraSupported(Continuation continuation);

    StateFlow isConnected();

    Object isOnTapSupported(Continuation continuation);

    Object onTap(Continuation continuation);

    Object prepareStream(String str, int i, Continuation continuation);

    Object setBackgroundColor(int i, Continuation continuation);

    Object startStream(Surface surface, Size size, Continuation continuation);

    Object stopStream(Continuation continuation);
}
