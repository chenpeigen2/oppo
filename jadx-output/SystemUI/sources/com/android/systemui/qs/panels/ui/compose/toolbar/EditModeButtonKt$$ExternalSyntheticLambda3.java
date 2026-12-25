package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.material3.TooltipScope;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditModeButtonKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                EditModeButtonKt$EditModeButton$lambda$16$lambda$6$lambda$5$$inlined$onDispose$1 editModeButtonKt$EditModeButton$lambda$16$lambda$6$lambda$5$$inlined$onDispose$1 = new EditModeButtonKt$EditModeButton$lambda$16$lambda$6$lambda$5$$inlined$onDispose$1();
                editModeButtonKt$EditModeButton$lambda$16$lambda$6$lambda$5$$inlined$onDispose$1.$receiver$inlined = (EditModeButtonViewModel) obj2;
                VarHandle.storeStoreFence();
                return editModeButtonKt$EditModeButton$lambda$16$lambda$6$lambda$5$$inlined$onDispose$1;
            case 1:
                ((Placeable.PlacementScope) obj).place((Placeable) obj2, 0, 0, 0.0f);
                return Unit.INSTANCE;
            default:
                return ((TooltipScope) obj2).obtainAnchorBounds((MeasureScope) obj);
        }
    }
}
