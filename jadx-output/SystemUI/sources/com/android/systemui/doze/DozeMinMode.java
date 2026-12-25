package com.android.systemui.doze;

import android.hardware.display.AmbientDisplayConfiguration;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.minmode.MinModeManager;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DozeMinMode implements DozeMachine.Part {
    public final MinModeEventListener mMinModeEventListener;
    public final Optional mMinModeManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MinModeEventListener implements MinModeManager.MinModeEventListener {
        public boolean mRegistered;
        public /* synthetic */ DozeMinMode this$0;
    }

    static {
        boolean z = DozeService.DEBUG;
    }

    public DozeMinMode(AmbientDisplayConfiguration ambientDisplayConfiguration, Optional<MinModeManager> optional, UserTracker userTracker) {
        this.mMinModeManager = optional;
        MinModeEventListener minModeEventListener = new MinModeEventListener();
        minModeEventListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMinModeEventListener = minModeEventListener;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public void setDozeMachine(DozeMachine dozeMachine) {
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        MinModeEventListener minModeEventListener = this.mMinModeEventListener;
        DozeMinMode dozeMinMode = minModeEventListener.this$0;
        int iOrdinal = state2.ordinal();
        if (iOrdinal == 1) {
            if (minModeEventListener.mRegistered) {
                return;
            }
            if (dozeMinMode.mMinModeManager.isPresent()) {
                ((MinModeManager) dozeMinMode.mMinModeManager.get()).addListener(minModeEventListener);
            }
            minModeEventListener.mRegistered = true;
            return;
        }
        if (iOrdinal == 11 && minModeEventListener.mRegistered) {
            if (dozeMinMode.mMinModeManager.isPresent()) {
                ((MinModeManager) dozeMinMode.mMinModeManager.get()).removeListener(minModeEventListener);
            }
            minModeEventListener.mRegistered = false;
        }
    }
}
