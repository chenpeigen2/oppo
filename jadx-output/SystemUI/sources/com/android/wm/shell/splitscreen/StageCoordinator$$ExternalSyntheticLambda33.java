package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda33 implements SplitScreenTransitions.TransitionConsumedCallback {
    public /* synthetic */ StageCoordinator f$0;
    public /* synthetic */ List f$1;

    @Override // com.android.wm.shell.splitscreen.SplitScreenTransitions.TransitionConsumedCallback
    public final void onConsumed(boolean z, SurfaceControl.Transaction transaction) {
        this.f$0.lambda$onLayoutSizeChanged$38(this.f$1, z, transaction);
    }
}
