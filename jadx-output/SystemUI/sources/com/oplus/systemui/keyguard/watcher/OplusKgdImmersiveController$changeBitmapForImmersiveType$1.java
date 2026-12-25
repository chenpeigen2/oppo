package com.oplus.systemui.keyguard.watcher;

import android.graphics.Bitmap;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdImmersiveController$changeBitmapForImmersiveType$1 implements Runnable {
    public /* synthetic */ Bitmap $from;
    public /* synthetic */ int $newType;
    public /* synthetic */ Bitmap $to;
    public /* synthetic */ OplusKgdImmersiveController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$newType;
        if (i == -1 || i == 1) {
            OplusKgdImmersiveController$handler$1 oplusKgdImmersiveController$handler$1 = this.this$0.handler;
            OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
            Bitmap bitmap = this.$from;
            Bitmap bitmap2 = this.$to;
            OplusKgdImmersiveController$runAfterNextFrameCommit$run$1 oplusKgdImmersiveController$runAfterNextFrameCommit$run$1 = new OplusKgdImmersiveController$runAfterNextFrameCommit$run$1(1);
            oplusKgdImmersiveController$runAfterNextFrameCommit$run$1.$done = oplusKgdImmersiveController;
            oplusKgdImmersiveController$runAfterNextFrameCommit$run$1.$isValid = bitmap;
            oplusKgdImmersiveController$runAfterNextFrameCommit$run$1.$onReady = bitmap2;
            VarHandle.storeStoreFence();
            oplusKgdImmersiveController$handler$1.post(oplusKgdImmersiveController$runAfterNextFrameCommit$run$1);
        }
    }
}
