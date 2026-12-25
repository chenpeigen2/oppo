package com.android.wm.shell.shared.bubbles;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import androidx.core.animation.ValueAnimator;
import com.android.wm.shell.shared.bubbles.DragZone;
import com.android.wm.shell.shared.bubbles.DraggedObject;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DropTargetManager {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long DROP_TARGET_ALPHA_IN_DURATION = 150;

    @Deprecated
    public static final long DROP_TARGET_ALPHA_OUT_DURATION = 100;

    @Deprecated
    public static final float DROP_TARGET_ELEVATION_DP = 2.0f;

    @Deprecated
    public static final long MORPH_ANIM_DURATION = 250;
    private final FrameLayout container;
    private final Context context;
    private final DragZoneChangedListener dragZoneChangedListener;
    private final DropTargetView dropTargetView;
    private final boolean isLayoutRtl;
    private Runnable onDropTargetsRemovedAction;
    private DropTargetView secondDropTargetView;
    private DragState state;
    private RectF morphRect = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    private final Map<View, ValueAnimator> viewAnimatorsMap = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class DragState {
        private DragZone currentDragZone;
        private final List<DragZone> dragZones;
        private final DraggedObject draggedObject;
        private final DragZone.Bubble initialDragZone;

        /* JADX WARN: Multi-variable type inference failed */
        public DragState(List<? extends DragZone> list, DraggedObject draggedObject) {
            DragZone.Bubble bubble;
            this.dragZones = list;
            this.draggedObject = draggedObject;
            BubbleBarLocation initialLocation = DropTargetManager.this.getInitialLocation(draggedObject);
            if (initialLocation == null) {
                bubble = null;
            } else if (initialLocation.isOnLeft(DropTargetManager.this.isLayoutRtl)) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof DragZone.Bubble.Left) {
                        arrayList.add(obj);
                    }
                }
                bubble = (DragZone.Bubble) CollectionsKt___CollectionsKt.first((List) arrayList);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof DragZone.Bubble.Right) {
                        arrayList2.add(obj2);
                    }
                }
                bubble = (DragZone.Bubble) CollectionsKt___CollectionsKt.first((List) arrayList2);
            }
            this.initialDragZone = bubble;
            this.currentDragZone = bubble;
        }

        public final DragZone getCurrentDragZone() {
            return this.currentDragZone;
        }

        public final List<DragZone> getDragZones() {
            return this.dragZones;
        }

        public final DraggedObject getDraggedObject() {
            return this.draggedObject;
        }

        public final DragZone.Bubble getInitialDragZone() {
            return this.initialDragZone;
        }

        public final DragZone getMatchingDragZone(int i, int i2) {
            Object next;
            Iterator<T> it = this.dragZones.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((DragZone) next).contains(i, i2)) {
                    break;
                }
            }
            return (DragZone) next;
        }

        public final void setCurrentDragZone(DragZone dragZone) {
            this.currentDragZone = dragZone;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DragZoneChangedListener {
        void onDragEnded(DragZone dragZone);

        void onDragZoneChanged(DraggedObject draggedObject, DragZone dragZone, DragZone dragZone2);

        void onInitialDragZoneSet(DragZone dragZone);
    }

    public DropTargetManager(Context context, FrameLayout frameLayout, DragZoneChangedListener dragZoneChangedListener) {
        this.context = context;
        this.container = frameLayout;
        this.dragZoneChangedListener = dragZoneChangedListener;
        this.dropTargetView = new DropTargetView(context);
        this.isLayoutRtl = frameLayout.isLayoutRtl();
    }

    private final void doOnEnd(Animator animator, final Function0 function0) {
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.shared.bubbles.DropTargetManager.doOnEnd.1
            @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                function0.invoke();
            }

            @Override // androidx.core.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2, boolean z) {
                onAnimationStart(animator2);
            }

            @Override // androidx.core.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2, boolean z) {
                onAnimationEnd(animator2);
            }
        });
    }

    public static /* synthetic */ void getDropTargetView$annotations() {
    }

    private final int getDropViewTag() {
        return hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BubbleBarLocation getInitialLocation(DraggedObject draggedObject) {
        if (draggedObject instanceof DraggedObject.Bubble) {
            return ((DraggedObject.Bubble) draggedObject).getInitialLocation();
        }
        if (draggedObject instanceof DraggedObject.BubbleBar) {
            return ((DraggedObject.BubbleBar) draggedObject).getInitialLocation();
        }
        if (draggedObject instanceof DraggedObject.ExpandedView) {
            return ((DraggedObject.ExpandedView) draggedObject).getInitialLocation();
        }
        if (draggedObject instanceof DraggedObject.LauncherIcon) {
            return null;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static /* synthetic */ void getSecondDropTargetView$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDragEnded$lambda$5(DropTargetManager dropTargetManager) {
        dropTargetManager.container.removeView(dropTargetManager.dropTargetView);
        dropTargetManager.onDropTargetRemoved();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDragEnded$lambda$6(DropTargetManager dropTargetManager) {
        dropTargetManager.container.removeView(dropTargetManager.secondDropTargetView);
        dropTargetManager.secondDropTargetView = null;
        dropTargetManager.onDropTargetRemoved();
        return Unit.INSTANCE;
    }

    private final void onDropTargetRemoved() {
        Runnable runnable = this.onDropTargetsRemovedAction;
        if (runnable == null) {
            return;
        }
        Iterable iterableUntil = RangesKt___RangesKt.until(0, this.container.getChildCount());
        if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
            Iterator it = iterableUntil.iterator();
            while (it.hasNext()) {
                View childAt = this.container.getChildAt(((IntIterator) it).nextInt());
                if ((childAt instanceof DropTargetView) && Intrinsics.areEqual(((DropTargetView) childAt).getTag(), Integer.valueOf(getDropViewTag()))) {
                    return;
                }
            }
        }
        this.onDropTargetsRemovedAction = null;
        runnable.run();
    }

    private final void setupDropTarget(View view) {
        if (view == null) {
            return;
        }
        if (view.getParent() != null) {
            this.container.removeView(view);
        }
        view.setTag(Integer.valueOf(getDropViewTag()));
        this.container.addView(view, 0);
        view.setAlpha(0.0f);
        view.setElevation(TypedValue.applyDimension(1, 2.0f, this.context.getResources().getDisplayMetrics()));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }

    private final void startFadeAnimation(final View view, float f, Function0 function0) {
        if (view == null) {
            return;
        }
        float alpha = view.getAlpha();
        ValueAnimator valueAnimator = this.viewAnimatorsMap.get(view);
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final ValueAnimator duration = ValueAnimator.ofFloat(alpha, f).setDuration(alpha < f ? 150L : 100L);
        duration.addUpdateListener(new Animator.AnimatorUpdateListener() { // from class: com.android.wm.shell.shared.bubbles.DropTargetManager.startFadeAnimation.1
            @Override // androidx.core.animation.Animator.AnimatorUpdateListener
            public final void onAnimationUpdate(Animator animator) {
                view.setAlpha(((Float) duration.getAnimatedValue()).floatValue());
            }
        });
        if (function0 != null) {
            doOnEnd(duration, function0);
        }
        this.viewAnimatorsMap.put(view, duration);
        duration.start();
    }

    public static /* synthetic */ void startFadeAnimation$default(DropTargetManager dropTargetManager, View view, float f, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        dropTargetManager.startFadeAnimation(view, f, function0);
    }

    private final void startMorphAnimation(final DragZone.DropTargetRect dropTargetRect) {
        ValueAnimator valueAnimator = this.viewAnimatorsMap.get(this.dropTargetView);
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final float alpha = this.dropTargetView.getAlpha();
        final RectF rect = this.dropTargetView.getRect();
        final Rect rect2 = dropTargetRect.getRect();
        final ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
        duration.addUpdateListener(new Animator.AnimatorUpdateListener() { // from class: com.android.wm.shell.shared.bubbles.DropTargetManager.startMorphAnimation.1
            @Override // androidx.core.animation.Animator.AnimatorUpdateListener
            public final void onAnimationUpdate(Animator animator) {
                float fFloatValue = ((Float) duration.getAnimatedValue()).floatValue();
                DropTargetView dropTargetView = this.getDropTargetView();
                float f = alpha;
                dropTargetView.setAlpha(((1.0f - f) * fFloatValue) + f);
                RectF rectF = this.morphRect;
                float f2 = rect.left;
                rectF.left = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect2.left, f2, fFloatValue, f2);
                RectF rectF2 = this.morphRect;
                float f3 = rect.top;
                rectF2.top = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect2.top, f3, fFloatValue, f3);
                RectF rectF3 = this.morphRect;
                float f4 = rect.right;
                rectF3.right = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect2.right, f4, fFloatValue, f4);
                RectF rectF4 = this.morphRect;
                float f5 = rect.bottom;
                rectF4.bottom = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect2.bottom, f5, fFloatValue, f5);
                this.getDropTargetView().update(this.morphRect, dropTargetRect.getCornerRadius());
            }
        });
        this.viewAnimatorsMap.put(this.dropTargetView, duration);
        duration.start();
    }

    private final void updateDropTarget() {
        DragState dragState = this.state;
        if (dragState == null) {
            return;
        }
        DragZone currentDragZone = dragState.getCurrentDragZone();
        if (currentDragZone == null) {
            startFadeAnimation$default(this, this.dropTargetView, 0.0f, null, 4, null);
            startFadeAnimation$default(this, this.secondDropTargetView, 0.0f, null, 4, null);
            return;
        }
        DragZone.DropTargetRect dropTarget = currentDragZone.getDropTarget();
        DropTargetView dropTargetView = this.dropTargetView;
        if (dropTarget == null) {
            startFadeAnimation$default(this, dropTargetView, 0.0f, null, 4, null);
        } else if (dropTargetView.getAlpha() == 0.0f) {
            this.dropTargetView.update(new RectF(dropTarget.getRect()), dropTarget.getCornerRadius());
            startFadeAnimation$default(this, this.dropTargetView, 1.0f, null, 4, null);
        } else {
            startMorphAnimation(dropTarget);
        }
        DragZone.DropTargetRect secondDropTarget = currentDragZone.getSecondDropTarget();
        DropTargetView dropTargetView2 = this.secondDropTargetView;
        if (secondDropTarget == null) {
            startFadeAnimation$default(this, dropTargetView2, 0.0f, null, 4, null);
        } else {
            if (dropTargetView2 == null) {
                return;
            }
            dropTargetView2.update(new RectF(secondDropTarget.getRect()), secondDropTarget.getCornerRadius());
            startFadeAnimation$default(this, dropTargetView2, 1.0f, null, 4, null);
        }
    }

    public final DropTargetView getDropTargetView() {
        return this.dropTargetView;
    }

    public final DropTargetView getSecondDropTargetView() {
        return this.secondDropTargetView;
    }

    public final void hideDropTargets() {
        int y;
        int y2;
        DragState dragState = this.state;
        List<DragZone> dragZones = dragState != null ? dragState.getDragZones() : null;
        List<DragZone> list = dragZones;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<DragZone> list2 = dragZones;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((DragZone) it.next()).getBounds());
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return;
        }
        DragZone.Bounds bounds = (DragZone.Bounds) it2.next();
        if (bounds instanceof DragZone.Bounds.RectZone) {
            y = ((DragZone.Bounds.RectZone) bounds).getRect().bottom;
        } else if (!(bounds instanceof DragZone.Bounds.CircleZone)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        } else {
            DragZone.Bounds.CircleZone circleZone = (DragZone.Bounds.CircleZone) bounds;
            y = circleZone.getY() - circleZone.getRadius();
        }
        while (it2.hasNext()) {
            DragZone.Bounds bounds2 = (DragZone.Bounds) it2.next();
            if (bounds2 instanceof DragZone.Bounds.RectZone) {
                y2 = ((DragZone.Bounds.RectZone) bounds2).getRect().bottom;
            } else if (!(bounds2 instanceof DragZone.Bounds.CircleZone)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            } else {
                DragZone.Bounds.CircleZone circleZone2 = (DragZone.Bounds.CircleZone) bounds2;
                y2 = circleZone2.getY() - circleZone2.getRadius();
            }
            if (y < y2) {
                y = y2;
            }
        }
        onDragUpdated(0, y + 1);
    }

    public final void onDragEnded() {
        DragState dragState = this.state;
        if (dragState == null) {
            return;
        }
        View view = this.dropTargetView;
        DropTargetManager$$ExternalSyntheticLambda0 dropTargetManager$$ExternalSyntheticLambda0 = new DropTargetManager$$ExternalSyntheticLambda0(0);
        dropTargetManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        startFadeAnimation(view, 0.0f, dropTargetManager$$ExternalSyntheticLambda0);
        View view2 = this.secondDropTargetView;
        DropTargetManager$$ExternalSyntheticLambda0 dropTargetManager$$ExternalSyntheticLambda02 = new DropTargetManager$$ExternalSyntheticLambda0(1);
        dropTargetManager$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        startFadeAnimation(view2, 0.0f, dropTargetManager$$ExternalSyntheticLambda02);
        this.dragZoneChangedListener.onDragEnded(dragState.getCurrentDragZone());
        this.state = null;
    }

    public final void onDragStarted(DraggedObject draggedObject, List<? extends DragZone> list) {
        DragState dragState = new DragState(list, draggedObject);
        this.dragZoneChangedListener.onInitialDragZoneSet(dragState.getInitialDragZone());
        this.state = dragState;
        Iterator<T> it = this.viewAnimatorsMap.values().iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).cancel();
        }
        setupDropTarget(this.dropTargetView);
        List<? extends DragZone> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((DragZone) it2.next()).getSecondDropTarget() != null) {
                    DropTargetView dropTargetView = this.secondDropTargetView;
                    if (dropTargetView == null) {
                        dropTargetView = new DropTargetView(this.context);
                    }
                    this.secondDropTargetView = dropTargetView;
                    setupDropTarget(dropTargetView);
                    return;
                }
            }
        }
        DropTargetView dropTargetView2 = this.secondDropTargetView;
        if (dropTargetView2 != null) {
            this.container.removeView(dropTargetView2);
        }
        this.secondDropTargetView = null;
    }

    public final DragZone onDragUpdated(int i, int i2) {
        DragState dragState = this.state;
        if (dragState == null) {
            return null;
        }
        DragZone currentDragZone = dragState.getCurrentDragZone();
        DragZone matchingDragZone = dragState.getMatchingDragZone(i, i2);
        dragState.setCurrentDragZone(matchingDragZone);
        if (!Intrinsics.areEqual(currentDragZone, matchingDragZone)) {
            this.dragZoneChangedListener.onDragZoneChanged(dragState.getDraggedObject(), currentDragZone, matchingDragZone);
            updateDropTarget();
        }
        return matchingDragZone;
    }

    public final void setSecondDropTargetView(DropTargetView dropTargetView) {
        this.secondDropTargetView = dropTargetView;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void onDropTargetRemoved(Runnable runnable) {
        this.onDropTargetsRemovedAction = runnable;
        onDropTargetRemoved();
    }
}
