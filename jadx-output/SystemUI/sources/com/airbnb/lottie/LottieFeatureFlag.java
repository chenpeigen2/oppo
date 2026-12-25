package com.airbnb.lottie;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LottieFeatureFlag {
    public static final /* synthetic */ LottieFeatureFlag[] $VALUES;
    public static final LottieFeatureFlag MergePathsApi19;
    public final int minRequiredSdkVersion = 19;

    static {
        LottieFeatureFlag lottieFeatureFlag = new LottieFeatureFlag();
        MergePathsApi19 = lottieFeatureFlag;
        $VALUES = new LottieFeatureFlag[]{lottieFeatureFlag};
    }

    public static LottieFeatureFlag valueOf(String str) {
        return (LottieFeatureFlag) Enum.valueOf(LottieFeatureFlag.class, str);
    }

    public static LottieFeatureFlag[] values() {
        return (LottieFeatureFlag[]) $VALUES.clone();
    }
}
