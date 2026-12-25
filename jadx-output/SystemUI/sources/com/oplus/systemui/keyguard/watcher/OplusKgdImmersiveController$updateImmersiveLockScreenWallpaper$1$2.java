package com.oplus.systemui.keyguard.watcher;

import android.graphics.Bitmap;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdImmersiveController$updateImmersiveLockScreenWallpaper$1$2 implements Runnable {
    public /* synthetic */ Bitmap $bitmap;
    public /* synthetic */ Integer $effectiveType;
    public /* synthetic */ boolean $switchingFromMusicView;
    public /* synthetic */ OplusKgdImmersiveController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (((ILockScreenExtStateController.ExtStateEvent) ((LockScreenNotificationExtStateManager) this.this$0.lockScreenNotificationExtStateManager.get()).getExtStateEvent().getValue()).getReason() != 305) {
            boolean z = this.$switchingFromMusicView;
        }
        this.this$0.processImmersiveBitmap(this.$bitmap, this.$effectiveType);
    }
}
