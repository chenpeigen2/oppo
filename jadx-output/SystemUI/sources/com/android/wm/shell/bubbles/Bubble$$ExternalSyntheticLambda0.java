package com.android.wm.shell.bubbles;

import android.app.PendingIntent;
import com.android.wm.shell.bubbles.Bubbles;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class Bubble$$ExternalSyntheticLambda0 implements PendingIntent.CancelListener {
    public /* synthetic */ Bubble f$0;
    public /* synthetic */ Executor f$1;
    public /* synthetic */ Bubbles.PendingIntentCanceledListener f$2;

    public final void onCanceled(PendingIntent pendingIntent) {
        this.f$0.lambda$new$1(this.f$1, this.f$2, pendingIntent);
    }
}
