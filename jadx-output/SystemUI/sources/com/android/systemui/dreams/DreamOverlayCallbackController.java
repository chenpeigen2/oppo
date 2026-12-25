package com.android.systemui.dreams;

import com.android.systemui.statusbar.policy.CallbackController;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamOverlayCallbackController implements CallbackController {
    private final Set<Callback> callbacks = new LinkedHashSet();
    public boolean isDreaming;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void onStartDream();

        void onWakeUp();
    }

    public final void onStartDream() {
        this.isDreaming = true;
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((Callback) it.next()).onStartDream();
        }
    }

    public final void onWakeUp() {
        if (this.isDreaming) {
            this.isDreaming = false;
            Iterator<T> it = this.callbacks.iterator();
            while (it.hasNext()) {
                ((Callback) it.next()).onWakeUp();
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(Callback callback) {
        this.callbacks.add(callback);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(Callback callback) {
        this.callbacks.remove(callback);
    }
}
