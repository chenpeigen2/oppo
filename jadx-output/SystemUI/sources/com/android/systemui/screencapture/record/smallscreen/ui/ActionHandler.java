package com.android.systemui.screencapture.record.smallscreen.ui;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActionHandler {
    private final AtomicBoolean notified = new AtomicBoolean(false);
    private final Function0 onActionPerformed;
    private final Function0 onDismissed;

    public ActionHandler(Function0 function0, Function0 function02) {
        this.onActionPerformed = function0;
        this.onDismissed = function02;
    }

    public final void notifyAction() {
        Function0 function0;
        if (!this.notified.compareAndSet(false, true) || (function0 = this.onActionPerformed) == null) {
            return;
        }
        function0.invoke();
    }

    public final void notifyDismiss() {
        Function0 function0;
        if (!this.notified.compareAndSet(false, true) || (function0 = this.onDismissed) == null) {
            return;
        }
        function0.invoke();
    }
}
