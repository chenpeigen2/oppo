package com.android.systemui.temporarydisplay.chipbar;

import com.android.systemui.temporarydisplay.TemporaryViewDisplayController;
import com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ChipbarCoordinator$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TemporaryViewDisplayController.DisplayInfo f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TemporaryViewDisplayController.DisplayInfo displayInfo = this.f$0;
        ChipbarCoordinator.Companion companion = ChipbarCoordinator.Companion;
        return displayInfo.getView();
    }
}
