package platform.test.motion.compose.values;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MotionTestValuesProviderNode extends Modifier.Node implements SemanticsModifierNode {
    private Function1 values;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: platform.test.motion.compose.values.MotionTestValuesProviderNode$applySemantics$1, reason: invalid class name */
    public final class AnonymousClass1 implements MotionTestValueScope {
        public /* synthetic */ SemanticsPropertyReceiver $this_applySemantics;

        @Override // platform.test.motion.compose.values.MotionTestValueScope
        public final void exportAs(Object obj, MotionTestValueKey motionTestValueKey) {
            this.$this_applySemantics.set(motionTestValueKey.getSemanticsPropertyKey(), obj);
        }
    }

    public MotionTestValuesProviderNode(Function1 function1) {
        this.values = function1;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Function1 function1 = this.values;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_applySemantics = semanticsPropertyReceiver;
        VarHandle.storeStoreFence();
        function1.invoke(anonymousClass1);
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public boolean getShouldMergeDescendantSemantics() {
        return super.getShouldMergeDescendantSemantics();
    }

    public final Function1 getValues() {
        return this.values;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final boolean isImportantForBounds() {
        return true;
    }

    public final void setValues(Function1 function1) {
        this.values = function1;
    }
}
