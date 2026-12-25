package com.oplus.systemui.plugins.qs.customize.component;

import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSTilesComponent$tileAdapter$2$1$1 extends RecyclerView.AdapterDataObserver {
    public /* synthetic */ OplusQSTilesComponent this$0;

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeChanged(int i, int i2) {
        OplusQSTilesComponent oplusQSTilesComponent = this.this$0;
        Integer itemPageIndex = oplusQSTilesComponent.getCustomLayoutManager().getItemPageIndex(i);
        if (itemPageIndex != null) {
            int iIntValue = itemPageIndex.intValue();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", NotificationPanelViewController$$ExternalSyntheticOutline0.m(iIntValue, oplusQSTilesComponent.getCurrentPage(), ", currentPage= ", "OplusQSTilesComponent-->", FloatList$$ExternalSyntheticOutline0.m("[onItemRangeChanged] positionStart= ", i, i2, ", itemCount= ", ", pageIndex= ")));
            }
            oplusQSTilesComponent.getItemSpringAnimator().setChangeAnimatorDelay(iIntValue != oplusQSTilesComponent.getCurrentPage() ? 200L : 0L);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeInserted(int i, int i2) {
        OplusQSTilesComponent oplusQSTilesComponent = this.this$0;
        Integer itemPageIndex = oplusQSTilesComponent.getCustomLayoutManager().getItemPageIndex(i);
        if (itemPageIndex != null) {
            int iIntValue = itemPageIndex.intValue();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", NotificationPanelViewController$$ExternalSyntheticOutline0.m(iIntValue, oplusQSTilesComponent.getCurrentPage(), ", currentPage= ", "OplusQSTilesComponent-->", FloatList$$ExternalSyntheticOutline0.m("[onItemRangeInserted] positionStart= ", i, i2, ", itemCount=", ", pageIndex= ")));
            }
            oplusQSTilesComponent.getItemSpringAnimator().setAddAnimatorDelay(iIntValue != oplusQSTilesComponent.getCurrentPage() ? 200L : 0L);
        }
    }
}
