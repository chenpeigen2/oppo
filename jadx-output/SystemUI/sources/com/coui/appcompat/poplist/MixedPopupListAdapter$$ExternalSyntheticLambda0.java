package com.coui.appcompat.poplist;

import android.view.View;
import android.widget.AdapterView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MixedPopupListAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ MixedPopupListAdapter f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ PopupListItem f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MixedPopupListAdapter mixedPopupListAdapter = this.f$0;
        int i = this.f$1;
        PopupListItem popupListItem = this.f$2;
        AdapterView.OnItemClickListener onItemClickListener = mixedPopupListAdapter.mOnItemClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(null, view, i, popupListItem.getId());
        }
    }
}
