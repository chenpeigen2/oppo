package androidx.compose.material3;

import android.content.Context;
import android.view.Window;
import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.window.DialogWindowProvider;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ModalBottomSheetDialogLayout extends AbstractComposeView implements DialogWindowProvider {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final MutableState content$delegate;
    public boolean shouldCreateCompositionOnAttachedToWindow;
    private final Window window;

    public ModalBottomSheetDialogLayout(Context context, Window window) {
        super(context, null, 6, 0);
        this.window = window;
        this.content$delegate = SnapshotStateKt.mutableStateOf(ComposableSingletons$ModalBottomSheet_androidKt.INSTANCE.m1230getLambda$91331245$material3(), SnapshotStateKt.structuralEqualityPolicy());
    }

    private final Function2 getContent() {
        return (Function2) this.content$delegate.getValue();
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void Content(Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(576708319);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(576708319, i2, -1, "androidx.compose.material3.ModalBottomSheetDialogLayout.Content (ModalBottomSheet.android.kt:293)");
            }
            if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(getContent(), composerStartRestartGroup, 0)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ModalBottomSheetDialogLayout$$ExternalSyntheticLambda0 modalBottomSheetDialogLayout$$ExternalSyntheticLambda0 = new ModalBottomSheetDialogLayout$$ExternalSyntheticLambda0();
            modalBottomSheetDialogLayout$$ExternalSyntheticLambda0.f$0 = this;
            modalBottomSheetDialogLayout$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(modalBottomSheetDialogLayout$$ExternalSyntheticLambda0);
        }
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    @Override // androidx.compose.ui.window.DialogWindowProvider
    public Window getWindow() {
        return this.window;
    }

    public final void setContent(CompositionContext compositionContext, Function2 function2) {
        setParentCompositionContext(compositionContext);
        setContent(function2);
        this.shouldCreateCompositionOnAttachedToWindow = true;
        createComposition();
    }

    private final void setContent(Function2 function2) {
        this.content$delegate.setValue(function2);
    }
}
