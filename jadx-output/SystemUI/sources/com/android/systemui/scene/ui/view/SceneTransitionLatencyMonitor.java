package com.android.systemui.scene.ui.view;

import android.os.Handler;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SceneTransitionLatencyMonitor {
    private final Handler handler;
    private final LatencyTracker latencyTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.ui.view.SceneTransitionLatencyMonitor$onTransitionStart$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ SceneTransitionLatencyMonitor this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.latencyTracker.onActionEnd(0);
        }
    }

    public SceneTransitionLatencyMonitor(LatencyTracker latencyTracker, Handler handler) {
        this.latencyTracker = latencyTracker;
        this.handler = handler;
    }

    public final void onTransitionStart(TransitionState.Transition transition) {
        ContentKey toContent = transition.getToContent();
        if (Intrinsics.areEqual(toContent, Scenes.Shade) || Intrinsics.areEqual(toContent, Scenes.QuickSettings) || Intrinsics.areEqual(toContent, Overlays.NotificationsShade) || Intrinsics.areEqual(toContent, Overlays.QuickSettingsShade)) {
            this.latencyTracker.onActionStart(0);
            Handler handler = this.handler;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.postAtFrontOfQueue(anonymousClass1);
        }
    }
}
