package com.oplus.systemui.keyguard.clockstyle;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1 implements ServiceConnection {
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->upgradeGraffitiTheme onServiceConnected");
        }
        String str = this.this$0.pendingClockStyleDataVersion;
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        KeyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1$onServiceConnected$2 keyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1$onServiceConnected$2 = new KeyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1$onServiceConnected$2();
        keyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1$onServiceConnected$2.this$0 = keyguardStyleClockControllerImpl;
        keyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1$onServiceConnected$2.$service = iBinder;
        keyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1$onServiceConnected$2.$pendingVersion = str;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(keyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1$onServiceConnected$2);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        keyguardStyleClockControllerImpl.reapplyCurrentThemeBound = false;
        keyguardStyleClockControllerImpl.pendingClockStyleDataVersion = null;
    }
}
