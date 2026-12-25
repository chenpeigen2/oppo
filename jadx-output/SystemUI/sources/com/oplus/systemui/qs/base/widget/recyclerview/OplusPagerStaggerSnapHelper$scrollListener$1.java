package com.oplus.systemui.qs.base.widget.recyclerview;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPagerStaggerSnapHelper$scrollListener$1 extends RecyclerView.OnScrollListener {
    public boolean scrolled;
    public /* synthetic */ OplusPagerStaggerSnapHelper this$0;

    public final boolean getScrolled() {
        return this.scrolled;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        OplusPagerStaggerSnapHelper oplusPagerStaggerSnapHelper = this.this$0;
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            oplusPagerStaggerSnapHelper.getOffsetXSpringAnimation().cancel();
            oplusPagerStaggerSnapHelper.getOffsetYSpringAnimation().cancel();
            return;
        }
        if (i == 2) {
            this.scrolled = true;
            return;
        }
        if (i == 0 && this.scrolled) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusPagerStaggerSnapHelper-->[onScrollStateChanged], post scrollToCurrPageCenter() ");
            }
            OplusPagerStaggerSnapHelper$scrollListener$1$onScrollStateChanged$2 oplusPagerStaggerSnapHelper$scrollListener$1$onScrollStateChanged$2 = new OplusPagerStaggerSnapHelper$scrollListener$1$onScrollStateChanged$2();
            oplusPagerStaggerSnapHelper$scrollListener$1$onScrollStateChanged$2.$recyclerView = recyclerView;
            oplusPagerStaggerSnapHelper$scrollListener$1$onScrollStateChanged$2.this$0 = this;
            oplusPagerStaggerSnapHelper$scrollListener$1$onScrollStateChanged$2.this$1 = oplusPagerStaggerSnapHelper;
            VarHandle.storeStoreFence();
            recyclerView.post(oplusPagerStaggerSnapHelper$scrollListener$1$onScrollStateChanged$2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.scrolled = true;
    }

    public final void setScrolled(boolean z) {
        this.scrolled = z;
    }
}
