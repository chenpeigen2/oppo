package com.android.settingslib.widget;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListSwitcherDialogFragment$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ListSwitcherDialogFragment f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ListSwitcherDialogFragment listSwitcherDialogFragment = this.f$0;
        ListDialogItemInfo listDialogItemInfo = (ListDialogItemInfo) obj;
        ListSwitcherViewModel listSwitcherViewModel = listSwitcherDialogFragment.viewModel;
        if (listSwitcherViewModel == null) {
            listSwitcherViewModel = null;
        }
        listSwitcherViewModel.onItemSelected(listDialogItemInfo);
        listSwitcherDialogFragment.dismissInternal(false, false, false);
        return Unit.INSTANCE;
    }
}
