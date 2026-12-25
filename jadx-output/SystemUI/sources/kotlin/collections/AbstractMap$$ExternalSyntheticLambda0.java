package kotlin.collections;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AbstractMap$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ AbstractMap f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractMap abstractMap = this.f$0;
        Map.Entry entry = (Map.Entry) obj;
        StringBuilder sb = new StringBuilder();
        Object key = entry.getKey();
        sb.append(key == abstractMap ? "(this Map)" : String.valueOf(key));
        sb.append('=');
        Object value = entry.getValue();
        sb.append(value != abstractMap ? String.valueOf(value) : "(this Map)");
        return sb.toString();
    }
}
