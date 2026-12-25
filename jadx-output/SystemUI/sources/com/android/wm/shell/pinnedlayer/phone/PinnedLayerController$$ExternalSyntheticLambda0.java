package com.android.wm.shell.pinnedlayer.phone;

import android.app.TaskInfo;
import android.view.SurfaceControl;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PinnedLayerController$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ PinnedLayerController f$0;
    public /* synthetic */ TaskInfo f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return PinnedLayerController.onDragEnded$lambda$5(this.f$0, this.f$1, (SurfaceControl.Transaction) obj);
    }
}
