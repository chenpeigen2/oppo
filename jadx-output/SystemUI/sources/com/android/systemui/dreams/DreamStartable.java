package com.android.systemui.dreams;

import android.app.DreamManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import dagger.Lazy;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamStartable implements CoreStartable {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "DreamStartable";
    private final CoroutineScope applicationScope;
    private final AuthenticationInteractor authenticationInteractor;
    private final DreamManager dreamManager;
    private final KeyguardInteractor keyguardInteractor;
    private final LogBuffer logBuffer;
    private final Logger logger;
    private final SceneBackInteractor sceneBackInteractor;
    private final Lazy sceneFamilyResolvers;
    private final SceneInteractor sceneInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DreamStartable(CoroutineScope coroutineScope, SceneInteractor sceneInteractor, SceneBackInteractor sceneBackInteractor, DreamManager dreamManager, KeyguardInteractor keyguardInteractor, AuthenticationInteractor authenticationInteractor, LogBuffer logBuffer, Lazy lazy) {
        this.applicationScope = coroutineScope;
        this.sceneInteractor = sceneInteractor;
        this.sceneBackInteractor = sceneBackInteractor;
        this.dreamManager = dreamManager;
        this.keyguardInteractor = keyguardInteractor;
        this.authenticationInteractor = authenticationInteractor;
        this.logBuffer = logBuffer;
        this.sceneFamilyResolvers = lazy;
        this.logger = new Logger(logBuffer, TAG);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
