package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.Shape;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda7 implements Function3 {
    public /* synthetic */ SearchBarState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Shape f$2;
    public /* synthetic */ SearchBarColors f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ Function2 f$7;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SearchBarState searchBarState = this.f$0;
        Modifier modifier = this.f$1;
        Shape shape = this.f$2;
        SearchBarColors searchBarColors = this.f$3;
        float f = this.f$4;
        float f2 = this.f$5;
        Function3 function3 = this.f$6;
        Function2 function2 = this.f$7;
        FocusRequester focusRequester = (FocusRequester) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(focusRequester) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1363493521, iIntValue, -1, "androidx.compose.material3.ExpandedDockedSearchBar.<anonymous> (SearchBar.kt:805)");
            }
            SearchBarKt$$ExternalSyntheticLambda38 searchBarKt$$ExternalSyntheticLambda38 = new SearchBarKt$$ExternalSyntheticLambda38(2);
            searchBarKt$$ExternalSyntheticLambda38.f$0 = focusRequester;
            searchBarKt$$ExternalSyntheticLambda38.f$1 = function2;
            VarHandle.storeStoreFence();
            SearchBarKt.m1577DockedSearchBarLayoutgLs90yA(searchBarState, ComposableLambdaKt.rememberComposableLambda(-1496620198, true, searchBarKt$$ExternalSyntheticLambda38, composer, 54), modifier, shape, null, null, searchBarColors, f, f2, function3, composer, 221232);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
