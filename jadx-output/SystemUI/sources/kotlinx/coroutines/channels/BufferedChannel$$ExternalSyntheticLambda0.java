package kotlinx.coroutines.channels;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.selects.SelectInstance;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BufferedChannel$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ BufferedChannel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BufferedChannel bufferedChannel = this.f$0;
        int i = BufferedChannel.$r8$clinit;
        BufferedChannel$$ExternalSyntheticLambda2 bufferedChannel$$ExternalSyntheticLambda2 = new BufferedChannel$$ExternalSyntheticLambda2();
        bufferedChannel$$ExternalSyntheticLambda2.f$0 = obj3;
        bufferedChannel$$ExternalSyntheticLambda2.f$1 = bufferedChannel;
        bufferedChannel$$ExternalSyntheticLambda2.f$2 = (SelectInstance) obj;
        VarHandle.storeStoreFence();
        return bufferedChannel$$ExternalSyntheticLambda2;
    }
}
