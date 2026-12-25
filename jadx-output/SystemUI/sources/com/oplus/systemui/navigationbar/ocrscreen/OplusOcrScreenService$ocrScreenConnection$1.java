package com.oplus.systemui.navigationbar.ocrscreen;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusOcrScreenService$ocrScreenConnection$1 implements ServiceConnection {
    public /* synthetic */ OplusOcrScreenService this$0;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Handler handler = this.this$0.gestureBGHandler;
        OplusOcrScreenService oplusOcrScreenService = this.this$0;
        OplusOcrScreenService$ocrScreenConnection$1$onServiceConnected$1 oplusOcrScreenService$ocrScreenConnection$1$onServiceConnected$1 = new OplusOcrScreenService$ocrScreenConnection$1$onServiceConnected$1();
        oplusOcrScreenService$ocrScreenConnection$1$onServiceConnected$1.this$1 = oplusOcrScreenService;
        oplusOcrScreenService$ocrScreenConnection$1$onServiceConnected$1.$service = iBinder;
        VarHandle.storeStoreFence();
        handler.post(oplusOcrScreenService$ocrScreenConnection$1$onServiceConnected$1);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            Log.d("SystemUi--NavBar", "OcrScreenService-->onServiceDisconnected");
        }
        Handler handler = this.this$0.gestureBGHandler;
        OplusOcrScreenService oplusOcrScreenService = this.this$0;
        OplusOcrScreenService$ocrScreenConnection$1$onServiceDisconnected$2 oplusOcrScreenService$ocrScreenConnection$1$onServiceDisconnected$2 = new OplusOcrScreenService$ocrScreenConnection$1$onServiceDisconnected$2();
        oplusOcrScreenService$ocrScreenConnection$1$onServiceDisconnected$2.this$0 = oplusOcrScreenService;
        VarHandle.storeStoreFence();
        handler.post(oplusOcrScreenService$ocrScreenConnection$1$onServiceDisconnected$2);
    }
}
