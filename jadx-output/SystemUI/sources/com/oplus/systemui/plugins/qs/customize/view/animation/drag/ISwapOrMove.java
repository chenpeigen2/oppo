package com.oplus.systemui.plugins.qs.customize.view.animation.drag;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ISwapOrMove {
    boolean onAfterSwap(Object obj);

    void onAnimateAdd(Object obj, RecyclerView.ViewHolder viewHolder);

    void onBeforeSwap(List<Object> list);
}
