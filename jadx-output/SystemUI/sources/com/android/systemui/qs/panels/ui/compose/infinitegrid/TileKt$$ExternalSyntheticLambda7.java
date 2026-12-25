package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.viewmodel.IconProvider;
import com.android.systemui.qs.panels.ui.viewmodel.TileUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda7 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TileUiState f$0;
    public /* synthetic */ IconProvider f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                TileUiState tileUiState = this.f$0;
                IconProvider iconProvider = this.f$1;
                Modifier modifier = this.f$2;
                Function0 function0 = this.f$3;
                int i = this.f$4;
                int i2 = this.f$5;
                ((Integer) obj2).intValue();
                TileKt.SmallStaticTile(tileUiState, iconProvider, modifier, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                TileUiState tileUiState2 = this.f$0;
                IconProvider iconProvider2 = this.f$1;
                Modifier modifier2 = this.f$2;
                Function0 function02 = this.f$3;
                int i3 = this.f$4;
                int i4 = this.f$5;
                ((Integer) obj2).intValue();
                TileKt.LargeStaticTile(tileUiState2, iconProvider2, modifier2, function02, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
