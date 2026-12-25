package com.android.wm.shell.back;

import android.content.Context;
import android.os.Handler;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.animation.Interpolator;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.util.Optional;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DefaultCrossActivityBackAnimation extends CrossActivityBackAnimation {
    public static final Companion Companion = new Companion(null);
    private static final long POST_COMMIT_DURATION = 450;
    private final boolean allowEnteringYShift;
    private final float enteringStartOffset;
    private final Interpolator postCommitInterpolator;

    public DefaultCrossActivityBackAnimation(Context context, BackAnimationBackground backAnimationBackground, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, Handler handler, Optional<BubbleController> optional, SurfaceControl.Transaction transaction) {
        super(context, backAnimationBackground, rootTaskDisplayAreaOrganizer, transaction, handler, optional);
        this.postCommitInterpolator = Interpolators.EMPHASIZED;
        this.enteringStartOffset = context.getResources().getDimension(R.dimen.cross_activity_back_entering_start_offset);
        this.allowEnteringYShift = true;
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public boolean getAllowEnteringYShift() {
        return this.allowEnteringYShift;
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public long getPostCommitAnimationDuration() {
        return POST_COMMIT_DURATION;
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public void onGestureCommitted(float f) {
        getStartClosingRect().set(getCurrentClosingRect());
        getStartEnteringRect().set(getCurrentEnteringRect());
        getTargetEnteringRect().set(getBackAnimRect());
        getTargetClosingRect().set(getBackAnimRect());
        getTargetClosingRect().offset(getCurrentClosingRect().left + this.enteringStartOffset, 0.0f);
        super.onGestureCommitted(f);
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public void onPostCommitProgress(float f) {
        super.onPostCommitProgress(f);
        if (getClosingTarget() == null || getEnteringTarget() == null) {
            return;
        }
        CrossBackAnimationExt backAnimationExt = getBackAnimationExt();
        RemoteAnimationTarget closingTarget = getClosingTarget();
        SurfaceControl surfaceControl = closingTarget != null ? closingTarget.leash : null;
        RemoteAnimationTarget enteringTarget = getEnteringTarget();
        backAnimationExt.onGestureCommitted(surfaceControl, enteringTarget != null ? enteringTarget.leash : null, f);
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public void preparePreCommitClosingRectMovement(int i) {
        getStartClosingRect().set(getBackAnimRect());
        getTargetClosingRect().set(getStartClosingRect());
        CrossActivityBackAnimationKt.scaleCentered$default(getTargetClosingRect(), 0.85f, 0.0f, 0.0f, 6, null);
        if (i != 1) {
            getTargetClosingRect().offset((getStartClosingRect().right - getTargetClosingRect().right) - getDisplayBoundsMargin(), 0.0f);
        }
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public void preparePreCommitEnteringRectMovement() {
        getStartEnteringRect().set(getStartClosingRect());
        CrossActivityBackAnimationKt.scaleCentered$default(getStartEnteringRect(), Math.min(0.95f, (getStartClosingRect().height() - (getCornerRadius() * 2.0f)) / getStartEnteringRect().height()), 0.0f, 0.0f, 6, null);
        getStartEnteringRect().offset(-Math.max(getStartEnteringRect().width() * 0.14999998f, this.enteringStartOffset), 0.0f);
        getTargetEnteringRect().set(getStartEnteringRect());
        CrossActivityBackAnimationKt.scaleCentered$default(getTargetEnteringRect(), 0.85f, 0.0f, 0.0f, 6, null);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DefaultCrossActivityBackAnimation(Context context, BackAnimationBackground backAnimationBackground, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, @ShellMainThread Handler handler, Optional<BubbleController> optional) {
        this(context, backAnimationBackground, rootTaskDisplayAreaOrganizer, handler, optional, new SurfaceControl.Transaction());
    }
}
