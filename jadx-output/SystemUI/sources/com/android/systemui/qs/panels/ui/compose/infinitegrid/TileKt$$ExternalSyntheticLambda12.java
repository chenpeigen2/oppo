package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda12 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ AccessibilityUiState f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ MutableInteractionSource f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        Function0 function0 = this.f$0;
        Function0 function02 = this.f$1;
        AccessibilityUiState accessibilityUiState = this.f$2;
        boolean z = this.f$3;
        boolean z2 = this.f$4;
        MutableInteractionSource mutableInteractionSource = this.f$5;
        Modifier modifier = this.f$6;
        Function3 function3 = this.f$7;
        int i = this.f$8;
        int i2 = this.f$9;
        ((Integer) obj2).intValue();
        TileKt.TileContainer(function0, function02, accessibilityUiState, z, z2, mutableInteractionSource, modifier, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
