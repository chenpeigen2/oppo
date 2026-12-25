package com.oplus.systemui.plugins.qs.customize.view.viewholder.preview;

import android.widget.ImageView;
import com.oplus.systemui.plugins.qs.widget.OplusPreviewTileViewInfoProvider;
import com.oplus.systemui.qs.base.widget.QsViewBackgroundProxy;
import com.oplus.systemui.qs.base.widget.QsViewOutlineProvider;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PreViewResourceViewHolder$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PreViewResourceViewHolder f$0;

    public /* synthetic */ PreViewResourceViewHolder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        PreViewResourceViewHolder preViewResourceViewHolder = this.f$0;
        switch (i) {
            case 0:
                int i2 = PreViewResourceViewHolder.$r8$clinit;
                ImageView imageView = preViewResourceViewHolder.resourceHolderView;
                if (imageView == null) {
                    imageView = null;
                }
                QsViewOutlineProvider.QsViewRoundRectOutlineProvider qsViewRoundRectOutlineProvider = new QsViewOutlineProvider.QsViewRoundRectOutlineProvider(imageView, PreViewResourceViewHolder$bgViewInfoProvider$2$1.INSTANCE);
                ImageView imageView2 = preViewResourceViewHolder.resourceHolderView;
                return new OplusPreviewTileViewInfoProvider(qsViewRoundRectOutlineProvider, imageView2 != null ? imageView2 : null);
            default:
                return QsViewBackgroundProxy.Companion.getQsStaticViewBackgroundProxy(preViewResourceViewHolder.getBgViewInfoProvider());
        }
    }
}
