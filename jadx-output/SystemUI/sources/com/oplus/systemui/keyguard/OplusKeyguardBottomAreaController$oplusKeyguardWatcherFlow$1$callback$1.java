package com.oplus.systemui.keyguard;

import android.graphics.drawable.Drawable;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardBottomAreaController$oplusKeyguardWatcherFlow$1$callback$1 implements OplusKeyguardWatcher.Observer {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher.Observer
    public final void onOplusKeyguardLoad(boolean z) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Boolean.valueOf(z), OplusKeyguardBottomAreaControllerEx.TAG, "update OplusKeyguardWatcherFlow");
    }

    @Override // com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher.Observer
    public /* bridge */ /* synthetic */ void onSetBackground(Drawable drawable) {
        super.onSetBackground(drawable);
    }
}
