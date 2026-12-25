package com.android.systemui.screenrecord.data.repository;

import com.android.systemui.screenrecord.shared.model.ScreenRecordingParameters;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ScreenRecordingStartStopRepository {
    void startRecording(ScreenRecordingParameters screenRecordingParameters);

    void stopRecording(int i);
}
