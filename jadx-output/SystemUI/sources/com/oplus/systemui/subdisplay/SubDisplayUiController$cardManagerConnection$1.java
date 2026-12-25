package com.oplus.systemui.subdisplay;

import android.content.ComponentName;
import android.content.ServiceConnection;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubDisplayUiController$cardManagerConnection$1 implements ServiceConnection {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SubDisplayUiController this$0;

    public /* synthetic */ SubDisplayUiController$cardManagerConnection$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        switch (this.$r8$classId) {
            case 0:
                KgdLogUtil.i("SubDisplayUiControl", "Card service binding died");
                SubDisplayUiController.access$unBindCardManagerService(this.this$0);
                break;
            default:
                KgdLogUtil.i("SubDisplayUiControl", "service binding died");
                SubDisplayUiController.access$unBindSubKeyguardService(this.this$0);
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        switch (this.$r8$classId) {
            case 0:
                KgdLogUtil.i("SubDisplayUiControl", "Card service null binding");
                SubDisplayUiController.access$unBindCardManagerService(this.this$0);
                break;
            default:
                KgdLogUtil.i("SubDisplayUiControl", "service null binding");
                SubDisplayUiController.access$unBindSubKeyguardService(this.this$0);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061 A[Catch: all -> 0x0021, TRY_ENTER, TryCatch #2 {, blocks: (B:6:0x0017, B:21:0x0061, B:23:0x0073, B:24:0x007a, B:26:0x00a1, B:27:0x00a8, B:28:0x00ac, B:36:0x00ea, B:42:0x00fe, B:43:0x00ff, B:14:0x0028, B:15:0x003e, B:16:0x0054, B:29:0x00ad, B:30:0x00b5, B:32:0x00bb, B:35:0x00e3), top: B:58:0x0017, inners: #1, #3, #4, #5 }] */
    @Override // android.content.ServiceConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onServiceConnected(android.content.ComponentName r6, android.os.IBinder r7) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.subdisplay.SubDisplayUiController$cardManagerConnection$1.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.$r8$classId) {
            case 0:
                KgdLogUtil.i("SubDisplayUiControl", "Card service disconnected");
                SubDisplayUiController.access$unBindCardManagerService(this.this$0);
                break;
            default:
                KgdLogUtil.i("SubDisplayUiControl", "service disconnected");
                SubDisplayUiController.access$unBindSubKeyguardService(this.this$0);
                break;
        }
    }
}
