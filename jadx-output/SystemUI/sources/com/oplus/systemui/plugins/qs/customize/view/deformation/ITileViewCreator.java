package com.oplus.systemui.plugins.qs.customize.view.deformation;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.plugins.qs.customize.view.tile.QsLabelView;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.viewholder.CellInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface ITileViewCreator {
    View fetchTileView(QsLabelView qsLabelView, SpanSize spanSize, boolean z);

    default CellInfo getCellInfo() {
        return null;
    }

    default CellCalculatorManager.LayoutConstraint getLayoutConstraint(Context context, SpanSize spanSize, boolean z, boolean z2, boolean z3) {
        return CellCalculatorManager.Companion.getInstance(context).getLayoutConstraint(spanSize, z, z2, z3);
    }

    default void onInnerViewChanged(View view) {
    }

    default void recycle(SpanSize spanSize, View view) {
    }
}
