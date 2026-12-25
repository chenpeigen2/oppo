package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MutableStateImpl;
import java.util.function.UnaryOperator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MutableStateImpl$pushUpdate$data$1 implements UnaryOperator {
    public /* synthetic */ Ref$BooleanRef $changed;
    public /* synthetic */ EvalScope $evalScope;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        MutableStateImpl.ConnectedData connectedDataCopy$default;
        MutableStateImpl.Data data = (MutableStateImpl.Data) obj;
        Lazy lastEmit = data.getLastEmit();
        MutableStateImpl.ConnectedData connectedData = data.getConnectedData();
        if (connectedData != null) {
            Ref$BooleanRef ref$BooleanRef = this.$changed;
            EvalScope evalScope = this.$evalScope;
            Lazy currentValue = connectedData.getCurrentValue();
            boolean zAreEqual = Intrinsics.areEqual(lastEmit.getValue(), currentValue.getValue());
            ref$BooleanRef.element = !zAreEqual;
            if (zAreEqual) {
                lastEmit = currentValue;
            }
            connectedDataCopy$default = MutableStateImpl.ConnectedData.copy$default(connectedData, false, lastEmit, !zAreEqual ? evalScope.getEpoch() + 1 : data.getConnectedData().getWriteEpoch(), 1);
        } else {
            connectedDataCopy$default = null;
        }
        return MutableStateImpl.Data.copy$default(data, Long.valueOf(this.$evalScope.getEpoch()), connectedDataCopy$default, 1);
    }
}
