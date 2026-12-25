package platform.test.motion.compose.values;

import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MotionTestValuesNode extends DelegatingNode implements CompositionLocalConsumerModifierNode {
    private MotionTestValuesProviderNode delegateProvideNode;
    private Function1 values;

    public MotionTestValuesNode(Function1 function1) {
        this.values = function1;
    }

    public final MotionTestValuesProviderNode getDelegateProvideNode() {
        return this.delegateProvideNode;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        if (((Boolean) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, LocalEnableMotionTestingKt.getLocalEnableMotionTestValueCollection())).booleanValue()) {
            this.delegateProvideNode = (MotionTestValuesProviderNode) delegate(new MotionTestValuesProviderNode(this.values));
        }
    }

    public final void setDelegateProvideNode(MotionTestValuesProviderNode motionTestValuesProviderNode) {
        this.delegateProvideNode = motionTestValuesProviderNode;
    }

    public final void update(Function1 function1) {
        if (this.values != function1) {
            this.values = function1;
            MotionTestValuesProviderNode motionTestValuesProviderNode = this.delegateProvideNode;
            if (motionTestValuesProviderNode != null) {
                motionTestValuesProviderNode.setValues(function1);
            }
            MotionTestValuesProviderNode motionTestValuesProviderNode2 = this.delegateProvideNode;
            if (motionTestValuesProviderNode2 != null) {
                SemanticsModifierNodeKt.invalidateSemantics(motionTestValuesProviderNode2);
            }
        }
    }
}
