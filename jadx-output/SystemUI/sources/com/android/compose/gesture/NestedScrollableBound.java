package com.android.compose.gesture;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NestedScrollableBound {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NestedScrollableBound[] $VALUES;
    public static final NestedScrollableBound Any;
    public static final NestedScrollableBound BottomOrRight;
    public static final Companion Companion;
    public static final NestedScrollableBound TopOrLeft;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final NestedScrollableBound getEnd(Composer composer, int i) {
            NestedScrollableBound nestedScrollableBound;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-358122288, i, -1, "com.android.compose.gesture.NestedScrollableBound.Companion.<get-End> (NestedScrollController.kt:142)");
            }
            int iOrdinal = ((LayoutDirection) composer.consume(CompositionLocalsKt.getLocalLayoutDirection())).ordinal();
            if (iOrdinal == 0) {
                nestedScrollableBound = NestedScrollableBound.BottomOrRight;
            } else {
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                nestedScrollableBound = NestedScrollableBound.TopOrLeft;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return nestedScrollableBound;
        }

        public final NestedScrollableBound getStart(Composer composer, int i) {
            NestedScrollableBound nestedScrollableBound;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1811380158, i, -1, "com.android.compose.gesture.NestedScrollableBound.Companion.<get-Start> (NestedScrollController.kt:128)");
            }
            int iOrdinal = ((LayoutDirection) composer.consume(CompositionLocalsKt.getLocalLayoutDirection())).ordinal();
            if (iOrdinal == 0) {
                nestedScrollableBound = NestedScrollableBound.TopOrLeft;
            } else {
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                nestedScrollableBound = NestedScrollableBound.BottomOrRight;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return nestedScrollableBound;
        }
    }

    static {
        NestedScrollableBound nestedScrollableBound = new NestedScrollableBound("Any", 0);
        Any = nestedScrollableBound;
        NestedScrollableBound nestedScrollableBound2 = new NestedScrollableBound("TopOrLeft", 1);
        TopOrLeft = nestedScrollableBound2;
        NestedScrollableBound nestedScrollableBound3 = new NestedScrollableBound("BottomOrRight", 2);
        BottomOrRight = nestedScrollableBound3;
        NestedScrollableBound[] nestedScrollableBoundArr = {nestedScrollableBound, nestedScrollableBound2, nestedScrollableBound3};
        $VALUES = nestedScrollableBoundArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nestedScrollableBoundArr);
        Companion = new Companion();
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static NestedScrollableBound valueOf(String str) {
        return (NestedScrollableBound) Enum.valueOf(NestedScrollableBound.class, str);
    }

    public static NestedScrollableBound[] values() {
        return (NestedScrollableBound[]) $VALUES.clone();
    }
}
