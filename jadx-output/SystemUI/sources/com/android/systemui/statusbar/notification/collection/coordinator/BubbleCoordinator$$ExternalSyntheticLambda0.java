package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.wmshell.BubblesManager;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BubbleCoordinator$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ BubbleCoordinator f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((BubblesManager) obj).mCallbacks.add(this.f$0.mNotifCallback);
    }
}
