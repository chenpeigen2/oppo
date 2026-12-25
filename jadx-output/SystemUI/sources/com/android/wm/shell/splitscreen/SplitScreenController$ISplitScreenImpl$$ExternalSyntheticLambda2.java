package com.android.wm.shell.splitscreen;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import com.android.internal.logging.InstanceId;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ PendingIntent f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Intent f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ Bundle f$4;
    public /* synthetic */ InstanceId f$5;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((SplitScreenController) obj).startIntentWithInstanceId(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5);
    }
}
