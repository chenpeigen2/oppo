package com.android.systemui.keyguard;

import android.os.RemoteException;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WindowManagerLockscreenVisibilityManager$setWmLockscreenState$1 implements Runnable {
    public /* synthetic */ boolean $aodVisible;
    public /* synthetic */ Boolean $lockscreenShowing;
    public /* synthetic */ String $reason;
    public /* synthetic */ WindowManagerLockscreenVisibilityManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        String str = WindowManagerLockscreenVisibilityManager.TAG;
        Boolean bool = this.$lockscreenShowing;
        boolean z = this.$aodVisible;
        String str2 = this.$reason;
        StringBuilder sb = new StringBuilder("ATMS#setLockScreenShown(isLockscreenShowing=");
        sb.append(bool);
        sb.append(", aodVisible=");
        sb.append(z);
        sb.append("): ");
        ExifInterface$$ExternalSyntheticOutline1.m(sb, str2, str);
        try {
            this.this$0.activityTaskManagerService.setLockScreenShown(this.$lockscreenShowing.booleanValue(), this.$aodVisible);
        } catch (RemoteException e) {
            Log.e(WindowManagerLockscreenVisibilityManager.TAG, "Remote exception", e);
        }
    }
}
