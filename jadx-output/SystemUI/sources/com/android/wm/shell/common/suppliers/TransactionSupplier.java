package com.android.wm.shell.common.suppliers;

import android.view.SurfaceControl;
import com.android.wm.shell.dagger.WMSingleton;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes2.dex */
public final class TransactionSupplier implements Supplier<SurfaceControl.Transaction> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.function.Supplier
    public SurfaceControl.Transaction get() {
        return new SurfaceControl.Transaction();
    }
}
