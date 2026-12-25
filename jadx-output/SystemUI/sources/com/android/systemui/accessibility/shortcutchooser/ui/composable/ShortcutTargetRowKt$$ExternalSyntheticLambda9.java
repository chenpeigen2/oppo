package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutTargetRowKt$$ExternalSyntheticLambda9 implements Function2 {
    public /* synthetic */ AccessibilityTargetModel f$0;
    public /* synthetic */ RowType f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AccessibilityTargetModel accessibilityTargetModel = this.f$0;
        RowType rowType = this.f$1;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        Function0 function0 = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).getClass();
        ShortcutTargetRowKt.ShortcutTargetRow(accessibilityTargetModel, rowType, modifier, z, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
