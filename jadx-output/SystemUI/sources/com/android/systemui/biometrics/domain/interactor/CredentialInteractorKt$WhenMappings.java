package com.android.systemui.biometrics.domain.interactor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class CredentialInteractorKt$WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[UserType.values().length];
        try {
            UserType userType = UserType.PRIMARY;
            iArr[0] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            UserType userType2 = UserType.PRIMARY;
            iArr[1] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            UserType userType3 = UserType.PRIMARY;
            iArr[2] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
