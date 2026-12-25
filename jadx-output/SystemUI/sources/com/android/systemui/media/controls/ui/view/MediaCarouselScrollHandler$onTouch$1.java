package com.android.systemui.media.controls.ui.view;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaCarouselScrollHandler$onTouch$1 implements Runnable {
    public /* synthetic */ int $newScrollX;
    public /* synthetic */ MediaCarouselScrollHandler this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.scrollView.smoothScrollTo(this.$newScrollX, this.this$0.scrollView.getScrollY());
    }
}
