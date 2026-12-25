package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.graphics.drawscope.DrawScope;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditTileKt$EditTile$2$1$1 implements Function1 {
    public /* synthetic */ Object $colors;
    public /* synthetic */ Object $progress;
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DrawScope.m3245drawCircleVaOC9Bg$default((DrawScope) obj, ((TileColors) this.$colors).m6461getIconBackground0d7_KjU(), 0.0f, 0L, ((Number) ((Function0) this.$progress).invoke()).floatValue(), null, 0, 118);
                return Unit.INSTANCE;
            default:
                int iIntValue = ((Number) obj).intValue();
                return ((EditTileKt$$ExternalSyntheticLambda12) this.$colors).invoke(Integer.valueOf(iIntValue), ((List) this.$progress).get(iIntValue));
        }
    }
}
