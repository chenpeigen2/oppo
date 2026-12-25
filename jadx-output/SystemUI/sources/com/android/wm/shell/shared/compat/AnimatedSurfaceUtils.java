package com.android.wm.shell.shared.compat;

import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import com.android.systemui.keyguard.KeyguardViewMediator$10$$ExternalSyntheticLambda5;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class AnimatedSurfaceUtils {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface AnimatedSurfaceMode {
    }

    private static AnimatedSurface createAnimatedSurface(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, @Nullable WindowAnimationState windowAnimationState, WindowAnimationState windowAnimationState2, int i, boolean z, @Nullable ActivityManager.RunningTaskInfo runningTaskInfo, int i2, Rect rect, Rect rect2, Rect rect3, Rect rect4, Point point, int i3, WindowConfiguration windowConfiguration, int i4, int i5, boolean z2, boolean z3, boolean z4, int i6) {
        AnimatedSurface animatedSurface = new AnimatedSurface();
        animatedSurface.leash = surfaceControl;
        animatedSurface.startLeash = surfaceControl2;
        animatedSurface.startState = windowAnimationState;
        animatedSurface.endState = windowAnimationState2;
        animatedSurface.backgroundColor = i;
        animatedSurface.isTranslucent = z;
        animatedSurface.taskInfo = runningTaskInfo;
        animatedSurface.mode = i2;
        animatedSurface.screenSpaceBounds = rect;
        animatedSurface.localBounds = rect2;
        animatedSurface.startBounds = rect3;
        animatedSurface.contentInsets = rect4;
        animatedSurface.position = point;
        animatedSurface.rotationChange = i3;
        animatedSurface.windowConfiguration = windowConfiguration;
        animatedSurface.taskId = i4;
        animatedSurface.windowType = i5;
        animatedSurface.willShowImeOnTarget = z2;
        animatedSurface.isNotInRecents = z3;
        animatedSurface.allowEnterPip = z4;
        animatedSurface.order = i6;
        return animatedSurface;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.android.wm.shell.shared.compat.AnimatedSurface from(android.window.TransitionInfo.Change r22, @android.annotation.Nullable android.window.WindowAnimationState r23, int r24) {
        /*
            android.window.WindowAnimationState r4 = new android.window.WindowAnimationState
            r4.<init>()
            android.graphics.RectF r0 = new android.graphics.RectF
            android.graphics.Rect r1 = r22.getEndAbsBounds()
            r0.<init>(r1)
            r4.bounds = r0
            int r0 = r22.getMode()
            r1 = 4
            r2 = 0
            r3 = 1
            if (r0 == r3) goto L25
            r5 = 2
            if (r0 == r5) goto L23
            r6 = 3
            if (r0 == r6) goto L25
            if (r0 == r1) goto L23
            r8 = r5
            goto L26
        L23:
            r8 = r2
            goto L26
        L25:
            r8 = r3
        L26:
            android.graphics.Rect r10 = new android.graphics.Rect
            android.graphics.Rect r0 = r22.getEndAbsBounds()
            r10.<init>(r0)
            android.graphics.Point r0 = r22.getEndRelOffset()
            int r0 = r0.x
            android.graphics.Point r5 = r22.getEndRelOffset()
            int r5 = r5.y
            r10.offsetTo(r0, r5)
            int r0 = r22.getEndRotation()
            int r5 = r22.getStartRotation()
            int r14 = r0 - r5
            android.app.ActivityManager$RunningTaskInfo r7 = r22.getTaskInfo()
            if (r7 == 0) goto L5d
            int r0 = r7.taskId
            android.content.res.Configuration r5 = r7.configuration
            android.app.WindowConfiguration r5 = r5.windowConfiguration
            boolean r6 = r7.isRunning
            r6 = r6 ^ r3
            r19 = r6
        L59:
            r16 = r0
            r15 = r5
            goto L66
        L5d:
            android.app.WindowConfiguration r5 = new android.app.WindowConfiguration
            r5.<init>()
            r0 = -1
            r19 = r3
            goto L59
        L66:
            int r0 = r22.getFlags()
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L71
            r18 = r3
            goto L73
        L71:
            r18 = r2
        L73:
            android.view.SurfaceControl r0 = r22.getLeash()
            int r5 = r22.getBackgroundColor()
            r3 = r22
            boolean r6 = r3.hasFlags(r1)
            android.graphics.Rect r9 = new android.graphics.Rect
            android.graphics.Rect r1 = r3.getEndAbsBounds()
            r9.<init>(r1)
            android.graphics.Rect r11 = new android.graphics.Rect
            android.graphics.Rect r1 = r3.getStartAbsBounds()
            r11.<init>(r1)
            android.graphics.Rect r12 = new android.graphics.Rect
            r12.<init>(r2, r2, r2, r2)
            r17 = -1
            boolean r20 = r3.isAllowEnterPip()
            r2 = 0
            r13 = 0
            r3 = r23
            r21 = r24
            r1 = r0
            com.android.wm.shell.shared.compat.AnimatedSurface r0 = createAnimatedSurface(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.shared.compat.AnimatedSurfaceUtils.from(android.window.TransitionInfo$Change, android.window.WindowAnimationState, int):com.android.wm.shell.shared.compat.AnimatedSurface");
    }

    public static boolean isClosing(AnimatedSurface animatedSurface) {
        return animatedSurface.mode == 0;
    }

    public static boolean isOpening(AnimatedSurface animatedSurface) {
        return animatedSurface.mode == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AnimatedSurface[] lambda$mapFromTargets$0(int i) {
        return new AnimatedSurface[i];
    }

    public static AnimatedSurface[] mapFromTargets(RemoteAnimationTarget[] remoteAnimationTargetArr) {
        return (AnimatedSurface[]) Arrays.stream(remoteAnimationTargetArr).map(new KeyguardViewMediator$10$$ExternalSyntheticLambda5()).toArray(new AnimatedSurfaceUtils$$ExternalSyntheticLambda0());
    }

    public static int mappedModeFromTarget(int i) {
        if (i != 0) {
            return i != 1 ? 2 : 0;
        }
        return 1;
    }

    public static AnimatedSurface from(RemoteAnimationTarget remoteAnimationTarget, @Nullable WindowAnimationState windowAnimationState) {
        WindowAnimationState windowAnimationState2 = new WindowAnimationState();
        windowAnimationState2.bounds = new RectF(remoteAnimationTarget.screenSpaceBounds);
        int i = remoteAnimationTarget.mode;
        return createAnimatedSurface(remoteAnimationTarget.leash, remoteAnimationTarget.startLeash, windowAnimationState, windowAnimationState2, remoteAnimationTarget.backgroundColor, remoteAnimationTarget.isTranslucent, remoteAnimationTarget.taskInfo, i != 0 ? i != 1 ? 2 : 0 : 1, remoteAnimationTarget.screenSpaceBounds, remoteAnimationTarget.localBounds, remoteAnimationTarget.startBounds, remoteAnimationTarget.contentInsets, remoteAnimationTarget.position, remoteAnimationTarget.rotationChange, remoteAnimationTarget.windowConfiguration, remoteAnimationTarget.taskId, remoteAnimationTarget.windowType, remoteAnimationTarget.willShowImeOnTarget, remoteAnimationTarget.isNotInRecents, remoteAnimationTarget.allowEnterPip, remoteAnimationTarget.prefixOrderIndex);
    }

    public static AnimatedSurface from(TransitionInfo.Change change, int i) {
        return from(change, null, i);
    }

    public static AnimatedSurface from(RemoteAnimationTarget remoteAnimationTarget) {
        return from(remoteAnimationTarget, (WindowAnimationState) null);
    }
}
