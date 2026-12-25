package com.android.systemui.volume.dialog.ringer.ui.binder;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogRingerViewBinder$onAttachStateChangeListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ VolumeDialogRingerViewBinder this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        if (((Boolean) this.this$0.windowRootViewBlurInteractor.isBlurCurrentlySupported().getValue()).booleanValue()) {
            VolumeDialogRingerViewBinder.access$startEarlyWakeup(this.this$0);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        if (((Boolean) this.this$0.windowRootViewBlurInteractor.isBlurCurrentlySupported().getValue()).booleanValue()) {
            VolumeDialogRingerViewBinder.access$endEarlyWakeup(this.this$0);
        }
    }
}
