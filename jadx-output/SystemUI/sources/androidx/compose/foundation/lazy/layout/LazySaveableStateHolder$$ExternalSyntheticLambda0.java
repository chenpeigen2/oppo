package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazySaveableStateHolder$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SaveableStateRegistry f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ LazySaveableStateHolder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return LazySaveableStateHolder.$r8$lambda$jj9gHuxYpptM1p5c7NwEvJGyldg((LazySaveableStateHolder) this.f$0, this.f$1);
            default:
                return new LazySaveableStateHolder(this.f$0, (Map) obj, (SaveableStateHolder) this.f$1);
        }
    }
}
