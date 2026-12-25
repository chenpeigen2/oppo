package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.material3.SearchBarKt;
import androidx.compose.material3.SearchBarState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditScreenWithSearchKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ SearchBarState f$0;
    public /* synthetic */ ComposableLambda f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SearchBarState searchBarState = this.f$0;
        ComposableLambda composableLambda = this.f$1;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-251593149, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.EditScreenWithSearch.<anonymous> (EditScreenWithSearch.kt:108)");
            }
            SearchBarKt.m1587SearchBarnbWgWpA(searchBarState, composableLambda, null, null, null, 0.0f, 0.0f, composer, 48, 124);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
