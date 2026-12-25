package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.view.View;
import com.android.systemui.R;
import com.oplus.view.OplusSmoothRoundedManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCustomRowCloner$cloneBg$$inlined$doOnAttach$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ CloneContentView $contentView$inlined;
    public /* synthetic */ CloneContentView $this_doOnAttach;
    public /* synthetic */ OplusCustomRowCloner this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.$this_doOnAttach.removeOnAttachStateChangeListener(this);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OplusCustomRowCloner", "onViewAttachedToWindow, set clone contentView background drawable", null, 8);
        this.$contentView$inlined.setBackgroundDrawable(this.this$0.contextInner.getResources().getDrawable(OplusSmoothRoundedManager.isSmoothRadiusOn() ? R.drawable.notification_card_view_bg_ic_new : R.drawable.notification_card_view_bg_ic));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
