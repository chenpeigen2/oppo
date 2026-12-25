package com.android.systemui.statusbar.quickactions.av.ui.compose;

import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioLookDrillInViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StudioLookDrillInKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StudioLookDrillInViewModel f$0;

    public /* synthetic */ StudioLookDrillInKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        StudioLookDrillInViewModel studioLookDrillInViewModel = this.f$0;
        switch (i) {
            case 0:
                studioLookDrillInViewModel.getReturnToMainPage().invoke();
                return Unit.INSTANCE;
            case 1:
                return studioLookDrillInViewModel.getFaceRetouchButtonViewModelFactory().create();
            default:
                return studioLookDrillInViewModel.getPortraitRelightButtonViewModelFactory().create();
        }
    }
}
