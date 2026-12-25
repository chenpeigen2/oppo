package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1 implements Runnable {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ SensitiveNotificationProtectionInteractor this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(((SensitiveNotificationProtectionControllerImpl) this.this$0.controller).isSensitiveStateActive()));
    }
}
