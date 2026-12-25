package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FocusRestorerNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, FocusPropertiesModifierNode, FocusRequesterModifierNode {
    private FocusRequester fallback;
    private final Function1 onExit = new Function1() { // from class: androidx.compose.ui.focus.FocusRestorerNode$onExit$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            FocusRequesterModifierNodeKt.saveFocusedChild(this.this$0);
            return Unit.INSTANCE;
        }
    };
    private final Function1 onEnter = new Function1() { // from class: androidx.compose.ui.focus.FocusRestorerNode$onEnter$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            FocusEnterExitScope focusEnterExitScope = (FocusEnterExitScope) obj;
            if (!FocusRequesterModifierNodeKt.restoreFocusedChild(this.this$0)) {
                FocusRequester fallback = this.this$0.getFallback();
                FocusRequester.Companion companion = FocusRequester.Companion;
                if (!Intrinsics.areEqual(fallback, companion.getDefault())) {
                    if (Intrinsics.areEqual(this.this$0.getFallback(), companion.getCancel())) {
                        ((CancelIndicatingFocusBoundaryScope) focusEnterExitScope).isCanceled = true;
                    } else {
                        FocusRequester.m2779requestFocus3ESFkO8$default(this.this$0.getFallback());
                    }
                }
            }
            return Unit.INSTANCE;
        }
    };

    public FocusRestorerNode(FocusRequester focusRequester) {
        this.fallback = focusRequester;
    }

    private static /* synthetic */ void getOnExit$annotations() {
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public void applyFocusProperties(FocusProperties focusProperties) {
        focusProperties.setOnEnter(this.onEnter);
        focusProperties.setOnExit(this.onExit);
    }

    public final FocusRequester getFallback() {
        return this.fallback;
    }

    public final void setFallback(FocusRequester focusRequester) {
        this.fallback = focusRequester;
    }
}
