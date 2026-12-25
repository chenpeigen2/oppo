package com.android.systemui.statusbar.quickactions.av.domain.interactor;

import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AvControlsChipInteractor {
    void closeApp(String str);

    StateFlow getCameraBlocked();

    StateFlow getMicrophoneBlocked();

    StateFlow getModel();

    StateFlow isShowingAvChip();

    void manageApp(String str);

    void openPrivacyDashboard();

    void setCameraBlocked(boolean z);

    void setMicrophoneBlocked(boolean z);
}
