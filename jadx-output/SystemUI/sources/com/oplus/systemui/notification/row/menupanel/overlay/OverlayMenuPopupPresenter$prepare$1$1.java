package com.oplus.systemui.notification.row.menupanel.overlay;

import android.view.View;
import android.widget.AdapterView;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuPopupPresenter$prepare$1$1 implements AdapterView.OnItemClickListener {
    public /* synthetic */ Function1 $onItemClick;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.$onItemClick.invoke(Integer.valueOf(i));
    }
}
