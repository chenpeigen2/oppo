package com.oplus.systemui.plugins.qs.customize.view.viewholder.preview;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PreViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View $this_doOnAttach;
    public /* synthetic */ PreViewBigTileViewHolder this$0;

    public /* synthetic */ PreViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$1(int i) {
        this.$r8$classId = i;
    }

    private final void onViewAttachedToWindow$com$oplus$systemui$plugins$qs$customize$view$viewholder$preview$PreViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnDetach$1(View view) {
    }

    private final void onViewDetachedFromWindow$com$oplus$systemui$plugins$qs$customize$view$viewholder$preview$PreViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$1(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.$r8$classId) {
            case 0:
                this.$this_doOnAttach.removeOnAttachStateChangeListener(this);
                this.this$0.getBgViewBackgroundProxy().onBackgroundAttach();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.$r8$classId) {
            case 0:
                break;
            default:
                this.$this_doOnAttach.removeOnAttachStateChangeListener(this);
                this.this$0.getBgViewBackgroundProxy().onBackgroundDetach();
                break;
        }
    }
}
