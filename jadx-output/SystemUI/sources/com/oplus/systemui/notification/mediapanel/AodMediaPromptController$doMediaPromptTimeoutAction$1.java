package com.oplus.systemui.notification.mediapanel;

import com.android.systemui.util.AlarmTimeout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaPromptController$doMediaPromptTimeoutAction$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AodMediaPromptController this$0;

    public /* synthetic */ AodMediaPromptController$doMediaPromptTimeoutAction$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                AlarmTimeout alarmTimeout = this.this$0.mediaPromptTimeoutTicker;
                if (alarmTimeout != null) {
                    alarmTimeout.cancel();
                }
                AodMediaPromptController.access$doMediaPromptTimeout(this.this$0);
                break;
            default:
                this.this$0.checkTriggerSpotifyMediaService();
                break;
        }
    }
}
