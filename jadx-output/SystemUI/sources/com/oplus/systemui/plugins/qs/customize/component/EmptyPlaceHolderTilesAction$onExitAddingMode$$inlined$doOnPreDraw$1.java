package com.oplus.systemui.plugins.qs.customize.component;

import com.oplus.systemui.qs.base.widget.recyclerview.StaggeredPagerLayoutManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EmptyPlaceHolderTilesAction$onExitAddingMode$$inlined$doOnPreDraw$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean $withAnimation$inlined;
    public /* synthetic */ EmptyPlaceHolderTilesAction this$0;

    public /* synthetic */ EmptyPlaceHolderTilesAction$onExitAddingMode$$inlined$doOnPreDraw$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StaggeredPagerLayoutManager staggeredPagerLayoutManager = this.this$0.layoutManager;
                (staggeredPagerLayoutManager != null ? staggeredPagerLayoutManager : null).enablePlaceHolder(false, this.$withAnimation$inlined);
                break;
            default:
                StaggeredPagerLayoutManager staggeredPagerLayoutManager2 = this.this$0.layoutManager;
                (staggeredPagerLayoutManager2 != null ? staggeredPagerLayoutManager2 : null).enablePlaceHolder(true, this.$withAnimation$inlined);
                break;
        }
    }
}
