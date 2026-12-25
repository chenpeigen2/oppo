package com.android.systemui.media.controls.ui.controller;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaCarouselController$setUpListenersAndCallbacks$3 implements View.OnLayoutChangeListener {
    public /* synthetic */ MediaCarouselController this$0;

    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    @Override // android.view.View.OnLayoutChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
        /*
            r0 = this;
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r1 = r0.this$0
            int r2 = r1.mediaFrameHeight
            android.view.ViewGroup r1 = r1.getMediaFrame()
            int r1 = r1.getHeight()
            if (r2 != r1) goto L1c
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r1 = r0.this$0
            int r2 = r1.mediaFrameWidth
            android.view.ViewGroup r1 = r1.getMediaFrame()
            int r1 = r1.getWidth()
            if (r2 == r1) goto L4d
        L1c:
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r1 = r0.this$0
            android.view.ViewGroup r2 = r1.getMediaFrame()
            int r2 = r2.getHeight()
            r1.mediaFrameHeight = r2
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r1 = r0.this$0
            android.view.ViewGroup r2 = r1.getMediaFrame()
            int r2 = r2.getWidth()
            r1.mediaFrameWidth = r2
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r1 = r0.this$0
            com.android.systemui.media.controls.ui.controller.MediaCarouselControllerLogger r1 = com.android.systemui.media.controls.ui.controller.MediaCarouselController.access$getDebugLogger$p(r1)
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r2 = r0.this$0
            android.view.ViewGroup r2 = r2.getMediaFrame()
            android.graphics.Rect r2 = com.android.systemui.util.ConvenienceExtensionsKt.getBoundsOnScreen(r2)
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r3 = r0.this$0
            int r3 = r3.desiredLocation
            java.lang.String r4 = "layout change"
            r1.logMediaBounds(r4, r2, r3)
        L4d:
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r0 = r0.this$0
            r0.updatePageIndicatorLocation()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaCarouselController$setUpListenersAndCallbacks$3.onLayoutChange(android.view.View, int, int, int, int, int, int, int, int):void");
    }
}
