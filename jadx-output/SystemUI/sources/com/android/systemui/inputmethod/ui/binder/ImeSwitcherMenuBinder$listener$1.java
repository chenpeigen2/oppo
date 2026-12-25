package com.android.systemui.inputmethod.ui.binder;

import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuBinderViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ImeSwitcherMenuBinder$listener$1 implements ImeSwitcherMenuBinderViewModel.DisplayChangeListener {
    public /* synthetic */ ImeSwitcherMenuBinder this$0;

    @Override // com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuBinderViewModel.DisplayChangeListener
    public final void onChanged(int i, Integer num, Integer num2) {
        ImeSwitcherMenuBinder.access$updateUiState(this.this$0, i, num, num2);
    }
}
