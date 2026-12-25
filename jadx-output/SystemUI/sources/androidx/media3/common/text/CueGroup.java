package androidx.media3.common.text;

import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ObjectArrays;
import com.google.common.collect.Ordering;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CueGroup {
    public static final Ordering CUES_PRIORITY_COMPARATOR = Ordering.natural().onResultOf(new CueGroup$$ExternalSyntheticLambda0(0));
    public static final CueGroup EMPTY_TIME_ZERO = new CueGroup(0, ImmutableList.of());
    public static final String FIELD_CUES;
    public static final String FIELD_PRESENTATION_TIME_US;
    public final ImmutableList cues;

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_CUES = Integer.toString(0, 36);
        FIELD_PRESENTATION_TIME_US = Integer.toString(1, 36);
    }

    public CueGroup(long j, List list) {
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        Ordering ordering = CUES_PRIORITY_COMPARATOR;
        ordering.getClass();
        if (list == null) {
            Iterator it = list.iterator();
            list = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                list.add(it.next());
            }
        }
        Object[] array = list.toArray();
        ObjectArrays.checkElementsNotNull(array);
        Arrays.sort(array, ordering);
        this.cues = ImmutableList.asImmutableList(array.length, array);
    }
}
