package com.oplus.systemui.plugins.qs.customize.view.viewholder.preview;

import android.view.ViewGroup;
import com.oplus.systemui.plugins.qs.widget.OplusPreviewTileViewInfoProvider;
import com.oplus.systemui.qs.base.widget.QsViewBackgroundProxy;
import com.oplus.systemui.qs.base.widget.QsViewOutlineProvider;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PreViewBigTileViewHolder$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PreViewBigTileViewHolder f$0;

    public /* synthetic */ PreViewBigTileViewHolder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        PreViewBigTileViewHolder preViewBigTileViewHolder = this.f$0;
        switch (i) {
            case 0:
                int i2 = PreViewBigTileViewHolder.$r8$clinit;
                ViewGroup viewGroup = preViewBigTileViewHolder.backgroundLayout;
                if (viewGroup == null) {
                    viewGroup = null;
                }
                QsViewOutlineProvider.QsViewRoundRectOutlineProvider qsViewRoundRectOutlineProvider = new QsViewOutlineProvider.QsViewRoundRectOutlineProvider(viewGroup, PreViewBigTileViewHolder$bgViewInfoProvider$2$1.INSTANCE);
                ViewGroup viewGroup2 = preViewBigTileViewHolder.backgroundLayout;
                return new OplusPreviewTileViewInfoProvider(qsViewRoundRectOutlineProvider, viewGroup2 != null ? viewGroup2 : null);
            default:
                return QsViewBackgroundProxy.Companion.getQsStaticViewBackgroundProxy(preViewBigTileViewHolder.getBgViewInfoProvider());
        }
    }
}
