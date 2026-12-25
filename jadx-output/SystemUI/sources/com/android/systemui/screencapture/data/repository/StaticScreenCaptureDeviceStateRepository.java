package com.android.systemui.screencapture.data.repository;

import android.content.res.Resources;
import com.android.systemui.R;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StaticScreenCaptureDeviceStateRepository implements ScreenCaptureDeviceStateRepository {
    private final StateFlow isLargeScreen;

    public StaticScreenCaptureDeviceStateRepository(Resources resources) {
        this.isLargeScreen = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(Boolean.valueOf(resources.getBoolean(R.bool.config_enableLargeScreenScreencapture))));
    }

    @Override // com.android.systemui.screencapture.data.repository.ScreenCaptureDeviceStateRepository
    public StateFlow isLargeScreen() {
        return this.isLargeScreen;
    }
}
