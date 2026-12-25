package com.android.systemui.qs.deprecated;

import com.android.systemui.qs.deprecated.PagedTileLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PagedTileLayout$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ PagedTileLayout$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                PagedTileLayout pagedTileLayout = (PagedTileLayout) this.f$0;
                int i = this.f$1;
                PagedTileLayout$$ExternalSyntheticLambda1 pagedTileLayout$$ExternalSyntheticLambda1 = PagedTileLayout.SCROLL_CUBIC;
                pagedTileLayout.setCurrentItem(i, true);
                pagedTileLayout.setOffscreenPageLimit(1);
                break;
            case 1:
                PagedTileLayout pagedTileLayout2 = (PagedTileLayout) this.f$0;
                pagedTileLayout2.mPageIndicator.setDotsCount(this.f$1);
                break;
            default:
                PagedTileLayout.AnonymousClass2 anonymousClass2 = (PagedTileLayout.AnonymousClass2) this.f$0;
                anonymousClass2.this$0.mPageIndicator.setCurrentPosition(this.f$1);
                break;
        }
    }
}
