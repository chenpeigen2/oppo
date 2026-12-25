package com.android.systemui.media.controls.ui.controller;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaCarouselController$onDesiredLocationChanged$1$1$1 implements Runnable {
    public /* synthetic */ int $desiredLocation;
    public /* synthetic */ MediaCarouselController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.logger.logCarouselPosition(this.$desiredLocation);
    }
}
