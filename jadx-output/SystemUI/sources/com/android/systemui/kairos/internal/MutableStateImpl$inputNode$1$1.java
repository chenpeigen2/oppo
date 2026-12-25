package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MutableStateImpl;
import java.util.function.UnaryOperator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyKt;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MutableStateImpl$inputNode$1$1 implements UnaryOperator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_InputNode;

    public /* synthetic */ MutableStateImpl$inputNode$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                MutableStateImpl.Data data = (MutableStateImpl.Data) obj;
                if (data.getConnectedData() == null) {
                    return MutableStateImpl.Data.copy$default(data, null, new MutableStateImpl.ConnectedData(((EvalScope) this.$this_InputNode).getNetwork(), false, data.getLastEmit(), ((EvalScope) this.$this_InputNode).getEpoch()), 3);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("Network mismatch");
                return null;
            case 1:
                MutableStateImpl.Data data2 = (MutableStateImpl.Data) obj;
                return data2.getReadEpoch() == null ? MutableStateImpl.Data.copy$default(data2, Long.valueOf(((EvalScope) this.$this_InputNode).getEpoch()), null, 5) : data2;
            default:
                MutableStateImpl.Data data3 = (MutableStateImpl.Data) obj;
                Lazy lazyLazyOf = LazyKt__LazyKt.lazyOf(((Function1) this.$this_InputNode).invoke(data3.getLastEmit().getValue()));
                MutableStateImpl.ConnectedData connectedData = data3.getConnectedData();
                return data3.copy(lazyLazyOf, null, connectedData != null ? MutableStateImpl.ConnectedData.copy$default(connectedData, true, null, 0L, 13) : null);
        }
    }
}
