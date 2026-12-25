package com.android.systemui.statusbar.phone.domain.interactor;

import com.android.systemui.statusbar.phone.data.repository.DarkIconRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DarkIconInteractor {
    public static final Companion Companion = new Companion();
    private final DarkIconRepository repository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Flow toIsAreaDark(Flow flow) {
            DarkIconInteractor$darkState$$inlined$map$1 darkIconInteractor$darkState$$inlined$map$1 = new DarkIconInteractor$darkState$$inlined$map$1(1);
            darkIconInteractor$darkState$$inlined$map$1.$this_unsafeTransform$inlined = flow;
            VarHandle.storeStoreFence();
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(darkIconInteractor$darkState$$inlined$map$1);
            DarkIconInteractor$darkState$$inlined$map$1 darkIconInteractor$darkState$$inlined$map$12 = new DarkIconInteractor$darkState$$inlined$map$1(2);
            darkIconInteractor$darkState$$inlined$map$12.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
            VarHandle.storeStoreFence();
            return FlowKt.distinctUntilChanged(FlowKt.conflate(darkIconInteractor$darkState$$inlined$map$12));
        }
    }

    public DarkIconInteractor(DarkIconRepository darkIconRepository) {
        this.repository = darkIconRepository;
    }

    public static final Flow toIsAreaDark(Flow flow) {
        return Companion.toIsAreaDark(flow);
    }

    public final Flow darkState(int i) {
        StateFlow stateFlowDarkState = this.repository.darkState(i);
        DarkIconInteractor$darkState$$inlined$map$1 darkIconInteractor$darkState$$inlined$map$1 = new DarkIconInteractor$darkState$$inlined$map$1(0);
        darkIconInteractor$darkState$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowDarkState;
        VarHandle.storeStoreFence();
        return darkIconInteractor$darkState$$inlined$map$1;
    }

    public final Flow isAreaDark(int i) {
        return Companion.toIsAreaDark(this.repository.darkState(i));
    }
}
