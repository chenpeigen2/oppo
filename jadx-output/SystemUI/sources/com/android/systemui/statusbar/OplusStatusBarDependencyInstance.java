package com.android.systemui.statusbar;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusStatusBarDependencyInstance {
    public static final OplusStatusBarDependencyInstance INSTANCE = new OplusStatusBarDependencyInstance();
    private static final Lazy oplusStatusBarDependencyEx$delegate = LazyKt__LazyJVMKt.lazy(new OplusStatusBarDependencyInstance$$ExternalSyntheticLambda0());

    public final OplusStatusBarDependencyEx getOplusStatusBarDependencyEx() {
        return (OplusStatusBarDependencyEx) oplusStatusBarDependencyEx$delegate.getValue();
    }
}
