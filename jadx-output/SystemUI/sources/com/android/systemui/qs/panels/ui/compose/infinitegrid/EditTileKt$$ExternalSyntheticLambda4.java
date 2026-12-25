package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ TopAppBarScrollBehavior f$1;
    public /* synthetic */ SnapshotStateList f$2;
    public /* synthetic */ EditTileListState f$3;
    public /* synthetic */ MutableSelectionState f$4;
    public /* synthetic */ ComposableLambda f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ State f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        TopAppBarScrollBehavior topAppBarScrollBehavior = this.f$1;
        SnapshotStateList snapshotStateList = this.f$2;
        EditTileListState editTileListState = this.f$3;
        MutableSelectionState mutableSelectionState = this.f$4;
        ComposableLambda composableLambda = this.f$5;
        Function1 function1 = this.f$6;
        State state = this.f$7;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i = 1;
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(900963235, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.DefaultEditTileGrid.<anonymous> (EditTile.kt:297)");
            }
            EditTileKt$$ExternalSyntheticLambda18 editTileKt$$ExternalSyntheticLambda18 = new EditTileKt$$ExternalSyntheticLambda18();
            editTileKt$$ExternalSyntheticLambda18.f$0 = editTileListState;
            editTileKt$$ExternalSyntheticLambda18.f$1 = mutableSelectionState;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1691260760, true, editTileKt$$ExternalSyntheticLambda18, composer, 54);
            Modifier modifierStatusBarsPadding = WindowInsetsPadding_androidKt.statusBarsPadding(Modifier.Companion);
            EditTileKt$$ExternalSyntheticLambda5 editTileKt$$ExternalSyntheticLambda5 = new EditTileKt$$ExternalSyntheticLambda5(i);
            editTileKt$$ExternalSyntheticLambda5.f$1 = composableLambda;
            editTileKt$$ExternalSyntheticLambda5.f$2 = mutableSelectionState;
            editTileKt$$ExternalSyntheticLambda5.f$0 = editTileListState;
            editTileKt$$ExternalSyntheticLambda5.f$3 = function1;
            editTileKt$$ExternalSyntheticLambda5.f$4 = state;
            VarHandle.storeStoreFence();
            EditModeTopBarKt.EditModeExpandableTopBar(function0, composableLambdaRememberComposableLambda, modifierStatusBarsPadding, topAppBarScrollBehavior, snapshotStateList, ComposableLambdaKt.rememberComposableLambda(175662858, true, editTileKt$$ExternalSyntheticLambda5, composer, 54), composer, 196656, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
