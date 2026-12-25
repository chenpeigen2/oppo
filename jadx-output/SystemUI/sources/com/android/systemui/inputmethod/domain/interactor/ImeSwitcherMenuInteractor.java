package com.android.systemui.inputmethod.domain.interactor;

import com.android.systemui.inputmethod.data.repository.ImeSwitcherMenuRepository;
import com.android.systemui.inputmethod.data.repository.ImeSwitcherMenuRepositoryImpl;
import com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel;
import com.android.systemui.inputmethod.shared.model.ModelChangeListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ImeSwitcherMenuInteractor {
    private final ImeSwitcherMenuRepository repository;

    public ImeSwitcherMenuInteractor(ImeSwitcherMenuRepository imeSwitcherMenuRepository) {
        this.repository = imeSwitcherMenuRepository;
    }

    public final ImeSwitcherMenuModel getModel(int i) {
        return this.repository.getModel(i);
    }

    public final void onImeAndSubtypeSelected(String str, int i, int i2) {
        this.repository.notifyImeAndSubtypeSelected(str, i, i2);
    }

    public final void onVisibilityChanged(int i, int i2, boolean z) {
        ((ImeSwitcherMenuRepositoryImpl) this.repository).notifyVisibilityChanged(i, i2, z);
    }

    public final void registerModelChangeListener(ModelChangeListener modelChangeListener) {
        this.repository.registerModelChangeListener(modelChangeListener);
    }

    public final boolean shouldShowSettingsButton(int i) {
        return ((ImeSwitcherMenuRepositoryImpl) this.repository).shouldShowSettingsButton(i);
    }

    public final void unregisterModelChangeListener(ModelChangeListener modelChangeListener) {
        this.repository.unregisterModelChangeListener(modelChangeListener);
    }
}
