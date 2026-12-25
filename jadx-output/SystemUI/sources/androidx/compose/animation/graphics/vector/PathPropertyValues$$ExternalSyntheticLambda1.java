package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.RepeatMode;
import androidx.compose.runtime.State;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PathPropertyValues$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ PathPropertyValues f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Timestamp timestampPrevious;
        PathPropertyValues pathPropertyValues = this.f$0;
        float fFloatValue = ((Number) this.f$1.getValue()).floatValue();
        List<Timestamp> timestamps = pathPropertyValues.getTimestamps();
        ListIterator<Timestamp> listIterator = timestamps.listIterator(timestamps.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                timestampPrevious = null;
                break;
            }
            timestampPrevious = listIterator.previous();
            if (timestampPrevious.getTimeMillis() <= fFloatValue) {
                break;
            }
        }
        Timestamp timestamp = timestampPrevious;
        if (timestamp == null) {
            timestamp = (Timestamp) CollectionsKt___CollectionsKt.first((List) pathPropertyValues.getTimestamps());
        }
        float timeMillis = (fFloatValue - timestamp.getTimeMillis()) / timestamp.getDurationMillis();
        if (timestamp.getRepeatCount() != 0) {
            int i = 0;
            while (timeMillis > 1.0f) {
                timeMillis -= 1.0f;
                i++;
            }
            if (timestamp.getRepeatMode() == RepeatMode.Reverse && i % 2 != 0) {
                timeMillis = 1.0f - timeMillis;
            }
        }
        return ((PropertyValuesHolderPath) timestamp.getHolder()).interpolate(timeMillis);
    }
}
