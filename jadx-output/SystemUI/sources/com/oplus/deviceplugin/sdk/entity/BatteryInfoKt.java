package com.oplus.deviceplugin.sdk.entity;

import com.oplus.deviceplugin.sdk.utils.PluginLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BatteryInfoKt {
    private static final String TAG = "BatteryInfo";

    public static final List<BatteryInfo> convertClassicBatteryInfo(List<BatteryInfo> list) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if (list == null || list.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj5 : list) {
            BatteryInfo batteryInfo = (BatteryInfo) obj5;
            if (batteryInfo.getValue() > 0 && batteryInfo.getValue() <= 100) {
                arrayList.add(obj5);
            }
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                obj = null;
                if (i >= size) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList.get(i);
                i++;
                if (((BatteryInfo) obj2).getBatteryType() == BatteryType.SINGLE) {
                    break;
                }
            }
            BatteryInfo batteryInfo2 = (BatteryInfo) obj2;
            if (batteryInfo2 != null) {
                return CollectionsKt__CollectionsJVMKt.listOf(batteryInfo2);
            }
            if (arrayList.size() > 2) {
                int size2 = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        obj3 = null;
                        break;
                    }
                    obj3 = arrayList.get(i2);
                    i2++;
                    if (((BatteryInfo) obj3).getBatteryType() == BatteryType.LEFT) {
                        break;
                    }
                }
                BatteryInfo batteryInfo3 = (BatteryInfo) obj3;
                int size3 = arrayList.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size3) {
                        obj4 = null;
                        break;
                    }
                    obj4 = arrayList.get(i3);
                    i3++;
                    if (((BatteryInfo) obj4).getBatteryType() == BatteryType.RIGHT) {
                        break;
                    }
                }
                BatteryInfo batteryInfo4 = (BatteryInfo) obj4;
                int size4 = arrayList.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size4) {
                        break;
                    }
                    Object obj6 = arrayList.get(i4);
                    i4++;
                    if (((BatteryInfo) obj6).getBatteryType() == BatteryType.BOX) {
                        obj = obj6;
                        break;
                    }
                }
                BatteryInfo batteryInfo5 = (BatteryInfo) obj;
                if (batteryInfo3 != null && batteryInfo4 != null && batteryInfo5 != null) {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new BatteryInfo[]{new BatteryInfo(BatteryType.BINAURAL, Math.min(batteryInfo3.getValue(), batteryInfo4.getValue()), batteryInfo3.getCharge() || batteryInfo4.getCharge()), batteryInfo5});
                }
                PluginLog.INSTANCE.w(TAG, "BatteryInfoList:" + arrayList);
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return arrayList;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final java.util.List<com.oplus.deviceplugin.sdk.entity.BatteryInfo> convertSeparateBatteryInfo(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static final BatteryInfo convertSquareBatteryInfo(List<BatteryInfo> list, boolean z, boolean z2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4 = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj5 : list) {
            BatteryInfo batteryInfo = (BatteryInfo) obj5;
            if (batteryInfo.getValue() > 0 && batteryInfo.getValue() <= 100) {
                arrayList.add(obj5);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (((BatteryInfo) obj).getBatteryType() == BatteryType.SINGLE) {
                break;
            }
        }
        BatteryInfo batteryInfo2 = (BatteryInfo) obj;
        if (batteryInfo2 != null) {
            return batteryInfo2;
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i2);
            i2++;
            if (((BatteryInfo) obj2).getBatteryType() == BatteryType.BOX) {
                break;
            }
        }
        BatteryInfo batteryInfo3 = (BatteryInfo) obj2;
        if (!z || (z2 && batteryInfo3 != null)) {
            return batteryInfo3;
        }
        int size3 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = arrayList.get(i3);
            i3++;
            if (((BatteryInfo) obj3).getBatteryType() == BatteryType.LEFT) {
                break;
            }
        }
        BatteryInfo batteryInfo4 = (BatteryInfo) obj3;
        int size4 = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size4) {
                break;
            }
            Object obj6 = arrayList.get(i4);
            i4++;
            if (((BatteryInfo) obj6).getBatteryType() == BatteryType.RIGHT) {
                obj4 = obj6;
                break;
            }
        }
        BatteryInfo batteryInfo5 = (BatteryInfo) obj4;
        if (batteryInfo4 != null && batteryInfo5 == null) {
            return batteryInfo4;
        }
        if (batteryInfo4 == null && batteryInfo5 != null) {
            return batteryInfo5;
        }
        if (batteryInfo4 != null && batteryInfo5 != null) {
            return new BatteryInfo(BatteryType.BINAURAL, Math.min(batteryInfo4.getValue(), batteryInfo5.getValue()), batteryInfo4.getCharge() || batteryInfo5.getCharge());
        }
        return batteryInfo3;
    }

    public static final BatteryInfo convertSquareBatteryInfoLegacy(List<BatteryInfo> list, boolean z, boolean z2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4 = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj5 : list) {
            BatteryInfo batteryInfo = (BatteryInfo) obj5;
            if (batteryInfo.getValue() > 0 && batteryInfo.getValue() <= 100) {
                arrayList.add(obj5);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            BatteryInfo batteryInfo2 = (BatteryInfo) obj;
            if (batteryInfo2.getBatteryType() == BatteryType.SINGLE || batteryInfo2.getBatteryType() == BatteryType.BOX) {
                break;
            }
        }
        BatteryInfo batteryInfo3 = (BatteryInfo) obj;
        if (!z || z2) {
            return batteryInfo3;
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i3);
            i3++;
            if (((BatteryInfo) obj2).getBatteryType() == BatteryType.LEFT) {
                break;
            }
        }
        BatteryInfo batteryInfo4 = (BatteryInfo) obj2;
        int size3 = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = arrayList.get(i4);
            i4++;
            if (((BatteryInfo) obj3).getBatteryType() == BatteryType.RIGHT) {
                break;
            }
        }
        BatteryInfo batteryInfo5 = (BatteryInfo) obj3;
        if (batteryInfo4 != null && batteryInfo5 == null) {
            return batteryInfo4;
        }
        if (batteryInfo4 == null && batteryInfo5 != null) {
            return batteryInfo5;
        }
        if (batteryInfo4 != null && batteryInfo5 != null) {
            return new BatteryInfo(BatteryType.BINAURAL, Math.min(batteryInfo4.getValue(), batteryInfo5.getValue()), batteryInfo4.getCharge() || batteryInfo5.getCharge());
        }
        int size4 = arrayList.size();
        while (i < size4) {
            Object obj6 = arrayList.get(i);
            i++;
            BatteryInfo batteryInfo6 = (BatteryInfo) obj6;
            if (batteryInfo6.getBatteryType() == BatteryType.SINGLE || batteryInfo6.getBatteryType() == BatteryType.BOX) {
                obj4 = obj6;
                break;
            }
        }
        return (BatteryInfo) obj4;
    }

    public static final BatteryInfo getBoxBattery(List<BatteryInfo> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((BatteryInfo) next).getBatteryType() == BatteryType.BOX) {
                break;
            }
        }
        return (BatteryInfo) next;
    }

    public static final BatteryInfo getSingleBattery(List<BatteryInfo> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((BatteryInfo) next).getBatteryType() == BatteryType.SINGLE) {
                break;
            }
        }
        return (BatteryInfo) next;
    }

    public static final boolean isOnlyLeftBattery(List<BatteryInfo> list) {
        Object next;
        if (list.size() != 1) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((BatteryInfo) next).getBatteryType() == BatteryType.LEFT) {
                break;
            }
        }
        return next != null;
    }

    public static final boolean isOnlyRightBattery(List<BatteryInfo> list) {
        Object next;
        if (list.size() != 1) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((BatteryInfo) next).getBatteryType() == BatteryType.RIGHT) {
                break;
            }
        }
        return next != null;
    }
}
