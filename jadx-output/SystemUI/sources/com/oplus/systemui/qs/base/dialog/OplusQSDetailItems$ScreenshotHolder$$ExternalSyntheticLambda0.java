package com.oplus.systemui.qs.base.dialog;

import android.view.View;
import com.oplus.systemui.qs.base.dialog.OplusQSDetailItems;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSDetailItems.BaseHolder f$0;
    public /* synthetic */ OplusQSDetailItems.Item f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                OplusQSDetailItems.ScreenshotHolder screenshotHolder = (OplusQSDetailItems.ScreenshotHolder) this.f$0;
                OplusQSDetailItems.Item item = this.f$1;
                OplusQSDetailItems.Callback callback = screenshotHolder.this$0.mCallback;
                if (callback != null) {
                    callback.onDetailItemClick(item);
                    break;
                }
                break;
            case 1:
                OplusQSDetailItems.RoundContentHolder roundContentHolder = (OplusQSDetailItems.RoundContentHolder) this.f$0;
                OplusQSDetailItems.Item item2 = this.f$1;
                OplusQSDetailItems.Callback callback2 = roundContentHolder.this$0.mCallback;
                if (callback2 != null) {
                    callback2.onDetailItemClick(item2);
                    break;
                }
                break;
            case 2:
                OplusQSDetailItems.TitleCheckHolder titleCheckHolder = (OplusQSDetailItems.TitleCheckHolder) this.f$0;
                OplusQSDetailItems.Item item3 = this.f$1;
                OplusQSDetailItems oplusQSDetailItems = titleCheckHolder.this$0;
                int i = OplusQSDetailItems.$r8$clinit;
                if (oplusQSDetailItems.isItemsList()) {
                    for (OplusQSDetailItems.Item item4 : oplusQSDetailItems.mListItems) {
                        item4.active = item4.tag == item3.tag;
                    }
                    OplusQSDetailItems.Callback callback3 = oplusQSDetailItems.mCallback;
                    if (callback3 != null) {
                        callback3.onDetailItemClick(item3);
                    }
                    oplusQSDetailItems.notifyDataSetChanged(true);
                    break;
                }
                break;
            default:
                OplusQSDetailItems.TitleMediaCheckHolder titleMediaCheckHolder = (OplusQSDetailItems.TitleMediaCheckHolder) this.f$0;
                OplusQSDetailItems.Item item5 = this.f$1;
                OplusQSDetailItems oplusQSDetailItems2 = titleMediaCheckHolder.this$0;
                OplusQSDetailItems.Item[] itemArr = oplusQSDetailItems2.mItems;
                if (itemArr != null && itemArr.length > 0) {
                    for (OplusQSDetailItems.Item item6 : itemArr) {
                        item6.active = false;
                    }
                    item5.active = !item5.active;
                    OplusQSDetailItems.Callback callback4 = oplusQSDetailItems2.mCallback;
                    if (callback4 != null) {
                        callback4.onDetailItemClick(item5);
                        break;
                    }
                }
                break;
        }
    }
}
