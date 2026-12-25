package com.android.wm.shell.compatui.letterbox;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleController;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEvent;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DelegateLetterboxTransitionObserver implements Transitions.TransitionObserver {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DelegateLetterboxTransitionObserver";
    private final LetterboxLifecycleController letterboxLifecycleController;
    private final LetterboxLifecycleEventFactory letterboxLifecycleEventFactory;
    private final Transitions transitions;

    public DelegateLetterboxTransitionObserver(ShellInit shellInit, Transitions transitions, LetterboxLifecycleController letterboxLifecycleController, LetterboxLifecycleEventFactory letterboxLifecycleEventFactory) {
        this.transitions = transitions;
        this.letterboxLifecycleController = letterboxLifecycleController;
        this.letterboxLifecycleEventFactory = letterboxLifecycleEventFactory;
        logV("Initializing LetterboxTransitionObserver");
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.compatui.letterbox.DelegateLetterboxTransitionObserver.1
            @Override // java.lang.Runnable
            public final void run() {
                DelegateLetterboxTransitionObserver.this.transitions.registerObserver(DelegateLetterboxTransitionObserver.this);
            }
        }, this);
    }

    private final void logV(String str) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(TAG, IssueRecordingState.TAG_TITLE_DELIMITER, str), new Object[0]);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        LetterboxLifecycleEvent letterboxLifecycleEventCreateLifecycleEvent;
        if (transitionInfo.getType() == 1023) {
            return;
        }
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            LetterboxLifecycleEventFactory letterboxLifecycleEventFactory = this.letterboxLifecycleEventFactory;
            change.getClass();
            if (letterboxLifecycleEventFactory.canHandle(change) && (letterboxLifecycleEventCreateLifecycleEvent = this.letterboxLifecycleEventFactory.createLifecycleEvent(change)) != null) {
                this.letterboxLifecycleController.onLetterboxLifecycleEvent(letterboxLifecycleEventCreateLifecycleEvent, transaction, transaction2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static /* synthetic */ void getTAG$annotations() {
        }

        private Companion() {
        }
    }
}
