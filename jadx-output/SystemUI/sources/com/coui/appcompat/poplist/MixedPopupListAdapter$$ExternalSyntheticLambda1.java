package com.coui.appcompat.poplist;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MixedPopupListAdapter$$ExternalSyntheticLambda1 implements View.OnLongClickListener {
    public /* synthetic */ MixedPopupListAdapter f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ PopupListItem f$2;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        return this.f$0.mOnItemLongClickListener.onItemLongClick(null, view, this.f$1, this.f$2.getId());
    }
}
