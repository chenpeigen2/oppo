package com.android.systemui.flashlight.data.repository;

import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FlashlightRepository {
    boolean getDeviceSupportsFlashlight();

    StateFlow getState();

    void setEnabled(boolean z);

    void setLevel(int i);

    void setTemporaryLevel(int i);
}
