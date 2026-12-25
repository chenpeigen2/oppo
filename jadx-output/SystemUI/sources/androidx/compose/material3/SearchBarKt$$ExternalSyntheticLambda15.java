package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.material3.internal.PredictiveBackState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.Shape;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda15 implements Function4 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SearchBarState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Shape f$2;
    public /* synthetic */ SearchBarColors f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ Function2 f$8;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3 = 0;
        switch (this.$r8$classId) {
            case 0:
                SearchBarState searchBarState = this.f$0;
                Modifier modifier = this.f$1;
                Shape shape = this.f$2;
                SearchBarColors searchBarColors = this.f$3;
                float f = this.f$4;
                float f2 = this.f$5;
                Function2 function2 = this.f$6;
                Function3 function3 = this.f$7;
                Function2 function22 = this.f$8;
                FocusRequester focusRequester = (FocusRequester) obj;
                PredictiveBackState predictiveBackState = (PredictiveBackState) obj2;
                Composer composer = (Composer) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if ((iIntValue & 6) == 0) {
                    i = iIntValue | (composer.changed(focusRequester) ? 4 : 2);
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= (iIntValue & 64) == 0 ? composer.changed(predictiveBackState) : composer.changedInstance(predictiveBackState) ? 32 : 16;
                }
                int i4 = i;
                if (composer.shouldExecute((i4 & 147) != 146, i4 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1513710947, i4, -1, "androidx.compose.material3.ExpandedFullScreenContainedSearchBar.<anonymous> (SearchBar.kt:558)");
                    }
                    SearchBarKt$$ExternalSyntheticLambda38 searchBarKt$$ExternalSyntheticLambda38 = new SearchBarKt$$ExternalSyntheticLambda38(1);
                    searchBarKt$$ExternalSyntheticLambda38.f$0 = focusRequester;
                    searchBarKt$$ExternalSyntheticLambda38.f$1 = function22;
                    VarHandle.storeStoreFence();
                    SearchBarKt.m1584FullScreenSearchBarLayoutBXK5RNM(searchBarState, predictiveBackState, ComposableLambdaKt.rememberComposableLambda(-1926369040, true, searchBarKt$$ExternalSyntheticLambda38, composer, 54), PaddingKt.m460PaddingValuesYgX7TsA$default(SearchBarKt.FullScreenExpandedHorizontalPadding, 0.0f, 2), modifier, shape, searchBarColors, f, f2, (WindowInsets) function2.invoke(composer, 0), true, function3, composer, (i4 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 3456, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                SearchBarState searchBarState2 = this.f$0;
                Modifier modifier2 = this.f$1;
                Shape shape2 = this.f$2;
                SearchBarColors searchBarColors2 = this.f$3;
                float f3 = this.f$4;
                float f4 = this.f$5;
                Function2 function23 = this.f$6;
                Function2 function24 = this.f$8;
                Function3 function32 = this.f$7;
                FocusRequester focusRequester2 = (FocusRequester) obj;
                PredictiveBackState predictiveBackState2 = (PredictiveBackState) obj2;
                Composer composer2 = (Composer) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i2 = iIntValue2 | (composer2.changed(focusRequester2) ? 4 : 2);
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= (iIntValue2 & 64) == 0 ? composer2.changed(predictiveBackState2) : composer2.changedInstance(predictiveBackState2) ? 32 : 16;
                }
                int i5 = i2;
                if (composer2.shouldExecute((i5 & 147) != 146, i5 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1121571796, i5, -1, "androidx.compose.material3.ExpandedFullScreenSearchBar.<anonymous> (SearchBar.kt:627)");
                    }
                    SearchBarKt$$ExternalSyntheticLambda38 searchBarKt$$ExternalSyntheticLambda382 = new SearchBarKt$$ExternalSyntheticLambda38(0);
                    searchBarKt$$ExternalSyntheticLambda382.f$0 = focusRequester2;
                    searchBarKt$$ExternalSyntheticLambda382.f$1 = function24;
                    VarHandle.storeStoreFence();
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1695579103, true, searchBarKt$$ExternalSyntheticLambda382, composer2, 54);
                    PaddingValues paddingValuesM460PaddingValuesYgX7TsA$default = PaddingKt.m460PaddingValuesYgX7TsA$default(0.0f, 0.0f, 3);
                    WindowInsets windowInsets = (WindowInsets) function23.invoke(composer2, 0);
                    SearchBarKt$$ExternalSyntheticLambda39 searchBarKt$$ExternalSyntheticLambda39 = new SearchBarKt$$ExternalSyntheticLambda39(i3);
                    searchBarKt$$ExternalSyntheticLambda39.f$0 = searchBarColors2;
                    searchBarKt$$ExternalSyntheticLambda39.f$1 = function32;
                    VarHandle.storeStoreFence();
                    SearchBarKt.m1584FullScreenSearchBarLayoutBXK5RNM(searchBarState2, predictiveBackState2, composableLambdaRememberComposableLambda, paddingValuesM460PaddingValuesYgX7TsA$default, modifier2, shape2, searchBarColors2, f3, f4, windowInsets, false, ComposableLambdaKt.rememberComposableLambda(577596443, true, searchBarKt$$ExternalSyntheticLambda39, composer2, 54), composer2, (i5 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 3456, 54);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
