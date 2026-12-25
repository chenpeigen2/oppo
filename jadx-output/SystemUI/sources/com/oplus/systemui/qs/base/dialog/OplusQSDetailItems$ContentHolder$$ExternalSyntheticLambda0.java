package com.oplus.systemui.qs.base.dialog;

import android.view.View;
import com.oplus.systemui.qs.base.dialog.OplusQSDetailItems;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSDetailItems$ContentHolder$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSDetailItems.ContentHolder f$0;
    public /* synthetic */ OplusQSDetailItems.Item f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                OplusQSDetailItems.ContentHolder contentHolder = this.f$0;
                OplusQSDetailItems.Item item = this.f$1;
                OplusQSDetailItems.Callback callback = contentHolder.this$0.mCallback;
                if (callback != null) {
                    callback.onDetailItemClick(item);
                    break;
                }
                break;
            default:
                OplusQSDetailItems.ContentHolder contentHolder2 = this.f$0;
                OplusQSDetailItems.Item item2 = this.f$1;
                OplusQSDetailItems.Callback callback2 = contentHolder2.this$0.mCallback;
                if (callback2 != null) {
                    callback2.onDetailItemDisconnect(item2);
                    break;
                }
                break;
        }
    }
}
