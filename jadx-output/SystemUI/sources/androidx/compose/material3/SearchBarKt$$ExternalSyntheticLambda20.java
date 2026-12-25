package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda20 implements Function3 {
    public /* synthetic */ SearchBarState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Shape f$2;
    public /* synthetic */ Shape f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ SearchBarColors f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ Function3 f$8;
    public /* synthetic */ Function2 f$9;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SearchBarState searchBarState = this.f$0;
        Modifier modifier = this.f$1;
        Shape shape = this.f$2;
        Shape shape2 = this.f$3;
        float f = this.f$4;
        SearchBarColors searchBarColors = this.f$5;
        float f2 = this.f$6;
        float f3 = this.f$7;
        Function3 function3 = this.f$8;
        Function2 function2 = this.f$9;
        FocusRequester focusRequester = (FocusRequester) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(focusRequester) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(929406661, iIntValue, -1, "androidx.compose.material3.ExpandedDockedSearchBarWithGap.<anonymous> (SearchBar.kt:741)");
            }
            SearchBarKt$$ExternalSyntheticLambda38 searchBarKt$$ExternalSyntheticLambda38 = new SearchBarKt$$ExternalSyntheticLambda38(3);
            searchBarKt$$ExternalSyntheticLambda38.f$0 = focusRequester;
            searchBarKt$$ExternalSyntheticLambda38.f$1 = function2;
            VarHandle.storeStoreFence();
            SearchBarKt.m1577DockedSearchBarLayoutgLs90yA(searchBarState, ComposableLambdaKt.rememberComposableLambda(2021987022, true, searchBarKt$$ExternalSyntheticLambda38, composer, 54), modifier, shape, shape2, Dp.m4512boximpl(f), searchBarColors, f2, f3, function3, composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
