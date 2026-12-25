package com.oplus.zoom;

import android.annotation.Nullable;
import android.content.res.Configuration;
import android.os.Bundle;
import com.android.wm.shell.shared.annotations.ExternalThread;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExternalThread
/* loaded from: classes4.dex */
public interface IZoom {
    void hideZoomWindow(int i);

    void onConfigChanged(Configuration configuration);

    void requestChangeZoomState(int i, int i2);

    void startZoomWindow(int i, @Nullable Bundle bundle);
}
