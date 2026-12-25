package com.android.systemui.keyguard.ui.binder;

import com.android.keyguard.ViewMediatorCallback;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardDismissBinder implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardDismiss";
    private final KeyguardDismissInteractor interactor;
    private final KeyguardLogger keyguardLogger;
    private final CoroutineScope scope;
    private final SelectedUserInteractor selectedUserInteractor;
    private final ViewMediatorCallback viewMediatorCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public KeyguardDismissBinder(KeyguardDismissInteractor keyguardDismissInteractor, SelectedUserInteractor selectedUserInteractor, ViewMediatorCallback viewMediatorCallback, CoroutineScope coroutineScope, KeyguardLogger keyguardLogger) {
        this.interactor = keyguardDismissInteractor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.viewMediatorCallback = viewMediatorCallback;
        this.scope = coroutineScope;
        this.keyguardLogger = keyguardLogger;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
