package com.android.systemui.screenrecord;

import android.media.projection.MediaProjection;
import java.io.Closeable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenMediaRecorder$$ExternalSyntheticLambda4 implements Closeable {
    public /* synthetic */ ScreenMediaRecorder f$0;
    public /* synthetic */ int f$1;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ScreenMediaRecorder screenMediaRecorder = this.f$0;
        int i = this.f$1;
        MediaProjection mediaProjection = screenMediaRecorder.mMediaProjection;
        if (i == 0) {
            mediaProjection.stop();
        } else {
            mediaProjection.stop(i);
        }
    }
}
