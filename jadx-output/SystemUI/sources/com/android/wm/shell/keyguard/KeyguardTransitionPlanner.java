package com.android.wm.shell.keyguard;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.AnimationPlan;
import com.android.wm.shell.transition.ITransitionPlanner;
import com.android.wm.shell.transition.NoAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class KeyguardTransitionPlanner implements ITransitionPlanner {
    private static final String TAG = "KeyguardTransitionPlanner";
    public final WindowContainerToken mKeyguardProxy = WindowContainerToken.createProxy("KGProxy");
    private final ShellExecutor mMainExecutor;

    public KeyguardTransitionPlanner(@NonNull ShellExecutor shellExecutor) {
        this.mMainExecutor = shellExecutor;
    }

    @Override // com.android.wm.shell.transition.ITransitionPlanner
    @NonNull
    public String getDebugName() {
        return "Keyguard";
    }

    @Override // com.android.wm.shell.transition.ITransitionPlanner
    @Nullable
    public void plan(@NonNull AnimationPlan animationPlan, @NonNull TransitionInfo transitionInfo, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo2, @NonNull SurfaceControl.Transaction transaction) {
        if (KeyguardTransitionHandler.handles(transitionInfo2)) {
            TransitionInfo.Change change = new TransitionInfo.Change(this.mKeyguardProxy, new SurfaceControl.Builder().setName("KGProxy").build());
            transitionInfo2.addChange(change);
            animationPlan.setAnimation(change.getContainer(), new NoAnimation(this.mMainExecutor));
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, 610059865901183425L, 1L, Long.valueOf(transitionInfo2.getDebugId()));
            }
        }
    }
}
