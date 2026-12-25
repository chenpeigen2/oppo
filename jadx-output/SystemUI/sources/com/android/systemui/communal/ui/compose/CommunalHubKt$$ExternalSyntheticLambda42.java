package com.android.systemui.communal.ui.compose;

import androidx.compose.material3.SheetState;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.CommunalEditModeViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda42 implements Function1 {
    public /* synthetic */ SheetState f$0;
    public /* synthetic */ BaseCommunalViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SheetState sheetState = this.f$0;
        BaseCommunalViewModel baseCommunalViewModel = this.f$1;
        if (!sheetState.isVisible()) {
            ((CommunalEditModeViewModel) baseCommunalViewModel).onDisclaimerDismissed();
        }
        return Unit.INSTANCE;
    }
}
