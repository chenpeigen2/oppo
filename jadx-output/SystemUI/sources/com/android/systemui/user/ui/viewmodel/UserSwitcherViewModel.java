package com.android.systemui.user.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.ui.drawable.CircularDrawable;
import com.android.systemui.user.domain.interactor.GuestUserInteractor;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import com.android.systemui.user.legacyhelper.ui.LegacyUserUiHelper;
import com.android.systemui.user.shared.model.UserActionModel;
import com.android.systemui.user.shared.model.UserModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserSwitcherViewModel {
    private final MutableStateFlow _isMenuVisible;
    private final GuestUserInteractor guestUserInteractor;
    private final MutableStateFlow hasCancelButtonBeenClicked;
    private final Flow isFinishRequested;
    private final MutableStateFlow isFinishRequiredDueToExecutedAction;
    private final Flow isMenuVisible;
    private final Flow isOpenMenuButtonVisible;
    private final Flow maximumUserColumns;
    private final Flow menu;
    private final Flow selectedUser;
    private final MutableStateFlow userSwitched;
    private final UserSwitcherInteractor userSwitcherInteractor;
    private final Flow users;

    public static Unit $r8$lambda$PWRgVOvUf9p4IigL69SYMx4dP0Q(UserSwitcherViewModel userSwitcherViewModel, UserModel userModel) {
        userSwitcherViewModel.userSwitcherInteractor.selectUser(userModel.getId(), null);
        userSwitcherViewModel.userSwitched.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$zmguEEtT0elMEFHMK27-A4pqQAI, reason: not valid java name */
    public static Unit m6895$r8$lambda$zmguEEtT0elMEFHMK27A4pqQAI(UserSwitcherViewModel userSwitcherViewModel, UserActionModel userActionModel) {
        userSwitcherViewModel.userSwitcherInteractor.executeAction(userActionModel, null);
        if (userActionModel != UserActionModel.ADD_USER) {
            userSwitcherViewModel.isFinishRequiredDueToExecutedAction.setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public UserSwitcherViewModel(UserSwitcherInteractor userSwitcherInteractor, GuestUserInteractor guestUserInteractor) {
        this.userSwitcherInteractor = userSwitcherInteractor;
        this.guestUserInteractor = guestUserInteractor;
        Flow selectedUser = userSwitcherInteractor.getSelectedUser();
        UserSwitcherViewModel$special$$inlined$map$1 userSwitcherViewModel$special$$inlined$map$1 = new UserSwitcherViewModel$special$$inlined$map$1(0);
        userSwitcherViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = selectedUser;
        userSwitcherViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.selectedUser = userSwitcherViewModel$special$$inlined$map$1;
        Flow users = userSwitcherInteractor.getUsers();
        UserSwitcherViewModel$special$$inlined$map$1 userSwitcherViewModel$special$$inlined$map$12 = new UserSwitcherViewModel$special$$inlined$map$1(1);
        userSwitcherViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = users;
        userSwitcherViewModel$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.users = userSwitcherViewModel$special$$inlined$map$12;
        UserSwitcherViewModel$special$$inlined$map$1 userSwitcherViewModel$special$$inlined$map$13 = new UserSwitcherViewModel$special$$inlined$map$1(3);
        userSwitcherViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = userSwitcherViewModel$special$$inlined$map$12;
        userSwitcherViewModel$special$$inlined$map$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.maximumUserColumns = userSwitcherViewModel$special$$inlined$map$13;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isMenuVisible = MutableStateFlow;
        this.isMenuVisible = MutableStateFlow;
        Flow actions = userSwitcherInteractor.getActions();
        UserSwitcherViewModel$special$$inlined$map$1 userSwitcherViewModel$special$$inlined$map$14 = new UserSwitcherViewModel$special$$inlined$map$1(2);
        userSwitcherViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = actions;
        userSwitcherViewModel$special$$inlined$map$14.this$0 = this;
        VarHandle.storeStoreFence();
        this.menu = userSwitcherViewModel$special$$inlined$map$14;
        UserSwitcherViewModel$special$$inlined$map$5 userSwitcherViewModel$special$$inlined$map$5 = new UserSwitcherViewModel$special$$inlined$map$5();
        userSwitcherViewModel$special$$inlined$map$5.$this_unsafeTransform$inlined = userSwitcherViewModel$special$$inlined$map$14;
        VarHandle.storeStoreFence();
        this.isOpenMenuButtonVisible = userSwitcherViewModel$special$$inlined$map$5;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this.hasCancelButtonBeenClicked = MutableStateFlow2;
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this.isFinishRequiredDueToExecutedAction = MutableStateFlow3;
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this.userSwitched = MutableStateFlow4;
        this.isFinishRequested = FlowKt.combine(MutableStateFlow2, MutableStateFlow3, MutableStateFlow4, new UserSwitcherViewModel$createFinishRequestedFlow$1(4, null));
    }

    public static final UserActionViewModel access$toViewModel(UserSwitcherViewModel userSwitcherViewModel, UserActionModel userActionModel) {
        long jOrdinal = userActionModel.ordinal();
        UserActionModel userActionModel2 = UserActionModel.ADD_SUPERVISED_USER;
        int i = 0;
        boolean z = userActionModel == userActionModel2;
        UserActionModel userActionModel3 = UserActionModel.ADD_USER;
        boolean z2 = userActionModel == userActionModel3;
        UserActionModel userActionModel4 = UserActionModel.ENTER_GUEST_MODE;
        boolean z3 = userActionModel == userActionModel4;
        UserActionModel userActionModel5 = UserActionModel.NAVIGATE_TO_USER_MANAGEMENT;
        int i2 = z2 ? R.drawable.ic_account_circle_filled : z2 ? R.drawable.ic_add : z3 ? R.drawable.ic_account_circle : z ? R.drawable.ic_add_supervised_user : userActionModel == userActionModel5 ? R.drawable.ic_manage_users : R.drawable.ic_avatar_user;
        boolean z4 = userActionModel == userActionModel4;
        GuestUserInteractor guestUserInteractor = userSwitcherViewModel.guestUserInteractor;
        int userSwitcherActionTextResourceId = LegacyUserUiHelper.getUserSwitcherActionTextResourceId(z4, guestUserInteractor.isGuestUserAutoCreated, guestUserInteractor.isGuestUserResetting, userActionModel == userActionModel3, userActionModel == userActionModel2, true, userActionModel == userActionModel5);
        UserSwitcherViewModel$$ExternalSyntheticLambda0 userSwitcherViewModel$$ExternalSyntheticLambda0 = new UserSwitcherViewModel$$ExternalSyntheticLambda0(i);
        userSwitcherViewModel$$ExternalSyntheticLambda0.f$0 = userSwitcherViewModel;
        userSwitcherViewModel$$ExternalSyntheticLambda0.f$1 = userActionModel;
        VarHandle.storeStoreFence();
        return new UserActionViewModel(jOrdinal, i2, userSwitcherActionTextResourceId, userSwitcherViewModel$$ExternalSyntheticLambda0);
    }

    public final Flow getMaximumUserColumns() {
        return this.maximumUserColumns;
    }

    public final Flow getMenu() {
        return this.menu;
    }

    public final Flow getSelectedUser() {
        return this.selectedUser;
    }

    public final Flow getUsers() {
        return this.users;
    }

    public final Flow isFinishRequested() {
        return this.isFinishRequested;
    }

    public final Flow isMenuVisible() {
        return this.isMenuVisible;
    }

    public final Flow isOpenMenuButtonVisible() {
        return this.isOpenMenuButtonVisible;
    }

    public final void onCancelButtonClicked() {
        this.hasCancelButtonBeenClicked.setValue(Boolean.TRUE);
    }

    public final void onFinished() {
        MutableStateFlow mutableStateFlow = this.hasCancelButtonBeenClicked;
        Boolean bool = Boolean.FALSE;
        mutableStateFlow.setValue(bool);
        this.isFinishRequiredDueToExecutedAction.setValue(bool);
        this.userSwitched.setValue(bool);
    }

    public final void onMenuClosed() {
        this._isMenuVisible.setValue(Boolean.FALSE);
    }

    public final void onOpenMenuButtonClicked() {
        this._isMenuVisible.setValue(Boolean.TRUE);
    }

    public static final UserViewModel access$toViewModel(UserSwitcherViewModel userSwitcherViewModel, UserModel userModel) {
        Text name;
        UserSwitcherViewModel$$ExternalSyntheticLambda0 userSwitcherViewModel$$ExternalSyntheticLambda0;
        float f;
        int id = userModel.getId();
        if (userModel.isGuest && userModel.isSelected) {
            name = new Text.Resource(R.string.guest_exit_quick_settings_button);
        } else {
            name = userModel.getName();
        }
        CircularDrawable circularDrawable = new CircularDrawable(userModel.getImage());
        boolean z = userModel.isSelected;
        boolean z2 = userModel.isSelectable;
        float f2 = z2 ? 1.0f : 0.38f;
        if (z2) {
            UserSwitcherViewModel$$ExternalSyntheticLambda0 userSwitcherViewModel$$ExternalSyntheticLambda02 = new UserSwitcherViewModel$$ExternalSyntheticLambda0(1);
            userSwitcherViewModel$$ExternalSyntheticLambda02.f$0 = userSwitcherViewModel;
            userSwitcherViewModel$$ExternalSyntheticLambda02.f$1 = userModel;
            VarHandle.storeStoreFence();
            float f3 = f2;
            userSwitcherViewModel$$ExternalSyntheticLambda0 = userSwitcherViewModel$$ExternalSyntheticLambda02;
            f = f3;
        } else {
            f = f2;
            userSwitcherViewModel$$ExternalSyntheticLambda0 = null;
        }
        return new UserViewModel(id, name, circularDrawable, z, f, userSwitcherViewModel$$ExternalSyntheticLambda0);
    }
}
