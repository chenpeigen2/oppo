package com.android.systemui.globalactions.ui.viewmodel;

import androidx.compose.runtime.State;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.globalactions.shared.model.GlobalActionType;
import com.android.systemui.globalactions.shared.model.GlobalActionsEvent;
import com.android.systemui.globalactions.ui.viewmodel.GlobalActionUiState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockGlobalActionViewModel extends GlobalActionViewModel {
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final GlobalActionType key = GlobalActionType.LOCK;
    private final State state$delegate;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        LockGlobalActionViewModel create();
    }

    public static Unit $r8$lambda$J04yWLXI8F40e3l_oLY0llIAZu4(LockGlobalActionViewModel lockGlobalActionViewModel) {
        lockGlobalActionViewModel.uiEventLogger.log(GlobalActionsEvent.GA_LOCK_PRESS);
        lockGlobalActionViewModel.deviceEntryInteractor.lockNow("LockGlobalAction");
        return Unit.INSTANCE;
    }

    public LockGlobalActionViewModel(DeviceEntryInteractor deviceEntryInteractor, AuthenticationInteractor authenticationInteractor, UiEventLogger uiEventLogger) {
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.uiEventLogger = uiEventLogger;
        StateFlow authenticationMethod = authenticationInteractor.getAuthenticationMethod();
        LockGlobalActionViewModel$special$$inlined$map$1 lockGlobalActionViewModel$special$$inlined$map$1 = new LockGlobalActionViewModel$special$$inlined$map$1();
        lockGlobalActionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = authenticationMethod;
        lockGlobalActionViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.state$delegate = hydratedStateOf(lockGlobalActionViewModel$special$$inlined$map$1, "LockGlobalActionViewModel.state", toUiState(((AuthenticationMethodModel) authenticationInteractor.getAuthenticationMethod().getValue()).isSecure));
    }

    @Override // com.android.systemui.globalactions.ui.viewmodel.GlobalActionViewModel
    public GlobalActionType getKey() {
        return this.key;
    }

    @Override // com.android.systemui.globalactions.ui.viewmodel.GlobalActionViewModel
    public GlobalActionUiState getState() {
        return (GlobalActionUiState) this.state$delegate.getValue();
    }

    public final GlobalActionUiState toUiState(boolean z) {
        if (!z) {
            return new GlobalActionUiState.Hidden(getKey());
        }
        GlobalActionType key = getKey();
        Icon.Resource resource = new Icon.Resource(R.drawable.ic_global_actions_lockdown, null);
        LockGlobalActionViewModel$$ExternalSyntheticLambda0 lockGlobalActionViewModel$$ExternalSyntheticLambda0 = new LockGlobalActionViewModel$$ExternalSyntheticLambda0();
        lockGlobalActionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return new GlobalActionUiState.Visible(key, resource, android.R.string.keyguard_password_enter_password_code, lockGlobalActionViewModel$$ExternalSyntheticLambda0, null);
    }
}
