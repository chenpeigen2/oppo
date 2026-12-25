package com.android.wm.shell.taskview;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TaskViewTransitions$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TaskViewTransitions f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ ActivityOptions f$3;
    public /* synthetic */ TaskViewTaskController f$4;

    public /* synthetic */ TaskViewTransitions$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$startActivity$3((PendingIntent) this.f$1, (Intent) this.f$2, this.f$3, this.f$4);
                break;
            default:
                this.f$0.lambda$startShortcutActivity$2((Context) this.f$1, (ShortcutInfo) this.f$2, this.f$3, this.f$4);
                break;
        }
    }
}
