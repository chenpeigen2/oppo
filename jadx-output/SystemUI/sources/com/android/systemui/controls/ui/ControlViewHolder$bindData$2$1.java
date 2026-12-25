package com.android.systemui.controls.ui;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlViewHolder$bindData$2$1 implements View.OnLongClickListener {
    public /* synthetic */ ControlViewHolder this$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.this$0.getControlActionCoordinator().longPress(this.this$0);
        return true;
    }
}
