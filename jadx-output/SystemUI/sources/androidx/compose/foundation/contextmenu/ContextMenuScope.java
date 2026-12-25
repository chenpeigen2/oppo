package androidx.compose.foundation.contextmenu;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function8;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContextMenuScope {
    private final SnapshotStateList composables = SnapshotStateKt.mutableStateListOf();
    private final Function8 itemUi;

    public static Unit $r8$lambda$KjoRNvZiQ4TY3omsu1bWsx6ZP84(Function2 function2, ContextMenuScope contextMenuScope, Modifier modifier, boolean z, Function3 function3, Function0 function0, ContextMenuColors contextMenuColors, Composer composer, int i) {
        int i2;
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(contextMenuColors) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1789283891, i2, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.item.<anonymous> (ContextMenuUi.kt:297)");
            }
            String str = (String) function2.invoke(composer, 0);
            if (StringsKt__StringsKt.isBlank(str)) {
                InlineClassHelperKt.throwIllegalStateException("Label must not be blank");
            }
            contextMenuScope.itemUi.invoke(modifier, str, Boolean.valueOf(z), contextMenuColors, function3, function0, composer, Integer.valueOf((i2 << 9) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public ContextMenuScope(Function8 function8) {
        this.itemUi = function8;
    }

    public static /* synthetic */ void item$default(ContextMenuScope contextMenuScope, Function2 function2, ComposableLambda composableLambda, Function0 function0, int i) {
        Modifier.Companion companion = Modifier.Companion;
        if ((i & 8) != 0) {
            composableLambda = null;
        }
        contextMenuScope.item(function2, companion, true, composableLambda, function0);
    }

    public final void Content$foundation(ContextMenuColors contextMenuColors, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-798501095);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changed(contextMenuColors) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-798501095, i2, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.Content (ContextMenuUi.kt:255)");
            }
            SnapshotStateList snapshotStateList = this.composables;
            int size = snapshotStateList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((Function3) snapshotStateList.get(i3)).invoke(contextMenuColors, composerStartRestartGroup, Integer.valueOf(i2 & 14));
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContextMenuScope$$ExternalSyntheticLambda1 contextMenuScope$$ExternalSyntheticLambda1 = new ContextMenuScope$$ExternalSyntheticLambda1();
            contextMenuScope$$ExternalSyntheticLambda1.f$0 = this;
            contextMenuScope$$ExternalSyntheticLambda1.f$1 = contextMenuColors;
            contextMenuScope$$ExternalSyntheticLambda1.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contextMenuScope$$ExternalSyntheticLambda1);
        }
    }

    public final void clear$foundation() {
        this.composables.clear();
    }

    public final void item(Function2 function2, Modifier modifier, boolean z, Function3 function3, Function0 function0) {
        SnapshotStateList snapshotStateList = this.composables;
        ContextMenuScope$$ExternalSyntheticLambda0 contextMenuScope$$ExternalSyntheticLambda0 = new ContextMenuScope$$ExternalSyntheticLambda0();
        contextMenuScope$$ExternalSyntheticLambda0.f$0 = function2;
        contextMenuScope$$ExternalSyntheticLambda0.f$1 = this;
        contextMenuScope$$ExternalSyntheticLambda0.f$2 = modifier;
        contextMenuScope$$ExternalSyntheticLambda0.f$3 = z;
        contextMenuScope$$ExternalSyntheticLambda0.f$4 = function3;
        contextMenuScope$$ExternalSyntheticLambda0.f$5 = function0;
        VarHandle.storeStoreFence();
        snapshotStateList.add(ComposableLambdaKt.composableLambdaInstance(-1789283891, true, contextMenuScope$$ExternalSyntheticLambda0));
    }

    public final void separator() {
        this.composables.add(ComposableSingletons$ContextMenuUiKt.INSTANCE.m205getLambda$1455401925$foundation());
    }
}
