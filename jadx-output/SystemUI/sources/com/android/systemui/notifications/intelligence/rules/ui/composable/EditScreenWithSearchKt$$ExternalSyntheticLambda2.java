package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.material3.SearchBarKt;
import androidx.compose.material3.SearchBarState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditScreenWithSearchKt$$ExternalSyntheticLambda2 implements Function4 {
    public /* synthetic */ SearchBarState f$0;
    public /* synthetic */ ComposableLambda f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ State f$7;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        SearchBarState searchBarState = this.f$0;
        ComposableLambda composableLambda = this.f$1;
        Function1 function1 = this.f$2;
        Function3 function3 = this.f$3;
        Function1 function12 = this.f$4;
        Function1 function13 = this.f$5;
        Function1 function14 = this.f$6;
        State state = this.f$7;
        List list = (List) obj;
        SelectionHandler selectionHandler = (SelectionHandler) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1300736634, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.EditScreenWithSearch.<anonymous> (EditScreenWithSearch.kt:110)");
        }
        EditScreenWithSearchKt$$ExternalSyntheticLambda5 editScreenWithSearchKt$$ExternalSyntheticLambda5 = new EditScreenWithSearchKt$$ExternalSyntheticLambda5();
        editScreenWithSearchKt$$ExternalSyntheticLambda5.f$0 = selectionHandler;
        editScreenWithSearchKt$$ExternalSyntheticLambda5.f$1 = list;
        editScreenWithSearchKt$$ExternalSyntheticLambda5.f$2 = function1;
        editScreenWithSearchKt$$ExternalSyntheticLambda5.f$3 = function3;
        editScreenWithSearchKt$$ExternalSyntheticLambda5.f$4 = function12;
        editScreenWithSearchKt$$ExternalSyntheticLambda5.f$5 = function13;
        editScreenWithSearchKt$$ExternalSyntheticLambda5.f$6 = function14;
        editScreenWithSearchKt$$ExternalSyntheticLambda5.f$7 = state;
        VarHandle.storeStoreFence();
        SearchBarKt.m1583ExpandedFullScreenSearchBar_UtchM0(searchBarState, composableLambda, null, null, null, 0.0f, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(-123963763, true, editScreenWithSearchKt$$ExternalSyntheticLambda5, composer, 54), composer, 805306416, 508);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
