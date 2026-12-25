package com.oplus.systemui.plugins.qs.customize.component;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimator;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSPersonalComponent$animationListener$1 implements OplusItemSpringAnimator.RecyclerViewAnimationListener {
    public /* synthetic */ OplusQSPersonalComponent this$0;

    @Override // com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimator.RecyclerViewAnimationListener
    public final boolean onAnimateAdd(RecyclerView.ViewHolder viewHolder) {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSPersonalComponent", "onAnimateAdd: " + viewHolder, null, 8);
        OplusQSPersonalComponent oplusQSPersonalComponent = this.this$0;
        Function2 function2 = oplusQSPersonalComponent.onAdd;
        if (function2 != null) {
            return ((Boolean) function2.invoke(oplusQSPersonalComponent.getTileAdapter().getDataList().get(viewHolder.getAbsoluteAdapterPosition()), viewHolder)).booleanValue();
        }
        return false;
    }
}
