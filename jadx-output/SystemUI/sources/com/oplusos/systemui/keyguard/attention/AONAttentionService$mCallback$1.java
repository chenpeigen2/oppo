package com.oplusos.systemui.keyguard.attention;

import android.os.Handler;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.keyguard.attention.AONAttentionService$mAonEventCallback$1;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AONAttentionService$mCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ AONAttentionService this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "onUserSwitching userId=", "AONAttentionService");
        AONAttentionService aONAttentionService = this.this$0;
        Handler handler = aONAttentionService.mAttentionHandler;
        if (handler != null) {
            AONAttentionService$mAonEventCallback$1.AnonymousClass1 anonymousClass1 = new AONAttentionService$mAonEventCallback$1.AnonymousClass1(2);
            anonymousClass1.this$0 = aONAttentionService;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
        }
    }
}
