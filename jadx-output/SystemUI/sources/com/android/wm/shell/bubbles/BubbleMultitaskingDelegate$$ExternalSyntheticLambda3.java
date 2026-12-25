package com.android.wm.shell.bubbles;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleMultitaskingDelegate$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleMultitaskingDelegate f$0;
    public /* synthetic */ IBinder f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ boolean f$3;

    public /* synthetic */ BubbleMultitaskingDelegate$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$createBubble$0(this.f$1, (Intent) this.f$2, this.f$3);
                break;
            default:
                this.f$0.lambda$createPendingIntentBubble$1(this.f$1, (PendingIntent) this.f$2, this.f$3);
                break;
        }
    }
}
