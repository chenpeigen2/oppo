package com.android.systemui.statusbar.notification.collection.listbuilder;

import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeListBuilderHelper {
    public static final ShadeListBuilderHelper INSTANCE = new ShadeListBuilderHelper();

    public final <T, K> Iterable<List<T>> getContiguousSubLists(List<? extends T> list, int i, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        Object obj = null;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object objInvoke = function1.invoke(list.get(i3));
            if (obj == null) {
                obj = objInvoke;
            } else if (!obj.equals(objInvoke)) {
                if (i3 - i2 >= i) {
                    arrayList.add(list.subList(i2, i3));
                }
                i2 = i3;
                obj = objInvoke;
            }
        }
        if (size - i2 >= i) {
            arrayList.add(list.subList(i2, size));
        }
        return arrayList;
    }

    public final Iterable<List<PipelineEntry>> getSectionSubLists(List<? extends PipelineEntry> list) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        Integer num = null;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Integer numValueOf = Integer.valueOf(list.get(i2).getSectionIndex());
            if (num == null) {
                num = numValueOf;
            } else if (!num.equals(numValueOf)) {
                if (i2 - i >= 1) {
                    arrayList.add(list.subList(i, i2));
                }
                i = i2;
                num = numValueOf;
            }
        }
        if (size - i >= 1) {
            arrayList.add(list.subList(i, size));
        }
        return arrayList;
    }
}
