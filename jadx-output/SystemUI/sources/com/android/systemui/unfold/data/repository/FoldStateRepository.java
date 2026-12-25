package com.android.systemui.unfold.data.repository;

import androidx.navigationevent.NavigationEventProcessor$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface FoldStateRepository {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class FoldUpdate {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FoldUpdate[] $VALUES;
        public static final Companion Companion;
        public static final FoldUpdate FINISH_CLOSED;
        public static final FoldUpdate FINISH_FULL_OPEN;
        public static final FoldUpdate FINISH_HALF_OPEN;
        public static final FoldUpdate START_CLOSING;
        public static final FoldUpdate START_OPENING;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final FoldUpdate fromFoldUpdateId(int i) {
                if (i == 0) {
                    return FoldUpdate.START_OPENING;
                }
                if (i == 1) {
                    return FoldUpdate.START_CLOSING;
                }
                if (i == 2) {
                    return FoldUpdate.FINISH_HALF_OPEN;
                }
                if (i == 3) {
                    return FoldUpdate.FINISH_FULL_OPEN;
                }
                if (i == 4) {
                    return FoldUpdate.FINISH_CLOSED;
                }
                NavigationEventProcessor$$ExternalSyntheticBUOutline0.m("Fold update with id ", i, " is not supported");
                return null;
            }
        }

        static {
            FoldUpdate foldUpdate = new FoldUpdate("START_OPENING", 0);
            START_OPENING = foldUpdate;
            FoldUpdate foldUpdate2 = new FoldUpdate("START_CLOSING", 1);
            START_CLOSING = foldUpdate2;
            FoldUpdate foldUpdate3 = new FoldUpdate("FINISH_HALF_OPEN", 2);
            FINISH_HALF_OPEN = foldUpdate3;
            FoldUpdate foldUpdate4 = new FoldUpdate("FINISH_FULL_OPEN", 3);
            FINISH_FULL_OPEN = foldUpdate4;
            FoldUpdate foldUpdate5 = new FoldUpdate("FINISH_CLOSED", 4);
            FINISH_CLOSED = foldUpdate5;
            FoldUpdate[] foldUpdateArr = {foldUpdate, foldUpdate2, foldUpdate3, foldUpdate4, foldUpdate5};
            $VALUES = foldUpdateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(foldUpdateArr);
            Companion = new Companion();
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static FoldUpdate valueOf(String str) {
            return (FoldUpdate) Enum.valueOf(FoldUpdate.class, str);
        }

        public static FoldUpdate[] values() {
            return (FoldUpdate[]) $VALUES.clone();
        }
    }

    Flow getFoldUpdate();

    Flow getHingeAngle();
}
