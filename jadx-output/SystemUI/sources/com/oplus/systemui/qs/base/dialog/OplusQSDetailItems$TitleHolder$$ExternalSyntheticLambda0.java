package com.oplus.systemui.qs.base.dialog;

import android.view.View;
import com.oplus.systemui.qs.base.dialog.OplusQSDetailItems;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSDetailItems$TitleHolder$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ OplusQSDetailItems.TitleHolder f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OplusQSDetailItems oplusQSDetailItems = OplusQSDetailItems.this;
        if (oplusQSDetailItems.mCallback != null) {
            oplusQSDetailItems.setRefreshing(true);
            oplusQSDetailItems.mCallback.onRefresh$1();
        }
    }
}
