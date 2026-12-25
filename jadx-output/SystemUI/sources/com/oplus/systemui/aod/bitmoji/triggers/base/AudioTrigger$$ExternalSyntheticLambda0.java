package com.oplus.systemui.aod.bitmoji.triggers.base;

import android.os.SystemClock;
import android.util.Log;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AudioTrigger$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AudioTrigger f$0;

    public /* synthetic */ AudioTrigger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        AudioTrigger audioTrigger = this.f$0;
        switch (i) {
            case 0:
                AudioTrigger$$ExternalSyntheticLambda0 audioTrigger$$ExternalSyntheticLambda0 = new AudioTrigger$$ExternalSyntheticLambda0(2);
                audioTrigger$$ExternalSyntheticLambda0.f$0 = audioTrigger;
                VarHandle.storeStoreFence();
                AodThreadUtil.runOnWorkThread(audioTrigger$$ExternalSyntheticLambda0);
                break;
            case 1:
                AudioTrigger$$ExternalSyntheticLambda0 audioTrigger$$ExternalSyntheticLambda02 = new AudioTrigger$$ExternalSyntheticLambda0(3);
                audioTrigger$$ExternalSyntheticLambda02.f$0 = audioTrigger;
                VarHandle.storeStoreFence();
                AodThreadUtil.runOnWorkThread(audioTrigger$$ExternalSyntheticLambda02);
                break;
            case 2:
                String str = audioTrigger.mTag;
                if (audioTrigger.mPlayStart != -1) {
                    boolean zIsAudioActive = audioTrigger.isAudioActive();
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, str, "checkAudioActive: startTime= " + audioTrigger.mPlayStart + ", current= " + SystemClock.elapsedRealtime() + ", duration= " + audioTrigger.mDuration + ", isAudioActive= " + zIsAudioActive);
                    }
                    audioTrigger.onTriggerChanged(audioTrigger.getTriggerId(), zIsAudioActive);
                    break;
                } else {
                    Log.d(str, "not playing yet");
                    break;
                }
            default:
                boolean zIsAudioActive2 = audioTrigger.isAudioActive();
                if (LogUtil.getNormalDebug()) {
                    String str2 = audioTrigger.mTag;
                    StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("delay to check if audio is stopped. audioActive= ", ", mPlayStart= ", zIsAudioActive2);
                    sbM.append(audioTrigger.mPlayStart);
                    LogUtil.d(LogUtil.TAG_AOD, str2, sbM.toString());
                }
                if (!zIsAudioActive2) {
                    audioTrigger.audioStopOrPause();
                    break;
                }
                break;
        }
    }
}
