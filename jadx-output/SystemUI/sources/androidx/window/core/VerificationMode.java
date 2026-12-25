package androidx.window.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VerificationMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VerificationMode[] $VALUES;
    public static final VerificationMode LOG;
    public static final VerificationMode QUIET;
    public static final VerificationMode STRICT;

    static {
        VerificationMode verificationMode = new VerificationMode("STRICT", 0);
        STRICT = verificationMode;
        VerificationMode verificationMode2 = new VerificationMode("LOG", 1);
        LOG = verificationMode2;
        VerificationMode verificationMode3 = new VerificationMode("QUIET", 2);
        QUIET = verificationMode3;
        VerificationMode[] verificationModeArr = {verificationMode, verificationMode2, verificationMode3};
        $VALUES = verificationModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(verificationModeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static VerificationMode valueOf(String str) {
        return (VerificationMode) Enum.valueOf(VerificationMode.class, str);
    }

    public static VerificationMode[] values() {
        return (VerificationMode[]) $VALUES.clone();
    }
}
