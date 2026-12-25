package com.android.systemui.unfold.data.repository;

import android.os.PowerManager;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1 implements PowerManager.ScreenTimeoutPolicyListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onScreenTimeoutPolicyChanged(int i) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(i == 0));
    }
}
