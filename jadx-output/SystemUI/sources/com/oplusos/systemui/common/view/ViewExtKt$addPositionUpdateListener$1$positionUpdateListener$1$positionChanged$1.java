package com.oplusos.systemui.common.view;

import android.os.Trace;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ViewExtKt$addPositionUpdateListener$1$positionUpdateListener$1$positionChanged$1 implements Runnable {
    public /* synthetic */ int $bottom;
    public /* synthetic */ FrameInfo $frameInfo;
    public /* synthetic */ long $frameNumber;
    public /* synthetic */ int $left;
    public /* synthetic */ Function1 $positionUpdated;
    public /* synthetic */ int $right;
    public /* synthetic */ int $top;

    @Override // java.lang.Runnable
    public final void run() {
        Trace.traceBegin(8L, "ViewExt-positionChanged");
        this.$frameInfo.setFrameNumber(this.$frameNumber);
        this.$frameInfo.getRect().set(this.$left, this.$top, this.$right, this.$bottom);
        this.$positionUpdated.invoke(this.$frameInfo);
        Trace.traceEnd(8L);
    }
}
