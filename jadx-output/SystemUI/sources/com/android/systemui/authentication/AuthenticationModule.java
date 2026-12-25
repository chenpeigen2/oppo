package com.android.systemui.authentication;

import com.android.keyguard.KeyguardSecurityModel;
import java.lang.invoke.VarHandle;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuthenticationModule {
    public static final AuthenticationModule INSTANCE = new AuthenticationModule();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.AuthenticationModule$getSecurityMode$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function {
        public /* synthetic */ KeyguardSecurityModel $model;

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return this.$model.getSecurityMode(((Integer) obj).intValue());
        }
    }

    public final Function<Integer, KeyguardSecurityModel.SecurityMode> getSecurityMode(KeyguardSecurityModel keyguardSecurityModel) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$model = keyguardSecurityModel;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
