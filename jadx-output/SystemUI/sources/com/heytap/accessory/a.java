package com.heytap.accessory;

import android.content.Intent;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.logging.SdkLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class a implements BaseJobAgent.RequestAgentCallback {
    public final Intent b;

    public a(Intent intent) {
        this.b = intent;
    }

    @Override // com.heytap.accessory.BaseJobAgent.RequestAgentCallback
    public final void onAgentAvailable(BaseJobAgent baseJobAgent) {
        SdkLog.d("AgentCallbackImpl", "onAgentAvailable");
        baseJobAgent.handleConnectionRequest(this.b);
    }

    @Override // com.heytap.accessory.BaseJobAgent.RequestAgentCallback
    public final void onError(int i, String str) {
        SdkLog.e("AgentCallbackImpl", "Request failed. Type = 1. ErrorCode : " + i + ". ErrorMsg: " + str);
    }
}
