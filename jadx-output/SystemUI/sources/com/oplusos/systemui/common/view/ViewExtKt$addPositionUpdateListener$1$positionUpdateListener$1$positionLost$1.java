package com.oplusos.systemui.common.view;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ViewExtKt$addPositionUpdateListener$1$positionUpdateListener$1$positionLost$1 implements Runnable {
    public /* synthetic */ FrameInfo $frameInfo;
    public /* synthetic */ long $frameNumber;
    public /* synthetic */ Function1 $positionUpdated;

    @Override // java.lang.Runnable
    public final void run() {
        this.$frameInfo.setFrameNumber(this.$frameNumber);
        this.$frameInfo.getRect().setEmpty();
        this.$positionUpdated.invoke(this.$frameInfo);
    }
}
