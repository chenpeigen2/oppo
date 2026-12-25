package com.oplus.systemui.media.covermedia;

import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.View;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCoverMediaView$setSemanticButton$1 implements View.OnClickListener {
    public /* synthetic */ Runnable $action;
    public /* synthetic */ OplusCoverMediaView this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.covermedia.OplusCoverMediaView$setSemanticButton$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusCoverMediaView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            PowerManager powerManager = this.this$0.mPM;
            if (powerManager != null) {
                powerManager.userActivity(SystemClock.uptimeMillis(), false);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OplusNotificationLogger.logCoverMediaPanel("OplusCoverMediaView", "button click");
        this.$action.run();
        Handler workHandler = SystemUIThreadUtil.getWorkHandler();
        OplusCoverMediaView oplusCoverMediaView = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = oplusCoverMediaView;
        VarHandle.storeStoreFence();
        workHandler.post(anonymousClass1);
    }
}
