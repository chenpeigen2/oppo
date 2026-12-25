package com.android.wm.shell.windowdecor;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.VelocityTracker;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MoveToDesktopAnimator {
    public static final int ANIMATION_DURATION = 336;
    public static final Companion Companion = new Companion(null);
    public static final float DRAG_FREEFORM_SCALE = 0.4f;
    private boolean allowSurfaceChangesOnMove;
    private final Context context;
    private final float cornerRadius;
    private final ValueAnimator dragToDesktopAnimator;
    private final PointF mostRecentInput;
    private final PointF position;
    private final Rect startBounds;
    private final ActivityManager.RunningTaskInfo taskInfo;
    private final SurfaceControl taskSurface;
    private final Function0 transactionFactory;
    private final VelocityTracker velocityTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.MoveToDesktopAnimator$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0, SurfaceControl.Transaction.class, "<init>", "<init>()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SurfaceControl.Transaction invoke() {
            return new SurfaceControl.Transaction();
        }
    }

    public MoveToDesktopAnimator(Context context, Rect rect, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Function0 function0) {
        this.context = context;
        this.startBounds = rect;
        this.taskInfo = runningTaskInfo;
        this.taskSurface = surfaceControl;
        this.transactionFactory = function0;
        this.mostRecentInput = new PointF();
        this.velocityTracker = VelocityTracker.obtain();
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.4f).setDuration(336L);
        final SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.MoveToDesktopAnimator$dragToDesktopAnimator$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                MoveToDesktopAnimator moveToDesktopAnimator = this.this$0;
                moveToDesktopAnimator.setTaskPosition(moveToDesktopAnimator.mostRecentInput.x, this.this$0.mostRecentInput.y);
                transaction.setScale(this.this$0.taskSurface, this.this$0.getScale(), this.this$0.getScale()).setCornerRadius(this.this$0.taskSurface, this.this$0.getCornerRadius()).setScale(this.this$0.taskSurface, this.this$0.getScale(), this.this$0.getScale()).setFrameTimeline(Choreographer.getInstance().getVsyncId()).setPosition(this.this$0.taskSurface, this.this$0.getPosition().x, this.this$0.getPosition().y).apply();
            }
        });
        this.dragToDesktopAnimator = duration;
        this.position = new PointF(0.0f, 0.0f);
        this.cornerRadius = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_dragged_task_radius);
    }

    private final float getAnimatedTaskWidth() {
        return ((Float) this.dragToDesktopAnimator.getAnimatedValue()).floatValue() * this.startBounds.width();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTaskPosition(float f, float f2) {
        this.position.x = f - (getAnimatedTaskWidth() / 2.0f);
        this.position.y = f2;
    }

    public final void cancelAnimator() {
        this.velocityTracker.clear();
        this.dragToDesktopAnimator.cancel();
    }

    public final PointF computeCurrentVelocity() {
        this.velocityTracker.computeCurrentVelocity(1000);
        return new PointF(this.velocityTracker.getXVelocity(), this.velocityTracker.getYVelocity());
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final PointF getPosition() {
        return this.position;
    }

    public final float getScale() {
        return ((Float) this.dragToDesktopAnimator.getAnimatedValue()).floatValue();
    }

    public final int getTaskId() {
        return this.taskInfo.taskId;
    }

    public final void startAnimation() {
        this.allowSurfaceChangesOnMove = true;
        this.dragToDesktopAnimator.start();
    }

    public final void updatePosition(MotionEvent motionEvent) {
        this.mostRecentInput.set(motionEvent.getRawX(), motionEvent.getRawY());
        if (!this.allowSurfaceChangesOnMove || this.dragToDesktopAnimator.isRunning()) {
            return;
        }
        this.velocityTracker.addMovement(motionEvent);
        setTaskPosition(motionEvent.getRawX(), motionEvent.getRawY());
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) this.transactionFactory.invoke();
        SurfaceControl surfaceControl = this.taskSurface;
        PointF pointF = this.position;
        transaction.setPosition(surfaceControl, pointF.x, pointF.y);
        transaction.setFrameTimeline(Choreographer.getInstance().getVsyncId());
        transaction.apply();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public MoveToDesktopAnimator(Context context, Rect rect, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        this(context, rect, runningTaskInfo, surfaceControl, null, 16, null);
    }

    public /* synthetic */ MoveToDesktopAnimator(Context context, Rect rect, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, rect, runningTaskInfo, surfaceControl, (i & 16) != 0 ? AnonymousClass1.INSTANCE : function0);
    }
}
