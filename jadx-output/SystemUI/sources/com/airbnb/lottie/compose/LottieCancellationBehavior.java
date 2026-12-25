package com.airbnb.lottie.compose;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LottieCancellationBehavior {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LottieCancellationBehavior[] $VALUES;
    public static final LottieCancellationBehavior Immediately;

    static {
        LottieCancellationBehavior lottieCancellationBehavior = new LottieCancellationBehavior("Immediately", 0);
        Immediately = lottieCancellationBehavior;
        LottieCancellationBehavior[] lottieCancellationBehaviorArr = {lottieCancellationBehavior, new LottieCancellationBehavior("OnIterationFinish", 1)};
        $VALUES = lottieCancellationBehaviorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lottieCancellationBehaviorArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LottieCancellationBehavior valueOf(String str) {
        return (LottieCancellationBehavior) Enum.valueOf(LottieCancellationBehavior.class, str);
    }

    public static LottieCancellationBehavior[] values() {
        return (LottieCancellationBehavior[]) $VALUES.clone();
    }
}
