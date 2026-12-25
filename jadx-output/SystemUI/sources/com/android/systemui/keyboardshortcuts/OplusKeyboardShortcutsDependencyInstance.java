package com.android.systemui.keyboardshortcuts;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyboardShortcutsDependencyInstance {
    public static final OplusKeyboardShortcutsDependencyInstance INSTANCE = new OplusKeyboardShortcutsDependencyInstance();
    private static final Lazy oplusKeyboardShortcutsInstance$delegate = LazyKt__LazyJVMKt.lazy(new OplusKeyboardShortcutsDependencyInstance$$ExternalSyntheticLambda0());

    public final OplusKeyboardShortcutsDependencyEx getOplusKeyboardShortcutsInstance() {
        return (OplusKeyboardShortcutsDependencyEx) oplusKeyboardShortcutsInstance$delegate.getValue();
    }
}
