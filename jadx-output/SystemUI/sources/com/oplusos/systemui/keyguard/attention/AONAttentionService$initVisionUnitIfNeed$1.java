package com.oplusos.systemui.keyguard.attention;

import android.os.Handler;
import com.aiunit.aon.common.ConnectionCallback;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AONAttentionService$initVisionUnitIfNeed$1 implements ConnectionCallback {
    public /* synthetic */ AONAttentionService this$0;

    @Override // com.aiunit.aon.common.ConnectionCallback
    public final void onServiceConnect() {
        KgdLogUtil.i("AONAttentionService", "onServiceConnect");
        Handler handler = this.this$0.mAttentionHandler;
        if (handler != null) {
            AONAttentionService$initVisionUnitIfNeed$1$onServiceConnect$1 aONAttentionService$initVisionUnitIfNeed$1$onServiceConnect$1 = new AONAttentionService$initVisionUnitIfNeed$1$onServiceConnect$1(0);
            aONAttentionService$initVisionUnitIfNeed$1$onServiceConnect$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(aONAttentionService$initVisionUnitIfNeed$1$onServiceConnect$1);
        }
    }

    @Override // com.aiunit.aon.common.ConnectionCallback
    public final void onServiceDisconnect() {
        KgdLogUtil.i("AONAttentionService", "onServiceDisconnect");
        Handler handler = this.this$0.mAttentionHandler;
        if (handler != null) {
            AONAttentionService$initVisionUnitIfNeed$1$onServiceConnect$1 aONAttentionService$initVisionUnitIfNeed$1$onServiceConnect$1 = new AONAttentionService$initVisionUnitIfNeed$1$onServiceConnect$1(1);
            aONAttentionService$initVisionUnitIfNeed$1$onServiceConnect$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(aONAttentionService$initVisionUnitIfNeed$1$onServiceConnect$1);
        }
    }
}
