package com.android.systemui.statusbar.phone.ui;

import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarIconList {
    public final ArrayList mSlots;
    public final List mViewOnlySlots;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Slot {
        public StatusBarIconHolder mHolder = null;
        public final String mName;
        public ArrayList mSubSlots;

        public Slot(String str) {
            this.mName = str;
        }

        @VisibleForTesting
        public void clear() {
            this.mHolder = null;
            if (this.mSubSlots != null) {
                this.mSubSlots = null;
            }
        }

        public final StatusBarIconHolder getHolderForTag(int i) {
            if (i == 0) {
                return this.mHolder;
            }
            ArrayList arrayList = this.mSubSlots;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                StatusBarIconHolder statusBarIconHolder = (StatusBarIconHolder) obj;
                if (statusBarIconHolder.getTag() == i) {
                    return statusBarIconHolder;
                }
            }
            return null;
        }

        public List<StatusBarIconHolder> getHolderList() {
            ArrayList arrayList = new ArrayList();
            StatusBarIconHolder statusBarIconHolder = this.mHolder;
            if (statusBarIconHolder != null) {
                arrayList.add(statusBarIconHolder);
            }
            ArrayList arrayList2 = this.mSubSlots;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            return arrayList;
        }

        public List<StatusBarIconHolder> getHolderListInViewOrder() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = this.mSubSlots;
            if (arrayList2 != null) {
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    arrayList.add((StatusBarIconHolder) this.mSubSlots.get(size));
                }
            }
            StatusBarIconHolder statusBarIconHolder = this.mHolder;
            if (statusBarIconHolder != null) {
                arrayList.add(statusBarIconHolder);
            }
            return arrayList;
        }

        public final int getIndexForTag(int i) {
            for (int i2 = 0; i2 < this.mSubSlots.size(); i2++) {
                if (((StatusBarIconHolder) this.mSubSlots.get(i2)).getTag() == i) {
                    return i2;
                }
            }
            return -1;
        }

        public String getName() {
            return this.mName;
        }

        public final String toString() {
            String str;
            StatusBarIconHolder statusBarIconHolder = this.mHolder;
            if (this.mSubSlots == null) {
                str = "";
            } else {
                str = "| " + this.mSubSlots.size() + " subSlots: " + ((String) this.mSubSlots.stream().map(new StatusBarIconList$Slot$$ExternalSyntheticLambda0()).collect(Collectors.joining("|")));
            }
            return String.format("(%s) holder=%s %s", this.mName, statusBarIconHolder, str);
        }
    }

    public StatusBarIconList(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        this.mSlots = arrayList;
        this.mViewOnlySlots = Collections.unmodifiableList(arrayList);
        for (String str : strArr) {
            this.mSlots.add(new Slot(str));
        }
    }

    public final int findOrInsertSlot(String str) {
        int size = this.mSlots.size();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.mSlots;
            if (i >= size) {
                arrayList.add(0, new Slot(str));
                return 0;
            }
            if (((Slot) arrayList.get(i)).getName().equals(str)) {
                return i;
            }
            i++;
        }
    }

    public final StatusBarIconHolder getIconHolder(int i, String str) {
        return ((Slot) this.mSlots.get(findOrInsertSlot(str))).getHolderForTag(i);
    }

    public List<Slot> getSlots() {
        return this.mViewOnlySlots;
    }

    public final int getViewIndex(int i, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int iFindOrInsertSlot = findOrInsertSlot(str);
        int size = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            arrayList = this.mSlots;
            if (i2 >= iFindOrInsertSlot) {
                break;
            }
            Slot slot = (Slot) arrayList.get(i2);
            if (slot.mHolder != null || ((arrayList2 = slot.mSubSlots) != null && arrayList2.size() > 0)) {
                int size2 = slot.mHolder == null ? 0 : 1;
                ArrayList arrayList3 = slot.mSubSlots;
                if (arrayList3 != null) {
                    size2 += arrayList3.size();
                }
                i3 += size2;
            }
            i2++;
        }
        Slot slot2 = (Slot) arrayList.get(iFindOrInsertSlot);
        ArrayList arrayList4 = slot2.mSubSlots;
        if (arrayList4 != null) {
            size = arrayList4.size();
            if (i != 0) {
                size = (size - slot2.getIndexForTag(i)) - 1;
            }
        }
        return i3 + size;
    }
}
