package com.android.systemui.shade.display;

import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AllShadeDisplayPoliciesModule {
    public static final AllShadeDisplayPoliciesModule INSTANCE = new AllShadeDisplayPoliciesModule();

    public final Set<ShadeDisplayPolicy> provideShadeDisplayPolicies(StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy) {
        return SetsKt__SetsJVMKt.setOf(statusBarTouchShadeDisplayPolicy);
    }
}
