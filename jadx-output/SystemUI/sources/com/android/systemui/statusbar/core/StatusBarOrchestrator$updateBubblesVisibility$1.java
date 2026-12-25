package com.android.systemui.statusbar.core;

import com.android.wm.shell.bubbles.Bubbles;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarOrchestrator$updateBubblesVisibility$1 implements Consumer {
    public /* synthetic */ boolean $statusBarVisible;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((Bubbles) obj).onStatusBarVisibilityChanged(this.$statusBarVisible);
    }
}
