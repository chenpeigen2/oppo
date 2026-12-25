package com.android.systemui.inputmethod.data.repository;

import com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel;
import com.android.systemui.inputmethod.shared.model.ModelChangeListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ImeSwitcherMenuRepository {
    ImeSwitcherMenuModel getModel(int i);

    void notifyImeAndSubtypeSelected(String str, int i, int i2);

    void registerModelChangeListener(ModelChangeListener modelChangeListener);

    void unregisterModelChangeListener(ModelChangeListener modelChangeListener);
}
