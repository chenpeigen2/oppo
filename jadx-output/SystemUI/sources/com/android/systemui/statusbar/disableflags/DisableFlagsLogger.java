package com.android.systemui.statusbar.disableflags;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DisableFlagsLogger {
    private final List<DisableFlag> disable1FlagsList;
    private final List<DisableFlag> disable2FlagsList;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DisableFlag {
        public final int bitMask;
        public final char flagIsSetSymbol;
        public final char flagNotSetSymbol;

        public DisableFlag(char c, char c2, int i) {
            this.bitMask = i;
            this.flagIsSetSymbol = c;
            this.flagNotSetSymbol = c2;
        }

        public final char getFlagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(int i) {
            return (i & this.bitMask) != 0 ? this.flagIsSetSymbol : this.flagNotSetSymbol;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DisableState {
        public final int disable1;
        public final int disable2;

        public DisableState(int i, int i2) {
            this.disable1 = i;
            this.disable2 = i2;
        }

        public final DisableState copy(int i, int i2) {
            return new DisableState(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisableState)) {
                return false;
            }
            DisableState disableState = (DisableState) obj;
            return this.disable1 == disableState.disable1 && this.disable2 == disableState.disable2;
        }

        public final int getDisable1() {
            return this.disable1;
        }

        public final int getDisable2() {
            return this.disable2;
        }

        public final int hashCode() {
            return Integer.hashCode(this.disable2) + (Integer.hashCode(this.disable1) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("DisableState(disable1=", this.disable1, this.disable2, ", disable2=", ")");
        }
    }

    public DisableFlagsLogger(List<DisableFlag> list, List<DisableFlag> list2) {
        this.disable1FlagsList = list;
        this.disable2FlagsList = list2;
        if (flagsListHasDuplicateSymbols(list)) {
            Path$$ExternalSyntheticBUOutline0.m("disable1 flags must have unique symbols");
            throw null;
        }
        if (flagsListHasDuplicateSymbols(list2)) {
            Path$$ExternalSyntheticBUOutline0.m("disable2 flags must have unique symbols");
            throw null;
        }
    }

    public static boolean flagsListHasDuplicateSymbols(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Character.valueOf(((DisableFlag) it.next()).getFlagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(0)));
        }
        int size = CollectionsKt___CollectionsKt.distinct(arrayList).size();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Character.valueOf(((DisableFlag) it2.next()).getFlagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(Integer.MAX_VALUE)));
        }
        List list3 = list;
        return size < list3.size() || CollectionsKt___CollectionsKt.distinct(arrayList2).size() < list3.size();
    }

    public final String getDisableFlagsString(DisableState disableState, DisableState disableState2) {
        String string;
        StringBuilder sb = new StringBuilder("Received new disable state: ");
        sb.append(getFlagsString(disableState));
        if (disableState2 != null && !Intrinsics.areEqual(disableState, disableState2)) {
            sb.append(" | New after local modification: ");
            sb.append(getFlagsString(disableState2));
            sb.append(" ");
            if (Intrinsics.areEqual(disableState, disableState2)) {
                string = "(unchanged)";
            } else {
                StringBuilder sb2 = new StringBuilder("(changed: ");
                for (DisableFlag disableFlag : this.disable1FlagsList) {
                    char flagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = disableFlag.getFlagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(disableState2.getDisable1());
                    if (disableFlag.getFlagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(disableState.getDisable1()) != flagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core) {
                        sb2.append(flagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core);
                    }
                }
                sb2.append(".");
                for (DisableFlag disableFlag2 : this.disable2FlagsList) {
                    char flagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core2 = disableFlag2.getFlagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(disableState2.getDisable2());
                    if (disableFlag2.getFlagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(disableState.getDisable2()) != flagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core2) {
                        sb2.append(flagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core2);
                    }
                }
                sb2.append(")");
                string = sb2.toString();
            }
            sb.append(string);
        }
        return sb.toString();
    }

    public final String getFlagsString(DisableState disableState) {
        StringBuilder sb = new StringBuilder("");
        Iterator<T> it = this.disable1FlagsList.iterator();
        while (it.hasNext()) {
            sb.append(((DisableFlag) it.next()).getFlagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(disableState.getDisable1()));
        }
        sb.append(".");
        Iterator<T> it2 = this.disable2FlagsList.iterator();
        while (it2.hasNext()) {
            sb.append(((DisableFlag) it2.next()).getFlagStatus$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(disableState.getDisable2()));
        }
        return sb.toString();
    }

    public DisableFlagsLogger() {
        this(DisableFlagsLoggerKt.defaultDisable1FlagsList, DisableFlagsLoggerKt.defaultDisable2FlagsList);
    }
}
