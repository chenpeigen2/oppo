package com.android.systemui.controls.management;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsFavoritingActivity$loadControls$1$2 implements Consumer {
    public /* synthetic */ ControlsFavoritingActivity this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.this$0.cancelLoadRunnable = (Runnable) obj;
    }
}
