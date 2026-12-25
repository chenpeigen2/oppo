package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CheckboxKt$$ExternalSyntheticLambda6 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FiniteAnimationSpec f$0;

    public /* synthetic */ CheckboxKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Object objSnap = this.f$0;
        Transition.Segment segment = (Transition.Segment) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (i) {
            case 0:
                composer.startReplaceGroup(1780794470);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1780794470, iIntValue, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:484)");
                }
                Object initialState = segment.getInitialState();
                ToggleableState toggleableState = ToggleableState.Off;
                if (initialState != toggleableState && segment.getTargetState() == toggleableState) {
                    objSnap = AnimationSpecKt.snap(100);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                break;
            default:
                composer.startReplaceGroup(630790831);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(630790831, iIntValue, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:502)");
                }
                Object initialState2 = segment.getInitialState();
                ToggleableState toggleableState2 = ToggleableState.Off;
                if (initialState2 == toggleableState2) {
                    objSnap = AnimationSpecKt.snap(0);
                } else if (segment.getTargetState() == toggleableState2) {
                    objSnap = AnimationSpecKt.snap(100);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                break;
        }
        return objSnap;
    }
}
