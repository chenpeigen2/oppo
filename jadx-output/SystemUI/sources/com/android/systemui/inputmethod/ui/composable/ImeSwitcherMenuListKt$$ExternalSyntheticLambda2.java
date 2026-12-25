package com.android.systemui.inputmethod.ui.composable;

import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ImeSwitcherMenuListKt$$ExternalSyntheticLambda2 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj).intValue();
        ImeSwitcherMenuViewModel.MenuItem menuItem = (ImeSwitcherMenuViewModel.MenuItem) obj2;
        return PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(menuItem.getSubtypeIndex(), menuItem.getImeId(), UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
    }
}
