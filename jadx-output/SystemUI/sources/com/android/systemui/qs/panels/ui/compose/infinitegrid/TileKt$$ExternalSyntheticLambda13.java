package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.state.ToggleableState;
import com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda13 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ AccessibilityUiState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ToggleableState toggleableState;
        boolean z = this.f$0;
        boolean z2 = this.f$1;
        AccessibilityUiState accessibilityUiState = this.f$2;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        int iM4080getSwitcho7Vup1c = (z && z2) ? Role.Companion.m4080getSwitcho7Vup1c() : accessibilityUiState.m6509getAccessibilityRoleo7Vup1c();
        if (iM4080getSwitcho7Vup1c == Role.Companion.m4080getSwitcho7Vup1c() && (toggleableState = accessibilityUiState.getToggleableState()) != null) {
            SemanticsPropertiesKt.setToggleableState(semanticsPropertyReceiver, toggleableState);
        }
        SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, iM4080getSwitcho7Vup1c);
        SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, accessibilityUiState.getStateDescription());
        return Unit.INSTANCE;
    }
}
