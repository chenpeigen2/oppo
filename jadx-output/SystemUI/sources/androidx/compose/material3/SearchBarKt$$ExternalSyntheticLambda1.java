package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.PredictiveBackState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.heytap.accessory.constant.AFConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda1 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SearchBarKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                float fMo239toPx0680j_4 = ((Density) this.f$0).mo239toPx0680j_4(Dp.m4514constructorimpl((1.0f - ((Number) ((Animatable) this.f$1).getValue()).floatValue()) * SearchBarKt.SearchBarCornerRadius));
                ((Path) obj).addRoundRect(RoundRectKt.m2869RoundRectsniSvfs(SizeKt.m2882toRectuvyYCjk(((Size) obj2).packedValue), (Float.floatToRawIntBits(fMo239toPx0680j_4) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_4) & 4294967295L)), Path.Direction.CounterClockwise);
                break;
            default:
                Function4 function4 = (Function4) this.f$0;
                SearchBarState searchBarState = (SearchBarState) this.f$1;
                Object obj4 = (PredictiveBackState) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? composer.changed(obj4) : composer.changedInstance(obj4) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1825392111, iIntValue, -1, "androidx.compose.material3.ExpandedFullScreenSearchBarImpl.<anonymous> (SearchBar.kt:669)");
                    }
                    Object objRememberedValue = composer.rememberedValue();
                    Composer.Companion companion = Composer.Companion;
                    if (objRememberedValue == companion.getEmpty()) {
                        objRememberedValue = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composer);
                    }
                    FocusRequester focusRequester = (FocusRequester) objRememberedValue;
                    function4.invoke(focusRequester, obj4, composer, Integer.valueOf(((iIntValue << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6));
                    Unit unit = Unit.INSTANCE;
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = new SearchBarKt$ExpandedFullScreenSearchBarImpl$3$1$1(focusRequester, null);
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue2, composer, 6);
                    SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) composer.consume(CompositionLocalsKt.getLocalSoftwareKeyboardController());
                    SearchBarValue targetValue = searchBarState.getTargetValue();
                    boolean zChanged = composer.changed(searchBarState) | composer.changed(softwareKeyboardController);
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChanged || objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = new SearchBarKt$ExpandedFullScreenSearchBarImpl$3$2$1(searchBarState, softwareKeyboardController, null);
                        composer.updateRememberedValue(objRememberedValue3);
                    }
                    EffectsKt.LaunchedEffect(targetValue, (Function2) objRememberedValue3, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
