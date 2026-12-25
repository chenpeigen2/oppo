package com.android.systemui.statusbar.quickactions.popups.ui.viewmodel;

import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface StatusBarPopupChipViewModel extends Activatable {
    @Override // com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    QuickActionChipModel getChip();
}
