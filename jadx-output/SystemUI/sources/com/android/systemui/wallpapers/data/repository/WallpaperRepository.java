package com.android.systemui.wallpapers.data.repository;

import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface WallpaperRepository {
    StateFlow getLockscreenWallpaperInfo();

    View getRootView();

    StateFlow getShouldSendFocalArea();

    StateFlow getWallpaperInfo();

    Flow getWallpaperSupportsAmbientMode();

    void sendLockScreenLayoutChangeCommand(RectF rectF);

    void sendTapCommand(PointF pointF);

    void setRootView(View view);
}
