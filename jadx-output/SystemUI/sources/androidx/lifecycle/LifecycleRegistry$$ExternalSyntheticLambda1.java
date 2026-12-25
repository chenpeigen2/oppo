package androidx.lifecycle;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class LifecycleRegistry$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LifecycleRegistry f$0;
    public /* synthetic */ LifecycleOwner f$1;

    public /* synthetic */ LifecycleRegistry$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return LifecycleRegistry.m4664$r8$lambda$0D5eFGnUA40HVp9uW0LVcCRwjE(this.f$0, this.f$1, (Map.Entry) obj);
            default:
                return LifecycleRegistry.m4665$r8$lambda$sIRNHHyujojKOxRELgp4WNMal8(this.f$0, this.f$1, (Map.Entry) obj);
        }
    }
}
