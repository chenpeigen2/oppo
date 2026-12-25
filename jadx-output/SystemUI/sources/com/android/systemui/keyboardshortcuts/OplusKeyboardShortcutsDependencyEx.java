package com.android.systemui.keyboardshortcuts;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusKeyboardShortcutsDependencyEx {
    private final Lazy keyboardShortcutsEx$delegate;
    private final Lazy keyboardShortcutsGuideEx$delegate;

    public OplusKeyboardShortcutsDependencyEx() {
        final int i = 0;
        this.keyboardShortcutsEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new KeyboardShortcutsEx();
                    default:
                        return new KeyboardShortcutsGuideEx();
                }
            }
        });
        final int i2 = 1;
        this.keyboardShortcutsGuideEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new KeyboardShortcutsEx();
                    default:
                        return new KeyboardShortcutsGuideEx();
                }
            }
        });
    }

    public KeyboardShortcutsEx getKeyboardShortcutsEx() {
        return (KeyboardShortcutsEx) this.keyboardShortcutsEx$delegate.getValue();
    }

    public KeyboardShortcutsGuideEx getKeyboardShortcutsGuideEx() {
        return (KeyboardShortcutsGuideEx) this.keyboardShortcutsGuideEx$delegate.getValue();
    }
}
