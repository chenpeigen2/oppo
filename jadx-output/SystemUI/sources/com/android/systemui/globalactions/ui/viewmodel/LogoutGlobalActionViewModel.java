package com.android.systemui.globalactions.ui.viewmodel;

import androidx.compose.runtime.State;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.globalactions.shared.model.GlobalActionType;
import com.android.systemui.globalactions.ui.viewmodel.GlobalActionUiState;
import com.android.systemui.user.domain.interactor.UserLogoutInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LogoutGlobalActionViewModel extends GlobalActionViewModel {
    private final GlobalActionType key = GlobalActionType.LOGOUT;
    private final State state$delegate;
    private final UserLogoutInteractor userLogoutInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        LogoutGlobalActionViewModel create();
    }

    /* renamed from: $r8$lambda$IvdkzVScNCxb8poUpCP3aP-lAsQ, reason: not valid java name */
    public static Unit m5782$r8$lambda$IvdkzVScNCxb8poUpCP3aPlAsQ(LogoutGlobalActionViewModel logoutGlobalActionViewModel) {
        logoutGlobalActionViewModel.userLogoutInteractor.logOut();
        return Unit.INSTANCE;
    }

    public LogoutGlobalActionViewModel(UserLogoutInteractor userLogoutInteractor) {
        this.userLogoutInteractor = userLogoutInteractor;
        StateFlow stateFlowIsLogoutEnabled = userLogoutInteractor.isLogoutEnabled();
        LogoutGlobalActionViewModel$special$$inlined$map$1 logoutGlobalActionViewModel$special$$inlined$map$1 = new LogoutGlobalActionViewModel$special$$inlined$map$1();
        logoutGlobalActionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsLogoutEnabled;
        logoutGlobalActionViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.state$delegate = hydratedStateOf(logoutGlobalActionViewModel$special$$inlined$map$1, "sign_out_action_state", toUiState$1(((Boolean) userLogoutInteractor.isLogoutEnabled().getValue()).booleanValue()));
    }

    @Override // com.android.systemui.globalactions.ui.viewmodel.GlobalActionViewModel
    public GlobalActionType getKey() {
        return this.key;
    }

    @Override // com.android.systemui.globalactions.ui.viewmodel.GlobalActionViewModel
    public GlobalActionUiState getState() {
        return (GlobalActionUiState) this.state$delegate.getValue();
    }

    public final GlobalActionUiState toUiState$1(boolean z) {
        if (!z) {
            return new GlobalActionUiState.Hidden(getKey());
        }
        GlobalActionType key = getKey();
        Icon.Resource resource = new Icon.Resource(R.drawable.ic_global_actions_logout, null);
        LogoutGlobalActionViewModel$$ExternalSyntheticLambda0 logoutGlobalActionViewModel$$ExternalSyntheticLambda0 = new LogoutGlobalActionViewModel$$ExternalSyntheticLambda0();
        logoutGlobalActionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return new GlobalActionUiState.Visible(key, resource, android.R.string.keyguard_accessibility_unlock_area_collapsed, logoutGlobalActionViewModel$$ExternalSyntheticLambda0, null);
    }
}
