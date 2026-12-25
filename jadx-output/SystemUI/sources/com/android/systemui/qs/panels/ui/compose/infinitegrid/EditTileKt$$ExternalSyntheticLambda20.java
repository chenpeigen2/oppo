package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.qs.panels.ui.compose.DragType;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda20 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EditTileListState f$0;
    public /* synthetic */ ScrollState f$1;
    public /* synthetic */ PaddingValues f$2;
    public /* synthetic */ MutableSelectionState f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ List f$5;

    public /* synthetic */ EditTileKt$$ExternalSyntheticLambda20(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                EditTileListState editTileListState = this.f$0;
                ScrollState scrollState = this.f$1;
                PaddingValues paddingValues = this.f$2;
                MutableSelectionState mutableSelectionState = this.f$3;
                Function1 function1 = this.f$4;
                List list = this.f$5;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1553791688, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.DefaultEditTileGrid.<anonymous>.<anonymous> (EditTile.kt:333)");
                    }
                    EditTileKt.AutoScrollGrid(editTileListState, scrollState, paddingValues, composer, 0);
                    DragType dragType = editTileListState.getDragType();
                    boolean zChangedInstance = composer.changedInstance(editTileListState) | composer.changed(scrollState);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new EditTileKt$DefaultEditTileGrid$5$1$1$1(editTileListState, scrollState, null);
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    EffectsKt.LaunchedEffect(dragType, (Function2) objRememberedValue, composer, 0);
                    EditTileKt$$ExternalSyntheticLambda20 editTileKt$$ExternalSyntheticLambda20 = new EditTileKt$$ExternalSyntheticLambda20(i);
                    editTileKt$$ExternalSyntheticLambda20.f$0 = editTileListState;
                    editTileKt$$ExternalSyntheticLambda20.f$3 = mutableSelectionState;
                    editTileKt$$ExternalSyntheticLambda20.f$2 = paddingValues;
                    editTileKt$$ExternalSyntheticLambda20.f$1 = scrollState;
                    editTileKt$$ExternalSyntheticLambda20.f$4 = function1;
                    editTileKt$$ExternalSyntheticLambda20.f$5 = list;
                    VarHandle.storeStoreFence();
                    EditTileKt.NavBarInsetScrollZone(null, ComposableLambdaKt.rememberComposableLambda(-1082114830, true, editTileKt$$ExternalSyntheticLambda20, composer, 54), composer, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                EditTileListState editTileListState2 = this.f$0;
                MutableSelectionState mutableSelectionState2 = this.f$3;
                PaddingValues paddingValues2 = this.f$2;
                ScrollState scrollState2 = this.f$1;
                Function1 function12 = this.f$4;
                List list2 = this.f$5;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1082114830, iIntValue2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.DefaultEditTileGrid.<anonymous>.<anonymous>.<anonymous> (EditTile.kt:343)");
                    }
                    EditTileKt$$ExternalSyntheticLambda42 editTileKt$$ExternalSyntheticLambda42 = new EditTileKt$$ExternalSyntheticLambda42();
                    editTileKt$$ExternalSyntheticLambda42.f$0 = editTileListState2;
                    editTileKt$$ExternalSyntheticLambda42.f$1 = mutableSelectionState2;
                    editTileKt$$ExternalSyntheticLambda42.f$2 = function12;
                    editTileKt$$ExternalSyntheticLambda42.f$3 = list2;
                    VarHandle.storeStoreFence();
                    EditTileKt.EditModeScrollableColumn(editTileListState2, mutableSelectionState2, paddingValues2, scrollState2, function12, null, ComposableLambdaKt.rememberComposableLambda(767008037, true, editTileKt$$ExternalSyntheticLambda42, composer2, 54), composer2, 1572864);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
