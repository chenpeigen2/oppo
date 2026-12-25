package com.oplus.systemui.statusbar.phone;

import android.content.Context;
import com.oplus.systemui.statusbar.observer.OplusStylusSwipeEnableObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusStylusSwipeEnableObserverStarter {
    private final OplusStylusSwipeEnableObserver stylusSwipeEnableObserver;

    public OplusStylusSwipeEnableObserverStarter(Context context) {
        OplusStylusSwipeEnableObserver oplusStylusSwipeEnableObserver = new OplusStylusSwipeEnableObserver();
        this.stylusSwipeEnableObserver = oplusStylusSwipeEnableObserver;
        oplusStylusSwipeEnableObserver.register(context, false);
    }

    public final boolean getState() {
        return this.stylusSwipeEnableObserver.getEnable();
    }
}
