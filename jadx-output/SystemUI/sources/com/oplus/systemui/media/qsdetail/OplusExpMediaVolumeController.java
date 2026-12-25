package com.oplus.systemui.media.qsdetail;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.android.systemui.Dependency;
import com.android.systemui.plugins.VolumeDialogController;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusExpMediaVolumeController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusExpMediaVolumeController";
    public long mLastVolumeUpdateTime;
    private final OplusExpMediaVolumeController$mSeekBarHandler$1 mSeekBarHandler;
    private final AtomicInteger mMusicVolumeLevel = new AtomicInteger(-1);
    private Handler mBgHandler = new Handler((Looper) Dependency.sDependency.getDependencyInner(Dependency.BG_LOOPER));
    private final VolumeDialogController mVolumeController = (VolumeDialogController) Dependency.sDependency.getDependencyInner(VolumeDialogController.class);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.oplus.systemui.media.qsdetail.OplusExpMediaVolumeController$mSeekBarHandler$1] */
    public OplusExpMediaVolumeController() {
        final Looper looper = this.mBgHandler.getLooper();
        this.mSeekBarHandler = new Handler(looper) { // from class: com.oplus.systemui.media.qsdetail.OplusExpMediaVolumeController$mSeekBarHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what == 1001) {
                    this.this$0.updateStreamMusicVolumeLevel(message.arg1);
                }
            }
        };
    }

    private final int getSavedMusicVolumeLevel() {
        return this.mMusicVolumeLevel.get();
    }

    public final void sendUpdateMusicVolumeLevelMsg(int i, long j) {
        if (getSavedMusicVolumeLevel() == i) {
            return;
        }
        Message messageObtainMessage = obtainMessage(1001);
        messageObtainMessage.arg1 = i;
        sendMessageDelayed(messageObtainMessage, j);
    }

    public final void updateStreamMusicVolumeLevel(int i) {
        if (SystemClock.uptimeMillis() - this.mLastVolumeUpdateTime < 50) {
            removeMessages(1001);
            sendUpdateMusicVolumeLevelMsg(i, 50L);
        } else {
            this.mLastVolumeUpdateTime = SystemClock.uptimeMillis();
            this.mVolumeController.setActiveStream(3, true);
            this.mVolumeController.setStreamVolume(3, i, true);
            this.mMusicVolumeLevel.set(i);
        }
    }

    public final void updateStreamMusicVolumeLevelDirectly(int i) {
        removeMessages(1001);
        updateStreamMusicVolumeLevel(i);
    }
}
