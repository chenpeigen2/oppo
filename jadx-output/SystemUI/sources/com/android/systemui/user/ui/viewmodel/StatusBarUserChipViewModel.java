package com.android.systemui.user.ui.viewmodel;

import android.content.Context;
import com.android.systemui.animation.Expandable;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StatusBarUserChipViewModel {
    private final UserSwitcherInteractor interactor;
    private final Flow isChipVisible;
    private final Function2 onClick;
    private final Flow userAvatar;
    private final Flow userName;

    public static Unit $r8$lambda$hYcrDEMoPHT0mpD1Oks2Y2OshQY(StatusBarUserChipViewModel statusBarUserChipViewModel, Expandable expandable, Context context) {
        UserSwitcherInteractor.showUserSwitcher$default(statusBarUserChipViewModel.interactor, expandable, context, 4);
        return Unit.INSTANCE;
    }

    public StatusBarUserChipViewModel(UserSwitcherInteractor userSwitcherInteractor) {
        Flow flowFlowOf;
        this.interactor = userSwitcherInteractor;
        if (getChipEnabled()) {
            Flow users = userSwitcherInteractor.getUsers();
            StatusBarUserChipViewModel$$ExternalSyntheticLambda0 statusBarUserChipViewModel$$ExternalSyntheticLambda0 = new StatusBarUserChipViewModel$$ExternalSyntheticLambda0(0);
            Flow flowConflate = FlowKt.conflate(users);
            StatusBarUserChipViewModel$special$$inlined$mapDirect$1 statusBarUserChipViewModel$special$$inlined$mapDirect$1 = new StatusBarUserChipViewModel$special$$inlined$mapDirect$1(0);
            statusBarUserChipViewModel$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
            statusBarUserChipViewModel$special$$inlined$mapDirect$1.$callee$inlined = statusBarUserChipViewModel$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            flowFlowOf = statusBarUserChipViewModel$special$$inlined$mapDirect$1;
        } else {
            flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
        }
        this.isChipVisible = flowFlowOf;
        Flow selectedUser = userSwitcherInteractor.getSelectedUser();
        StatusBarUserChipViewModel$$ExternalSyntheticLambda0 statusBarUserChipViewModel$$ExternalSyntheticLambda02 = new StatusBarUserChipViewModel$$ExternalSyntheticLambda0(1);
        Flow flowConflate2 = FlowKt.conflate(selectedUser);
        StatusBarUserChipViewModel$special$$inlined$mapDirect$1 statusBarUserChipViewModel$special$$inlined$mapDirect$12 = new StatusBarUserChipViewModel$special$$inlined$mapDirect$1(1);
        statusBarUserChipViewModel$special$$inlined$mapDirect$12.$this_unsafeTransform$inlined = flowConflate2;
        statusBarUserChipViewModel$special$$inlined$mapDirect$12.$callee$inlined = statusBarUserChipViewModel$$ExternalSyntheticLambda02;
        VarHandle.storeStoreFence();
        this.userName = statusBarUserChipViewModel$special$$inlined$mapDirect$12;
        Flow selectedUser2 = userSwitcherInteractor.getSelectedUser();
        StatusBarUserChipViewModel$$ExternalSyntheticLambda0 statusBarUserChipViewModel$$ExternalSyntheticLambda03 = new StatusBarUserChipViewModel$$ExternalSyntheticLambda0(2);
        Flow flowConflate3 = FlowKt.conflate(selectedUser2);
        StatusBarUserChipViewModel$special$$inlined$mapDirect$1 statusBarUserChipViewModel$special$$inlined$mapDirect$13 = new StatusBarUserChipViewModel$special$$inlined$mapDirect$1(2);
        statusBarUserChipViewModel$special$$inlined$mapDirect$13.$this_unsafeTransform$inlined = flowConflate3;
        statusBarUserChipViewModel$special$$inlined$mapDirect$13.$callee$inlined = statusBarUserChipViewModel$$ExternalSyntheticLambda03;
        VarHandle.storeStoreFence();
        this.userAvatar = statusBarUserChipViewModel$special$$inlined$mapDirect$13;
        StatusBarUserChipViewModel$$ExternalSyntheticLambda3 statusBarUserChipViewModel$$ExternalSyntheticLambda3 = new StatusBarUserChipViewModel$$ExternalSyntheticLambda3();
        statusBarUserChipViewModel$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.onClick = statusBarUserChipViewModel$$ExternalSyntheticLambda3;
    }

    public final boolean getChipEnabled() {
        return this.interactor.isStatusBarUserChipEnabled();
    }

    public final Function2 getOnClick() {
        return this.onClick;
    }

    public final Flow getUserAvatar() {
        return this.userAvatar;
    }

    public final Flow getUserName() {
        return this.userName;
    }

    public final Flow isChipVisible() {
        return this.isChipVisible;
    }
}
