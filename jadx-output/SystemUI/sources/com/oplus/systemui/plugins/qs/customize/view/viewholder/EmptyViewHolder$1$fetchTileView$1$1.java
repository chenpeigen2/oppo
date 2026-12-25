package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import android.view.View;
import com.android.systemui.R;
import com.oplusos.systemui.common.model.Loc;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EmptyViewHolder$1$fetchTileView$1$1 implements View.OnClickListener {
    public /* synthetic */ Function1 $onClick;
    public /* synthetic */ EmptyViewHolder this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Function1 function1;
        Object tag = this.this$0.itemView.getTag(R.id.empty_view_holder_loc);
        Loc loc = tag instanceof Loc ? (Loc) tag : null;
        if (loc == null || (function1 = this.$onClick) == null) {
            return;
        }
        function1.invoke(loc);
    }
}
