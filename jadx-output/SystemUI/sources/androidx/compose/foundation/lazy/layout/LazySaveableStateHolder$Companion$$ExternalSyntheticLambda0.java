package androidx.compose.foundation.lazy.layout;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazySaveableStateHolder$Companion$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Map<String, List<Object>> mapPerformSave = ((LazySaveableStateHolder) obj2).performSave();
        if (mapPerformSave.isEmpty()) {
            return null;
        }
        return mapPerformSave;
    }
}
