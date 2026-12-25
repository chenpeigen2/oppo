package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.qs.panels.ui.viewmodel.EditTopBarActionViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditModeTopBarKt$$ExternalSyntheticLambda1 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ SnapshotStateList f$1;

    public /* synthetic */ EditModeTopBarKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarKt$$ExternalSyntheticLambda5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [androidx.compose.runtime.Composer] */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                Function3 function3 = (Function3) this.f$0;
                SnapshotStateList snapshotStateList = this.f$1;
                RowScope rowScope = (RowScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changed(rowScope) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1037495633, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeExpandableTopBar.<anonymous> (EditModeTopBar.kt:98)");
                    }
                    function3.invoke(rowScope, composer, Integer.valueOf(iIntValue & 14));
                    EditModeTopBarKt.CollapsibleActions(snapshotStateList, null, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                SnapshotStateList<EditTopBarActionViewModel> snapshotStateList2 = this.f$1;
                MutableState mutableState = (MutableState) this.f$0;
                ?? r9 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (r9.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(770076898, iIntValue2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TopBarActionOverflow.<anonymous>.<anonymous> (EditModeTopBar.kt:201)");
                    }
                    for (EditTopBarActionViewModel editTopBarActionViewModel : snapshotStateList2) {
                        r9.startMovableGroup(-825935568, Integer.valueOf(editTopBarActionViewModel.getLabelId()));
                        ?? RememberedValue = r9.rememberedValue();
                        if (RememberedValue == Composer.Companion.getEmpty()) {
                            RememberedValue = new EditModeTopBarKt$$ExternalSyntheticLambda5(1);
                            RememberedValue.f$0 = mutableState;
                            VarHandle.storeStoreFence();
                            r9.updateRememberedValue(RememberedValue);
                        }
                        EditModeTopBarKt.DropdownMenuElement(editTopBarActionViewModel, (Function0) RememberedValue, null, r9, 48);
                        r9.endMovableGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    r9.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
