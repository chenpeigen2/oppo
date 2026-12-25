package com.android.wm.shell.onehanded;

import android.view.SurfaceControl;
import com.android.wm.shell.onehanded.OneHandedSurfaceTransactionHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BackgroundWindowManager$$ExternalSyntheticLambda0 implements OneHandedSurfaceTransactionHelper.SurfaceControlTransactionFactory {
    @Override // com.android.wm.shell.onehanded.OneHandedSurfaceTransactionHelper.SurfaceControlTransactionFactory
    public final SurfaceControl.Transaction getTransaction() {
        return new SurfaceControl.Transaction();
    }
}
