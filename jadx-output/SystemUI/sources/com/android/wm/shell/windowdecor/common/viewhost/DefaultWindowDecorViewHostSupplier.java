package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.Context;
import android.view.Display;
import android.view.SurfaceControl;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DefaultWindowDecorViewHostSupplier implements WindowDecorViewHostSupplier<WindowDecorViewHost> {
    private final CoroutineScope mainScope;

    public DefaultWindowDecorViewHostSupplier(@ShellMainThread CoroutineScope coroutineScope) {
        this.mainScope = coroutineScope;
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier
    public WindowDecorViewHost acquire(Context context, Display display) {
        return new DefaultWindowDecorViewHost(context, this.mainScope, display, null, 8, null);
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier
    public void release(WindowDecorViewHost windowDecorViewHost, SurfaceControl.Transaction transaction) {
        windowDecorViewHost.release(transaction);
    }
}
