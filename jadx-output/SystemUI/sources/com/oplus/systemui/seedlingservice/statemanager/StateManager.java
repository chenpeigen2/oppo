package com.oplus.systemui.seedlingservice.statemanager;

import android.content.Context;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.seedlingservice.utils.LogUtil;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StateManager {
    private static final String TAG = "StateManager";
    private static boolean isKeyguardOccluded;
    private static boolean isKeyguardShowing;
    public static final StateManager INSTANCE = new StateManager();
    private static final ConcurrentHashMap<String, StateListener> listeners = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface StateListener {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes8.dex */
        public final class DefaultImpls {
            @Deprecated
            public static void onCancelIntent(StateListener stateListener) {
                StateListener.super.onCancelIntent();
            }

            @Deprecated
            public static void onLocked(StateListener stateListener) {
                StateListener.super.onLocked();
            }
        }

        default void onCancelIntent() {
        }

        default void onLocked() {
        }
    }

    private StateManager() {
    }

    public final void addListener(String str, StateListener stateListener) {
        listeners.put(str, stateListener);
    }

    public final void destroyEventCard(String str) {
        LogUtil.i(TAG, "destroyEventCard eventId=" + str);
        StateListener stateListener = listeners.get(str);
        if (stateListener != null) {
            stateListener.onCancelIntent();
        }
    }

    public final void dump(PrintWriter printWriter) {
        printWriter.println(TAG);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tisKeyguardShowing: ", isKeyguardShowing);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tisKeyguardOccluded: ", isKeyguardOccluded);
        printWriter.println("\tlisteners: " + listeners);
    }

    public final void init(Context context) {
    }

    public final boolean isKeyguardOccluded() {
        return isKeyguardOccluded;
    }

    public final boolean isKeyguardShowing() {
        return isKeyguardShowing;
    }

    public final void onDestroy() {
        LogUtil.i(TAG, "destroy all seedling card");
        Iterator<T> it = listeners.values().iterator();
        while (it.hasNext()) {
            ((StateListener) it.next()).onCancelIntent();
        }
    }

    public final void onKeyGuardStatusChange(boolean z, boolean z2) {
        LogUtil.i(TAG, "onKeyGuardStatusChange: isKeyguardShowing=" + z + ", isKeyguardOccluded=" + z2);
        isKeyguardShowing = z;
        isKeyguardOccluded = z2;
        Iterator<T> it = listeners.values().iterator();
        while (it.hasNext()) {
            ((StateListener) it.next()).onLocked();
        }
    }

    public final void removeListener(String str) {
        listeners.remove(str);
    }
}
