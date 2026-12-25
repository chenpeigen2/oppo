package com.android.systemui.animation;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface RemoteTransitionHelper {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Set<Integer> CLOSING_MODES = SetsKt__SetsKt.setOf((Object[]) new Integer[]{2, 4});
        private static final Set<Integer> OPENING_MODES = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 3});

        public final Set<Integer> getCLOSING_MODES() {
            return CLOSING_MODES;
        }

        public final Set<Integer> getOPENING_MODES() {
            return OPENING_MODES;
        }
    }

    boolean cleanUpAnimation(IBinder iBinder, SurfaceControl.Transaction transaction);

    boolean mergeAnimation(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder);

    default void onTransitionConsumed(IBinder iBinder) {
    }

    void setUpAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback);
}
