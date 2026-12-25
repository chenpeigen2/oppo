package com.android.systemui.scene.ui.view;

import android.view.KeyEvent;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.keyevent.domain.interactor.SysUIKeyEventHandler;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WindowRootViewKeyEventHandler {
    private final FalsingCollector falsingCollector;
    private final Lazy sysUIKeyEventHandlerLazy;

    public WindowRootViewKeyEventHandler(Lazy lazy, FalsingCollector falsingCollector) {
        this.sysUIKeyEventHandlerLazy = lazy;
        this.falsingCollector = falsingCollector;
    }

    public final void collectKeyEvent(KeyEvent keyEvent) {
        this.falsingCollector.onKeyEvent(keyEvent);
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return ((SysUIKeyEventHandler) this.sysUIKeyEventHandlerLazy.get()).dispatchKeyEvent(keyEvent);
    }

    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        return ((SysUIKeyEventHandler) this.sysUIKeyEventHandlerLazy.get()).dispatchKeyEventPreIme(keyEvent);
    }

    public final FalsingCollector getFalsingCollector() {
        return this.falsingCollector;
    }

    public final Lazy getSysUIKeyEventHandlerLazy() {
        return this.sysUIKeyEventHandlerLazy;
    }

    public final boolean interceptMediaKey(KeyEvent keyEvent) {
        return ((SysUIKeyEventHandler) this.sysUIKeyEventHandlerLazy.get()).interceptMediaKey(keyEvent);
    }
}
