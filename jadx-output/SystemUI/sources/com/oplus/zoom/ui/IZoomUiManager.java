package com.oplus.zoom.ui;

import android.app.ActivityManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.oplus.zoom.common.ZoomPositionInfo;
import com.oplus.zoom.ui.floathandle.FloatHandleInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExternalThread
/* loaded from: classes4.dex */
public interface IZoomUiManager {
    void addFloatHandle(FloatHandleInfo floatHandleInfo);

    void dismissSnackBar();

    FloatHandleInfo getFloatHandleInfo(int i);

    Rect getFloatHandleRegion(Rect rect, float f);

    void hideAllTipsView();

    void onConfigChanged(Configuration configuration);

    void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo);

    void removeFloatHandle(int i);

    void showCompatibilityToast(int i, int i2, String str, String str2, Bundle bundle);

    void showTipsOnZoomWindowShow(ZoomPositionInfo zoomPositionInfo, boolean z);

    void showTipsOnZoomWindowShow(ZoomPositionInfo zoomPositionInfo, boolean z, boolean z2);
}
