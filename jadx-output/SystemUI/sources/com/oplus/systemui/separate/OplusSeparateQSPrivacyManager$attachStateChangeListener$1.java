package com.oplus.systemui.separate;

import android.content.IntentFilter;
import android.view.View;
import com.android.systemui.broadcast.BroadcastDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSeparateQSPrivacyManager$attachStateChangeListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ OplusSeparateQSPrivacyManager this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        BroadcastDispatcher.registerReceiver$default(this.this$0.broadcastDispatcher, this.this$0.safetyCenterReceiver, new IntentFilter("android.safetycenter.action.SAFETY_CENTER_ENABLED_CHANGED"), this.this$0.backgroundExecutor, null, 0, 56);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.this$0.broadcastDispatcher.unregisterReceiver(this.this$0.safetyCenterReceiver);
    }
}
