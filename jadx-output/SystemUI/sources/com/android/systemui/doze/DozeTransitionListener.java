package com.android.systemui.doze;

import com.android.systemui.doze.DozeMachine;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl$dozeTransitionModel$1$callback$1;
import com.android.systemui.statusbar.policy.CallbackController;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DozeTransitionListener implements DozeMachine.Part, CallbackController {
    private final Set<DozeTransitionCallback> callbacks = new LinkedHashSet();
    private DozeMachine.State newState;
    private DozeMachine.State oldState;

    public DozeTransitionListener() {
        DozeMachine.State state = DozeMachine.State.UNINITIALIZED;
        this.oldState = state;
        this.newState = state;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(DozeTransitionCallback dozeTransitionCallback) {
        synchronized (this) {
            this.callbacks.add(dozeTransitionCallback);
        }
    }

    public final Set<DozeTransitionCallback> getCallbacks() {
        return this.callbacks;
    }

    public final DozeMachine.State getNewState() {
        return this.newState;
    }

    public final DozeMachine.State getOldState() {
        return this.oldState;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(DozeTransitionCallback dozeTransitionCallback) {
        synchronized (this) {
            this.callbacks.remove(dozeTransitionCallback);
        }
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public /* bridge */ /* synthetic */ void setDozeMachine(DozeMachine dozeMachine) {
        super.setDozeMachine(dozeMachine);
    }

    public final void setNewState(DozeMachine.State state) {
        this.newState = state;
    }

    public final void setOldState(DozeMachine.State state) {
        this.oldState = state;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        Set set;
        this.oldState = state;
        this.newState = state2;
        synchronized (this) {
            set = CollectionsKt___CollectionsKt.toSet(this.callbacks);
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((KeyguardRepositoryImpl$dozeTransitionModel$1$callback$1) ((DozeTransitionCallback) it.next())).onDozeTransition(state, state2);
        }
    }
}
