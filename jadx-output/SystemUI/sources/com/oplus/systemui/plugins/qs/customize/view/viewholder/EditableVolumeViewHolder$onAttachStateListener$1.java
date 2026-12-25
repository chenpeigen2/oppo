package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EditableVolumeViewHolder$onAttachStateListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ EditableVolumeViewHolder this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.this$0.getQsVolume().registerCallbacks();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.this$0.getQsVolume().unregisterCallbacks();
        this.this$0.getQsVolume().disableShowVolumeDialog(false);
    }
}
