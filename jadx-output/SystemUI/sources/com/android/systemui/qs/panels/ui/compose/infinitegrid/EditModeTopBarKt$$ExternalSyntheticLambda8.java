package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.viewmodel.EditTopBarActionViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditModeTopBarKt$$ExternalSyntheticLambda8 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ EditModeTopBarKt$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.f$0;
                Modifier modifier = this.f$1;
                int i = this.f$2;
                ((Integer) obj2).getClass();
                EditModeTopBarKt.TopBarActionOverflow(snapshotStateList, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                EditTopBarActionViewModel editTopBarActionViewModel = (EditTopBarActionViewModel) this.f$0;
                Modifier modifier2 = this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).getClass();
                EditModeTopBarKt.SingleTopBarAction(editTopBarActionViewModel, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
