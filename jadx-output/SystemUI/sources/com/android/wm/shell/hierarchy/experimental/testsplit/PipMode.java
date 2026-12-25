package com.android.wm.shell.hierarchy.experimental.testsplit;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.TaskCreationParams;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.containers.ViewOverlayContainer;
import com.android.wm.shell.hierarchy.modes.Mode;
import com.android.wm.shell.hierarchy.modes.handheld.HandheldModeRequester;
import com.android.wm.shell.hierarchy.properties.ContainerProperties;
import com.android.wm.shell.hierarchy.properties.DisplayContainerProperties;
import com.android.wm.shell.hierarchy.properties.TaskContainerProperties;
import com.android.wm.shell.hierarchy.updates.HierarchyChangeFlags;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import com.android.wm.shell.hierarchy.updates.SavedContainerState;
import com.android.wm.shell.hierarchy.utils.HierarchyUtils;
import com.android.wm.shell.transition.AnimationPlan;
import com.android.wm.shell.transition.DetachResult;
import com.android.wm.shell.transition.ITransitionAnimation;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PipMode implements Mode {
    private Container activeContainer;
    private final Context appContext;
    private final ContainerHierarchy hierarchy;
    private final HandheldModeRequester modeRequester;
    private final String TAG = Reflection.getOrCreateKotlinClass(PipMode.class).getSimpleName();
    private final Map<Integer, Container> rootsPerDisplay = new LinkedHashMap();
    private final Map<WindowContainerToken, ViewOverlayContainer> overlays = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class PipEnterAnimation implements ITransitionAnimation {
        private final HierarchySnapshot snapshot;
        private final Container subject;

        public PipEnterAnimation(Container container, HierarchySnapshot hierarchySnapshot) {
            this.subject = container;
            this.snapshot = hierarchySnapshot;
        }

        @Override // com.android.wm.shell.transition.ITransitionAnimation
        public DetachResult detach(List<WindowContainerToken> list, SurfaceControl.Transaction transaction) {
            return new DetachResult(CollectionsKt__CollectionsKt.emptyList());
        }

        @Override // com.android.wm.shell.transition.ITransitionAnimation
        public String getDebugName() {
            return "PipEnterAnimation";
        }

        public final HierarchySnapshot getSnapshot() {
            return this.snapshot;
        }

        public final Container getSubject() {
            return this.subject;
        }

        @Override // com.android.wm.shell.transition.ITransitionAnimation
        public void start(TransitionInfo transitionInfo, List<? extends WindowAnimationState> list, final ITransitionAnimation.IFinishedCallback iFinishedCallback) {
            ContainerProperties props;
            SavedContainerState savedContainerState = this.snapshot.getSnapshots().get(this.subject);
            final RectF bounds = (savedContainerState == null || (props = savedContainerState.getProps()) == null) ? null : props.getBounds();
            final RectF bounds2 = this.subject.getProps().getBounds();
            Log.d(PipMode.this.TAG, "Anim Start: subject=" + this.subject + " startBounds=" + bounds + " endBounds=" + bounds2);
            final SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            final SurfaceControl leash = this.subject.getLeash();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(700L);
            transaction.show(leash);
            transaction.apply();
            final PipMode pipMode = PipMode.this;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.hierarchy.experimental.testsplit.PipMode$PipEnterAnimation$start$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    RectF rectF = bounds;
                    if (rectF != null && !rectF.isEmpty()) {
                        RectF rectF2 = bounds;
                        float f = rectF2.left;
                        RectF rectF3 = bounds2;
                        float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rectF3.left, f, fFloatValue, f);
                        float f2 = rectF2.top;
                        float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rectF3.top, f2, fFloatValue, f2);
                        float fWidth = rectF2.width();
                        float fWidth2 = bounds2.width();
                        if (fWidth2 < 1.0f) {
                            fWidth2 = 1.0f;
                        }
                        float fWidth3 = ((fWidth2 - bounds.width()) * fFloatValue) + fWidth;
                        float fHeight = bounds.height();
                        float fHeight2 = bounds2.height();
                        if (fHeight2 < 1.0f) {
                            fHeight2 = 1.0f;
                        }
                        float fHeight3 = ((fHeight2 - bounds.height()) * fFloatValue) + fHeight;
                        float fWidth4 = bounds2.width();
                        if (fWidth4 < 1.0f) {
                            fWidth4 = 1.0f;
                        }
                        float f3 = fWidth3 / fWidth4;
                        float fHeight4 = bounds2.height();
                        if (fHeight4 < 1.0f) {
                            fHeight4 = 1.0f;
                        }
                        float f4 = fHeight3 / fHeight4;
                        String str = pipMode.TAG;
                        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("Anim update: f=", fFloatValue, " pos=(", fM, ", ");
                        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, fM2, ") scale=(", f3, ", ");
                        sbM.append(f4);
                        sbM.append(")");
                        Log.d(str, sbM.toString());
                        transaction.setPosition(leash, fM, fM2);
                        transaction.setScale(leash, f3, f4);
                    }
                    transaction.setAlpha(leash, 1.0f);
                    transaction.apply();
                }
            });
            final PipMode pipMode2 = PipMode.this;
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.hierarchy.experimental.testsplit.PipMode$PipEnterAnimation$start$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    Log.d(pipMode2.TAG, "Anim End");
                    SurfaceControl.Transaction transaction2 = transaction;
                    SurfaceControl surfaceControl = leash;
                    RectF rectF = bounds2;
                    transaction2.setPosition(surfaceControl, rectF.left, rectF.top);
                    transaction.setScale(leash, 1.0f, 1.0f);
                    transaction.setAlpha(leash, 1.0f);
                    transaction.apply();
                    transaction.close();
                    iFinishedCallback.onFinished(null);
                }
            });
            valueAnimatorOfFloat.start();
        }
    }

    public PipMode(Context context, ContainerHierarchy containerHierarchy, HandheldModeRequester handheldModeRequester) {
        this.appContext = context;
        this.hierarchy = containerHierarchy;
        this.modeRequester = handheldModeRequester;
    }

    private final FrameLayout createOverlayButton(Context context, String str, int i, final Function0 function0) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(i);
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setTextSize(2, 100.0f);
        frameLayout.addView(textView);
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.hierarchy.experimental.testsplit.PipMode$createOverlayButton$1$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        return frameLayout;
    }

    private final void exitPipMode(Container container) {
        Container container2 = this.activeContainer;
        if (container2 == null) {
            return;
        }
        Log.d(this.TAG, "Exiting PIP mode for " + container2);
        ContainerProperties props = container.getProps();
        if (props == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type com.android.wm.shell.hierarchy.properties.TaskContainerProperties");
            return;
        }
        Container taskDisplayArea = HierarchyUtils.Companion.getTaskDisplayArea(this.hierarchy.getRoot(), ((TaskContainerProperties) props).getTaskInfo().displayId);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.reparent(container2.getToken(), taskDisplayArea != null ? taskDisplayArea.getToken() : null, true);
        windowContainerTransaction.setWindowingMode(container2.getToken(), 1);
        this.overlays.get(container.getToken());
        this.hierarchy.getUpdate().wm("Exit PIP", 6, windowContainerTransaction);
        this.activeContainer = null;
    }

    private final View inflateUi(Context context, Container container) {
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        int iArgb = Color.argb(200, 255, 0, 0);
        PipMode$$ExternalSyntheticLambda1 pipMode$$ExternalSyntheticLambda1 = new PipMode$$ExternalSyntheticLambda1();
        pipMode$$ExternalSyntheticLambda1.f$0 = this;
        pipMode$$ExternalSyntheticLambda1.f$1 = container;
        VarHandle.storeStoreFence();
        FrameLayout frameLayoutCreateOverlayButton = createOverlayButton(context, "CLEAR", iArgb, pipMode$$ExternalSyntheticLambda1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        linearLayout.addView(frameLayoutCreateOverlayButton, layoutParams);
        int iArgb2 = Color.argb(200, 0, 0, 255);
        PipMode$$ExternalSyntheticLambda2 pipMode$$ExternalSyntheticLambda2 = new PipMode$$ExternalSyntheticLambda2();
        pipMode$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        FrameLayout frameLayoutCreateOverlayButton2 = createOverlayButton(context, "SplitMode", iArgb2, pipMode$$ExternalSyntheticLambda2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -1);
        layoutParams2.weight = 1.0f;
        linearLayout.addView(frameLayoutCreateOverlayButton2, layoutParams2);
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit inflateUi$lambda$2(PipMode pipMode, Container container) {
        pipMode.exitPipMode(container);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit inflateUi$lambda$5(PipMode pipMode) {
        Container container = pipMode.activeContainer;
        if (container != null) {
            Container ancestorDisplay = HierarchyUtils.Companion.getAncestorDisplay(container);
            HandheldModeRequester handheldModeRequester = pipMode.modeRequester;
            ancestorDisplay.getClass();
            WindowContainerTransaction windowContainerTransactionRequestEnterSplitMode = handheldModeRequester.requestEnterSplitMode(container, new Mode.EnterRequestContext(ancestorDisplay.displayProps().getDisplayId()));
            if (windowContainerTransactionRequestEnterSplitMode != null) {
                pipMode.hierarchy.getUpdate().wm("PIP back to split", 6, windowContainerTransactionRequestEnterSplitMode);
            }
            pipMode.activeContainer = null;
        }
        return Unit.INSTANCE;
    }

    private final void setupOverlay(Mode.UpdateContext updateContext, Container container, Context context) {
        int i = container.getProps().getConfig().densityDpi;
        WindowContainerToken windowContainerTokenCreateProxy = WindowContainerToken.createProxy(":pip_mode_overlay");
        PipMode$$ExternalSyntheticLambda0 pipMode$$ExternalSyntheticLambda0 = new PipMode$$ExternalSyntheticLambda0();
        pipMode$$ExternalSyntheticLambda0.f$0 = this;
        pipMode$$ExternalSyntheticLambda0.f$1 = container;
        VarHandle.storeStoreFence();
        ViewOverlayContainer viewOverlayContainer = new ViewOverlayContainer(windowContainerTokenCreateProxy, pipMode$$ExternalSyntheticLambda0, null, null, 12, null);
        viewOverlayContainer.setParent(container);
        viewOverlayContainer.initialize(context);
        this.overlays.put(container.getToken(), viewOverlayContainer);
        SurfaceControl.Transaction preTransitionTx = updateContext.getPreTransitionTx();
        preTransitionTx.getClass();
        viewOverlayContainer.getSurface().setLayer(preTransitionTx, Integer.MAX_VALUE).hide(preTransitionTx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View setupOverlay$lambda$0(PipMode pipMode, Container container, Context context, ViewOverlayContainer viewOverlayContainer) {
        return pipMode.inflateUi(context, container);
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void containersChanged(Mode.UpdateContext updateContext, List<? extends Container> list, List<? extends Container> list2, boolean z, HierarchySnapshot hierarchySnapshot, AnimationPlan animationPlan) {
        ViewOverlayContainer viewOverlayContainer;
        Container container = (Container) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) list2));
        if (container == null) {
            return;
        }
        ContainerProperties props = container.getProps();
        if (props == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type com.android.wm.shell.hierarchy.properties.TaskContainerProperties");
            return;
        }
        Container container2 = this.rootsPerDisplay.get(Integer.valueOf(((TaskContainerProperties) props).getTaskInfo().displayId));
        if (container2 == null || (viewOverlayContainer = this.overlays.get(container2.getToken())) == null) {
            return;
        }
        Container container3 = this.activeContainer;
        SurfaceControl.Transaction preTransitionTx = updateContext.getPreTransitionTx();
        if (preTransitionTx == null) {
            return;
        }
        if (container3 == null || !Intrinsics.areEqual(container3.getParent(), container2)) {
            viewOverlayContainer.getSurface().hide(preTransitionTx);
        } else {
            RectF bounds = container2.getProps().getBounds();
            float f = this.appContext.getResources().getDisplayMetrics().density;
            float f2 = (int) (100.0f * f);
            float f3 = bounds.right - f2;
            float f4 = (int) (200.0f * f);
            float f5 = (bounds.bottom - f2) - f4;
            viewOverlayContainer.getSurface().setBounds(preTransitionTx, new RectF(f3 - f4, f5 - ((int) (80.0f * f)), f3, f5)).show(preTransitionTx);
        }
        if (animationPlan != null) {
            HierarchyChangeFlags changes = hierarchySnapshot.getChanges(container);
            boolean z2 = changes.get(1);
            boolean z3 = changes.get(2);
            boolean z4 = changes.get(6);
            if (z2 || z3 || z4) {
                animationPlan.setAnimation(container.getToken(), new PipEnterAnimation(container, hierarchySnapshot));
            }
        }
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void containersRemoved(Mode.UpdateContext updateContext, List<? extends Container> list, List<? extends Container> list2, HierarchySnapshot hierarchySnapshot, AnimationPlan animationPlan) {
        Container container = this.activeContainer;
        if (container == null || !list.contains(container)) {
            return;
        }
        Log.d(this.TAG, "activeContainer leaving PIP, hiding overlay");
        ContainerProperties props = container.getProps();
        if (props == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type com.android.wm.shell.hierarchy.properties.TaskContainerProperties");
            return;
        }
        Container container2 = this.rootsPerDisplay.get(Integer.valueOf(((TaskContainerProperties) props).getTaskInfo().displayId));
        ViewOverlayContainer viewOverlayContainer = container2 != null ? this.overlays.get(container2.getToken()) : null;
        SurfaceControl.Transaction preTransitionTx = updateContext.getPreTransitionTx();
        if (viewOverlayContainer != null && preTransitionTx != null) {
            viewOverlayContainer.getSurface().hide(preTransitionTx);
        }
        this.activeContainer = null;
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void onShellCommand(int i, List<String> list, PrintWriter printWriter) {
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void prepareForDisplay(Mode.UpdateContext updateContext, Container container) {
        ContainerProperties props = container.getProps();
        if (props == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type com.android.wm.shell.hierarchy.properties.DisplayContainerProperties");
            return;
        }
        int displayId = ((DisplayContainerProperties) props).getDisplayId();
        Log.d(this.TAG, "prepareForDisplay: " + displayId);
        Container containerCreateTask = this.hierarchy.getUpdate().createTask(new TaskCreationParams.Builder().setName("PipMode_Root_" + displayId).setDisplayId(displayId).setWindowingMode(6).build(), this);
        this.rootsPerDisplay.put(Integer.valueOf(displayId), containerCreateTask);
        setupOverlay(updateContext, containerCreateTask, container.displayProps().createWindowContext(this.appContext));
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public boolean requestEnterMode(Container container, Mode.EnterRequestContext enterRequestContext, WindowContainerTransaction windowContainerTransaction) {
        Log.d(this.TAG, "Entering PIP mode for " + container);
        Container container2 = this.rootsPerDisplay.get(Integer.valueOf(enterRequestContext.getDisplayId()));
        if (container2 == null) {
            return false;
        }
        windowContainerTransaction.reparent(container.getToken(), container2.getToken(), true);
        windowContainerTransaction.reorder(container2.getToken(), true);
        RectF bounds = container2.getProps().getBounds();
        float f = this.appContext.getResources().getDisplayMetrics().density;
        int i = (int) (200.0f * f);
        float f2 = (int) (100.0f * f);
        float f3 = bounds.right - f2;
        float f4 = bounds.bottom - f2;
        float f5 = i;
        windowContainerTransaction.setBounds(container.getToken(), new Rect((int) (f3 - f5), (int) (f4 - f5), (int) f3, (int) f4));
        this.activeContainer = container;
        return true;
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void requestUpdateForDisplayChange(Container container, DisplayContainerProperties displayContainerProperties, DisplayContainerProperties displayContainerProperties2, WindowContainerTransaction windowContainerTransaction) {
        Container container2;
        Container container3 = this.rootsPerDisplay.get(Integer.valueOf(displayContainerProperties2.getDisplayId()));
        if (container3 == null || (container2 = this.activeContainer) == null || !Intrinsics.areEqual(container2.getParent(), container3)) {
            return;
        }
        RectF bounds = displayContainerProperties2.getBounds();
        int i = (int) (200.0f * this.appContext.getResources().getDisplayMetrics().density);
        float f = bounds.right;
        float f2 = bounds.bottom;
        float f3 = i;
        windowContainerTransaction.setBounds(container2.getToken(), new Rect((int) (f - f3), (int) (f2 - f3), (int) f, (int) f2));
    }
}
