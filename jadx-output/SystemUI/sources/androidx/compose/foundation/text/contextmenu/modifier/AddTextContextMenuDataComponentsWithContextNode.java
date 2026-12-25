package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AddTextContextMenuDataComponentsWithContextNode extends DelegatingNode implements CompositionLocalConsumerModifierNode {
    private Function2 builder;

    /* renamed from: $r8$lambda$86AjwXc7suPXc-2YKldx3smQtNM, reason: not valid java name */
    public static Unit m800$r8$lambda$86AjwXc7suPXc2YKldx3smQtNM(AddTextContextMenuDataComponentsWithContextNode addTextContextMenuDataComponentsWithContextNode, TextContextMenuBuilderScope textContextMenuBuilderScope) {
        addTextContextMenuDataComponentsWithContextNode.builder.invoke(textContextMenuBuilderScope, CompositionLocalConsumerModifierNodeKt.currentValueOf(addTextContextMenuDataComponentsWithContextNode, AndroidCompositionLocals_androidKt.getLocalContext()));
        return Unit.INSTANCE;
    }

    public AddTextContextMenuDataComponentsWithContextNode(Function2 function2) {
        this.builder = function2;
        AddTextContextMenuDataComponentsWithContextNode$$ExternalSyntheticLambda0 addTextContextMenuDataComponentsWithContextNode$$ExternalSyntheticLambda0 = new AddTextContextMenuDataComponentsWithContextNode$$ExternalSyntheticLambda0();
        addTextContextMenuDataComponentsWithContextNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        delegate(new AddTextContextMenuDataComponentsNode(addTextContextMenuDataComponentsWithContextNode$$ExternalSyntheticLambda0));
    }

    public final Function2 getBuilder() {
        return this.builder;
    }

    public final void setBuilder(Function2 function2) {
        this.builder = function2;
    }
}
