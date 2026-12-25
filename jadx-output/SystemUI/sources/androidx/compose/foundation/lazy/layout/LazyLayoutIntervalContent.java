package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.IntervalList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyLayoutIntervalContent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Interval {
        default Function1 getKey() {
            return null;
        }

        default Function1 getType() {
            return LazyLayoutIntervalContent$Interval$type$1.INSTANCE;
        }
    }

    public final Object getContentType(int i) {
        IntervalList.Interval interval = ((MutableIntervalList) getIntervals()).get(i);
        return ((Interval) interval.getValue()).getType().invoke(Integer.valueOf(i - interval.getStartIndex()));
    }

    public abstract IntervalList getIntervals();

    public final int getItemCount() {
        return ((MutableIntervalList) getIntervals()).getSize();
    }

    public final Object getKey(int i) {
        Object objInvoke;
        IntervalList.Interval interval = ((MutableIntervalList) getIntervals()).get(i);
        int startIndex = i - interval.getStartIndex();
        Function1 key = ((Interval) interval.getValue()).getKey();
        return (key == null || (objInvoke = key.invoke(Integer.valueOf(startIndex))) == null) ? Lazy_androidKt.getDefaultLazyLayoutKey(i) : objInvoke;
    }

    public final <T> T withInterval(int i, Function2 function2) {
        IntervalList.Interval interval = ((MutableIntervalList) getIntervals()).get(i);
        return (T) function2.invoke(Integer.valueOf(i - interval.getStartIndex()), interval.getValue());
    }
}
