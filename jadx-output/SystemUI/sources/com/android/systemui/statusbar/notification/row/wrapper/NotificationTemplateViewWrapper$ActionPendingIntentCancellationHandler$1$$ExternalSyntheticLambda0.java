package com.android.systemui.statusbar.notification.row.wrapper;

import android.app.PendingIntent;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotificationTemplateViewWrapper.ActionPendingIntentCancellationHandler.AnonymousClass1 f$0;
    public /* synthetic */ PendingIntent f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationTemplateViewWrapper.ActionPendingIntentCancellationHandler.AnonymousClass1 anonymousClass1 = this.f$0;
        anonymousClass1.this$0.mOnCancelledCallback.accept(this.f$1);
        anonymousClass1.this$0.remove();
    }
}
