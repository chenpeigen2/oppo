package com.android.systemui.inputmethod.ui.viewmodel;

import com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel;
import com.android.systemui.inputmethod.shared.model.ModelChangeListener;
import com.android.systemui.inputmethod.ui.binder.ImeSwitcherMenuBinder$listener$1;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuBinderViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ImeSwitcherMenuBinderViewModel$registerDisplayChangeListener$modelListener$1 implements ModelChangeListener {
    public /* synthetic */ ImeSwitcherMenuBinderViewModel.DisplayChangeListener $listener;

    @Override // com.android.systemui.inputmethod.shared.model.ModelChangeListener
    public final void onChanged(int i, ImeSwitcherMenuModel imeSwitcherMenuModel) {
        ((ImeSwitcherMenuBinder$listener$1) this.$listener).onChanged(i, imeSwitcherMenuModel != null ? Integer.valueOf(imeSwitcherMenuModel.getEntryPoint()) : null, imeSwitcherMenuModel != null ? Integer.valueOf(imeSwitcherMenuModel.getDisplayId()) : null);
    }
}
