package com.oplus.systemui.notification.row.menupanel.overlay;

import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationOverlayMenuViewManager$resolveDismissTarget$$inlined$doOnAttach$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ Function1 $action$inlined;
    public /* synthetic */ ExpandableNotificationRow $replacementRow$inlined;
    public /* synthetic */ ExpandableNotificationRow $this_doOnAttach;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.$this_doOnAttach.removeOnAttachStateChangeListener(this);
        this.$action$inlined.invoke(this.$replacementRow$inlined);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
