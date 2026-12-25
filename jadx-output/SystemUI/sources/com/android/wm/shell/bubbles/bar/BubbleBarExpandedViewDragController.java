package com.android.wm.shell.bubbles.bar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.DismissView;
import com.android.wm.shell.shared.bubbles.DragZoneFactory;
import com.android.wm.shell.shared.bubbles.DraggedObject;
import com.android.wm.shell.shared.bubbles.DropTargetManager;
import com.android.wm.shell.shared.bubbles.RelativeTouchListener;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@SuppressLint({"ClickableViewAccessibility"})
/* loaded from: classes7.dex */
public final class BubbleBarExpandedViewDragController {
    private final BubbleBarAnimationHelper animationHelper;
    private final BubblePositioner bubblePositioner;
    private final Context context;
    private final DismissView dismissView;
    private final DragListener dragListener;
    private DragZoneFactory dragZoneFactory;
    private final float draggedBubbleElevation;
    private final DropTargetManager dropTargetManager;
    private final BubbleBarExpandedView expandedView;
    private float expandedViewInitialTranslationX;
    private float expandedViewInitialTranslationY;
    private boolean isDragged;
    private boolean isStuckToDismiss;
    private final MagnetizedObject.MagneticTarget magnetizedDismissTarget;
    private final MagnetizedObject<BubbleBarExpandedView> magnetizedExpandedView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DragListener {
        void onReleased(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class HandleDragListener extends RelativeTouchListener {
        private boolean isMoving;

        public HandleDragListener() {
        }

        private final void finishDrag() {
            if (!BubbleBarExpandedViewDragController.this.isStuckToDismiss()) {
                BubbleBarExpandedViewDragController.this.dropTargetManager.onDragEnded();
                BubbleBarExpandedViewDragController.this.getDragListener().onReleased(false);
                BubbleBarExpandedViewDragController.this.animationHelper.animateToRestPosition();
                BubbleBarExpandedViewDragController.this.dismissView.hide();
            }
            this.isMoving = false;
            BubbleBarExpandedViewDragController.this.isDragged = false;
        }

        @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
        public void onCancel(View view, MotionEvent motionEvent, float f, float f2) {
            BubbleBarExpandedViewDragController.this.isStuckToDismiss = false;
            view.setTranslationZ(0.0f);
            finishDrag();
        }

        @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
        public boolean onDown(View view, MotionEvent motionEvent) {
            if (BubbleBarExpandedViewDragController.this.expandedView.isAnimating()) {
                return false;
            }
            BubbleBarExpandedViewDragController.this.expandedView.setZ(BubbleBarExpandedViewDragController.this.draggedBubbleElevation);
            DraggedObject.ExpandedView expandedView = new DraggedObject.ExpandedView(BubbleBarExpandedViewDragController.this.bubblePositioner.isBubbleBarOnLeft() ? BubbleBarLocation.LEFT : BubbleBarLocation.RIGHT);
            BubbleBarExpandedViewDragController.this.dropTargetManager.onDragStarted(expandedView, BubbleBarExpandedViewDragController.this.getDragZoneFactory().createSortedDragZones(expandedView));
            BubbleBarExpandedViewDragController.this.isDragged = true;
            BubbleBarExpandedViewDragController.this.magnetizedExpandedView.maybeConsumeMotionEvent(motionEvent);
            return true;
        }

        @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
        public void onMove(View view, MotionEvent motionEvent, float f, float f2, float f3, float f4) {
            if (!this.isMoving) {
                this.isMoving = true;
                BubbleBarExpandedViewDragController.this.animationHelper.animateStartDrag();
            }
            BubbleBarExpandedViewDragController.this.dropTargetManager.onDragUpdated((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            if (BubbleBarExpandedViewDragController.this.magnetizedExpandedView.maybeConsumeMotionEvent(motionEvent)) {
                return;
            }
            BubbleBarExpandedViewDragController.this.expandedView.setTranslationX(BubbleBarExpandedViewDragController.this.expandedViewInitialTranslationX + f3);
            BubbleBarExpandedViewDragController.this.expandedView.setTranslationY(BubbleBarExpandedViewDragController.this.expandedViewInitialTranslationY + f4);
            BubbleBarExpandedViewDragController.this.dismissView.show();
        }

        @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
        public void onUp(View view, MotionEvent motionEvent, float f, float f2, float f3, float f4, float f5, float f6) {
            if (BubbleBarExpandedViewDragController.this.magnetizedExpandedView.maybeConsumeMotionEvent(motionEvent)) {
                return;
            }
            view.setTranslationZ(0.0f);
            finishDrag();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class MagnetListener implements MagnetizedObject.MagnetListener {
        public MagnetListener() {
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onReleasedInTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject) {
            BubbleBarExpandedViewDragController.this.dropTargetManager.onDragEnded();
            BubbleBarExpandedViewDragController.this.getDragListener().onReleased(true);
            BubbleBarExpandedViewDragController.this.dismissView.hide();
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onStuckToTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject) {
            BubbleBarExpandedViewDragController.this.isStuckToDismiss = true;
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onUnstuckFromTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject, float f, float f2, boolean z) {
            BubbleBarExpandedViewDragController.this.isStuckToDismiss = false;
            BubbleBarExpandedViewDragController.this.animationHelper.animateUnstuckFromDismissView(magneticTarget);
        }
    }

    public BubbleBarExpandedViewDragController(Context context, BubbleBarExpandedView bubbleBarExpandedView, DismissView dismissView, BubbleBarAnimationHelper bubbleBarAnimationHelper, BubblePositioner bubblePositioner, DropTargetManager dropTargetManager, DragZoneFactory dragZoneFactory, DragListener dragListener) {
        this.context = context;
        this.expandedView = bubbleBarExpandedView;
        this.dismissView = dismissView;
        this.animationHelper = bubbleBarAnimationHelper;
        this.bubblePositioner = bubblePositioner;
        this.dropTargetManager = dropTargetManager;
        this.dragZoneFactory = dragZoneFactory;
        this.dragListener = dragListener;
        MagnetizedObject<BubbleBarExpandedView> magnetizedObjectMagnetizeView = MagnetizedObject.Companion.magnetizeView(bubbleBarExpandedView);
        this.magnetizedExpandedView = magnetizedObjectMagnetizeView;
        magnetizedObjectMagnetizeView.setMagnetListener(new MagnetListener());
        BubbleBarExpandedViewDragController$$ExternalSyntheticLambda0 bubbleBarExpandedViewDragController$$ExternalSyntheticLambda0 = new BubbleBarExpandedViewDragController$$ExternalSyntheticLambda0();
        bubbleBarExpandedViewDragController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        magnetizedObjectMagnetizeView.setAnimateStuckToTarget(bubbleBarExpandedViewDragController$$ExternalSyntheticLambda0);
        MagnetizedObject.MagneticTarget magneticTarget = new MagnetizedObject.MagneticTarget(dismissView.getCircle(), dismissView.getCircle().getWidth());
        this.magnetizedDismissTarget = magneticTarget;
        magnetizedObjectMagnetizeView.addTarget(magneticTarget);
        this.draggedBubbleElevation = context.getResources().getDimension(R.dimen.dragged_bubble_elevation);
        final HandleDragListener handleDragListener = new HandleDragListener();
        bubbleBarExpandedView.getHandleView().setOnTouchListener(new View.OnTouchListener() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarExpandedViewDragController.2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() == 0) {
                    BubbleBarExpandedViewDragController bubbleBarExpandedViewDragController = BubbleBarExpandedViewDragController.this;
                    bubbleBarExpandedViewDragController.expandedViewInitialTranslationX = bubbleBarExpandedViewDragController.expandedView.getTranslationX();
                    BubbleBarExpandedViewDragController bubbleBarExpandedViewDragController2 = BubbleBarExpandedViewDragController.this;
                    bubbleBarExpandedViewDragController2.expandedViewInitialTranslationY = bubbleBarExpandedViewDragController2.expandedView.getTranslationY();
                }
                HandleDragListener handleDragListener2 = handleDragListener;
                view.getClass();
                return handleDragListener2.onTouch(view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(BubbleBarExpandedViewDragController bubbleBarExpandedViewDragController, MagnetizedObject.MagneticTarget magneticTarget, float f, float f2, boolean z, final Function0 function0) {
        bubbleBarExpandedViewDragController.animationHelper.animateIntoTarget(magneticTarget, function0 != null ? new Runnable() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarExpandedViewDragController$sam$java_lang_Runnable$0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                function0.invoke();
            }
        } : null);
        return Unit.INSTANCE;
    }

    public final Context getContext() {
        return this.context;
    }

    public final DragListener getDragListener() {
        return this.dragListener;
    }

    public final DragZoneFactory getDragZoneFactory() {
        return this.dragZoneFactory;
    }

    public final boolean isDragged() {
        return this.isDragged;
    }

    public final boolean isStuckToDismiss() {
        return this.isStuckToDismiss;
    }

    public final void setDragZoneFactory(DragZoneFactory dragZoneFactory) {
        this.dragZoneFactory = dragZoneFactory;
    }
}
