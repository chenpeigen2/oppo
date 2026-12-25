package com.android.wm.shell.hierarchy.experimental.testsplit;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.window.TaskCreationParams;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.wm.shell.apptoweb.AppToWebUtils;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.containers.ViewOverlayContainer;
import com.android.wm.shell.hierarchy.experimental.testsplit.SplitDividerController;
import com.android.wm.shell.hierarchy.experimental.testsplit.SplitWindowManager;
import com.android.wm.shell.hierarchy.modes.Mode;
import com.android.wm.shell.hierarchy.modes.handheld.HandheldModeRequester;
import com.android.wm.shell.hierarchy.properties.ContainerProperties;
import com.android.wm.shell.hierarchy.properties.DisplayContainerProperties;
import com.android.wm.shell.hierarchy.properties.RootContainerProperties;
import com.android.wm.shell.hierarchy.properties.TaskContainerProperties;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import com.android.wm.shell.hierarchy.updates.HierarchyUpdateRequester;
import com.android.wm.shell.hierarchy.updates.SavedContainerState;
import com.android.wm.shell.hierarchy.utils.HierarchyUtils;
import com.android.wm.shell.transition.AnimationPlan;
import com.android.wm.shell.transition.DetachResult;
import com.android.wm.shell.transition.ITransitionAnimation;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitMode implements Mode {
    private int activeContainerCount;
    private final Context appContext;
    private boolean buttonLaunch;
    private final ContainerHierarchy hierarchy;
    private boolean isLeftRightSplit;
    private final HandheldModeRequester modeRequester;
    private SplitDividerController splitDividerController;
    private Container splitRoot;
    private final boolean mUseTransitions = true;
    private final Map<Integer, Container> rootsPerDisplay = new LinkedHashMap();
    private final Map<Container, List<Container>> nodeRoots = new LinkedHashMap();
    private final Map<WindowContainerToken, ViewOverlayContainer> overlays = new LinkedHashMap();
    private final List<Intent> EXAMPLE_APPS = CollectionsKt__CollectionsKt.mutableListOf(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.APP_EMAIL"), new Intent("android.intent.action.MAIN").addCategory("android.intent.category.APP_BROWSER"), new Intent("android.intent.action.MAIN").addCategory("android.intent.category.APP_CALCULATOR"));
    private final String TAG = Reflection.getOrCreateKotlinClass(SplitMode.class).getSimpleName();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class AnimTarget {
        private final RectF endBounds;
        private final RectF startBounds;
        private final SurfaceControl surf;

        public AnimTarget(SurfaceControl surfaceControl, RectF rectF, RectF rectF2) {
            this.surf = surfaceControl;
            this.startBounds = rectF;
            this.endBounds = rectF2;
        }

        public static /* synthetic */ AnimTarget copy$default(AnimTarget animTarget, SurfaceControl surfaceControl, RectF rectF, RectF rectF2, int i, Object obj) {
            if ((i & 1) != 0) {
                surfaceControl = animTarget.surf;
            }
            if ((i & 2) != 0) {
                rectF = animTarget.startBounds;
            }
            if ((i & 4) != 0) {
                rectF2 = animTarget.endBounds;
            }
            return animTarget.copy(surfaceControl, rectF, rectF2);
        }

        public final SurfaceControl component1() {
            return this.surf;
        }

        public final RectF component2() {
            return this.startBounds;
        }

        public final RectF component3() {
            return this.endBounds;
        }

        public final AnimTarget copy(SurfaceControl surfaceControl, RectF rectF, RectF rectF2) {
            return new AnimTarget(surfaceControl, rectF, rectF2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimTarget)) {
                return false;
            }
            AnimTarget animTarget = (AnimTarget) obj;
            return Intrinsics.areEqual(this.surf, animTarget.surf) && Intrinsics.areEqual(this.startBounds, animTarget.startBounds) && Intrinsics.areEqual(this.endBounds, animTarget.endBounds);
        }

        public final RectF getEndBounds() {
            return this.endBounds;
        }

        public final RectF getStartBounds() {
            return this.startBounds;
        }

        public final SurfaceControl getSurf() {
            return this.surf;
        }

        public int hashCode() {
            int iHashCode = this.surf.hashCode() * 31;
            RectF rectF = this.startBounds;
            return this.endBounds.hashCode() + ((iHashCode + (rectF == null ? 0 : rectF.hashCode())) * 31);
        }

        public String toString() {
            return "AnimTarget(surf=" + this.surf + ", startBounds=" + this.startBounds + ", endBounds=" + this.endBounds + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class SplitAnimation implements ITransitionAnimation {
        private final HierarchySnapshot snapshot;
        private final List<Container> splitContainers;

        /* JADX WARN: Multi-variable type inference failed */
        public SplitAnimation(List<? extends Container> list, HierarchySnapshot hierarchySnapshot) {
            this.splitContainers = list;
            this.snapshot = hierarchySnapshot;
        }

        @Override // com.android.wm.shell.transition.ITransitionAnimation
        public DetachResult detach(List<WindowContainerToken> list, SurfaceControl.Transaction transaction) {
            Object next;
            List<WindowContainerToken> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (WindowContainerToken windowContainerToken : list2) {
                Iterator<T> it = this.splitContainers.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((Container) next).getToken(), windowContainerToken)) {
                        break;
                    }
                }
                Container container = (Container) next;
                WindowAnimationState windowAnimationState = new WindowAnimationState();
                if (container != null) {
                    windowAnimationState.bounds = container.getProps().getBounds();
                }
                arrayList.add(windowAnimationState);
            }
            return new DetachResult(arrayList);
        }

        @Override // com.android.wm.shell.transition.ITransitionAnimation
        public String getDebugName() {
            return "SplitAnimation";
        }

        public final HierarchySnapshot getSnapshot() {
            return this.snapshot;
        }

        public final List<Container> getSplitContainers() {
            return this.splitContainers;
        }

        @Override // com.android.wm.shell.transition.ITransitionAnimation
        public void start(TransitionInfo transitionInfo, List<? extends WindowAnimationState> list, final ITransitionAnimation.IFinishedCallback iFinishedCallback) {
            ContainerProperties props;
            Log.d(SplitMode.this.getTAG(), "SplitAnimation: starting animation");
            List<Container> list2 = this.splitContainers;
            final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (Container container : list2) {
                SavedContainerState savedContainerState = this.snapshot.getSnapshots().get(container);
                arrayList.add(new AnimTarget(container.getLeash(), (savedContainerState == null || (props = savedContainerState.getProps()) == null) ? null : props.getBounds(), container.getProps().getBounds()));
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(700L);
            valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f));
            final SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            final SplitMode splitMode = SplitMode.this;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.hierarchy.experimental.testsplit.SplitMode$SplitAnimation$start$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    splitMode.updateAnimation(transaction, arrayList, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            final SplitMode splitMode2 = SplitMode.this;
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.hierarchy.experimental.testsplit.SplitMode$SplitAnimation$start$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    splitMode2.finishAnimation(transaction, arrayList);
                    iFinishedCallback.onFinished(null);
                }
            });
            valueAnimatorOfFloat.start();
        }
    }

    public SplitMode(Context context, ContainerHierarchy containerHierarchy, HandheldModeRequester handheldModeRequester) {
        this.appContext = context;
        this.hierarchy = containerHierarchy;
        this.modeRequester = handheldModeRequester;
    }

    private final void addContainersAndLaunch(int i) {
        Map<Container, List<Container>> map = this.nodeRoots;
        Container container = this.splitRoot;
        if (container == null) {
            container = null;
        }
        List<Container> list = map.get(container);
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(list.get(i2).getToken());
        }
        Log.d(this.TAG, "launching " + arrayList.size() + " apps");
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        Container container2 = this.splitRoot;
        if (container2 == null) {
            container2 = null;
        }
        windowContainerTransaction.reorder(container2.getToken(), true);
        Container container3 = this.splitRoot;
        if (container3 == null) {
            container3 = null;
        }
        RectF bounds = container3.getProps().getBounds();
        SplitDividerController splitDividerController = this.splitDividerController;
        SplitDividerController splitDividerController2 = splitDividerController != null ? splitDividerController : null;
        Rect rect = new Rect();
        bounds.roundOut(rect);
        splitDividerController2.updateDividers(i, rect, this.isLeftRightSplit);
        layoutChildren$default(this, bounds, arrayList, windowContainerTransaction, false, 8, null);
        this.hierarchy.getUpdate().wm("resize split node roots", 6, windowContainerTransaction);
        launchExampleAppIntoContainer(arrayList);
    }

    private final void applyLayoutToChildren(List<WindowContainerToken> list, RectF[] rectFArr, WindowContainerTransaction windowContainerTransaction, boolean z) {
        if (z) {
            int i = 0;
            for (WindowContainerToken windowContainerToken : list) {
                int i2 = i + 1;
                if (i < rectFArr.length) {
                    RectF rectF = rectFArr[i];
                    Rect rect = new Rect();
                    rectF.roundOut(rect);
                    windowContainerTransaction.setBounds(windowContainerToken, rect);
                }
                i = i2;
            }
        }
        Container container = this.splitRoot;
        if (container == null) {
            container = null;
        }
        int i3 = container.getProps().getConfig().densityDpi;
        SplitDividerController splitDividerController = this.splitDividerController;
        if (splitDividerController == null) {
            splitDividerController = null;
        }
        int verticalDividerPosition = (int) splitDividerController.getVerticalDividerPosition();
        SplitDividerController splitDividerController2 = this.splitDividerController;
        if (splitDividerController2 == null) {
            splitDividerController2 = null;
        }
        int horizontalDividerPosition = (int) splitDividerController2.getHorizontalDividerPosition();
        SplitDividerController splitDividerController3 = this.splitDividerController;
        (splitDividerController3 == null ? null : splitDividerController3).updateLayout(this.isLeftRightSplit, this.activeContainerCount, verticalDividerPosition, horizontalDividerPosition, i3);
    }

    private final void applySplitAnimation(List<? extends Container> list, HierarchySnapshot hierarchySnapshot, AnimationPlan animationPlan) {
        int i;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Container container = (Container) next;
            boolean zAreEqual = Intrinsics.areEqual(HierarchyUtils.Companion.getMode(container), this);
            boolean zContains = StringsKt__StringsKt.contains((CharSequence) container.getName(), (CharSequence) "overlay", false);
            boolean zContains2 = StringsKt__StringsKt.contains((CharSequence) container.getName(), (CharSequence) "SplitMode_NodeRoot", false);
            boolean zIsEmpty = container.getChildren().isEmpty();
            if (zAreEqual && zIsEmpty && !zContains && !zContains2) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        SplitAnimation splitAnimation = new SplitAnimation(arrayList, hierarchySnapshot);
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            animationPlan.setAnimation(((Container) obj).getToken(), splitAnimation);
        }
    }

    private final void cleanupDivider() {
        SplitDividerController splitDividerController = this.splitDividerController;
        if (splitDividerController == null) {
            splitDividerController = null;
        }
        splitDividerController.cleanup();
    }

    private final void cleanupSplitContent(int i, WindowContainerTransaction windowContainerTransaction, Container container) {
        Container container2 = (Container) MapsKt__MapsKt.getValue(this.rootsPerDisplay, Integer.valueOf(i));
        Iterator it = ((List) MapsKt__MapsKt.getValue(this.nodeRoots, container2)).iterator();
        while (it.hasNext()) {
            for (Container container3 : ((Container) it.next()).getChildren()) {
                if (!Intrinsics.areEqual(container3, container)) {
                    if (isBrowserTask(container3)) {
                        Log.d(this.TAG, "Removing browser task: " + container3.getName());
                        windowContainerTransaction.removeTask(container3.getToken());
                    } else {
                        windowContainerTransaction.reparent(container3.getToken(), (WindowContainerToken) null, false);
                    }
                }
            }
        }
        cleanupDivider();
        if (container == null) {
            windowContainerTransaction.reorder(container2.getToken(), false, true);
        }
        this.activeContainerCount = 0;
    }

    public static /* synthetic */ void cleanupSplitContent$default(SplitMode splitMode, int i, WindowContainerTransaction windowContainerTransaction, Container container, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            container = null;
        }
        splitMode.cleanupSplitContent(i, windowContainerTransaction, container);
    }

    private final SplitWindowManager createDividerWindowManager(final String str) {
        Context context = this.appContext;
        return new SplitWindowManager(str, context, context.getResources().getConfiguration(), new SplitWindowManager.ParentContainerCallbacks() { // from class: com.android.wm.shell.hierarchy.experimental.testsplit.SplitMode.createDividerWindowManager.1
            @Override // com.android.wm.shell.hierarchy.experimental.testsplit.SplitWindowManager.ParentContainerCallbacks
            public final void attachToParentSurface(SurfaceControl.Builder builder) {
                try {
                    Container container = SplitMode.this.splitRoot;
                    if (container == null) {
                        container = null;
                    }
                    builder.setParent(container.getLeash()).getClass();
                } catch (Exception e) {
                    Log.e(SplitMode.this.getTAG(), "Failed to set parent for " + str, e);
                }
            }
        });
    }

    private final FrameLayout createOverlayButton(String str, int i, int i2, int i3, final Function0 function0) {
        FrameLayout frameLayout = new FrameLayout(this.appContext);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(100, -1);
        layoutParams.leftMargin = i2;
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setBackgroundColor(i);
        TextView textView = new TextView(this.appContext);
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextColor(i3);
        frameLayout.addView(textView);
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.hierarchy.experimental.testsplit.SplitMode$createOverlayButton$1$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        return frameLayout;
    }

    public static /* synthetic */ FrameLayout createOverlayButton$default(SplitMode splitMode, String str, int i, int i2, int i3, Function0 function0, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            i3 = -16777216;
        }
        return splitMode.createOverlayButton(str, i, i2, i3, function0);
    }

    private final void enterPipMode(int i) {
        Map<Container, List<Container>> map = this.nodeRoots;
        Container container = this.splitRoot;
        Container container2 = null;
        if (container == null) {
            container = null;
        }
        List<Container> list = map.get(container);
        if (list == null) {
            return;
        }
        Iterator<Container> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Container next = it.next();
            if (!next.getChildren().isEmpty()) {
                container2 = next.getChildren().get(0);
                break;
            }
        }
        if (container2 == null) {
            Log.w(this.TAG, "No task available for PIP");
            return;
        }
        Container container3 = container2;
        WindowContainerTransaction windowContainerTransactionRequestEnterPipMode = this.modeRequester.requestEnterPipMode(container3, new Mode.EnterRequestContext(i));
        if (windowContainerTransactionRequestEnterPipMode != null) {
            cleanupSplitContent(i, windowContainerTransactionRequestEnterPipMode, container3);
            this.hierarchy.getUpdate().wm("Enter PIP", 6, windowContainerTransactionRequestEnterPipMode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishAnimation(SurfaceControl.Transaction transaction, List<AnimTarget> list) {
        Log.d(this.TAG, "finishAnimation: targets=" + list.size());
        for (AnimTarget animTarget : list) {
            Log.d(this.TAG, "finishAnimation: target=" + animTarget.getSurf() + " endBounds=" + animTarget.getEndBounds());
            transaction.setPosition(animTarget.getSurf(), animTarget.getEndBounds().left, animTarget.getEndBounds().top);
            transaction.setScale(animTarget.getSurf(), 1.0f, 1.0f);
            transaction.setAlpha(animTarget.getSurf(), 1.0f);
            transaction.setCrop(animTarget.getSurf(), null);
            transaction.show(animTarget.getSurf());
        }
        transaction.apply();
        transaction.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleDismissInternal(List<Integer> list, WindowContainerTransaction windowContainerTransaction) {
        Map<Container, List<Container>> map = this.nodeRoots;
        Container container = this.splitRoot;
        if (container == null) {
            container = null;
        }
        List<Container> list2 = map.get(container);
        if (list2 == null) {
            return;
        }
        List listSortedDescending = CollectionsKt___CollectionsKt.sortedDescending(list);
        Container container2 = this.splitRoot;
        if (container2 == null) {
            container2 = null;
        }
        int i = container2.taskProps().getTaskInfo().displayId;
        if (i == -1) {
            return;
        }
        Container taskDisplayArea = HierarchyUtils.Companion.getTaskDisplayArea(this.hierarchy.getRoot(), i);
        Iterator it = listSortedDescending.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue < list2.size()) {
                Container containerRemove = list2.remove(iIntValue);
                for (Container container3 : containerRemove.getChildren()) {
                    if (isBrowserTask(container3)) {
                        Log.d(this.TAG, "Removing browser task: " + container3.getName());
                        windowContainerTransaction.removeTask(container3.getToken());
                    } else {
                        windowContainerTransaction.reparent(container3.getToken(), taskDisplayArea != null ? taskDisplayArea.getToken() : null, false);
                    }
                }
                windowContainerTransaction.removeTask(containerRemove.getToken());
                list2.add(containerRemove);
            }
        }
        int size = this.activeContainerCount - listSortedDescending.size();
        this.activeContainerCount = size;
        if (size < 0) {
            this.activeContainerCount = 0;
        }
        if (this.activeContainerCount == 1) {
            List<Container> children = list2.get(0).getChildren();
            if (!children.isEmpty()) {
                windowContainerTransaction.reparent(children.get(0).getToken(), taskDisplayArea != null ? taskDisplayArea.getToken() : null, true);
                this.activeContainerCount = 0;
            }
        }
        Container container4 = this.splitRoot;
        if (container4 == null) {
            container4 = null;
        }
        ContainerProperties props = container4.getProps();
        RectF bounds = props != null ? props.getBounds() : null;
        if (bounds != null) {
            SplitDividerController splitDividerController = this.splitDividerController;
            SplitDividerController splitDividerController2 = splitDividerController != null ? splitDividerController : null;
            int i2 = this.activeContainerCount;
            Rect rect = new Rect();
            bounds.roundOut(rect);
            splitDividerController2.updateDividers(i2, rect, this.isLeftRightSplit);
            List listTake = CollectionsKt___CollectionsKt.take(list2, this.activeContainerCount);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
            Iterator it2 = listTake.iterator();
            while (it2.hasNext()) {
                arrayList.add(((Container) it2.next()).getToken());
            }
            layoutChildren(bounds, arrayList, windowContainerTransaction, true);
        }
        this.hierarchy.getUpdate().wm("divider dismiss", 6, windowContainerTransaction);
    }

    private final boolean isBrowserTask(Container container) {
        ActivityManager.RunningTaskInfo taskInfo;
        String packageName;
        ContainerProperties props = container.getProps();
        TaskContainerProperties taskContainerProperties = props instanceof TaskContainerProperties ? (TaskContainerProperties) props : null;
        if (taskContainerProperties == null || (packageName = ComponentUtils.getPackageName((taskInfo = taskContainerProperties.getTaskInfo()))) == null) {
            return false;
        }
        return AppToWebUtils.isBrowserApp(this.appContext, packageName, taskInfo.userId);
    }

    private final void launchExampleAppIntoContainer(List<WindowContainerToken> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Intent intent = this.EXAMPLE_APPS.get(i);
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setLaunchRootTask(list.get(i));
            intent.setFlags(402653184);
            this.appContext.startActivity(intent, activityOptionsMakeBasic.toBundle());
        }
    }

    private final void layout1x1(RectF rectF, List<WindowContainerToken> list, RectF[] rectFArr, WindowContainerTransaction windowContainerTransaction, boolean z) {
        float horizontalDividerPosition;
        boolean z2 = this.isLeftRightSplit;
        SplitDividerController splitDividerController = this.splitDividerController;
        if (z2) {
            if (splitDividerController == null) {
                splitDividerController = null;
            }
            horizontalDividerPosition = splitDividerController.getVerticalDividerPosition();
        } else {
            if (splitDividerController == null) {
                splitDividerController = null;
            }
            horizontalDividerPosition = splitDividerController.getHorizontalDividerPosition();
        }
        int i = (int) horizontalDividerPosition;
        ExifInterface$$ExternalSyntheticOutline1.m(i, "layout 1x1 dividerPos: ", this.TAG);
        if (this.isLeftRightSplit) {
            Rect rect = new Rect();
            rectF.roundOut(rect);
            SplitWindowManager.splitOneVertical(rect, i, rectFArr);
        } else {
            Rect rect2 = new Rect();
            rectF.roundOut(rect2);
            SplitWindowManager.splitOneHorizontal(rect2, i, rectFArr);
        }
        applyLayoutToChildren(list, rectFArr, windowContainerTransaction, z);
    }

    public static /* synthetic */ void layout1x1$default(SplitMode splitMode, RectF rectF, List list, RectF[] rectFArr, WindowContainerTransaction windowContainerTransaction, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = true;
        }
        splitMode.layout1x1(rectF, list, rectFArr, windowContainerTransaction, z);
    }

    private final void layout2x1(RectF rectF, List<WindowContainerToken> list, RectF[] rectFArr, WindowContainerTransaction windowContainerTransaction, boolean z) {
        SplitDividerController splitDividerController = this.splitDividerController;
        if (splitDividerController == null) {
            splitDividerController = null;
        }
        int horizontalDividerPosition = (int) splitDividerController.getHorizontalDividerPosition();
        SplitDividerController splitDividerController2 = this.splitDividerController;
        int verticalDividerPosition = (int) (splitDividerController2 != null ? splitDividerController2 : null).getVerticalDividerPosition();
        Rect rect = new Rect();
        rectF.roundOut(rect);
        if (this.isLeftRightSplit) {
            SplitWindowManager.splitTwoVerticalOneHorizontal(rect, horizontalDividerPosition, verticalDividerPosition, rectFArr);
        } else {
            SplitWindowManager.splitTwoHorizontalOneVertical(rect, horizontalDividerPosition, verticalDividerPosition, rectFArr);
        }
        applyLayoutToChildren(list, rectFArr, windowContainerTransaction, z);
    }

    public static /* synthetic */ void layout2x1$default(SplitMode splitMode, RectF rectF, List list, RectF[] rectFArr, WindowContainerTransaction windowContainerTransaction, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = true;
        }
        splitMode.layout2x1(rectF, list, rectFArr, windowContainerTransaction, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void layoutChildren(RectF rectF, List<WindowContainerToken> list, WindowContainerTransaction windowContainerTransaction, boolean z) {
        int size = list.size();
        this.activeContainerCount = size;
        Log.d(this.TAG, "layoutChildren " + list + " " + size);
        Log.d(this.TAG, rectF + " isLeftRightSplit " + this.isLeftRightSplit);
        if (list.isEmpty()) {
            return;
        }
        int size2 = list.size();
        RectF[] rectFArr = new RectF[size2];
        for (int i = 0; i < size2; i++) {
            rectFArr[i] = new RectF();
        }
        int size3 = list.size();
        if (size3 == 1) {
            WindowContainerToken windowContainerToken = list.get(0);
            Rect rect = new Rect();
            rectF.roundOut(rect);
            windowContainerTransaction.setBounds(windowContainerToken, rect);
            return;
        }
        if (size3 == 2) {
            layout1x1(rectF, list, rectFArr, windowContainerTransaction, z);
        } else {
            if (size3 != 3) {
                return;
            }
            layout2x1(rectF, list, rectFArr, windowContainerTransaction, z);
        }
    }

    public static /* synthetic */ void layoutChildren$default(SplitMode splitMode, RectF rectF, List list, WindowContainerTransaction windowContainerTransaction, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        splitMode.layoutChildren(rectF, list, windowContainerTransaction, z);
    }

    private final void removeAllContainers(int i) {
        Container container = (Container) MapsKt__MapsKt.getValue(this.rootsPerDisplay, Integer.valueOf(i));
        List<Container> list = (List) MapsKt__MapsKt.getValue(this.nodeRoots, container);
        if (list.isEmpty()) {
            Log.d(this.TAG, "No roots to remove");
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        for (Container container2 : list) {
            for (Container container3 : container2.getChildren()) {
                boolean zIsBrowserTask = isBrowserTask(container3);
                String str = this.TAG;
                if (zIsBrowserTask) {
                    Log.d(str, "Removing browser task: " + container3.getName());
                    windowContainerTransaction.removeTask(container3.getToken()).getClass();
                } else {
                    Fragment$5$$ExternalSyntheticOutline0.m("reparenting ", container3.getName(), str);
                }
            }
            windowContainerTransaction.reparentTasks(container2.getToken(), (WindowContainerToken) null, (int[]) null, (int[]) null, false);
        }
        cleanupDivider();
        windowContainerTransaction.reorder(container.getToken(), false, true);
        this.hierarchy.getUpdate().wm("remove child container", 4, windowContainerTransaction);
        this.activeContainerCount = 0;
    }

    private final void setupOverlay(Mode.UpdateContext updateContext, int i, Context context) {
        ViewOverlayContainer viewOverlayContainer = new ViewOverlayContainer(WindowContainerToken.createProxy(":split_mode_overlay"), new SplitMode$$ExternalSyntheticLambda0(), 800, 200);
        Container container = this.splitRoot;
        if (container == null) {
            container = null;
        }
        viewOverlayContainer.setParent(container);
        viewOverlayContainer.initialize(context);
        RectF rectF = new RectF(viewOverlayContainer.getProps().getBounds());
        rectF.offset(100.0f, 100.0f);
        SurfaceControl.Transaction preTransitionTx = updateContext.getPreTransitionTx();
        preTransitionTx.getClass();
        viewOverlayContainer.getSurface().setBounds(preTransitionTx, rectF).setLayer(preTransitionTx, Integer.MAX_VALUE).show(preTransitionTx);
        Map<WindowContainerToken, ViewOverlayContainer> map = this.overlays;
        Container container2 = this.splitRoot;
        map.put((container2 != null ? container2 : null).getToken(), viewOverlayContainer);
        ViewGroup viewGroup = (ViewGroup) viewOverlayContainer.getRootView();
        int iArgb = Color.argb(128, 0, 255, 0);
        SplitMode$$ExternalSyntheticLambda1 splitMode$$ExternalSyntheticLambda1 = new SplitMode$$ExternalSyntheticLambda1(0);
        splitMode$$ExternalSyntheticLambda1.f$0 = this;
        splitMode$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        viewGroup.addView(createOverlayButton$default(this, "1x0", iArgb, 0, 0, splitMode$$ExternalSyntheticLambda1, 8, null));
        int iArgb2 = Color.argb(128, 100, 128, 0);
        SplitMode$$ExternalSyntheticLambda1 splitMode$$ExternalSyntheticLambda12 = new SplitMode$$ExternalSyntheticLambda1(1);
        splitMode$$ExternalSyntheticLambda12.f$0 = this;
        splitMode$$ExternalSyntheticLambda12.f$1 = i;
        VarHandle.storeStoreFence();
        viewGroup.addView(createOverlayButton$default(this, "1x1", iArgb2, 100, 0, splitMode$$ExternalSyntheticLambda12, 8, null));
        int iArgb3 = Color.argb(128, 160, 0, 100);
        SplitMode$$ExternalSyntheticLambda1 splitMode$$ExternalSyntheticLambda13 = new SplitMode$$ExternalSyntheticLambda1(2);
        splitMode$$ExternalSyntheticLambda13.f$0 = this;
        splitMode$$ExternalSyntheticLambda13.f$1 = i;
        VarHandle.storeStoreFence();
        viewGroup.addView(createOverlayButton$default(this, "2x1", iArgb3, 200, 0, splitMode$$ExternalSyntheticLambda13, 8, null));
        int iArgb4 = Color.argb(128, 255, 0, 0);
        SplitMode$$ExternalSyntheticLambda1 splitMode$$ExternalSyntheticLambda14 = new SplitMode$$ExternalSyntheticLambda1(3);
        splitMode$$ExternalSyntheticLambda14.f$0 = this;
        splitMode$$ExternalSyntheticLambda14.f$1 = i;
        VarHandle.storeStoreFence();
        viewGroup.addView(createOverlayButton$default(this, "CLEAR", iArgb4, 300, 0, splitMode$$ExternalSyntheticLambda14, 8, null));
        int iArgb5 = Color.argb(128, 0, 0, 255);
        SplitMode$$ExternalSyntheticLambda1 splitMode$$ExternalSyntheticLambda15 = new SplitMode$$ExternalSyntheticLambda1(4);
        splitMode$$ExternalSyntheticLambda15.f$0 = this;
        splitMode$$ExternalSyntheticLambda15.f$1 = i;
        VarHandle.storeStoreFence();
        viewGroup.addView(createOverlayButton("PIP", iArgb5, 400, -1, splitMode$$ExternalSyntheticLambda15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View setupOverlay$lambda$0(Context context, ViewOverlayContainer viewOverlayContainer) {
        return new FrameLayout(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupOverlay$lambda$1(SplitMode splitMode, int i) {
        splitMode.buttonLaunch = true;
        splitMode.removeAllContainers(i);
        splitMode.addContainersAndLaunch(1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupOverlay$lambda$2(SplitMode splitMode, int i) {
        splitMode.buttonLaunch = true;
        splitMode.removeAllContainers(i);
        splitMode.addContainersAndLaunch(2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupOverlay$lambda$3(SplitMode splitMode, int i) {
        splitMode.buttonLaunch = true;
        splitMode.removeAllContainers(i);
        splitMode.addContainersAndLaunch(3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupOverlay$lambda$4(SplitMode splitMode, int i) {
        splitMode.buttonLaunch = true;
        splitMode.removeAllContainers(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupOverlay$lambda$5(SplitMode splitMode, int i) {
        splitMode.buttonLaunch = true;
        splitMode.enterPipMode(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAnimation(SurfaceControl.Transaction transaction, List<AnimTarget> list, float f) {
        for (AnimTarget animTarget : list) {
            SurfaceControl surfaceControlComponent1 = animTarget.component1();
            RectF rectFComponent2 = animTarget.component2();
            RectF rectFComponent3 = animTarget.component3();
            boolean z = rectFComponent2 != null && rectFComponent2.equals(rectFComponent3);
            if (rectFComponent2 == null || z) {
                Container container = this.splitRoot;
                if (container == null) {
                    container = null;
                }
                float fHeight = container.getProps().getBounds().height();
                float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rectFComponent3.top, fHeight, f, fHeight);
                Log.d(this.TAG, "Animation: setPosition y:" + fM);
                transaction.setPosition(surfaceControlComponent1, rectFComponent3.left, fM);
                transaction.setScale(surfaceControlComponent1, 1.0f, 1.0f);
                transaction.setAlpha(surfaceControlComponent1, 1.0f);
                transaction.show(surfaceControlComponent1);
                transaction.setCrop(surfaceControlComponent1, null);
            }
        }
        transaction.apply();
    }

    private final void updateLeftRightSplit(DisplayContainerProperties displayContainerProperties) {
        this.isLeftRightSplit = SplitScreenUtils.isLeftRightSplit(true, displayContainerProperties.getConfig(), displayContainerProperties.getDisplayId());
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void cleanupForDisplay(Mode.UpdateContext updateContext, Container container) {
        ContainerProperties props = container.getProps();
        if (props == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type com.android.wm.shell.hierarchy.properties.DisplayContainerProperties");
            return;
        }
        Container containerRemove = this.rootsPerDisplay.remove(Integer.valueOf(((DisplayContainerProperties) props).getDisplayId()));
        HierarchyUpdateRequester update = this.hierarchy.getUpdate();
        containerRemove.getClass();
        update.removeTask(containerRemove);
        ViewOverlayContainer viewOverlayContainerRemove = this.overlays.remove(containerRemove.getToken());
        if (viewOverlayContainerRemove != null) {
            SurfaceControl.Transaction preTransitionTx = updateContext.getPreTransitionTx();
            preTransitionTx.getClass();
            viewOverlayContainerRemove.release(preTransitionTx);
            viewOverlayContainerRemove.setParent(null);
        }
        cleanupDivider();
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void containersChanged(Mode.UpdateContext updateContext, List<? extends Container> list, List<? extends Container> list2, boolean z, HierarchySnapshot hierarchySnapshot, AnimationPlan animationPlan) {
        Container parent;
        Container container;
        Object next;
        List<? extends Container> list3 = list;
        List<? extends Container> list4 = list2;
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) list3, (Iterable) list4);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listPlus) {
            Container modeContainer = HierarchyUtils.Companion.getModeContainer((Container) obj);
            Object arrayList = linkedHashMap.get(modeContainer);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(modeContainer, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        List<Container> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(linkedHashMap.keySet());
        if (listFilterNotNull.isEmpty()) {
            return;
        }
        for (Container container2 : listFilterNotNull) {
            List<? extends Container> list5 = list;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list5) {
                Container parent2 = ((Container) obj2).getParent();
                Container container3 = this.splitRoot;
                if (Intrinsics.areEqual(parent2, container3 == null ? null : container3)) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list4) {
                Container parent3 = ((Container) obj3).getParent();
                Container container4 = this.splitRoot;
                if (container4 == null) {
                    container4 = null;
                }
                if (Intrinsics.areEqual(parent3, container4)) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : list5) {
                Container container5 = (Container) obj4;
                Map<Container, List<Container>> map = this.nodeRoots;
                Container container6 = this.splitRoot;
                if (container6 == null) {
                    container6 = null;
                }
                List<Container> list6 = map.get(container6);
                if (list6 != null && CollectionsKt___CollectionsKt.contains(list6, container5.getParent())) {
                    arrayList4.add(obj4);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj5 : list4) {
                Container container7 = (Container) obj5;
                Map<Container, List<Container>> map2 = this.nodeRoots;
                Container container8 = this.splitRoot;
                if (container8 == null) {
                    container8 = null;
                }
                List<Container> list7 = map2.get(container8);
                if (list7 != null && CollectionsKt___CollectionsKt.contains(list7, container7.getParent())) {
                    arrayList5.add(obj5);
                }
            }
            if (arrayList2.isEmpty() && arrayList3.isEmpty() && arrayList4.isEmpty() && arrayList5.isEmpty()) {
                Log.d(this.TAG, "containersChanged no valid changes");
                return;
            }
            String str = this.TAG;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("containersChanged ", container2.getName(), " button? ", this.buttonLaunch, "\nenteringContainersInRoot: ");
            sbM.append(arrayList2);
            sbM.append("\nchangedContainersInRoot: ");
            sbM.append(arrayList3);
            sbM.append("\nenteringContainersInNodeRoot: ");
            sbM.append(arrayList4);
            sbM.append("\nchangedContainersInNodeRoot: ");
            sbM.append(arrayList5);
            Log.d(str, sbM.toString());
            if (!arrayList4.isEmpty() && !this.buttonLaunch) {
                int size = arrayList4.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        parent = null;
                        break;
                    }
                    Object obj6 = arrayList4.get(i);
                    i++;
                    Container container9 = (Container) obj6;
                    String str2 = this.TAG;
                    String name = container9.getName();
                    Container parent4 = container9.getParent();
                    Log.d(str2, "addedContainer: " + name + " parent: " + (parent4 != null ? parent4.getName() : null));
                    Map<Container, List<Container>> map3 = this.nodeRoots;
                    Container container10 = this.splitRoot;
                    if (container10 == null) {
                        container10 = null;
                    }
                    List<Container> list8 = map3.get(container10);
                    if (list8 != null && !list8.contains(container9) && container9.getParent() != null) {
                        String str3 = this.TAG;
                        Map<Container, List<Container>> map4 = this.nodeRoots;
                        Container container11 = this.splitRoot;
                        if (container11 == null) {
                            container11 = null;
                        }
                        List<Container> list9 = map4.get(container11);
                        Log.d(str3, "node container? " + (list9 != null && list9.contains(container9)));
                        parent = container9.getParent();
                    }
                }
                Map<Container, List<Container>> map5 = this.nodeRoots;
                Container container12 = this.splitRoot;
                if (container12 == null) {
                    container12 = null;
                }
                List<Container> list10 = map5.get(container12);
                if (list10 != null) {
                    Iterator<T> it = list10.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        Container container13 = (Container) next;
                        if (!container13.getChildren().isEmpty() && !container13.equals(parent)) {
                            break;
                        }
                    }
                    container = (Container) next;
                } else {
                    container = null;
                }
                Log.d(this.TAG, "currentNodeRoot: " + container + " addedNodeRoot: " + parent);
                if (container != null && parent != null && this.activeContainerCount == 1) {
                    Log.d(this.TAG, "assuming launch adjacent");
                    Container container14 = container;
                    WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                    SplitDividerController splitDividerController = this.splitDividerController;
                    if (splitDividerController == null) {
                        splitDividerController = null;
                    }
                    Container container15 = this.splitRoot;
                    if (container15 == null) {
                        container15 = null;
                    }
                    RectF bounds = container15.getProps().getBounds();
                    Rect rect = new Rect();
                    bounds.roundOut(rect);
                    splitDividerController.updateDividers(2, rect, this.isLeftRightSplit);
                    Container container16 = this.splitRoot;
                    layoutChildren$default(this, (container16 == null ? null : container16).getProps().getBounds(), CollectionsKt__CollectionsKt.listOf((Object[]) new WindowContainerToken[]{container14.getToken(), parent.getToken()}), windowContainerTransaction, false, 8, null);
                    this.hierarchy.getUpdate().wm("resize split node roots launchAdj", 6, windowContainerTransaction);
                }
                this.buttonLaunch = false;
            }
        }
        if (animationPlan == null || !this.mUseTransitions) {
            return;
        }
        applySplitAnimation(CollectionsKt___CollectionsKt.plus((Collection) list3, (Iterable) list4), hierarchySnapshot, animationPlan);
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void containersRemoved(Mode.UpdateContext updateContext, List<? extends Container> list, List<? extends Container> list2, HierarchySnapshot hierarchySnapshot, AnimationPlan animationPlan) {
        if (list.isEmpty() && list2.isEmpty()) {
            Log.d(this.TAG, "containersRemoved no valid changes");
            return;
        }
        Log.d(this.TAG, "containersRemoved leavingContainers: " + list + "\nremovedContainers: " + list2);
        if (animationPlan == null || !this.mUseTransitions) {
            return;
        }
        applySplitAnimation(list, hierarchySnapshot, animationPlan);
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void onShellCommand(int i, List<String> list, PrintWriter printWriter) {
        String str = (String) CollectionsKt__MutableCollectionsKt.removeFirst(list);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (Intrinsics.areEqual(lowerCase, "launch_new_activity")) {
            removeAllContainers(i);
            addContainersAndLaunch(1);
            return;
        }
        if (!Intrinsics.areEqual(lowerCase, "move_focused_task")) {
            printWriter.println("Unknown action: ".concat(str));
            return;
        }
        ContainerProperties props = this.hierarchy.getRoot().getProps();
        if (props == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type com.android.wm.shell.hierarchy.properties.RootContainerProperties");
            return;
        }
        int globallyFocusedTaskId = ((RootContainerProperties) props).getFocusState().getGloballyFocusedTaskId();
        Container task = this.hierarchy.getTask(globallyFocusedTaskId);
        if (task == null) {
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m("No task with id=", globallyFocusedTaskId, printWriter);
            return;
        }
        if (!Intrinsics.areEqual(HierarchyUtils.Companion.getMode(task), this)) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            requestEnterMode(task, new Mode.EnterRequestContext(i), windowContainerTransaction);
            this.hierarchy.getUpdate().wm(KeyguardLogger$$ExternalSyntheticOutline0.m("Moving focused task ", globallyFocusedTaskId, " into ", getId()), 6, windowContainerTransaction);
        } else {
            printWriter.println("Task id=" + globallyFocusedTaskId + " is already associated with " + getId());
        }
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void prepareForDisplay(Mode.UpdateContext updateContext, Container container) {
        Log.d(this.TAG, "prepareForDisplay: " + container);
        Context contextCreateWindowContext = container.displayProps().createWindowContext(this.appContext);
        ContainerProperties props = container.getProps();
        if (props == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type com.android.wm.shell.hierarchy.properties.DisplayContainerProperties");
            return;
        }
        int displayId = ((DisplayContainerProperties) props).getDisplayId();
        this.splitRoot = this.hierarchy.getUpdate().createTask(new TaskCreationParams.Builder().setName("SplitMode_" + displayId).setDisplayId(displayId).setWindowingMode(1).build(), this);
        Map<Integer, Container> map = this.rootsPerDisplay;
        Integer numValueOf = Integer.valueOf(displayId);
        Container container2 = this.splitRoot;
        if (container2 == null) {
            container2 = null;
        }
        map.put(numValueOf, container2);
        Map<Container, List<Container>> map2 = this.nodeRoots;
        Container container3 = this.splitRoot;
        if (container3 == null) {
            container3 = null;
        }
        map2.put(container3, new ArrayList());
        ContainerProperties props2 = container.getProps();
        if (props2 == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type com.android.wm.shell.hierarchy.properties.DisplayContainerProperties");
            return;
        }
        updateLeftRightSplit((DisplayContainerProperties) props2);
        this.splitDividerController = new SplitDividerController(this.appContext, createDividerWindowManager("VerticalDivider"), createDividerWindowManager("HorizontalDivider"), new SplitDividerController.DividerCallback() { // from class: com.android.wm.shell.hierarchy.experimental.testsplit.SplitMode.prepareForDisplay.1
            @Override // com.android.wm.shell.hierarchy.experimental.testsplit.SplitDividerController.DividerCallback
            public int getActiveContainerCount() {
                return SplitMode.this.activeContainerCount;
            }

            @Override // com.android.wm.shell.hierarchy.experimental.testsplit.SplitDividerController.DividerCallback
            public Container getSplitRoot() {
                Container container4 = SplitMode.this.splitRoot;
                if (container4 == null) {
                    return null;
                }
                return container4;
            }

            @Override // com.android.wm.shell.hierarchy.experimental.testsplit.SplitDividerController.DividerCallback
            public boolean isLeftRightSplit() {
                return SplitMode.this.isLeftRightSplit;
            }

            @Override // com.android.wm.shell.hierarchy.experimental.testsplit.SplitDividerController.DividerCallback
            public void onDismiss(List<Integer> list, WindowContainerTransaction windowContainerTransaction) {
                SplitMode.this.handleDismissInternal(list, windowContainerTransaction);
            }

            @Override // com.android.wm.shell.hierarchy.experimental.testsplit.SplitDividerController.DividerCallback
            public void onLayoutNeeded(boolean z, WindowContainerTransaction windowContainerTransaction) {
                ContainerProperties props3;
                List list = (List) SplitMode.this.nodeRoots.get(getSplitRoot());
                if (list != null && getActiveContainerCount() > 0) {
                    List listTake = CollectionsKt___CollectionsKt.take(list, getActiveContainerCount());
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
                    Iterator it = listTake.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Container) it.next()).getToken());
                    }
                    Container splitRoot = getSplitRoot();
                    RectF bounds = (splitRoot == null || (props3 = splitRoot.getProps()) == null) ? null : props3.getBounds();
                    if (bounds != null) {
                        SplitMode.this.layoutChildren(bounds, arrayList, windowContainerTransaction, z);
                    }
                }
                SplitMode splitMode = SplitMode.this;
                if (z) {
                    splitMode.hierarchy.getUpdate().wm("divider drag finish", 6, windowContainerTransaction);
                } else {
                    splitMode.hierarchy.getUpdate().wm("divider drag", 0, windowContainerTransaction);
                }
            }
        });
        Map<Container, List<Container>> map3 = this.nodeRoots;
        Container container4 = this.splitRoot;
        if (container4 == null) {
            container4 = null;
        }
        List<Container> list = map3.get(container4);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        Container container5 = this.splitRoot;
        if (container5 == null) {
            container5 = null;
        }
        windowContainerTransaction.reorder(container5.getToken(), true);
        for (int i = 0; i < 3; i++) {
            Container containerCreateTask$default = HierarchyUpdateRequester.createTask$default(this.hierarchy.getUpdate(), new TaskCreationParams.Builder().setName("SplitMode_NodeRoot_" + i + "_display_" + displayId).setDisplayId(displayId).setWindowingMode(6).build(), null, 2, null);
            Log.d(this.TAG, "nodeRoot created: " + containerCreateTask$default + " ");
            if (list != null) {
                list.add(containerCreateTask$default);
            }
            WindowContainerToken token = containerCreateTask$default.getToken();
            Container container6 = this.splitRoot;
            if (container6 == null) {
                container6 = null;
            }
            windowContainerTransaction.reparent(token, container6.getToken(), true);
        }
        Log.d(this.TAG, "nodeRoots: " + (list != null ? Integer.valueOf(list.size()) : null) + " ");
        list.getClass();
        windowContainerTransaction.setAdjacentRoots(new WindowContainerToken[]{list.get(0).getToken(), list.get(1).getToken(), list.get(2).getToken()});
        windowContainerTransaction.setLaunchAdjacentFlagRoot(list.get(1).getToken());
        this.hierarchy.getUpdate().wm("add child container", 6, windowContainerTransaction);
        setupOverlay(updateContext, displayId, contextCreateWindowContext);
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public boolean requestEnterMode(Container container, Mode.EnterRequestContext enterRequestContext, WindowContainerTransaction windowContainerTransaction) {
        List<Container> list;
        Log.d(this.TAG, "requestEnter: " + container);
        int displayId = enterRequestContext.getDisplayId();
        Container container2 = this.rootsPerDisplay.get(Integer.valueOf(displayId));
        if (container2 == null || (list = this.nodeRoots.get(container2)) == null || list.isEmpty()) {
            return false;
        }
        cleanupSplitContent(displayId, windowContainerTransaction, container);
        Container container3 = list.get(0);
        windowContainerTransaction.reparent(container.getToken(), container3.getToken(), true);
        windowContainerTransaction.setBounds(container.getToken(), new Rect());
        windowContainerTransaction.reorder(container2.getToken(), true);
        RectF bounds = container2.getProps().getBounds();
        SplitDividerController splitDividerController = this.splitDividerController;
        if (splitDividerController == null) {
            splitDividerController = null;
        }
        Rect rect = new Rect();
        bounds.roundOut(rect);
        splitDividerController.updateDividers(1, rect, this.isLeftRightSplit);
        layoutChildren$default(this, bounds, CollectionsKt__CollectionsJVMKt.listOf(container3.getToken()), windowContainerTransaction, false, 8, null);
        return true;
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void requestUpdateForDisplayChange(Container container, DisplayContainerProperties displayContainerProperties, DisplayContainerProperties displayContainerProperties2, WindowContainerTransaction windowContainerTransaction) {
        Log.d(this.TAG, "requestUpdateForDisplayChange: " + displayContainerProperties + " -> " + displayContainerProperties2);
        updateLeftRightSplit(displayContainerProperties2);
        Iterable iterable = (Iterable) MapsKt__MapsKt.getValue(this.nodeRoots, (Container) MapsKt__MapsKt.getValue(this.rootsPerDisplay, Integer.valueOf(displayContainerProperties.getDisplayId())));
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!((Container) obj).getChildren().isEmpty()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((Container) obj2).getToken());
        }
        if (arrayList2.isEmpty()) {
            Log.d(this.TAG, "No roots to remove");
            return;
        }
        SplitDividerController splitDividerController = this.splitDividerController;
        if (splitDividerController == null) {
            splitDividerController = null;
        }
        int size2 = arrayList2.size();
        RectF bounds = displayContainerProperties2.getBounds();
        Rect rect = new Rect();
        bounds.roundOut(rect);
        splitDividerController.updateDividers(size2, rect, this.isLeftRightSplit);
        layoutChildren$default(this, displayContainerProperties2.getBounds(), arrayList2, windowContainerTransaction, false, 8, null);
    }
}
