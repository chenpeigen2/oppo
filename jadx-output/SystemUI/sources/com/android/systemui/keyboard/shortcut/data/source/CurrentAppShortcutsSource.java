package com.android.systemui.keyboard.shortcut.data.source;

import android.view.WindowManager;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CurrentAppShortcutsSource implements KeyboardShortcutGroupsSource {
    private final WindowManager windowManager;

    public CurrentAppShortcutsSource(WindowManager windowManager) {
        this.windowManager = windowManager;
    }

    @Override // com.android.systemui.keyboard.shortcut.data.source.KeyboardShortcutGroupsSource
    public Object shortcutGroups(int i, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CurrentAppShortcutsSource$shortcutGroups$2$shortcutsReceiver$1 currentAppShortcutsSource$shortcutGroups$2$shortcutsReceiver$1 = new CurrentAppShortcutsSource$shortcutGroups$2$shortcutsReceiver$1();
        currentAppShortcutsSource$shortcutGroups$2$shortcutsReceiver$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        this.windowManager.requestAppKeyboardShortcuts(currentAppShortcutsSource$shortcutGroups$2$shortcutsReceiver$1, i);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
