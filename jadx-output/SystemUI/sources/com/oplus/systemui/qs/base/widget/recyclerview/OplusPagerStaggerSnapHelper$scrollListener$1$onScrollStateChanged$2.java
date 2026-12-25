package com.oplus.systemui.qs.base.widget.recyclerview;

import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.widget.recyclerview.OplusPagerStaggerSnapHelper;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPagerStaggerSnapHelper$scrollListener$1$onScrollStateChanged$2 implements Runnable {
    public /* synthetic */ RecyclerView $recyclerView;
    public /* synthetic */ OplusPagerStaggerSnapHelper$scrollListener$1 this$0;
    public /* synthetic */ OplusPagerStaggerSnapHelper this$1;

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.$recyclerView;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(recyclerView.getScrollState(), "[onScrollStateChanged], scrollState=", ", ", "OplusPagerStaggerSnapHelper-->", "SystemUi--QuickSettings");
        }
        if (this.$recyclerView.getScrollState() == 0) {
            this.this$0.setScrolled(false);
            OplusPagerStaggerSnapHelper oplusPagerStaggerSnapHelper = this.this$1;
            OplusPagerStaggerSnapHelper.Companion companion = OplusPagerStaggerSnapHelper.Companion;
            oplusPagerStaggerSnapHelper.scrollToCurrPageCenter();
        }
    }
}
