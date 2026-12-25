package com.oplus.flashback.animation;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.WindowManager;
import androidx.collection.ArraySet;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.flashback.manager.DisplayConfigurationManager;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.utils.FlashViewUtil;
import com.oplus.physicsengine.common.Debug;
import com.oplus.physicsengine.common.Vector;
import com.oplus.physicsengine.engine.AnimationListener;
import com.oplus.physicsengine.engine.AnimationUpdateListener;
import com.oplus.physicsengine.engine.AttachmentBehavior;
import com.oplus.physicsengine.engine.BaseBehavior;
import com.oplus.physicsengine.engine.DragBehavior;
import com.oplus.physicsengine.engine.PhysicalAnimator;
import com.oplus.physicsengine.engine.UIItem;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashPhysicalAnimator {
    public static final Companion Companion = new Companion();
    private final Context context;
    public final AttachmentBehavior mAttachmentBehavior;
    public final DragBehavior mDragBehavior;
    private PhysicalAnimator mPhysicalAnimator;
    private VelocityTracker mVelocityTracker;
    private final WindowManager mWindowManager;
    private final View view;
    private final Rect mViewPosition = new Rect();
    private final Rect mActiveRect = new Rect();
    private final Lazy mHorizontalArrowWidth$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.flashback.animation.FlashPhysicalAnimator$mHorizontalArrowWidth$2
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(DisplayConfigurationManager.getArrowWidth());
        }
    });
    public final UIItem mUIItem = new UIItem(null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public FlashPhysicalAnimator(Context context, View view) {
        this.context = context;
        this.view = view;
        this.mWindowManager = (WindowManager) context.getSystemService("window");
        this.mPhysicalAnimator = PhysicalAnimator.create(context);
        AttachmentBehavior attachmentBehavior = new AttachmentBehavior(new RectF(r7.left, r7.top, r7.right, r7.bottom));
        attachmentBehavior.setSpringProperty(5.5f, 1.1f);
        UIItem uIItem = this.mUIItem;
        attachmentBehavior.mTarget = uIItem == null ? null : uIItem;
        attachmentBehavior.verifyBodyProperty();
        this.mAttachmentBehavior = attachmentBehavior;
        DragBehavior dragBehavior = new DragBehavior();
        FlashPhysicalAnimator$$ExternalSyntheticLambda0 flashPhysicalAnimator$$ExternalSyntheticLambda0 = new FlashPhysicalAnimator$$ExternalSyntheticLambda0();
        flashPhysicalAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        dragBehavior.mStopAction = flashPhysicalAnimator$$ExternalSyntheticLambda0;
        dragBehavior.setSpringProperty(26.0f, 0.6f);
        UIItem uIItem2 = this.mUIItem;
        dragBehavior.mTarget = uIItem2 == null ? null : uIItem2;
        dragBehavior.verifyBodyProperty();
        this.mDragBehavior = dragBehavior;
        PhysicalAnimator physicalAnimator = this.mPhysicalAnimator;
        if (physicalAnimator != null) {
            physicalAnimator.addBehavior(dragBehavior);
        }
        PhysicalAnimator physicalAnimator2 = this.mPhysicalAnimator;
        if (physicalAnimator2 != null) {
            AttachmentBehavior attachmentBehavior2 = this.mAttachmentBehavior;
            physicalAnimator2.addBehavior(attachmentBehavior2 != null ? attachmentBehavior2 : null);
        }
    }

    private final int getMHorizontalArrowWidth() {
        return ((Number) this.mHorizontalArrowWidth$delegate.getValue()).intValue();
    }

    public final void dump(PrintWriter printWriter) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("PhysicsWorld:", " view pos    =", printWriter);
        sbM.append(this.mViewPosition.left);
        sbM.append(", ");
        sbM.append(this.mViewPosition.top);
        sbM.append(", ");
        sbM.append(this.mViewPosition.right);
        sbM.append(", ");
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(sbM, this.mViewPosition.bottom, printWriter, " active rec  =");
        sbM2.append(this.mActiveRect.left);
        sbM2.append(", ");
        sbM2.append(this.mActiveRect.top);
        sbM2.append(", ");
        sbM2.append(this.mActiveRect.right);
        sbM2.append(", ");
        OplusLockIconView$$ExternalSyntheticOutline0.m(sbM2, this.mActiveRect.bottom, printWriter);
    }

    public final Context getContext() {
        return this.context;
    }

    public final View getView() {
        return this.view;
    }

    public final void offsetViewPosition(int i, int i2) {
        this.mViewPosition.offsetTo(i, i2);
    }

    public final void onOrientationChanged(int i, int i2, int i3, int i4) {
        AttachmentBehavior attachmentBehavior = this.mAttachmentBehavior;
        if (attachmentBehavior == null) {
            attachmentBehavior = null;
        }
        attachmentBehavior.stopBehavior();
        this.mViewPosition.set(i, i2, i3, i4);
    }

    public final void processMotionEvent(MotionEvent motionEvent) {
        Unit unit;
        Unit unit2;
        int action = motionEvent.getAction();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int i = action & 255;
        DragBehavior dragBehavior = this.mDragBehavior;
        if (i == 0) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                this.mVelocityTracker = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.mVelocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (dragBehavior == null) {
                dragBehavior = null;
            }
            dragBehavior.beginDrag(rawX, rawY, this.view.getX(), this.view.getY());
            return;
        }
        if (i != 1) {
            if (i == 2) {
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                VelocityTracker velocityTracker3 = this.mVelocityTracker;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
                if (dragBehavior == null) {
                    dragBehavior = null;
                }
                dragBehavior.dragTo(rawX, rawY);
                return;
            }
            if (i != 3) {
                return;
            }
        }
        VelocityTracker velocityTracker4 = this.mVelocityTracker;
        if (velocityTracker4 != null) {
            velocityTracker4.computeCurrentVelocity(1000, 1000.0f);
            (dragBehavior == null ? null : dragBehavior).endDrag(velocityTracker4.getXVelocity(), velocityTracker4.getYVelocity());
            velocityTracker4.recycle();
            this.mVelocityTracker = null;
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
        }
        if (unit2 == null) {
            if (dragBehavior == null) {
                dragBehavior = null;
            }
            dragBehavior.endDrag(0.0f, 0.0f);
        }
    }

    public final void registerAnimationListener(AnimationListener animationListener) {
        PhysicalAnimator physicalAnimator = this.mPhysicalAnimator;
        if (physicalAnimator != null) {
            DragBehavior dragBehavior = this.mDragBehavior;
            if (dragBehavior == null) {
                dragBehavior = null;
            }
            AttachmentBehavior attachmentBehavior = this.mAttachmentBehavior;
            physicalAnimator.addAnimationListener(animationListener, dragBehavior, attachmentBehavior != null ? attachmentBehavior : null);
        }
    }

    public final void registerAnimationUpdateListener(AnimationUpdateListener animationUpdateListener) {
        PhysicalAnimator physicalAnimator = this.mPhysicalAnimator;
        if (physicalAnimator != null) {
            DragBehavior dragBehavior = this.mDragBehavior;
            if (dragBehavior == null) {
                dragBehavior = null;
            }
            AttachmentBehavior attachmentBehavior = this.mAttachmentBehavior;
            physicalAnimator.addAnimationUpdateListener(animationUpdateListener, dragBehavior, attachmentBehavior != null ? attachmentBehavior : null);
        }
    }

    public final void releasePhysicalAnimator() {
        PhysicalAnimator physicalAnimator = this.mPhysicalAnimator;
        if (physicalAnimator != null) {
            physicalAnimator.cancel("release");
            ArraySet arraySet = physicalAnimator.mAllBehaviors;
            int i = 0;
            for (int i2 = 0; i2 < arraySet.getSize(); i2++) {
                BaseBehavior baseBehavior = (BaseBehavior) arraySet.getArray$collection()[i2];
                if (baseBehavior != null) {
                    physicalAnimator.destroyBody(baseBehavior.mPropertyBody);
                }
            }
            HashMap map = physicalAnimator.mAnimationListeners;
            if (map != null) {
                map.clear();
            }
            HashMap map2 = physicalAnimator.mUpdateListeners;
            if (map2 != null) {
                map2.clear();
            }
            while (i < arraySet.getSize()) {
                BaseBehavior baseBehavior2 = (BaseBehavior) arraySet.getArray$collection()[i];
                if (baseBehavior2 != null && physicalAnimator.removeBehavior(baseBehavior2)) {
                    i--;
                }
                i++;
            }
            arraySet.clear();
            if (Debug.sDebug) {
                Debug.logD("release : " + physicalAnimator);
            }
        }
    }

    public final void setViewPosition(int i, int i2, int i3, int i4) {
        this.mViewPosition.set(i, i2, i3, i4);
    }

    public final void updateUIItem(View view) {
        if (DisplayConfigurationManager.isPortrait()) {
            this.mActiveRect.set((FlashViewUtil.dipToPixel(12, this.context) + this.mWindowManager.getMaximumWindowMetrics().getBounds().left) - getMHorizontalArrowWidth(), FlashViewUtil.dipToPixel(35, this.context) + this.mWindowManager.getMaximumWindowMetrics().getBounds().top, (this.mWindowManager.getMaximumWindowMetrics().getBounds().right - FlashViewUtil.dipToPixel(8, this.context)) + getMHorizontalArrowWidth(), this.mWindowManager.getMaximumWindowMetrics().getBounds().bottom - FlashViewUtil.dipToPixel(68, this.context));
        } else if (DisplayConfigurationManager.isLandscape$3()) {
            boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
            boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
            boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(view.getContext());
            if ((zIsFoldDevice || zIsTabletDevice) && (!zIsFoldDevice || zIsFoldExpandMode)) {
                this.mActiveRect.set((FlashViewUtil.dipToPixel(12, this.context) + this.mWindowManager.getMaximumWindowMetrics().getBounds().left) - getMHorizontalArrowWidth(), FlashViewUtil.dipToPixel(35, this.context) + this.mWindowManager.getMaximumWindowMetrics().getBounds().top, (this.mWindowManager.getMaximumWindowMetrics().getBounds().right - FlashViewUtil.dipToPixel(8, this.context)) + getMHorizontalArrowWidth(), this.mWindowManager.getMaximumWindowMetrics().getBounds().bottom - FlashViewUtil.dipToPixel(68, this.context));
            } else {
                this.mActiveRect.set((FlashViewUtil.dipToPixel(12, this.context) + this.mWindowManager.getMaximumWindowMetrics().getBounds().left) - getMHorizontalArrowWidth(), FlashViewUtil.dipToPixel(33, this.context) + this.mWindowManager.getMaximumWindowMetrics().getBounds().top, (this.mWindowManager.getMaximumWindowMetrics().getBounds().right - FlashViewUtil.dipToPixel(12, this.context)) + getMHorizontalArrowWidth(), this.mWindowManager.getMaximumWindowMetrics().getBounds().bottom - FlashViewUtil.dipToPixel(50, this.context));
            }
        }
        UIItem uIItem = this.mUIItem;
        UIItem uIItem2 = uIItem == null ? null : uIItem;
        float measuredWidth = view.getMeasuredWidth();
        float measuredHeight = view.getMeasuredHeight();
        uIItem2.mWidth = measuredWidth;
        uIItem2.mHeight = measuredHeight;
        if (uIItem == null) {
            uIItem = null;
        }
        float x = view.getX();
        float y = view.getY();
        Vector vector = uIItem.mStartPosition;
        vector.mX = x;
        vector.mY = y;
        AttachmentBehavior attachmentBehavior = this.mAttachmentBehavior;
        AttachmentBehavior attachmentBehavior2 = attachmentBehavior == null ? null : attachmentBehavior;
        Rect rect = this.mActiveRect;
        attachmentBehavior2.setConstraintRect(new RectF(rect.left, rect.top, rect.right, rect.bottom));
        DragBehavior dragBehavior = this.mDragBehavior;
        if (dragBehavior == null) {
            dragBehavior = null;
        }
        dragBehavior.applySizeChanged(view.getMeasuredWidth(), view.getMeasuredHeight());
        (attachmentBehavior != null ? attachmentBehavior : null).applySizeChanged(view.getMeasuredWidth(), view.getMeasuredHeight());
    }
}
