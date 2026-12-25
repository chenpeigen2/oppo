package com.oplus.systemui.qs.tiles;

import com.oplus.systemui.qs.base.dialog.OplusQSDetailItems;
import com.oplus.systemui.qs.tiles.ScreenRecorderTile;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScreenRecorderTile$OplusScreenRecordDetailAdapter$updateItem$2 implements OplusQSDetailItems.Callback {
    public /* synthetic */ List $list;
    public /* synthetic */ ScreenRecorderTile this$0;

    @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.Callback
    public final void onDetailItemClick(OplusQSDetailItems.Item item) {
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends OplusQSDetailItems.Item>) this.$list, item);
        ScreenRecorderTile screenRecorderTile = this.this$0;
        if (iIndexOf == 0) {
            ScreenRecorderTile.Companion companion = ScreenRecorderTile.Companion;
            screenRecorderTile.startRecording(false);
        } else {
            ScreenRecorderTile.Companion companion2 = ScreenRecorderTile.Companion;
            screenRecorderTile.startRecording(true);
        }
    }

    @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.Callback
    public final void onDetailItemDisconnect(OplusQSDetailItems.Item item) {
    }
}
