package com.android.systemui.keyboard.shortcut.data.source;

import android.view.WindowManager;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InputShortcutsSource$getImeShortcutGroup$2$shortcutsReceiver$1 implements WindowManager.KeyboardShortcutsReceiver {
    public /* synthetic */ CancellableContinuationImpl $continuation;

    public final void onKeyboardShortcutsReceived(List list) {
        CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(list));
    }
}
