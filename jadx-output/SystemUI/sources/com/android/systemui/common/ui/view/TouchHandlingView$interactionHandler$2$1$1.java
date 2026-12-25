package com.android.systemui.common.ui.view;

import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TouchHandlingView$interactionHandler$2$1$1 implements DisposableHandle {
    public /* synthetic */ Object $dispatchToken;
    public /* synthetic */ TouchHandlingView this$0;

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        this.this$0.getHandler().removeCallbacksAndMessages(this.$dispatchToken);
    }
}
