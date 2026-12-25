package com.android.systemui.dreams;

import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamOverlayStateController$shouldShowComplications$1 implements Runnable {
    public /* synthetic */ boolean $shouldShowComplications;
    public /* synthetic */ DreamOverlayStateController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.DreamOverlayStateController$shouldShowComplications$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Consumer {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((DreamOverlayStateController.Callback) obj).onAvailableComplicationTypesChanged();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        DreamLogger dreamLogger = this.this$0.logger;
        boolean z = this.$shouldShowComplications;
        dreamLogger.getClass();
        DreamLogger$$ExternalSyntheticLambda0 dreamLogger$$ExternalSyntheticLambda0 = new DreamLogger$$ExternalSyntheticLambda0(5);
        LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, dreamLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        dreamLogger.getBuffer().commit(logMessageObtain);
        DreamOverlayStateController dreamOverlayStateController = this.this$0;
        dreamOverlayStateController._shouldShowComplications = this.$shouldShowComplications;
        DreamOverlayStateController.access$notifyCallbacksLocked(dreamOverlayStateController, AnonymousClass1.INSTANCE);
    }
}
