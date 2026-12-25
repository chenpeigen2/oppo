package com.oplus.systemui.notification.row.menupanel.overlay;

import android.widget.PopupWindow;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuPopupPresenter$prepare$1$2 implements PopupWindow.OnDismissListener {
    public /* synthetic */ Function0 $onPopupDismissed;

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.$onPopupDismissed.invoke();
    }
}
