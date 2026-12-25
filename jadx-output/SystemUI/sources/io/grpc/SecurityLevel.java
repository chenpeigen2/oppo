package io.grpc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SecurityLevel {
    public static final /* synthetic */ SecurityLevel[] $VALUES;
    public static final SecurityLevel NONE;

    static {
        SecurityLevel securityLevel = new SecurityLevel("NONE", 0);
        NONE = securityLevel;
        $VALUES = new SecurityLevel[]{securityLevel, new SecurityLevel("INTEGRITY", 1), new SecurityLevel("PRIVACY_AND_INTEGRITY", 2)};
    }

    public static SecurityLevel valueOf(String str) {
        return (SecurityLevel) Enum.valueOf(SecurityLevel.class, str);
    }

    public static SecurityLevel[] values() {
        return (SecurityLevel[]) $VALUES.clone();
    }
}
