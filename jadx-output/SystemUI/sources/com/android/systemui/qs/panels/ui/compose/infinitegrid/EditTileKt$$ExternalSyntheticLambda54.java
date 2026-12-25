package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.compose.infinitegrid.EditAction;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda54 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function1 function1 = this.f$0;
        TileSpec tileSpec = (TileSpec) obj;
        switch (i) {
            case 0:
                function1.invoke(new EditAction.RemoveTile(tileSpec));
                break;
            default:
                function1.invoke(new EditAction.AddTile(tileSpec));
                break;
        }
        return Unit.INSTANCE;
    }
}
