package com.android.systemui.util.lifecycle.kairos;

import android.view.ViewTreeObserver;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RepeatWhenAttachedKairosKt$isWindowFocused$2$listener$1 implements ViewTreeObserver.OnWindowFocusChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(z));
    }
}
