package com.android.systemui.media.controls.ui.view;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaCarouselScrollHandler$onFling$2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View $view;
    public /* synthetic */ MediaCarouselScrollHandler this$0;

    public /* synthetic */ MediaCarouselScrollHandler$onFling$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.scrollView.smoothScrollTo(this.$view.getLeft(), this.this$0.scrollView.getScrollY());
                break;
            default:
                this.this$0.scrollView.smoothScrollTo(this.$view.getLeft(), this.this$0.scrollView.getScrollY());
                break;
        }
    }
}
