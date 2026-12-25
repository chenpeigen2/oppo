package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlayOverlappingView;
import com.android.systemui.keyguard.OplusRepeatWhenAttachedUnlockEx;
import com.android.systemui.keyguard.ui.viewmodel.AccessibilityActionsViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AccessibilityActionsViewBinder {
    public static final AccessibilityActionsViewBinder INSTANCE = new AccessibilityActionsViewBinder();
    private static final Lazy repeatWhenAttachedUnlockEx$delegate = LazyKt__LazyJVMKt.lazy(new AccessibilityActionsViewBinder$$ExternalSyntheticLambda0());

    private final OplusRepeatWhenAttachedUnlockEx getRepeatWhenAttachedUnlockEx() {
        return (OplusRepeatWhenAttachedUnlockEx) repeatWhenAttachedUnlockEx$delegate.getValue();
    }

    public final DisposableHandle bind(UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView, AccessibilityActionsViewModel accessibilityActionsViewModel) {
        return getRepeatWhenAttachedUnlockEx().repeatWhenAttachedUnlock(udfpsAccessibilityOverlayOverlappingView, false, EmptyCoroutineContext.INSTANCE, new AccessibilityActionsViewBinder$bind$disposableHandle$1(udfpsAccessibilityOverlayOverlappingView, accessibilityActionsViewModel, null));
    }
}
