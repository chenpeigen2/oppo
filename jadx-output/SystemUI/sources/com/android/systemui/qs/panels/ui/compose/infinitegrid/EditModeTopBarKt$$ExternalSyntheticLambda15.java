package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.viewmodel.EditTopBarActionViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditModeTopBarKt$$ExternalSyntheticLambda15 implements Function0 {
    public /* synthetic */ EditTopBarActionViewModel f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        EditTopBarActionViewModel editTopBarActionViewModel = this.f$0;
        Function0 function0 = this.f$1;
        editTopBarActionViewModel.getOnClick().invoke();
        function0.invoke();
        return Unit.INSTANCE;
    }
}
