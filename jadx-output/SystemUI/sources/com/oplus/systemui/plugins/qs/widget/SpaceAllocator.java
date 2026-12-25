package com.oplus.systemui.plugins.qs.widget;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SpaceAllocator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SpaceAllocator";
    private final ArrayList<DynamicZone> zoneList = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DynamicZone {
        public int count;
        public int curH;
        public boolean isFixed;
        public int maxH;
        public int minH;
        private final String name;
        public int priority;

        public DynamicZone(String str, int i, int i2, int i3, int i4) {
            this.name = str;
            this.minH = i;
            this.maxH = i2;
            this.count = i3;
            this.priority = i4;
        }

        public final String component1() {
            return this.name;
        }

        public final DynamicZone copy(String str, int i, int i2, int i3, int i4) {
            return new DynamicZone(str, i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DynamicZone)) {
                return false;
            }
            DynamicZone dynamicZone = (DynamicZone) obj;
            return Intrinsics.areEqual(this.name, dynamicZone.name) && this.minH == dynamicZone.minH && this.maxH == dynamicZone.maxH && this.count == dynamicZone.count && this.priority == dynamicZone.priority;
        }

        public final int getCount() {
            return this.count;
        }

        public final int getCurH() {
            return this.curH;
        }

        public final int getMaxH() {
            return this.maxH;
        }

        public final int getMinH() {
            return this.minH;
        }

        public final String getName() {
            return this.name;
        }

        public final int getPriority() {
            return this.priority;
        }

        public final int hashCode() {
            return Integer.hashCode(this.priority) + MonoSpline$$ExternalSyntheticOutline0.m(this.count, MonoSpline$$ExternalSyntheticOutline0.m(this.maxH, MonoSpline$$ExternalSyntheticOutline0.m(this.minH, this.name.hashCode() * 31, 31), 31), 31);
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public final void setCurH(int i) {
            this.curH = i;
        }

        public final void setFixed(boolean z) {
            this.isFixed = z;
        }

        public final void setMaxH(int i) {
            this.maxH = i;
        }

        public final void setMinH(int i) {
            this.minH = i;
        }

        public final void setPriority(int i) {
            this.priority = i;
        }

        public String toString() {
            String str = this.name;
            int i = this.curH;
            int i2 = this.minH;
            int i3 = this.maxH;
            int i4 = this.count;
            boolean z = this.isFixed;
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "name:", str, ", curH:", ", minH:");
            RectList$$ExternalSyntheticOutline0.m(i2, i3, ", maxH:", ", count:", sbM4621m);
            sbM4621m.append(i4);
            sbM4621m.append(", isFixed:");
            sbM4621m.append(z);
            return sbM4621m.toString();
        }
    }

    public final void allocateSpace(int i) {
        ArrayList<DynamicZone> arrayList = this.zoneList;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            DynamicZone dynamicZone = arrayList.get(i2);
            i2++;
            DynamicZone dynamicZone2 = dynamicZone;
            if (!dynamicZone2.isFixed && dynamicZone2.getCount() > 0) {
                arrayList2.add(dynamicZone);
            }
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj = arrayList2.get(i3);
            i3++;
            DynamicZone dynamicZone3 = (DynamicZone) obj;
            dynamicZone3.setCurH(dynamicZone3.getMinH());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            Integer numValueOf = Integer.valueOf(((DynamicZone) obj2).getPriority());
            Object arrayList3 = linkedHashMap.get(numValueOf);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList3);
            }
            ((List) arrayList3).add(obj2);
        }
        Iterator it = MapsKt__MapsJVMKt.toSortedMap(linkedHashMap).entrySet().iterator();
        int i5 = i;
        while (it.hasNext()) {
            List list = (List) ((Map.Entry) it.next()).getValue();
            if (i5 <= 0) {
                break;
            }
            list.getClass();
            List<DynamicZone> list2 = list;
            int count = 0;
            for (DynamicZone dynamicZone4 : list2) {
                count += dynamicZone4.getCount() * (dynamicZone4.getMaxH() - dynamicZone4.getMinH());
            }
            if (i5 <= count) {
                for (DynamicZone dynamicZone5 : list2) {
                    dynamicZone5.setCurH((((dynamicZone5.getCount() * ((dynamicZone5.getMaxH() - dynamicZone5.getMinH()) * i5)) / count) / dynamicZone5.getCount()) + dynamicZone5.getMinH());
                }
                i5 = 0;
            } else {
                for (DynamicZone dynamicZone6 : list2) {
                    dynamicZone6.setCurH(dynamicZone6.getMaxH());
                }
                i5 -= count;
            }
        }
        ArrayList<DynamicZone> arrayList4 = this.zoneList;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("allocateSpace()-> totalH:", i, i5, ", leftH:", ", zoneList:{");
        sbM.append(arrayList4);
        sbM.append("}");
        LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
    }

    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("SpaceAllocator zoneList:{" + this.zoneList + "}");
    }

    public final int minTotalHeight() {
        ArrayList<DynamicZone> arrayList = this.zoneList;
        int size = arrayList.size();
        int count = 0;
        int i = 0;
        while (i < size) {
            DynamicZone dynamicZone = arrayList.get(i);
            i++;
            DynamicZone dynamicZone2 = dynamicZone;
            count += dynamicZone2.getCount() * (dynamicZone2.isFixed ? dynamicZone2.getCurH() : dynamicZone2.getMinH());
        }
        return count;
    }

    public final void reset() {
        Iterator<DynamicZone> it = this.zoneList.iterator();
        while (it.hasNext()) {
            DynamicZone next = it.next();
            next.setFixed(false);
            next.setCurH(next.getMinH());
        }
    }

    public final void setZoneList(ArrayList<DynamicZone> arrayList) {
        this.zoneList.clear();
        this.zoneList.addAll(arrayList);
    }
}
