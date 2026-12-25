package com.google.android.msdl.data.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FeedbackLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedbackLevel[] $VALUES;
    public static final FeedbackLevel DEFAULT;
    public static final FeedbackLevel EXPRESSIVE;
    public static final FeedbackLevel MINIMAL;
    public static final FeedbackLevel NO_FEEDBACK;

    static {
        FeedbackLevel feedbackLevel = new FeedbackLevel("NO_FEEDBACK", 0);
        NO_FEEDBACK = feedbackLevel;
        FeedbackLevel feedbackLevel2 = new FeedbackLevel("MINIMAL", 1);
        MINIMAL = feedbackLevel2;
        FeedbackLevel feedbackLevel3 = new FeedbackLevel("DEFAULT", 2);
        DEFAULT = feedbackLevel3;
        FeedbackLevel feedbackLevel4 = new FeedbackLevel("EXPRESSIVE", 3);
        EXPRESSIVE = feedbackLevel4;
        FeedbackLevel[] feedbackLevelArr = {feedbackLevel, feedbackLevel2, feedbackLevel3, feedbackLevel4};
        $VALUES = feedbackLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedbackLevelArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static FeedbackLevel valueOf(String str) {
        return (FeedbackLevel) Enum.valueOf(FeedbackLevel.class, str);
    }

    public static FeedbackLevel[] values() {
        return (FeedbackLevel[]) $VALUES.clone();
    }
}
