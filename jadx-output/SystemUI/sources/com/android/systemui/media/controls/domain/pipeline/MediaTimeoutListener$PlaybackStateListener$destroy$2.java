package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaController;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaTimeoutListener$PlaybackStateListener$destroy$2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaTimeoutListener.PlaybackStateListener this$0;

    public /* synthetic */ MediaTimeoutListener$PlaybackStateListener$destroy$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MediaController mediaController = this.this$0.mediaController;
                if (mediaController != null) {
                    mediaController.unregisterCallback(this.this$0);
                    break;
                }
                break;
            default:
                MediaController mediaController2 = this.this$0.mediaController;
                if (mediaController2 != null) {
                    mediaController2.unregisterCallback(this.this$0);
                    break;
                }
                break;
        }
    }
}
