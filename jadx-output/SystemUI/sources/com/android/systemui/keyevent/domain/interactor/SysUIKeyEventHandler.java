package com.android.systemui.keyevent.domain.interactor;

import android.view.KeyEvent;
import com.android.systemui.back.domain.interactor.BackActionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardKeyEventInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SysUIKeyEventHandler {
    public static final Companion Companion = new Companion();
    private final BackActionInteractor backActionInteractor;
    private final KeyguardKeyEventInteractor keyguardKeyEventInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean handleAction(KeyEvent keyEvent) {
            return keyEvent.getAction() != 0;
        }
    }

    public SysUIKeyEventHandler(BackActionInteractor backActionInteractor, KeyguardKeyEventInteractor keyguardKeyEventInteractor) {
        this.backActionInteractor = backActionInteractor;
        this.keyguardKeyEventInteractor = keyguardKeyEventInteractor;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.keyguardKeyEventInteractor.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getKeyCode() != 4) {
                return false;
            }
            if (!this.backActionInteractor.isCallbackRegistered && Companion.handleAction(keyEvent) && !keyEvent.isCanceled()) {
                this.backActionInteractor.onBackRequested();
            }
        }
        return true;
    }

    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        return this.keyguardKeyEventInteractor.dispatchKeyEventPreIme(keyEvent);
    }

    public final boolean interceptMediaKey(KeyEvent keyEvent) {
        return this.keyguardKeyEventInteractor.interceptMediaKey(keyEvent);
    }
}
