package com.android.systemui.screenrecord;

import android.media.MediaRecorder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenMediaRecorder$$ExternalSyntheticLambda6 implements MediaRecorder.OnInfoListener {
    public /* synthetic */ ScreenMediaRecorder f$0;

    @Override // android.media.MediaRecorder.OnInfoListener
    public final void onInfo(MediaRecorder mediaRecorder, int i, int i2) {
        this.f$0.mListener.onInfo(i);
    }
}
