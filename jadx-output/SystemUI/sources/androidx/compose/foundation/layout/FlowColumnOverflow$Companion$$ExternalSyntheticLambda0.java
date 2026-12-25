package androidx.compose.foundation.layout;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FlowColumnOverflow$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function3 function3 = this.f$0;
        FlowLayoutOverflowState flowLayoutOverflowState = (FlowLayoutOverflowState) obj;
        switch (i) {
            case 0:
                FlowColumnOverflow$Companion$$ExternalSyntheticLambda3 flowColumnOverflow$Companion$$ExternalSyntheticLambda3 = new FlowColumnOverflow$Companion$$ExternalSyntheticLambda3(0);
                flowColumnOverflow$Companion$$ExternalSyntheticLambda3.f$0 = flowLayoutOverflowState;
                flowColumnOverflow$Companion$$ExternalSyntheticLambda3.f$1 = function3;
                VarHandle.storeStoreFence();
                return ComposableLambdaKt.composableLambdaInstance(-1176120337, true, flowColumnOverflow$Companion$$ExternalSyntheticLambda3);
            case 1:
                FlowColumnOverflow$Companion$$ExternalSyntheticLambda3 flowColumnOverflow$Companion$$ExternalSyntheticLambda32 = new FlowColumnOverflow$Companion$$ExternalSyntheticLambda3(1);
                flowColumnOverflow$Companion$$ExternalSyntheticLambda32.f$0 = flowLayoutOverflowState;
                flowColumnOverflow$Companion$$ExternalSyntheticLambda32.f$1 = function3;
                VarHandle.storeStoreFence();
                return ComposableLambdaKt.composableLambdaInstance(1455675245, true, flowColumnOverflow$Companion$$ExternalSyntheticLambda32);
            default:
                FlowColumnOverflow$Companion$$ExternalSyntheticLambda3 flowColumnOverflow$Companion$$ExternalSyntheticLambda33 = new FlowColumnOverflow$Companion$$ExternalSyntheticLambda3(2);
                flowColumnOverflow$Companion$$ExternalSyntheticLambda33.f$0 = flowLayoutOverflowState;
                flowColumnOverflow$Companion$$ExternalSyntheticLambda33.f$1 = function3;
                VarHandle.storeStoreFence();
                return ComposableLambdaKt.composableLambdaInstance(-892739916, true, flowColumnOverflow$Companion$$ExternalSyntheticLambda33);
        }
    }
}
