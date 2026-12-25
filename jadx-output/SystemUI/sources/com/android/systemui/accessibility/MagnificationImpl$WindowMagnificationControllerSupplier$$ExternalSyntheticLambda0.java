package com.android.systemui.accessibility;

import android.content.Context;
import android.view.SurfaceControlViewHost;
import android.window.InputTransferToken;
import com.android.systemui.accessibility.MagnificationImpl;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MagnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DisplayIdIndexSupplier f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.$r8$classId;
        DisplayIdIndexSupplier displayIdIndexSupplier = this.f$0;
        switch (i) {
            case 0:
                Context context = ((MagnificationImpl.WindowMagnificationControllerSupplier) displayIdIndexSupplier).mContext;
                return new SurfaceControlViewHost(context, context.getDisplay(), new InputTransferToken(), "Magnification");
            default:
                Context context2 = ((MagnificationImpl.FullscreenMagnificationControllerSupplier) displayIdIndexSupplier).mContext;
                return new SurfaceControlViewHost(context2, context2.getDisplay(), new InputTransferToken(), "Magnification");
        }
    }
}
