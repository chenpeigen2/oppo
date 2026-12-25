package com.android.systemui.inputmethod.ui.viewmodel;

import com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel;
import com.android.systemui.inputmethod.shared.model.ModelChangeListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ImeSwitcherMenuViewModel$activate$listener$1 implements ModelChangeListener {
    public /* synthetic */ ImeSwitcherMenuViewModel this$0;

    @Override // com.android.systemui.inputmethod.shared.model.ModelChangeListener
    public final void onChanged(int i, ImeSwitcherMenuModel imeSwitcherMenuModel) {
        ImeSwitcherMenuViewModel imeSwitcherMenuViewModel = this.this$0;
        if (i == imeSwitcherMenuViewModel.userId) {
            imeSwitcherMenuViewModel.updateState(imeSwitcherMenuModel);
        }
    }
}
