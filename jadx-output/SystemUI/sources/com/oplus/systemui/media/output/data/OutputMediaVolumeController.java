package com.oplus.systemui.media.output.data;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.media.dialog.MediaSwitchingController;
import com.oplus.systemui.media.seedling.MediaSeedlingBgThread;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OutputMediaVolumeController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OutputMediaVolumeController";
    private final Handler bgHandler;
    private final MediaDevice device;
    private final MediaSwitchingController mediaController;
    private final AtomicInteger mediaVolume = new AtomicInteger(-1);
    public final long updateDelayMs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.output.data.OutputMediaVolumeController$flushPendingVolume$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $volume;
        public /* synthetic */ OutputMediaVolumeController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.adjustDeviceVolumeDirect(this.$volume);
        }
    }

    public OutputMediaVolumeController(MediaDevice mediaDevice, MediaSwitchingController mediaSwitchingController, long j) {
        this.device = mediaDevice;
        this.mediaController = mediaSwitchingController;
        this.updateDelayMs = j;
        final Looper threadLooper = MediaSeedlingBgThread.INSTANCE.getThreadLooper();
        this.bgHandler = new Handler(threadLooper) { // from class: com.oplus.systemui.media.output.data.OutputMediaVolumeController$bgHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                int i = message.what;
                OutputMediaVolumeController outputMediaVolumeController = this.this$0;
                if (i == 1) {
                    outputMediaVolumeController.setMediaVolumeInternal(message.arg1);
                } else {
                    if (i != 2) {
                        return;
                    }
                    outputMediaVolumeController.setMediaVolumeInternal(outputMediaVolumeController.mediaVolume.getAndSet(-1));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMediaVolumeInternal(int i) {
        if (i < 0) {
            return;
        }
        if (this.bgHandler.hasMessages(2)) {
            this.mediaVolume.set(i);
            return;
        }
        this.bgHandler.sendMessageDelayed(this.bgHandler.obtainMessage(2), this.updateDelayMs);
        adjustDeviceVolumeDirect(i);
    }

    public final void adjustDeviceVolumeDirect(int i) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "adjustDeviceVolume volume="), null, 8);
        this.mediaController.mLocalMediaManager.adjustDeviceVolume(this.device, i);
    }

    public final void destroy() {
        this.bgHandler.removeMessages(1);
        this.bgHandler.removeMessages(2);
        this.mediaVolume.set(-1);
    }

    public final void flushPendingVolume(int i) {
        if (i < 0) {
            return;
        }
        this.bgHandler.removeMessages(1);
        this.bgHandler.removeMessages(2);
        this.mediaVolume.set(-1);
        Handler handler = this.bgHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$volume = i;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    public final void sendUpdateMediaVolumeMsg(int i) {
        Message messageObtainMessage = this.bgHandler.obtainMessage(1);
        messageObtainMessage.arg1 = i;
        this.bgHandler.sendMessage(messageObtainMessage);
    }
}
