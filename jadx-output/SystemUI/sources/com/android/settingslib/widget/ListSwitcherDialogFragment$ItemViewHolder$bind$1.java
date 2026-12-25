package com.android.settingslib.widget;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListSwitcherDialogFragment$ItemViewHolder$bind$1 implements View.OnClickListener {
    public /* synthetic */ ListDialogItemInfo $item;
    public /* synthetic */ Function1 $itemListener;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.$itemListener.invoke(this.$item);
    }
}
