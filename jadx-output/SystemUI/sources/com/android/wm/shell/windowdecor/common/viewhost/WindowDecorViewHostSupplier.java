package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.Context;
import android.view.Display;
import android.view.SurfaceControl;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface WindowDecorViewHostSupplier<T extends WindowDecorViewHost> {
    T acquire(Context context, Display display);

    void release(T t, SurfaceControl.Transaction transaction);
}
