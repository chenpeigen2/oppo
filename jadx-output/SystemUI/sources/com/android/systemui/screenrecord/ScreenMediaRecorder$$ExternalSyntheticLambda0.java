package com.android.systemui.screenrecord;

import android.media.MediaRecorder;
import java.io.Closeable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenMediaRecorder$$ExternalSyntheticLambda0 implements Closeable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaRecorder f$0;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IllegalStateException {
        int i = this.$r8$classId;
        MediaRecorder mediaRecorder = this.f$0;
        switch (i) {
            case 0:
                mediaRecorder.stop();
                break;
            default:
                mediaRecorder.release();
                break;
        }
    }
}
