package com.android.systemui.statusbar.notification.collection.provider;

import android.util.ArraySet;
import com.android.systemui.statusbar.notification.headsup.AvalancheController;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl$$ExternalSyntheticLambda1;
import com.android.systemui.util.ListenerSet;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class VisualStabilityProvider {
    private final ListenerSet allListeners = new ListenerSet();
    private final ArraySet<OnReorderingAllowedListener> temporaryListeners = new ArraySet<>();
    private final ListenerSet banListeners = new ListenerSet();
    public boolean isReorderingAllowed = true;

    public final void addPersistentReorderingAllowedListener(OnReorderingAllowedListener onReorderingAllowedListener) {
        this.temporaryListeners.remove(onReorderingAllowedListener);
        this.allListeners.addIfAbsent(onReorderingAllowedListener);
    }

    public final void addPersistentReorderingBannedListener(OnReorderingBannedListener onReorderingBannedListener) {
        this.banListeners.addIfAbsent(onReorderingBannedListener);
    }

    public final void addTemporaryReorderingAllowedListener(OnReorderingAllowedListener onReorderingAllowedListener) {
        if (this.allListeners.addIfAbsent(onReorderingAllowedListener)) {
            this.temporaryListeners.add(onReorderingAllowedListener);
        }
    }

    public final void removeReorderingAllowedListener(OnReorderingAllowedListener onReorderingAllowedListener) {
        this.temporaryListeners.remove(onReorderingAllowedListener);
        this.allListeners.remove(onReorderingAllowedListener);
    }

    public final void setReorderingAllowed(boolean z) {
        if (this.isReorderingAllowed != z) {
            this.isReorderingAllowed = z;
            if (!z) {
                Iterator<E> it = this.banListeners.iterator();
                while (it.hasNext()) {
                    AvalancheController avalancheController = ((HeadsUpManagerImpl$$ExternalSyntheticLambda1) ((OnReorderingBannedListener) it.next())).f$0.mAvalancheController;
                    if (avalancheController != null) {
                        avalancheController.setEnableAtRuntime(false);
                    }
                }
                return;
            }
            for (OnReorderingAllowedListener onReorderingAllowedListener : this.allListeners) {
                if (this.temporaryListeners.remove(onReorderingAllowedListener)) {
                    this.allListeners.remove(onReorderingAllowedListener);
                }
                onReorderingAllowedListener.onReorderingAllowed();
            }
        }
    }
}
