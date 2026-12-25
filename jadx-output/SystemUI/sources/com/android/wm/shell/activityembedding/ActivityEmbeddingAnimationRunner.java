package com.android.wm.shell.activityembedding;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.ArraySet;
import android.util.Log;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.activityembedding.ActivityEmbeddingAnimationAdapter;
import com.android.wm.shell.common.ScreenshotUtils;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.TransitionAnimationHelper;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
class ActivityEmbeddingAnimationRunner {
    private static final String TAG = "ActivityEmbeddingAnimR";
    private Animator mActiveAnimator;

    @VisibleForTesting
    final ActivityEmbeddingAnimationSpec mAnimationSpec;
    private final ActivityEmbeddingController mController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    interface AnimationProvider {
        Animation get(TransitionInfo transitionInfo, TransitionInfo.Change change, Rect rect);
    }

    public ActivityEmbeddingAnimationRunner(Context context, ActivityEmbeddingController activityEmbeddingController) {
        this.mController = activityEmbeddingController;
        this.mAnimationSpec = new ActivityEmbeddingAnimationSpec(context);
        OplusActivityEmbeddingAnimationRunner.getInstance().init(context);
    }

    private void addBackgroundColorIfNeeded(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, List<ActivityEmbeddingAnimationAdapter> list) {
        for (ActivityEmbeddingAnimationAdapter activityEmbeddingAnimationAdapter : list) {
            int transitionBackgroundColorIfSet = TransitionAnimationHelper.getTransitionBackgroundColorIfSet(activityEmbeddingAnimationAdapter.mChange, activityEmbeddingAnimationAdapter.mAnimation, 0);
            if (transitionBackgroundColorIfSet != 0) {
                TransitionAnimationHelper.addBackgroundToTransition(transitionInfo.getRootLeash(), transitionBackgroundColorIfSet, transaction, transaction2);
                return;
            }
        }
    }

    @VisibleForTesting
    public static void calculateParentBounds(TransitionInfo.Change change, Rect rect) {
        Point endParentSize = change.getEndParentSize();
        if (endParentSize.equals(0, 0)) {
            return;
        }
        Point endRelOffset = change.getEndRelOffset();
        Point point = new Point(change.getEndAbsBounds().left, change.getEndAbsBounds().top);
        Point point2 = new Point(point.x - endRelOffset.x, point.y - endRelOffset.y);
        int i = point2.x;
        int i2 = point2.y;
        rect.set(i, i2, endParentSize.x + i, endParentSize.y + i2);
    }

    private List<ActivityEmbeddingAnimationAdapter> createAnimationAdapters(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        if (transitionInfo.getType() == 1017) {
            return new ArrayList();
        }
        boolean z = false;
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.hasFlags(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) && !OplusActivityEmbeddingAnimationRunner.getInstance().isSettingsTaskFragment(transitionInfo)) {
                return new ArrayList();
            }
            if (!z && change.getMode() == 6 && !change.getStartAbsBounds().equals(change.getEndAbsBounds())) {
                z = true;
            }
        }
        if (z) {
            return createChangeAnimationAdapters(transitionInfo, transaction);
        }
        List changes = transitionInfo.getChanges();
        for (int size = changes.size() - 1; size >= 0; size--) {
            if (((TransitionInfo.Change) changes.get(size)).getMode() == 6) {
                changes.remove(size);
            }
        }
        return TransitionUtil.isClosingType(transitionInfo.getType()) ? createCloseAnimationAdapters(transitionInfo, transaction) : createOpenAnimationAdapters(transitionInfo, transaction);
    }

    private List<ActivityEmbeddingAnimationAdapter> createChangeAnimationAdapters(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        Animation animationCreateChangeBoundsCloseAnimation;
        TransitionInfo.Change change;
        char c;
        Animation animationLoadCustomAnimation;
        if (shouldUseJumpCutForChangeTransition(transitionInfo)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        Rect rect = new Rect();
        Animation animation = null;
        Boolean boolValueOf = null;
        for (TransitionInfo.Change change2 : transitionInfo.getChanges()) {
            if (change2.getMode() == 6 && !change2.getStartAbsBounds().equals(change2.getEndAbsBounds())) {
                arraySet.add(change2);
                WindowContainerToken parent = change2.getParent();
                if (parent == null || (change = transitionInfo.getChange(parent)) == null || !TransitionUtil.isOpeningType(change.getMode())) {
                    change = change2;
                } else {
                    arraySet.add(change);
                }
                TransitionInfo.AnimationOptions animationOptions = change.getAnimationOptions();
                if (animationOptions != null && (animationLoadCustomAnimation = this.mAnimationSpec.loadCustomAnimation(animationOptions, 6)) != null) {
                    boolValueOf = Boolean.valueOf(animationLoadCustomAnimation.getShowBackdrop());
                }
                calculateParentBounds(change2, rect);
                OplusActivityEmbeddingAnimationRunner.getInstance().useUnionBoundsIfNeeded(change2, change, rect);
                Animation[] animationArrCreateChangeBoundsChangeAnimations = this.mAnimationSpec.createChangeBoundsChangeAnimations(change2, rect);
                for (Animation animation2 : animationArrCreateChangeBoundsChangeAnimations) {
                    if (shouldUseJumpCutForAnimation(animation2)) {
                        OplusActivityEmbeddingAnimationRunner.getInstance().cleanUpScreenshotLeash(arrayList);
                        return new ArrayList();
                    }
                }
                Animation animation3 = animationArrCreateChangeBoundsChangeAnimations[1];
                SurfaceControl orCreateScreenshot = getOrCreateScreenshot(change2, change, transaction);
                TransitionInfo.Root rootFor = TransitionUtil.getRootFor(change2, transitionInfo);
                if (orCreateScreenshot != null) {
                    c = 1;
                    arrayList.add(new ActivityEmbeddingAnimationAdapter.SnapshotAdapter(animationArrCreateChangeBoundsChangeAnimations[0], change2, orCreateScreenshot, rootFor));
                } else {
                    c = 1;
                    Log.e(TAG, "Failed to take screenshot for change=" + change2);
                }
                arrayList.add(new ActivityEmbeddingAnimationAdapter.BoundsChangeAdapter(animationArrCreateChangeBoundsChangeAnimations[c], change, rootFor));
                animation = animation3;
            }
        }
        if (rect.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m$1("There should be at least one changing window to play the change animation");
            return null;
        }
        boolean zBooleanValue = true;
        for (TransitionInfo.Change change3 : transitionInfo.getChanges()) {
            if (!arraySet.contains(change3)) {
                if ((change3.getParent() == null || !arraySet.contains(transitionInfo.getChange(change3.getParent()))) && change3.getMode() != 6) {
                    boolean zIsClosingType = TransitionUtil.isClosingType(change3.getMode());
                    ActivityEmbeddingAnimationSpec activityEmbeddingAnimationSpec = this.mAnimationSpec;
                    animationCreateChangeBoundsCloseAnimation = zIsClosingType ? activityEmbeddingAnimationSpec.createChangeBoundsCloseAnimation(change3, rect) : activityEmbeddingAnimationSpec.createChangeBoundsOpenAnimation(change3, rect);
                    zBooleanValue = false;
                } else {
                    animationCreateChangeBoundsCloseAnimation = ActivityEmbeddingAnimationSpec.createNoopAnimation(change3);
                }
                if (shouldUseJumpCutForAnimation(animationCreateChangeBoundsCloseAnimation)) {
                    OplusActivityEmbeddingAnimationRunner.getInstance().cleanUpScreenshotLeash(arrayList);
                    return new ArrayList();
                }
                arrayList.add(new ActivityEmbeddingAnimationAdapter(animationCreateChangeBoundsCloseAnimation, change3, TransitionUtil.getRootFor(change3, transitionInfo)));
            }
        }
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        }
        if (zBooleanValue && animation != null) {
            animation.setShowBackdrop(true);
        }
        return arrayList;
    }

    private List<ActivityEmbeddingAnimationAdapter> createCloseAnimationAdapters(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        ActivityEmbeddingAnimationSpec activityEmbeddingAnimationSpec = this.mAnimationSpec;
        Objects.requireNonNull(activityEmbeddingAnimationSpec);
        ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda2 activityEmbeddingAnimationRunner$$ExternalSyntheticLambda2 = new ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda2(1);
        activityEmbeddingAnimationRunner$$ExternalSyntheticLambda2.f$0 = activityEmbeddingAnimationSpec;
        VarHandle.storeStoreFence();
        return createOpenCloseAnimationAdapters(transitionInfo, false, activityEmbeddingAnimationRunner$$ExternalSyntheticLambda2, transaction);
    }

    private List<ActivityEmbeddingAnimationAdapter> createOpenAnimationAdapters(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        ActivityEmbeddingAnimationSpec activityEmbeddingAnimationSpec = this.mAnimationSpec;
        Objects.requireNonNull(activityEmbeddingAnimationSpec);
        ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda2 activityEmbeddingAnimationRunner$$ExternalSyntheticLambda2 = new ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda2(0);
        activityEmbeddingAnimationRunner$$ExternalSyntheticLambda2.f$0 = activityEmbeddingAnimationSpec;
        VarHandle.storeStoreFence();
        return createOpenCloseAnimationAdapters(transitionInfo, true, activityEmbeddingAnimationRunner$$ExternalSyntheticLambda2, transaction);
    }

    private ActivityEmbeddingAnimationAdapter createOpenCloseAnimationAdapter(TransitionInfo transitionInfo, TransitionInfo.Change change, Animation animation, Rect rect) {
        return new ActivityEmbeddingAnimationAdapter(animation, change, change.getLeash(), rect, TransitionUtil.getRootFor(change, transitionInfo));
    }

    private List<ActivityEmbeddingAnimationAdapter> createOpenCloseAnimationAdapters(TransitionInfo transitionInfo, boolean z, AnimationProvider animationProvider, SurfaceControl.Transaction transaction) {
        SurfaceControl orCreateScreenshot;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (TransitionUtil.isOpeningType(change.getMode())) {
                arrayList.add(change);
                rect.union(change.getEndAbsBounds());
            } else {
                arrayList2.add(change);
                rect2.union(change.getStartAbsBounds());
                rect2.union(change.getEndAbsBounds());
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 1000;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            TransitionInfo.Change change2 = (TransitionInfo.Change) obj;
            Animation animation = animationProvider.get(transitionInfo, change2, rect);
            if (shouldUseJumpCutForAnimation(animation)) {
                return new ArrayList();
            }
            ActivityEmbeddingAnimationAdapter activityEmbeddingAnimationAdapterCreateOpenCloseAnimationAdapter = createOpenCloseAnimationAdapter(transitionInfo, change2, animation, rect);
            if (z) {
                activityEmbeddingAnimationAdapterCreateOpenCloseAnimationAdapter.overrideLayer(i2);
                i2++;
            }
            if (OplusActivityEmbeddingAnimationRunner.getInstance().isPermisstionTaskFragment(change2)) {
                activityEmbeddingAnimationAdapterCreateOpenCloseAnimationAdapter.overrideLayer(i2 + 200);
            }
            if (z && OplusActivityEmbeddingAnimationRunner.getInstance().isFullscreenDialogInTaskFragment(change2)) {
                activityEmbeddingAnimationAdapterCreateOpenCloseAnimationAdapter.overrideLayer(arrayList.size() + i2);
            }
            arrayList3.add(activityEmbeddingAnimationAdapterCreateOpenCloseAnimationAdapter);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TransitionInfo.Change change3 = (TransitionInfo.Change) obj2;
            if (shouldUseSnapshotAnimationForClosingChange(change3) && (orCreateScreenshot = getOrCreateScreenshot(change3, change3, transaction)) != null) {
                ActivityEmbeddingAnimationAdapter.SnapshotAdapter snapshotAdapter = new ActivityEmbeddingAnimationAdapter.SnapshotAdapter(ActivityEmbeddingAnimationSpec.createShowSnapshotForClosingAnimation(), change3, orCreateScreenshot, TransitionUtil.getRootFor(change3, transitionInfo));
                if (!z) {
                    snapshotAdapter.overrideLayer(i2);
                    i2++;
                }
                arrayList3.add(snapshotAdapter);
            }
            Animation animation2 = animationProvider.get(transitionInfo, change3, rect2);
            if (shouldUseJumpCutForAnimation(animation2)) {
                return new ArrayList();
            }
            ActivityEmbeddingAnimationAdapter activityEmbeddingAnimationAdapterCreateOpenCloseAnimationAdapter2 = createOpenCloseAnimationAdapter(transitionInfo, change3, animation2, rect2);
            if (!z) {
                activityEmbeddingAnimationAdapterCreateOpenCloseAnimationAdapter2.overrideLayer(i2);
                i2++;
            }
            arrayList3.add(activityEmbeddingAnimationAdapterCreateOpenCloseAnimationAdapter2);
        }
        return arrayList3;
    }

    private SurfaceControl getOrCreateScreenshot(TransitionInfo.Change change, TransitionInfo.Change change2, SurfaceControl.Transaction transaction) {
        if (!OplusActivityEmbeddingAnimationRunner.getInstance().shouldUseSnapshotAnimationForChange(change2)) {
            return null;
        }
        SurfaceControl snapshot = change.getSnapshot();
        if (snapshot != null) {
            transaction.reparent(snapshot, change2.getLeash());
            return snapshot;
        }
        Rect rect = new Rect(change.getStartAbsBounds());
        rect.offsetTo(0, 0);
        return ScreenshotUtils.takeScreenshot(transaction, change.getLeash(), change2.getLeash(), rect, Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createAnimator$1(List list, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ActivityEmbeddingAnimationAdapter) it.next()).onAnimationUpdate(transaction, valueAnimator.getCurrentPlayTime());
        }
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimation$0(IBinder iBinder) {
        this.mController.onAnimationFinished(iBinder);
    }

    private void prepareForFirstFrame(SurfaceControl.Transaction transaction, List<ActivityEmbeddingAnimationAdapter> list) {
        transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        Iterator<ActivityEmbeddingAnimationAdapter> it = list.iterator();
        while (it.hasNext()) {
            it.next().prepareForFirstFrame(transaction);
        }
    }

    private void prepareForJumpCut(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            SurfaceControl leash = change.getLeash();
            if (change.getParent() != null) {
                transaction.setPosition(leash, change.getEndRelOffset().x, change.getEndRelOffset().y);
            } else {
                TransitionInfo.Root rootFor = TransitionUtil.getRootFor(change, transitionInfo);
                transaction.setPosition(leash, change.getEndAbsBounds().left - rootFor.getOffset().x, change.getEndAbsBounds().top - rootFor.getOffset().y);
            }
            transaction.setWindowCrop(leash, change.getEndAbsBounds().width(), change.getEndAbsBounds().height());
            if (change.getMode() == 2) {
                transaction.hide(leash);
            } else {
                transaction.show(leash);
                transaction.setAlpha(leash, 1.0f);
            }
        }
    }

    @VisibleForTesting
    public static boolean shouldUseJumpCutForAnimation(Animation animation) {
        return animation.getDuration() == 0;
    }

    private boolean shouldUseJumpCutForChangeTransition(TransitionInfo transitionInfo) {
        TransitionInfo.Change change;
        ArrayList arrayList = new ArrayList();
        for (TransitionInfo.Change change2 : transitionInfo.getChanges()) {
            if (change2.getMode() == 6 && !change2.getStartAbsBounds().equals(change2.getEndAbsBounds())) {
                arrayList.add(change2);
                WindowContainerToken parent = change2.getParent();
                if (parent != null && (change = transitionInfo.getChange(parent)) != null && TransitionUtil.isOpeningType(change.getMode())) {
                    arrayList.add(change);
                }
            }
        }
        if (arrayList.isEmpty() || OplusActivityEmbeddingAnimationRunner.getInstance().isSettingsTaskFragment(transitionInfo)) {
            return true;
        }
        if (OplusActivityEmbeddingAnimationRunner.getInstance().isCompactWindowMode(transitionInfo)) {
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (TransitionInfo.Change change3 : transitionInfo.getChanges()) {
            if (!arrayList.contains(change3) && (change3.getParent() == null || !arrayList.contains(transitionInfo.getChange(change3.getParent())))) {
                if (TransitionUtil.isOpeningType(change3.getMode())) {
                    arrayList2.add(change3);
                } else if (TransitionUtil.isClosingType(change3.getMode())) {
                    arrayList3.add(change3);
                }
            }
        }
        if (arrayList2.isEmpty() || arrayList3.isEmpty()) {
            return false;
        }
        if (arrayList.size() == 1 && arrayList2.size() == 1 && arrayList3.size() == 1) {
            TransitionInfo.Change change4 = (TransitionInfo.Change) arrayList.get(0);
            TransitionInfo.Change change5 = (TransitionInfo.Change) arrayList2.get(0);
            TransitionInfo.Change change6 = (TransitionInfo.Change) arrayList3.get(0);
            if (change4.getStartAbsBounds().equals(change5.getEndAbsBounds()) && change4.getEndAbsBounds().equals(change6.getStartAbsBounds())) {
                return false;
            }
        }
        return true;
    }

    public static boolean shouldUseSnapshotAnimationForClosingChange(TransitionInfo.Change change) {
        if (TransitionUtil.isClosingType(change.getMode())) {
            return !change.getStartAbsBounds().equals(change.getEndAbsBounds());
        }
        return false;
    }

    public void cancelAnimationFromMerge() {
        Animator animator = this.mActiveAnimator;
        if (animator == null) {
            Log.e(TAG, "No active ActivityEmbedding animator running but mergeAnimation is trying to cancel one.");
        } else {
            animator.end();
        }
    }

    @VisibleForTesting
    public Animator createAnimator(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, final Runnable runnable, List<Consumer<SurfaceControl.Transaction>> list) {
        final List<ActivityEmbeddingAnimationAdapter> listCreateAnimationAdapters = createAnimationAdapters(transitionInfo, transaction);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        long jMax = 0;
        if (listCreateAnimationAdapters.isEmpty()) {
            prepareForJumpCut(transitionInfo, transaction);
        } else {
            addBackgroundColorIfNeeded(transitionInfo, transaction, transaction2, listCreateAnimationAdapters);
            Iterator<ActivityEmbeddingAnimationAdapter> it = listCreateAnimationAdapters.iterator();
            while (it.hasNext()) {
                jMax = Math.max(jMax, it.next().getDurationHint());
            }
            ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda1 activityEmbeddingAnimationRunner$$ExternalSyntheticLambda1 = new ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda1();
            activityEmbeddingAnimationRunner$$ExternalSyntheticLambda1.f$0 = listCreateAnimationAdapters;
            activityEmbeddingAnimationRunner$$ExternalSyntheticLambda1.f$1 = valueAnimatorOfFloat;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(activityEmbeddingAnimationRunner$$ExternalSyntheticLambda1);
            prepareForFirstFrame(transaction, listCreateAnimationAdapters);
        }
        valueAnimatorOfFloat.setDuration(jMax);
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.activityembedding.ActivityEmbeddingAnimationRunner.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
                Iterator it2 = listCreateAnimationAdapters.iterator();
                while (it2.hasNext()) {
                    ((ActivityEmbeddingAnimationAdapter) it2.next()).onAnimationEnd(transaction3);
                }
                transaction3.apply();
                ActivityEmbeddingAnimationRunner.this.mActiveAnimator = null;
                runnable.run();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        return valueAnimatorOfFloat;
    }

    public void setAnimScaleSetting(float f) {
        this.mAnimationSpec.setAnimScaleSetting(f);
    }

    public void startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        ArrayList arrayList = new ArrayList();
        ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda0 activityEmbeddingAnimationRunner$$ExternalSyntheticLambda0 = new ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda0();
        activityEmbeddingAnimationRunner$$ExternalSyntheticLambda0.f$0 = this;
        activityEmbeddingAnimationRunner$$ExternalSyntheticLambda0.f$1 = iBinder;
        VarHandle.storeStoreFence();
        Animator animatorCreateAnimator = createAnimator(transitionInfo, transaction, transaction2, activityEmbeddingAnimationRunner$$ExternalSyntheticLambda0, arrayList);
        this.mActiveAnimator = animatorCreateAnimator;
        if (arrayList.isEmpty()) {
            transaction.apply();
            animatorCreateAnimator.start();
            return;
        }
        transaction.apply(true);
        SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Consumer) obj).accept(transaction3);
        }
        transaction3.apply();
        animatorCreateAnimator.start();
    }
}
