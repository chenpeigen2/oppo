package com.android.systemui.controls.ui;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StatusBehavior$bind$msg$2 implements View.OnLongClickListener {
    public /* synthetic */ ControlWithState $cws;
    public /* synthetic */ StatusBehavior this$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        StatusBehavior statusBehavior = this.this$0;
        StatusBehavior.access$showNotFoundDialog(statusBehavior, statusBehavior.getCvh(), this.$cws);
        return true;
    }
}
