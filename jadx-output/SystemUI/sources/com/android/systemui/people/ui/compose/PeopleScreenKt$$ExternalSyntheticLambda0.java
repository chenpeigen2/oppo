package com.android.systemui.people.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import com.android.systemui.people.ui.viewmodel.PeopleViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleScreenKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ PeopleViewModel f$0;
    public /* synthetic */ State f$1;
    public /* synthetic */ State f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PeopleViewModel peopleViewModel = this.f$0;
        State state = this.f$1;
        State state2 = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1665605340, iIntValue, -1, "com.android.systemui.people.ui.compose.PeopleScreen.<anonymous> (PeopleScreen.kt:82)");
            }
            if (((List) state.getValue()).isEmpty() && ((List) state2.getValue()).isEmpty()) {
                composer.startReplaceGroup(-291330381);
                PeopleScreenEmptyKt.PeopleScreenEmpty(peopleViewModel.getOnUserJourneyCancelled(), null, composer, 0, 2);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-291440524);
                PeopleScreenKt.PeopleScreenWithConversations((List) state.getValue(), (List) state2.getValue(), peopleViewModel.getOnTileClicked(), null, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
