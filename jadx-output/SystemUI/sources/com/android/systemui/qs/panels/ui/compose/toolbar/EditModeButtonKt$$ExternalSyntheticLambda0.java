package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditModeButtonKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EditModeButtonViewModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                EditModeButtonViewModel editModeButtonViewModel = this.f$0;
                Modifier modifier = this.f$1;
                boolean z = this.f$2;
                int i = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).getClass();
                EditModeButtonKt.EditModeButton(editModeButtonViewModel, modifier, z, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                EditModeButtonViewModel editModeButtonViewModel2 = this.f$0;
                Modifier modifier2 = this.f$1;
                boolean z2 = this.f$2;
                int i3 = this.f$3;
                int i4 = this.f$4;
                ((Integer) obj2).intValue();
                EditModeButtonKt.EditModeButton(editModeButtonViewModel2, modifier2, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
