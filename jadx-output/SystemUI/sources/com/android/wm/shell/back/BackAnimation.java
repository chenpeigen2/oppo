package com.android.wm.shell.back;

import com.android.wm.shell.shared.annotations.ExternalThread;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExternalThread
/* loaded from: classes4.dex */
public interface BackAnimation {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TopUiRequest {
        void requestTopUi(boolean z, String str);
    }

    void onBackMotion(float f, float f2, int i, int i2, int i3);

    void onThresholdCrossed();

    void setOpenSmartSideBarState(boolean z);

    void setPilferPointerCallback(Runnable runnable);

    void setStatusBarCustomizer(StatusBarCustomizer statusBarCustomizer);

    void setSwipeThresholds(float f, float f2, float f3);

    void setTopUiRequestCallback(TopUiRequest topUiRequest);

    void setTriggerBack(boolean z);
}
