package com.android.keyguard.logging;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.CoreStartable;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardLoggerStartable implements CoreStartable {
    private final AuthenticationInteractor authenticationInteractor;
    private final SceneInteractor sceneInteractor;
    private final CoroutineScope scope;
    private final SessionTracker sessionTracker;
    private final UiEventLogger uiEventLogger;

    public KeyguardLoggerStartable(CoroutineScope coroutineScope, SceneInteractor sceneInteractor, UiEventLogger uiEventLogger, SessionTracker sessionTracker, AuthenticationInteractor authenticationInteractor) {
        this.scope = coroutineScope;
        this.sceneInteractor = sceneInteractor;
        this.uiEventLogger = uiEventLogger;
        this.sessionTracker = sessionTracker;
        this.authenticationInteractor = authenticationInteractor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
