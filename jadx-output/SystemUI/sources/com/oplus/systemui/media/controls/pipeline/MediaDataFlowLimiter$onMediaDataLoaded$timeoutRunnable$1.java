package com.oplus.systemui.media.controls.pipeline;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.oplus.systemui.media.controls.pipeline.MediaDataFlowLimiter;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MediaDataFlowLimiter$onMediaDataLoaded$timeoutRunnable$1 implements Runnable {
    public /* synthetic */ MediaData $data;
    public /* synthetic */ String $key;
    public /* synthetic */ MediaDataFlowLimiter.MediaKey $mediaKey;
    public /* synthetic */ MediaDataFlowLimiter this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.controls.pipeline.MediaDataFlowLimiter$onMediaDataLoaded$timeoutRunnable$1$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Callable {
        public /* synthetic */ String $key;
        public /* synthetic */ MediaDataFlowLimiter.PendingWindow $window;

        @Override // java.util.concurrent.Callable
        public final Object call() {
            String str = this.$key;
            MediaDataFlowLimiter.PendingWindow pendingWindow = this.$window;
            return "debounce remove " + str + " dirty=" + (pendingWindow != null ? Boolean.valueOf(pendingWindow.getDirty()) : null);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaDataFlowLimiter.PendingWindow pendingWindow = (MediaDataFlowLimiter.PendingWindow) this.this$0.pendingWindows.remove(this.$key);
        if (pendingWindow != null && pendingWindow.getDirty()) {
            MediaDataFlowLimiter mediaDataFlowLimiter = this.this$0;
            mediaDataFlowLimiter.dispatchMediaData(this.$mediaKey, this.$data, PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(mediaDataFlowLimiter.getDelayTime(), "trailing data ", "ms"));
        }
        String str = this.$key;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$key = str;
        anonymousClass1.$window = pendingWindow;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug("MediaDataFlowLimiter", anonymousClass1);
    }
}
