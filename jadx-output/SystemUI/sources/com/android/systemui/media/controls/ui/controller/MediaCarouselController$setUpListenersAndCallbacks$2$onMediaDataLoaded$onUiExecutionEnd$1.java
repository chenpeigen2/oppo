package com.android.systemui.media.controls.ui.controller;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaCarouselController$setUpListenersAndCallbacks$2$onMediaDataLoaded$onUiExecutionEnd$1 implements Runnable {
    public /* synthetic */ boolean $immediately;
    public /* synthetic */ MediaCarouselController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$immediately) {
            this.this$0.getUpdateHostVisibility().invoke();
        }
    }
}
