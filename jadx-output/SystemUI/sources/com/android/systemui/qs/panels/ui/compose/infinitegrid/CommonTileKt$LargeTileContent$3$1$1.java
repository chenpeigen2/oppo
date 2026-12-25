package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.state.ToggleableState;
import com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommonTileKt$LargeTileContent$3$1$1 implements Function1 {
    public /* synthetic */ Object $animatedBackgroundColor$delegate;
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DrawScope.m3253drawRectnJ9OG0$default((DrawScope) obj, ((Color) ((State) this.$animatedBackgroundColor$delegate).getValue()).value, 0L, 0L, 0.0f, null, null, 0, 126);
                break;
            default:
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                AccessibilityUiState accessibilityUiState = (AccessibilityUiState) this.$animatedBackgroundColor$delegate;
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, accessibilityUiState.getContentDescription());
                SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, accessibilityUiState.getStateDescription());
                ToggleableState toggleableState = accessibilityUiState.getToggleableState();
                if (toggleableState != null) {
                    SemanticsPropertiesKt.setToggleableState(semanticsPropertyReceiver, toggleableState);
                }
                SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4080getSwitcho7Vup1c());
                break;
        }
        return Unit.INSTANCE;
    }
}
