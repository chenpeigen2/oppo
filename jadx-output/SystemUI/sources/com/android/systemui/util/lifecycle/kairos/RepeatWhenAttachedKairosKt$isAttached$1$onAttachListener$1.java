package com.android.systemui.util.lifecycle.kairos;

import android.view.View;
import com.android.systemui.util.Assert;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RepeatWhenAttachedKairosKt$isAttached$1$onAttachListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Assert.isMainThread();
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.TRUE);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.FALSE);
    }
}
