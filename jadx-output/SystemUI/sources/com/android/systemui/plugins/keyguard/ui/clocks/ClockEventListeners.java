package com.android.systemui.plugins.keyguard.ui.clocks;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockEventListeners {
    public static final int $stable = 8;
    private final List<ClockEventListener> listeners = new ArrayList();

    public final boolean attach(ClockEventListener clockEventListener) {
        return this.listeners.add(clockEventListener);
    }

    public final boolean detach(ClockEventListener clockEventListener) {
        return this.listeners.remove(clockEventListener);
    }

    public final void fire(Function1 function1) {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            function1.invoke((ClockEventListener) it.next());
        }
    }
}
