package com.android.systemui.accessibility.keygesture.domain;

import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.internal.accessibility.util.TtsPrompt;
import com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository;
import com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl;
import com.android.systemui.broadcast.BroadcastDispatcher;
import java.lang.invoke.VarHandle;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyGestureDialogInteractor {
    public static final Companion Companion = new Companion();
    public static final String DISMISS_DIALOG_ACTION = "com.android.systemui.action.DISMISS_KEY_GESTURE_CONFIRM_DIALOG";
    public static final String LAUNCH_DIALOG_ACTION = "com.android.systemui.action.LAUNCH_KEY_GESTURE_CONFIRM_DIALOG";
    private final CoroutineDispatcher backgroundDispatcher;
    private final BroadcastDispatcher broadcastDispatcher;
    private final Flow keyGestureConfirmDialogRequest;
    private final AccessibilityShortcutsRepository repository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getLAUNCH_DIALOG_ACTION$annotations() {
        }
    }

    public KeyGestureDialogInteractor(AccessibilityShortcutsRepository accessibilityShortcutsRepository, BroadcastDispatcher broadcastDispatcher, CoroutineDispatcher coroutineDispatcher) {
        this.repository = accessibilityShortcutsRepository;
        this.broadcastDispatcher = broadcastDispatcher;
        this.backgroundDispatcher = coroutineDispatcher;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(LAUNCH_DIALOG_ACTION);
        intentFilter.addAction(DISMISS_DIALOG_ACTION);
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, UserHandle.SYSTEM, 4, new KeyGestureDialogInteractor$$ExternalSyntheticLambda0(), 8);
        KeyGestureDialogInteractor$special$$inlined$map$1 keyGestureDialogInteractor$special$$inlined$map$1 = new KeyGestureDialogInteractor$special$$inlined$map$1();
        keyGestureDialogInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowBroadcastFlow$default;
        keyGestureDialogInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyGestureConfirmDialogRequest = keyGestureDialogInteractor$special$$inlined$map$1;
    }

    public final TtsPrompt createTtsPromptForText(CharSequence charSequence) {
        return this.repository.createTtsPromptForText(charSequence);
    }

    public final void enableMagnificationAndZoomIn(int i) {
        if (i != -1) {
            ((AccessibilityShortcutsRepositoryImpl) this.repository).enableMagnificationAndZoomIn(i);
        }
    }

    public final void enableShortcutsForTargets(boolean z, String str) {
        this.repository.enableShortcutsForTargets(z, 64, SetsKt__SetsJVMKt.setOf(str));
    }

    public final Flow getKeyGestureConfirmDialogRequest() {
        return this.keyGestureConfirmDialogRequest;
    }
}
