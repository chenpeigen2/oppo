package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaTimeoutListener$onMediaDataLoaded$2$1 implements Runnable {
    public /* synthetic */ MediaData $data;
    public /* synthetic */ MediaTimeoutListener.PlaybackStateListener $it;
    public /* synthetic */ String $key;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaTimeoutListener this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$onMediaDataLoaded$2$1$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $key;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ MediaTimeoutListener this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    MediaTimeoutListener.PlaybackStateListener playbackStateListener = (MediaTimeoutListener.PlaybackStateListener) this.this$0.mediaListeners.get(this.$key);
                    if (playbackStateListener != null && playbackStateListener.isPlaying$1()) {
                        this.this$0.logger.logDelayedUpdate(this.$key);
                        this.this$0.getTimeoutCallback().invoke(this.$key, Boolean.FALSE);
                        break;
                    }
                    break;
                default:
                    MediaTimeoutListener.PlaybackStateListener playbackStateListener2 = (MediaTimeoutListener.PlaybackStateListener) this.this$0.mediaListeners.get(this.$key);
                    if (playbackStateListener2 != null && playbackStateListener2.isPlaying$1()) {
                        this.this$0.logger.logDelayedUpdate(this.$key);
                        this.this$0.getTimeoutCallback().invoke(this.$key, Boolean.FALSE);
                        break;
                    }
                    break;
            }
        }
    }

    public /* synthetic */ MediaTimeoutListener$onMediaDataLoaded$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                boolean zIsPlaying$1 = this.$it.isPlaying$1();
                this.this$0.logger.logUpdateListener(this.$key, zIsPlaying$1);
                this.$it.setMediaData(this.$data);
                this.$it.setKey(this.$key);
                this.this$0.mediaListeners.put(this.$key, this.$it);
                if (zIsPlaying$1 != this.$it.isPlaying$1()) {
                    DelayableExecutor delayableExecutor = this.this$0.mainExecutor;
                    MediaTimeoutListener mediaTimeoutListener = this.this$0;
                    String str = this.$key;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.this$0 = mediaTimeoutListener;
                    anonymousClass1.$key = str;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
                    break;
                }
                break;
            default:
                boolean zIsPlaying$12 = this.$it.isPlaying$1();
                this.this$0.logger.logUpdateListener(this.$key, zIsPlaying$12);
                this.$it.setMediaData(this.$data);
                if (zIsPlaying$12 != this.$it.isPlaying$1()) {
                    DelayableExecutor delayableExecutor2 = this.this$0.mainExecutor;
                    MediaTimeoutListener mediaTimeoutListener2 = this.this$0;
                    String str2 = this.$key;
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
                    anonymousClass12.this$0 = mediaTimeoutListener2;
                    anonymousClass12.$key = str2;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor2).execute(anonymousClass12);
                    break;
                }
                break;
        }
    }
}
