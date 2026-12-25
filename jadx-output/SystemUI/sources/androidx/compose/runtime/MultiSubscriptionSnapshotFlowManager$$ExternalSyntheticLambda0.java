package androidx.compose.runtime;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MultiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MultiSubscriptionSnapshotFlowManager f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MultiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.watch$runtime((SendChannel) this.f$1, obj);
                return Unit.INSTANCE;
            default:
                return MultiSubscriptionSnapshotFlowManager.m2592$r8$lambda$xNNEdMVot8VHSaAteXRpilElDA((Set) this.f$1, this.f$0, obj);
        }
    }
}
