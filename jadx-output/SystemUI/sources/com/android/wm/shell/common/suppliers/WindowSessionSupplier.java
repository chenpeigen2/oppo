package com.android.wm.shell.common.suppliers;

import android.view.IWindowSession;
import android.view.WindowManagerGlobal;
import com.android.wm.shell.dagger.WMSingleton;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class WindowSessionSupplier implements Supplier<IWindowSession> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.function.Supplier
    public IWindowSession get() {
        return WindowManagerGlobal.getWindowSession();
    }
}
