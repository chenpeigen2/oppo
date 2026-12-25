package com.oplus.systemui.keyguard.gradientmask;

import android.os.SystemClock;
import com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController;
import com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractor;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1$listener$1 implements OplusNotificationCapsuleInteractor.UpEventListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractor.UpEventListener
    public final void onUpEvent(String str) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(new OplusKeyguardGradientMaskController.NotificationTouchUpEvent(str, SystemClock.elapsedRealtime()));
    }
}
