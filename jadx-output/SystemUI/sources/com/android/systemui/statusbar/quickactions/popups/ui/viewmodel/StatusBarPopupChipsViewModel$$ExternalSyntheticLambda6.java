package com.android.systemui.statusbar.quickactions.popups.ui.viewmodel;

import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipId;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarPopupChipsViewModel$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarPopupChipsViewModel f$0;

    public /* synthetic */ StatusBarPopupChipsViewModel$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object next;
        boolean z;
        int i = this.$r8$classId;
        StatusBarPopupChipsViewModel statusBarPopupChipsViewModel = this.f$0;
        switch (i) {
            case 0:
                return StatusBarPopupChipsViewModel.m6870$r8$lambda$F2KQJdz9j0N2KIoQas_AQa077Y(statusBarPopupChipsViewModel);
            default:
                QuickActionChipId currentActiveQuickActionId = statusBarPopupChipsViewModel.getCurrentActiveQuickActionId();
                if (currentActiveQuickActionId == null) {
                    z = false;
                } else {
                    Iterator<T> it = statusBarPopupChipsViewModel.getIncomingQuickActionChipBundle().getAsList().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((QuickActionChipModel) next).getChipId(), currentActiveQuickActionId)) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    z = next instanceof QuickActionChipModel.Hidden;
                }
                return Boolean.valueOf(z);
        }
    }
}
