package com.android.systemui.scene.ui.viewmodel;

import com.android.systemui.lifecycle.ExclusiveActivatable;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class UserActionsViewModel extends ExclusiveActivatable {
    private final MutableStateFlow _actions;
    private final StateFlow actions;

    /* renamed from: $r8$lambda$8X8kabvtb4f0VEcRZoe-nfpUCPg, reason: not valid java name */
    public static Unit m6576$r8$lambda$8X8kabvtb4f0VEcRZoenfpUCPg(UserActionsViewModel userActionsViewModel, Map map) {
        userActionsViewModel._actions.setValue(map);
        return Unit.INSTANCE;
    }

    public UserActionsViewModel() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(MapsKt__MapsKt.emptyMap());
        this._actions = MutableStateFlow;
        this.actions = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow getActions() {
        return this.actions;
    }

    public abstract Object hydrateActions(Function1 function1, Continuation continuation);

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public final Object onActivated(Continuation continuation) {
        UserActionsViewModel$$ExternalSyntheticLambda0 userActionsViewModel$$ExternalSyntheticLambda0 = new UserActionsViewModel$$ExternalSyntheticLambda0();
        userActionsViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Object objHydrateActions = hydrateActions(userActionsViewModel$$ExternalSyntheticLambda0, continuation);
        return objHydrateActions == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHydrateActions : Unit.INSTANCE;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onDeactivated(Continuation continuation) {
        this._actions.setValue(MapsKt__MapsKt.emptyMap());
        return Unit.INSTANCE;
    }
}
