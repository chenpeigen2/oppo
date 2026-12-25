package com.android.systemui.bouncer.domain.interactor;

import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.android.systemui.util.ListenerSet;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PrimaryBouncerCallbackInteractor {
    private ListenerSet resetCallbacks = new ListenerSet();
    private ArrayList<PrimaryBouncerExpansionCallback> expansionCallbacks = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface KeyguardResetCallback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PrimaryBouncerExpansionCallback {
        void onExpansionChanged(float f);

        default void onFullyHidden() {
        }

        default void onFullyShown() {
        }

        default void onStartingToHide() {
        }

        void onStartingToShow();

        default void onVisibilityChanged(boolean z) {
        }
    }

    public final void addBouncerExpansionCallback(PrimaryBouncerExpansionCallback primaryBouncerExpansionCallback) {
        if (this.expansionCallbacks.contains(primaryBouncerExpansionCallback)) {
            return;
        }
        this.expansionCallbacks.add(primaryBouncerExpansionCallback);
    }

    public final void addKeyguardResetCallback(KeyguardResetCallback keyguardResetCallback) {
        this.resetCallbacks.addIfAbsent(keyguardResetCallback);
    }

    public final void dispatchExpansionChanged(float f) {
        ArrayList<PrimaryBouncerExpansionCallback> arrayList = this.expansionCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            PrimaryBouncerExpansionCallback primaryBouncerExpansionCallback = arrayList.get(i);
            i++;
            primaryBouncerExpansionCallback.onExpansionChanged(f);
        }
    }

    public final void dispatchFullyHidden() {
        ArrayList<PrimaryBouncerExpansionCallback> arrayList = this.expansionCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            PrimaryBouncerExpansionCallback primaryBouncerExpansionCallback = arrayList.get(i);
            i++;
            primaryBouncerExpansionCallback.onFullyHidden();
        }
    }

    public final void dispatchFullyShown() {
        ArrayList<PrimaryBouncerExpansionCallback> arrayList = this.expansionCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            PrimaryBouncerExpansionCallback primaryBouncerExpansionCallback = arrayList.get(i);
            i++;
            primaryBouncerExpansionCallback.onFullyShown();
        }
    }

    public final void dispatchReset() {
        Iterator<Object> it = this.resetCallbacks.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
    }

    public final void dispatchStartingToHide() {
        ArrayList<PrimaryBouncerExpansionCallback> arrayList = this.expansionCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            PrimaryBouncerExpansionCallback primaryBouncerExpansionCallback = arrayList.get(i);
            i++;
            primaryBouncerExpansionCallback.onStartingToHide();
        }
    }

    public final void dispatchStartingToShow() {
        ArrayList<PrimaryBouncerExpansionCallback> arrayList = this.expansionCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            PrimaryBouncerExpansionCallback primaryBouncerExpansionCallback = arrayList.get(i);
            i++;
            primaryBouncerExpansionCallback.onStartingToShow();
        }
    }

    public final void dispatchVisibilityChanged(int i) {
        ArrayList<PrimaryBouncerExpansionCallback> arrayList = this.expansionCallbacks;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            PrimaryBouncerExpansionCallback primaryBouncerExpansionCallback = arrayList.get(i2);
            i2++;
            primaryBouncerExpansionCallback.onVisibilityChanged(i == 0);
        }
    }

    public final void removeBouncerExpansionCallback(PrimaryBouncerExpansionCallback primaryBouncerExpansionCallback) {
        this.expansionCallbacks.remove(primaryBouncerExpansionCallback);
    }

    public final void removeKeyguardResetCallback(KeyguardResetCallback keyguardResetCallback) {
        this.resetCallbacks.remove(keyguardResetCallback);
    }
}
