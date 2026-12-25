package com.android.wm.shell.onehanded;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OneHandedState {
    public static final int STATE_ACTIVE = 2;
    public static final int STATE_ENTERING = 1;
    public static final int STATE_EXITING = 3;
    public static final int STATE_NONE = 0;
    private static final String TAG = "OneHandedState";
    private static int sCurrentState;
    private List<OnStateChangedListener> mStateChangeListeners = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnStateChangedListener {
        default void onStateChanged(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    @interface State {
    }

    public OneHandedState() {
        sCurrentState = 0;
    }

    public void addSListeners(OnStateChangedListener onStateChangedListener) {
        this.mStateChangeListeners.add(onStateChangedListener);
    }

    public void dump(PrintWriter printWriter) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(TAG, "  sCurrentState=", printWriter), sCurrentState, printWriter);
    }

    public int getState() {
        return sCurrentState;
    }

    public boolean isInOneHanded() {
        return sCurrentState == 2;
    }

    public boolean isTransitioning() {
        int i = sCurrentState;
        return i == 1 || i == 3;
    }

    public void setState(int i) {
        KeyguardService$$ExternalSyntheticOutline0.m(i, "newState = ", "OneHandedState");
        sCurrentState = i;
        if (this.mStateChangeListeners.isEmpty()) {
            return;
        }
        List<OnStateChangedListener> list = this.mStateChangeListeners;
        OneHandedState$$ExternalSyntheticLambda0 oneHandedState$$ExternalSyntheticLambda0 = new OneHandedState$$ExternalSyntheticLambda0();
        oneHandedState$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        list.forEach(oneHandedState$$ExternalSyntheticLambda0);
    }
}
