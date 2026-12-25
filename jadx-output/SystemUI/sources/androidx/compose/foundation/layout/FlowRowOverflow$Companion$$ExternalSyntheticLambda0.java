package androidx.compose.foundation.layout;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FlowRowOverflow$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function3 function3 = this.f$0;
        FlowLayoutOverflowState flowLayoutOverflowState = (FlowLayoutOverflowState) obj;
        switch (i) {
            case 0:
                FlowRowOverflow$Companion$$ExternalSyntheticLambda3 flowRowOverflow$Companion$$ExternalSyntheticLambda3 = new FlowRowOverflow$Companion$$ExternalSyntheticLambda3(0);
                flowRowOverflow$Companion$$ExternalSyntheticLambda3.f$0 = flowLayoutOverflowState;
                flowRowOverflow$Companion$$ExternalSyntheticLambda3.f$1 = function3;
                VarHandle.storeStoreFence();
                return ComposableLambdaKt.composableLambdaInstance(1742323353, true, flowRowOverflow$Companion$$ExternalSyntheticLambda3);
            case 1:
                FlowRowOverflow$Companion$$ExternalSyntheticLambda3 flowRowOverflow$Companion$$ExternalSyntheticLambda32 = new FlowRowOverflow$Companion$$ExternalSyntheticLambda3(2);
                flowRowOverflow$Companion$$ExternalSyntheticLambda32.f$0 = flowLayoutOverflowState;
                flowRowOverflow$Companion$$ExternalSyntheticLambda32.f$1 = function3;
                VarHandle.storeStoreFence();
                return ComposableLambdaKt.composableLambdaInstance(-1862526094, true, flowRowOverflow$Companion$$ExternalSyntheticLambda32);
            default:
                FlowRowOverflow$Companion$$ExternalSyntheticLambda3 flowRowOverflow$Companion$$ExternalSyntheticLambda33 = new FlowRowOverflow$Companion$$ExternalSyntheticLambda3(1);
                flowRowOverflow$Companion$$ExternalSyntheticLambda33.f$0 = flowLayoutOverflowState;
                flowRowOverflow$Companion$$ExternalSyntheticLambda33.f$1 = function3;
                VarHandle.storeStoreFence();
                return ComposableLambdaKt.composableLambdaInstance(-982932461, true, flowRowOverflow$Companion$$ExternalSyntheticLambda33);
        }
    }
}
