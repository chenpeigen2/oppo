package android.view;

import android.view.SurfaceControl;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SurfaceControlAddon$TransactionAddon {
    public static final SurfaceControlAddon$TransactionAddon INSTANCE = new SurfaceControlAddon$TransactionAddon();

    public final SurfaceControl.Transaction setVfxAnimation(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, List<? extends List<Float>> list) {
        return transaction.setVfxAnimation(surfaceControl, list);
    }
}
