package com.oplus.systemui.keyguard.presentation.wrapper;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PresentationLockoutManager {
    private static final String TAG = "PresentationLockoutManager";
    public static final PresentationLockoutManager INSTANCE = new PresentationLockoutManager();
    private static CopyOnWriteArrayList<PresentationLockoutObserver> lockoutObservers = new CopyOnWriteArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PresentationLockoutObserver {
    }

    public static void handleAttemptLockout() {
        Iterator<PresentationLockoutObserver> it = lockoutObservers.iterator();
        while (it.hasNext()) {
            ((KeyguardSecurityModelWrapper) it.next()).onPresentationLockout();
        }
    }

    public final void addPresentationLockoutCallback(PresentationLockoutObserver presentationLockoutObserver) {
        if (lockoutObservers.contains(presentationLockoutObserver)) {
            return;
        }
        lockoutObservers.add(presentationLockoutObserver);
    }

    public final void removePresentationLockoutCallback(PresentationLockoutObserver presentationLockoutObserver) {
        if (lockoutObservers.contains(presentationLockoutObserver)) {
            lockoutObservers.remove(presentationLockoutObserver);
        }
    }
}
