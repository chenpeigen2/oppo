package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda29 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ TileGridCell f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ MutableSelectionState f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ String f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ MutableState f$7;
    public /* synthetic */ Function1 f$8;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        TileGridCell tileGridCell = this.f$1;
        String str2 = this.f$2;
        MutableSelectionState mutableSelectionState = this.f$3;
        String str3 = this.f$4;
        String str4 = this.f$5;
        String str5 = this.f$6;
        MutableState mutableState = this.f$7;
        Function1 function1 = this.f$8;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, str);
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, tileGridCell.getTile().getLabel().getText());
        if (((Boolean) mutableState.getValue()).booleanValue()) {
            EditTileKt$$ExternalSyntheticLambda28 editTileKt$$ExternalSyntheticLambda28 = new EditTileKt$$ExternalSyntheticLambda28(1);
            editTileKt$$ExternalSyntheticLambda28.f$0 = mutableSelectionState;
            editTileKt$$ExternalSyntheticLambda28.f$1 = tileGridCell;
            VarHandle.storeStoreFence();
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new CustomAccessibilityAction(str2, editTileKt$$ExternalSyntheticLambda28));
            if (mutableSelectionState.getPlacementEnabled()) {
                EditTileKt$$ExternalSyntheticLambda28 editTileKt$$ExternalSyntheticLambda282 = new EditTileKt$$ExternalSyntheticLambda28(2);
                editTileKt$$ExternalSyntheticLambda282.f$0 = mutableSelectionState;
                editTileKt$$ExternalSyntheticLambda282.f$1 = tileGridCell;
                VarHandle.storeStoreFence();
                listMutableListOf.add(new CustomAccessibilityAction(str3, editTileKt$$ExternalSyntheticLambda282));
            } else {
                EditTileKt$$ExternalSyntheticLambda31 editTileKt$$ExternalSyntheticLambda31 = new EditTileKt$$ExternalSyntheticLambda31(1);
                editTileKt$$ExternalSyntheticLambda31.f$0 = function1;
                editTileKt$$ExternalSyntheticLambda31.f$1 = tileGridCell;
                VarHandle.storeStoreFence();
                listMutableListOf.add(new CustomAccessibilityAction(str4, editTileKt$$ExternalSyntheticLambda31));
                EditTileKt$$ExternalSyntheticLambda28 editTileKt$$ExternalSyntheticLambda283 = new EditTileKt$$ExternalSyntheticLambda28(3);
                editTileKt$$ExternalSyntheticLambda283.f$0 = mutableSelectionState;
                editTileKt$$ExternalSyntheticLambda283.f$1 = tileGridCell;
                VarHandle.storeStoreFence();
                listMutableListOf.add(new CustomAccessibilityAction(str5, editTileKt$$ExternalSyntheticLambda283));
            }
            SemanticsPropertiesKt.setCustomActions(semanticsPropertyReceiver, listMutableListOf);
        }
        return Unit.INSTANCE;
    }
}
