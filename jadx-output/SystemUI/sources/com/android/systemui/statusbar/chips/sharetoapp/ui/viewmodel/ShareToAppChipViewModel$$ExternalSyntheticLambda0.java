package com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel;

import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShareToAppChipViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ShareToAppChipViewModel.Companion companion = ShareToAppChipViewModel.Companion;
                return "Stop sharing requested from dialog";
            case 1:
                ShareToAppChipViewModel.Companion companion2 = ShareToAppChipViewModel.Companion;
                return "The media projection stop dialog was dismissed";
            default:
                return "Hiding the chip as stop dialog is being shown";
        }
    }
}
