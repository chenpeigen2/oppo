package com.oplus.systemui.plugins.qs.customize.view.tile;

import com.android.systemui.R;
import com.oplus.systemui.plugins.qs.customize.view.tile.QsLabelView;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class QsLabelView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QsLabelView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        QsLabelView qsLabelView = this.f$0;
        switch (i) {
            case 0:
                QsLabelView.Companion companion = QsLabelView.Companion;
                return qsLabelView.getResources().getDrawable(R.drawable.status_bar_qs_dual_tile_caret, null);
            default:
                QsLabelView.Companion companion2 = QsLabelView.Companion;
                return Integer.valueOf(qsLabelView.getResources().getDimensionPixelSize(R.dimen.qs_label_compound_drawable_width));
        }
    }
}
