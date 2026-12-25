package com.oplus.systemui.notification.mediapanel;

import android.os.SystemClock;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.util.AlarmTimeout;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaPromptController$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ AodMediaPromptController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        AodMediaPromptController aodMediaPromptController = this.this$0;
        if (!z) {
            if (!aodMediaPromptController.mainHandler.hasCallbacks(aodMediaPromptController.doMediaPromptTimeoutAction) || aodMediaPromptController.mediaPromptExpiration > SystemClock.elapsedRealtime()) {
                return;
            }
            OplusNotificationLogger.logAodMediaPanel("OplusAodMediaDataExtImp", "doMediaPromptTimeout into screen on(Not dozing)");
            aodMediaPromptController.cancelMediaPromptTimeout();
            AodMediaPromptController.access$doMediaPromptTimeout(aodMediaPromptController);
            return;
        }
        if (aodMediaPromptController.mediaPromptExpiration < Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = aodMediaPromptController.mediaPromptExpiration;
            if (j > jElapsedRealtime) {
                long j2 = j - jElapsedRealtime;
                OplusNotificationLogger.logAodMediaPanel("OplusAodMediaDataExtImp", "schedule " + j2 + " ms prompt media timeout ticker caseA");
                if (aodMediaPromptController.mainHandler.hasCallbacks(aodMediaPromptController.doMediaPromptTimeoutAction)) {
                    aodMediaPromptController.mainHandler.removeCallbacks(aodMediaPromptController.doMediaPromptTimeoutAction);
                }
                aodMediaPromptController.mainHandler.postDelayed(aodMediaPromptController.doMediaPromptTimeoutAction, j2);
                AlarmTimeout alarmTimeout = aodMediaPromptController.mediaPromptTimeoutTicker;
                if (alarmTimeout != null) {
                    alarmTimeout.schedule(2, 2, j2);
                }
            }
        }
    }
}
