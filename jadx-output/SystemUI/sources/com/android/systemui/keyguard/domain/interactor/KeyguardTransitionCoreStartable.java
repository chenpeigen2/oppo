package com.android.systemui.keyguard.domain.interactor;

import android.util.Log;
import com.android.systemui.CoreStartable;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardTransitionCoreStartable implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardTransitionCoreStartable";
    private final KeyguardTransitionAuditLogger auditLogger;
    private final Set<TransitionInteractor> interactors;
    private final KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor;
    private final KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor;
    private final KeyguardStateCallbackInteractor keyguardStateCallbackInteractor;
    private final StatusBarDisableFlagsInteractor statusBarDisableFlagsInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public KeyguardTransitionCoreStartable(Set<TransitionInteractor> set, KeyguardTransitionAuditLogger keyguardTransitionAuditLogger, StatusBarDisableFlagsInteractor statusBarDisableFlagsInteractor, KeyguardStateCallbackInteractor keyguardStateCallbackInteractor, KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor, KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor) {
        this.interactors = set;
        this.auditLogger = keyguardTransitionAuditLogger;
        this.statusBarDisableFlagsInteractor = statusBarDisableFlagsInteractor;
        this.keyguardStateCallbackInteractor = keyguardStateCallbackInteractor;
        this.keyguardServiceShowLockscreenInteractor = keyguardServiceShowLockscreenInteractor;
        this.keyguardDismissTransitionInteractor = keyguardDismissTransitionInteractor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        for (TransitionInteractor transitionInteractor : this.interactors) {
            if (transitionInteractor instanceof FromPrimaryBouncerTransitionInteractor) {
                Log.d(TAG, "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromAodTransitionInteractor) {
                Log.d(TAG, "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromGoneTransitionInteractor) {
                Log.d(TAG, "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromLockscreenTransitionInteractor) {
                Log.d(TAG, "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromDreamingTransitionInteractor) {
                Log.d(TAG, "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromGlanceableHubTransitionInteractor) {
                Log.d(TAG, "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromOccludedTransitionInteractor) {
                Log.d(TAG, "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromDozingTransitionInteractor) {
                Log.d(TAG, "Started " + transitionInteractor);
            } else {
                if (!(transitionInteractor instanceof FromAlternateBouncerTransitionInteractor)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                Log.d(TAG, "Started " + transitionInteractor);
            }
            transitionInteractor.start();
        }
        this.auditLogger.start();
        this.keyguardDismissTransitionInteractor.start();
        this.statusBarDisableFlagsInteractor.getClass();
        this.keyguardStateCallbackInteractor.getClass();
        this.keyguardServiceShowLockscreenInteractor.start();
    }
}
