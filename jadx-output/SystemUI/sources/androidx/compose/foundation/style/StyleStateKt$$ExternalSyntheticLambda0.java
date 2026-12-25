package androidx.compose.foundation.style;

import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class StyleStateKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        StyleState styleState = (StyleState) obj2;
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(styleState.getTriStateToggle() == ToggleableState.On);
            case 1:
                return Boolean.valueOf((((MutableStyleState) styleState).getPredefinedState$foundation() & 4) != 0);
            case 2:
                return Boolean.valueOf((((MutableStyleState) styleState).getPredefinedState$foundation() & 1) != 0);
            case 3:
                return Boolean.valueOf(styleState.getTriStateToggle() == ToggleableState.Off);
            case 4:
                return Boolean.valueOf(!((((MutableStyleState) styleState).getPredefinedState$foundation() & 16) != 0));
            case 5:
                return Boolean.valueOf((((MutableStyleState) styleState).getPredefinedState$foundation() & 8) != 0);
            case 6:
                return Boolean.valueOf((((MutableStyleState) styleState).getPredefinedState$foundation() & 2) != 0);
            case 7:
                return Boolean.valueOf(styleState.getTriStateToggle() == ToggleableState.Indeterminate);
            default:
                MutableStyleState mutableStyleState = (MutableStyleState) styleState;
                mutableStyleState.getClass();
                return Boolean.valueOf(PredefinedToggleStateKey.INSTANCE.getValueFrom$foundation(mutableStyleState) == ToggleableState.On);
        }
    }
}
