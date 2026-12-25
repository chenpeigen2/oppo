package com.oplus.keyguard;

import android.graphics.Bitmap;
import android.os.Handler;
import com.android.keyguard.OplusLockIconView;
import com.android.keyguard.OplusLockIconViewEx;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusLockIconViewControllerExImpl$updateLockIconBackgroundShadow$1$1 implements Runnable {
    public /* synthetic */ boolean $isLight;
    public /* synthetic */ Bitmap $wallpaper;
    public /* synthetic */ OplusLockIconViewControllerExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusLockIconViewEx ext;
        OplusLockIconView oplusLockIconView = this.this$0.lockIconView;
        if (oplusLockIconView != null && (ext = oplusLockIconView.getExt()) != null) {
            ext.updateLockIconBackgroundShadow(this.$isLight, this.$wallpaper);
        }
        Handler handler = this.this$0.mainHandler;
        OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
        OplusLockIconViewControllerExImpl$hideToastRunnable$1 oplusLockIconViewControllerExImpl$hideToastRunnable$1 = new OplusLockIconViewControllerExImpl$hideToastRunnable$1(1);
        oplusLockIconViewControllerExImpl$hideToastRunnable$1.this$0 = oplusLockIconViewControllerExImpl;
        VarHandle.storeStoreFence();
        handler.post(oplusLockIconViewControllerExImpl$hideToastRunnable$1);
    }
}
