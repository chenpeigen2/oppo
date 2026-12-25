package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DefaultTwoRowsTopAppBarOverride$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                TopAppBarState state = ((TwoRowsTopAppBarOverrideScope) obj2).getScrollBehavior().getState();
                state.setHeightOffset(state.getHeightOffset() + fFloatValue);
                break;
            default:
                DrawScope.m3253drawRectnJ9OG0$default((DrawScope) obj, ((Color) ((Function0) obj2).invoke()).value, 0L, 0L, 0.0f, null, null, 0, 126);
                break;
        }
        return Unit.INSTANCE;
    }
}
