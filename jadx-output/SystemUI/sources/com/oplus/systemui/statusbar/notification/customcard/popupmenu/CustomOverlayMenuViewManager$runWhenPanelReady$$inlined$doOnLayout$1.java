package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CustomOverlayMenuViewManager$runWhenPanelReady$$inlined$doOnLayout$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ Function0 $action$inlined$1;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        this.$action$inlined$1.invoke();
    }
}
