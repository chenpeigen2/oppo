package com.oplus.systemui.shutdown;

import android.view.View;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialog;
import com.oplus.systemui.shutdown.ShutdownViewControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ShutdownViewControl$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ ShutdownViewControl f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ShutdownViewControl.OnCancelListener onCancelListener = this.f$0.mOnCancelListener;
        if (onCancelListener != null) {
            ((OplusGlobalActionsDialog.AnonymousClass3) onCancelListener).onCancel();
        }
    }
}
