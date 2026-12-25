package com.android.systemui.doze;

import android.hardware.display.AmbientDisplayConfiguration;
import com.android.systemui.dock.DockManager;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DozeDockHandler implements DozeMachine.Part {
    public final DockEventListener mDockEventListener;
    public final DockManager mDockManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DockEventListener implements DockManager.DockEventListener {
        public boolean mRegistered;
        public /* synthetic */ DozeDockHandler this$0;
    }

    static {
        boolean z = DozeService.DEBUG;
    }

    public DozeDockHandler(AmbientDisplayConfiguration ambientDisplayConfiguration, DockManager dockManager, UserTracker userTracker) {
        this.mDockManager = dockManager;
        DockEventListener dockEventListener = new DockEventListener();
        dockEventListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDockEventListener = dockEventListener;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public void setDozeMachine(DozeMachine dozeMachine) {
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        int iOrdinal = state2.ordinal();
        DockEventListener dockEventListener = this.mDockEventListener;
        if (iOrdinal == 1) {
            if (dockEventListener.mRegistered) {
                return;
            }
            dockEventListener.mRegistered = true;
        } else if (iOrdinal == 11 && dockEventListener.mRegistered) {
            dockEventListener.mRegistered = false;
        }
    }
}
