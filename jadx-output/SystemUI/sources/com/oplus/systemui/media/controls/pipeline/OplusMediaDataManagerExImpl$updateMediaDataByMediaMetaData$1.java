package com.oplus.systemui.media.controls.pipeline;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaDataManagerExImpl$updateMediaDataByMediaMetaData$1 implements Callable {
    public /* synthetic */ long $duration;
    public /* synthetic */ Ref$ObjectRef $song;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object obj = this.$song.element;
        long j = this.$duration;
        return "onMetaDataChanged(MediaStyle): " + obj + ", " + j + ", " + j;
    }
}
