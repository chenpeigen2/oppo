package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.shared.model.TileCategory;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda37 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                EditTileKt.NavBarInsetScrollZone(this.f$0, (Function2) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
            default:
                ((Integer) obj2).getClass();
                EditTileKt.CategoryHeader((TileCategory) this.f$1, this.f$0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
        }
        return Unit.INSTANCE;
    }
}
