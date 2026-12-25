package com.android.systemui.controls.ui;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsUiControllerImpl$createControlsSpaceFrame$1$1 implements View.OnClickListener {
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Runnable runnable = this.this$0.onDismiss;
        if (runnable == null) {
            runnable = null;
        }
        runnable.run();
    }
}
