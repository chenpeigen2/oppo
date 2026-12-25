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
public final /* synthetic */ class ShortcutTargetRowKt$$ExternalSyntheticLambda7 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AccessibilityTargetModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                AccessibilityTargetModel accessibilityTargetModel = this.f$0;
                Modifier modifier = this.f$1;
                Function0 function0 = this.f$2;
                int i = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).intValue();
                ShortcutTargetRowKt.ShortcutToggleRow(accessibilityTargetModel, modifier, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                AccessibilityTargetModel accessibilityTargetModel2 = this.f$0;
                Modifier modifier2 = this.f$1;
                Function0 function02 = this.f$2;
                int i3 = this.f$3;
                int i4 = this.f$4;
                ((Integer) obj2).intValue();
                ShortcutTargetRowKt.ShortcutMultiSelectRow(accessibilityTargetModel2, modifier2, function02, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
