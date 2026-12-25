package androidx.room;

import androidx.room.InvalidationTracker;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ObserverWrapper {
    private final InvalidationTracker.Observer observer;
    private final Set<String> singleTableSet;
    private final int[] tableIds;
    private final String[] tableNames;

    public ObserverWrapper(InvalidationTracker.Observer observer, int[] iArr, String[] strArr) {
        this.observer = observer;
        this.tableIds = iArr;
        this.tableNames = strArr;
        if (iArr.length == strArr.length) {
            this.singleTableSet = !(strArr.length == 0) ? SetsKt__SetsJVMKt.setOf(strArr[0]) : SetsKt__SetsKt.emptySet();
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            throw null;
        }
    }

    public final InvalidationTracker.Observer getObserver$room_runtime() {
        return this.observer;
    }

    public final int[] getTableIds$room_runtime() {
        return this.tableIds;
    }

    public final void notifyByTableIds$room_runtime(Set<Integer> set) {
        Set<String> setEmptySet;
        int[] iArr = this.tableIds;
        int length = iArr.length;
        if (length != 0) {
            int i = 0;
            if (length != 1) {
                Set setCreateSetBuilder = SetsKt__SetsJVMKt.createSetBuilder();
                int[] iArr2 = this.tableIds;
                int length2 = iArr2.length;
                int i2 = 0;
                while (i < length2) {
                    int i3 = i2 + 1;
                    if (set.contains(Integer.valueOf(iArr2[i]))) {
                        setCreateSetBuilder.add(this.tableNames[i2]);
                    }
                    i++;
                    i2 = i3;
                }
                setEmptySet = SetsKt__SetsJVMKt.build(setCreateSetBuilder);
            } else {
                setEmptySet = set.contains(Integer.valueOf(iArr[0])) ? this.singleTableSet : SetsKt__SetsKt.emptySet();
            }
        } else {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        if (setEmptySet.isEmpty()) {
            return;
        }
        this.observer.onInvalidated(setEmptySet);
    }

    public final void notifyByTableNames$room_runtime(Set<String> set) {
        Set<String> setEmptySet;
        int length = this.tableNames.length;
        if (length == 0) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        } else if (length != 1) {
            Set setCreateSetBuilder = SetsKt__SetsJVMKt.createSetBuilder();
            for (String str : set) {
                String[] strArr = this.tableNames;
                int length2 = strArr.length;
                int i = 0;
                while (true) {
                    if (i < length2) {
                        String str2 = strArr[i];
                        if (StringsKt__StringsJVMKt.equals(str2, str, true)) {
                            setCreateSetBuilder.add(str2);
                            break;
                        }
                        i++;
                    }
                }
            }
            setEmptySet = SetsKt__SetsJVMKt.build(setCreateSetBuilder);
        } else {
            Set<String> set2 = set;
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                setEmptySet = SetsKt__SetsKt.emptySet();
            } else {
                Iterator<T> it = set2.iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsJVMKt.equals((String) it.next(), this.tableNames[0], true)) {
                        setEmptySet = this.singleTableSet;
                        break;
                    }
                }
                setEmptySet = SetsKt__SetsKt.emptySet();
            }
        }
        if (setEmptySet.isEmpty()) {
            return;
        }
        this.observer.onInvalidated(setEmptySet);
    }
}
