package com.android.systemui.user.ui.binder;

import android.view.View;
import com.android.systemui.animation.Expandable;
import com.android.systemui.statusbar.phone.userswitcher.StatusBarUserSwitcherContainer;
import com.android.systemui.user.ui.viewmodel.StatusBarUserChipViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StatusBarUserChipViewBinder$bindButton$1 implements View.OnClickListener {
    public /* synthetic */ StatusBarUserSwitcherContainer $view;
    public /* synthetic */ StatusBarUserChipViewModel $viewModel;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.$viewModel.getOnClick().invoke(Expandable.Companion.fromView(this.$view), this.$view.getContext());
    }
}
