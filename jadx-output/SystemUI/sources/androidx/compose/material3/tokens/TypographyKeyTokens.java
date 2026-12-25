package androidx.compose.material3.tokens;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TypographyKeyTokens {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TypographyKeyTokens[] $VALUES;
    public static final TypographyKeyTokens BodyLarge;
    public static final TypographyKeyTokens BodyMedium;
    public static final TypographyKeyTokens BodySmall;
    public static final TypographyKeyTokens DisplaySmall;
    public static final TypographyKeyTokens HeadlineMedium;
    public static final TypographyKeyTokens HeadlineSmall;
    public static final TypographyKeyTokens LabelLarge;
    public static final TypographyKeyTokens LabelMedium;
    public static final TypographyKeyTokens LabelSmall;
    public static final TypographyKeyTokens TitleLarge;
    public static final TypographyKeyTokens TitleMedium;
    public static final TypographyKeyTokens TitleSmall;

    static {
        TypographyKeyTokens typographyKeyTokens = new TypographyKeyTokens("BodyLarge", 0);
        BodyLarge = typographyKeyTokens;
        TypographyKeyTokens typographyKeyTokens2 = new TypographyKeyTokens("BodyMedium", 1);
        BodyMedium = typographyKeyTokens2;
        TypographyKeyTokens typographyKeyTokens3 = new TypographyKeyTokens("BodySmall", 2);
        BodySmall = typographyKeyTokens3;
        TypographyKeyTokens typographyKeyTokens4 = new TypographyKeyTokens("DisplayLarge", 3);
        TypographyKeyTokens typographyKeyTokens5 = new TypographyKeyTokens("DisplayMedium", 4);
        TypographyKeyTokens typographyKeyTokens6 = new TypographyKeyTokens("DisplaySmall", 5);
        DisplaySmall = typographyKeyTokens6;
        TypographyKeyTokens typographyKeyTokens7 = new TypographyKeyTokens("HeadlineLarge", 6);
        TypographyKeyTokens typographyKeyTokens8 = new TypographyKeyTokens("HeadlineMedium", 7);
        HeadlineMedium = typographyKeyTokens8;
        TypographyKeyTokens typographyKeyTokens9 = new TypographyKeyTokens("HeadlineSmall", 8);
        HeadlineSmall = typographyKeyTokens9;
        TypographyKeyTokens typographyKeyTokens10 = new TypographyKeyTokens("LabelLarge", 9);
        LabelLarge = typographyKeyTokens10;
        TypographyKeyTokens typographyKeyTokens11 = new TypographyKeyTokens("LabelMedium", 10);
        LabelMedium = typographyKeyTokens11;
        TypographyKeyTokens typographyKeyTokens12 = new TypographyKeyTokens("LabelSmall", 11);
        LabelSmall = typographyKeyTokens12;
        TypographyKeyTokens typographyKeyTokens13 = new TypographyKeyTokens("TitleLarge", 12);
        TitleLarge = typographyKeyTokens13;
        TypographyKeyTokens typographyKeyTokens14 = new TypographyKeyTokens("TitleMedium", 13);
        TitleMedium = typographyKeyTokens14;
        TypographyKeyTokens typographyKeyTokens15 = new TypographyKeyTokens("TitleSmall", 14);
        TitleSmall = typographyKeyTokens15;
        TypographyKeyTokens[] typographyKeyTokensArr = {typographyKeyTokens, typographyKeyTokens2, typographyKeyTokens3, typographyKeyTokens4, typographyKeyTokens5, typographyKeyTokens6, typographyKeyTokens7, typographyKeyTokens8, typographyKeyTokens9, typographyKeyTokens10, typographyKeyTokens11, typographyKeyTokens12, typographyKeyTokens13, typographyKeyTokens14, typographyKeyTokens15, new TypographyKeyTokens("BodyLargeEmphasized", 15), new TypographyKeyTokens("BodyMediumEmphasized", 16), new TypographyKeyTokens("BodySmallEmphasized", 17), new TypographyKeyTokens("DisplayLargeEmphasized", 18), new TypographyKeyTokens("DisplayMediumEmphasized", 19), new TypographyKeyTokens("DisplaySmallEmphasized", 20), new TypographyKeyTokens("HeadlineLargeEmphasized", 21), new TypographyKeyTokens("HeadlineMediumEmphasized", 22), new TypographyKeyTokens("HeadlineSmallEmphasized", 23), new TypographyKeyTokens("LabelLargeEmphasized", 24), new TypographyKeyTokens("LabelMediumEmphasized", 25), new TypographyKeyTokens("LabelSmallEmphasized", 26), new TypographyKeyTokens("TitleLargeEmphasized", 27), new TypographyKeyTokens("TitleMediumEmphasized", 28), new TypographyKeyTokens("TitleSmallEmphasized", 29)};
        $VALUES = typographyKeyTokensArr;
        $ENTRIES = EnumEntriesKt.enumEntries(typographyKeyTokensArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TypographyKeyTokens valueOf(String str) {
        return (TypographyKeyTokens) Enum.valueOf(TypographyKeyTokens.class, str);
    }

    public static TypographyKeyTokens[] values() {
        return (TypographyKeyTokens[]) $VALUES.clone();
    }
}
