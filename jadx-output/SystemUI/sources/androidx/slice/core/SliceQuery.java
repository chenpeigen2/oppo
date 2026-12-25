package androidx.slice.core;

import android.text.TextUtils;
import androidx.slice.ArrayUtils;
import androidx.slice.Slice;
import androidx.slice.SliceItem;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SliceQuery {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Filter {
        boolean filter(SliceItem sliceItem);
    }

    public static boolean checkFormat(SliceItem sliceItem, String str) {
        return str == null || str.equals(sliceItem.getFormat());
    }

    public static SliceItem find(Slice slice, String str, String[] strArr, String[] strArr2) {
        if (slice == null) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        Collections.addAll(arrayDeque, slice.getItemArray());
        SliceQuery$$ExternalSyntheticLambda1 sliceQuery$$ExternalSyntheticLambda1 = new SliceQuery$$ExternalSyntheticLambda1(0);
        sliceQuery$$ExternalSyntheticLambda1.f$0 = str;
        sliceQuery$$ExternalSyntheticLambda1.f$1 = strArr;
        sliceQuery$$ExternalSyntheticLambda1.f$2 = strArr2;
        VarHandle.storeStoreFence();
        return findSliceItem(arrayDeque, sliceQuery$$ExternalSyntheticLambda1);
    }

    public static void findAll(Deque deque, Filter filter, List list) {
        while (!deque.isEmpty()) {
            SliceItem sliceItem = (SliceItem) ((ArrayDeque) deque).poll();
            if (filter.filter(sliceItem)) {
                list.add(sliceItem);
            }
            if (sliceItem != null && ("slice".equals(sliceItem.getFormat()) || "action".equals(sliceItem.getFormat()))) {
                Collections.addAll(deque, sliceItem.getSlice().getItemArray());
            }
        }
    }

    public static SliceItem findSliceItem(Deque deque, Filter filter) {
        while (!deque.isEmpty()) {
            SliceItem sliceItem = (SliceItem) ((ArrayDeque) deque).poll();
            if (filter.filter(sliceItem)) {
                return sliceItem;
            }
            if (sliceItem != null && ("slice".equals(sliceItem.getFormat()) || "action".equals(sliceItem.getFormat()))) {
                Collections.addAll(deque, sliceItem.getSlice().getItemArray());
            }
        }
        return null;
    }

    public static SliceItem findSubtype(Slice slice, String str, String str2) {
        if (slice == null) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        Collections.addAll(arrayDeque, slice.getItemArray());
        SliceQuery$$ExternalSyntheticLambda3 sliceQuery$$ExternalSyntheticLambda3 = new SliceQuery$$ExternalSyntheticLambda3(1);
        sliceQuery$$ExternalSyntheticLambda3.f$0 = str;
        sliceQuery$$ExternalSyntheticLambda3.f$1 = str2;
        VarHandle.storeStoreFence();
        return findSliceItem(arrayDeque, sliceQuery$$ExternalSyntheticLambda3);
    }

    public static SliceItem findTopLevelItem(Slice slice, String str, String str2, String[] strArr) {
        for (SliceItem sliceItem : slice.getItemArray()) {
            if (checkFormat(sliceItem, str) && ((str2 == null || str2.equals(sliceItem.getSubType())) && hasHints(sliceItem, strArr))) {
                return sliceItem;
            }
        }
        return null;
    }

    public static boolean hasAnyHints(SliceItem sliceItem, String... strArr) {
        if (strArr == null) {
            return false;
        }
        for (String str : strArr) {
            if (ArrayUtils.contains(sliceItem.mHints, str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasHints(SliceItem sliceItem, String... strArr) {
        if (strArr == null) {
            return true;
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str) && !ArrayUtils.contains(sliceItem.mHints, str)) {
                return false;
            }
        }
        return true;
    }

    public static SliceItem findSubtype(SliceItem sliceItem, String str, String str2) {
        if (sliceItem == null) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(sliceItem);
        SliceQuery$$ExternalSyntheticLambda3 sliceQuery$$ExternalSyntheticLambda3 = new SliceQuery$$ExternalSyntheticLambda3(0);
        sliceQuery$$ExternalSyntheticLambda3.f$0 = str;
        sliceQuery$$ExternalSyntheticLambda3.f$1 = str2;
        VarHandle.storeStoreFence();
        return findSliceItem(arrayDeque, sliceQuery$$ExternalSyntheticLambda3);
    }

    public static SliceItem find(SliceItem sliceItem, String str, String str2) {
        return find(sliceItem, str, new String[]{str2}, new String[]{null});
    }

    public static SliceItem find(Slice slice, String str, String str2) {
        return find(slice, str, new String[]{str2}, new String[]{null});
    }

    public static SliceItem find(SliceItem sliceItem, String str, String[] strArr, String[] strArr2) {
        if (sliceItem == null) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(sliceItem);
        SliceQuery$$ExternalSyntheticLambda1 sliceQuery$$ExternalSyntheticLambda1 = new SliceQuery$$ExternalSyntheticLambda1(1);
        sliceQuery$$ExternalSyntheticLambda1.f$0 = str;
        sliceQuery$$ExternalSyntheticLambda1.f$1 = strArr;
        sliceQuery$$ExternalSyntheticLambda1.f$2 = strArr2;
        VarHandle.storeStoreFence();
        return findSliceItem(arrayDeque, sliceQuery$$ExternalSyntheticLambda1);
    }

    public static List findAll(SliceItem sliceItem, String str, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(sliceItem);
        SliceQuery$$ExternalSyntheticLambda1 sliceQuery$$ExternalSyntheticLambda1 = new SliceQuery$$ExternalSyntheticLambda1(2);
        sliceQuery$$ExternalSyntheticLambda1.f$0 = str;
        sliceQuery$$ExternalSyntheticLambda1.f$1 = strArr;
        sliceQuery$$ExternalSyntheticLambda1.f$2 = strArr2;
        VarHandle.storeStoreFence();
        findAll(arrayDeque, sliceQuery$$ExternalSyntheticLambda1, arrayList);
        return arrayList;
    }
}
