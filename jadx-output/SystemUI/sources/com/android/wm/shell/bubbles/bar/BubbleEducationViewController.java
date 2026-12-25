package com.android.wm.shell.bubbles.bar;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BubbleEducationController;
import com.android.wm.shell.bubbles.BubblePopupViewExtKt;
import com.android.wm.shell.bubbles.BubbleViewProvider;
import com.android.wm.shell.shared.TypefaceUtils;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.bubbles.BubblePopupDrawable;
import com.android.wm.shell.shared.bubbles.BubblePopupView;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleEducationViewController {
    private static final float EDU_SCALE_HIDDEN = 0.5f;
    private PhysicsAnimator<BubblePopupView> animator;
    private final Context context;
    private final Lazy controller$delegate;
    private BubblePopupView educationView;
    private final Listener listener;
    private ViewGroup rootView;
    private final Lazy scrimView$delegate;
    private final Lazy springConfig$delegate = LazyKt__LazyJVMKt.lazy(new BubbleEducationViewController$$ExternalSyntheticLambda0(3));
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "Bubbles";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
        void onEducationVisibilityChanged(boolean z);
    }

    public BubbleEducationViewController(Context context, Listener listener) {
        this.context = context;
        this.listener = listener;
        BubbleEducationViewController$$ExternalSyntheticLambda2 bubbleEducationViewController$$ExternalSyntheticLambda2 = new BubbleEducationViewController$$ExternalSyntheticLambda2(1);
        bubbleEducationViewController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.scrimView$delegate = LazyKt__LazyJVMKt.lazy(bubbleEducationViewController$$ExternalSyntheticLambda2);
        BubbleEducationViewController$$ExternalSyntheticLambda2 bubbleEducationViewController$$ExternalSyntheticLambda22 = new BubbleEducationViewController$$ExternalSyntheticLambda2(2);
        bubbleEducationViewController$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.controller$delegate = LazyKt__LazyJVMKt.lazy(bubbleEducationViewController$$ExternalSyntheticLambda22);
    }

    private final void animateTransition(boolean z, Function0 function0) {
        PhysicsAnimator<BubblePopupView> physicsAnimatorWithEndActions;
        PhysicsAnimator<BubblePopupView> physicsAnimator = this.animator;
        if (physicsAnimator != null) {
            PhysicsAnimator<BubblePopupView> physicsAnimatorSpring = physicsAnimator.spring(DynamicAnimation.ALPHA, z ? 1.0f : 0.0f);
            if (physicsAnimatorSpring != null) {
                PhysicsAnimator<BubblePopupView> physicsAnimatorSpring2 = physicsAnimatorSpring.spring(DynamicAnimation.SCALE_X, z ? 1.0f : 0.5f);
                if (physicsAnimatorSpring2 != null) {
                    PhysicsAnimator<BubblePopupView> physicsAnimatorSpring3 = physicsAnimatorSpring2.spring(DynamicAnimation.SCALE_Y, z ? 1.0f : 0.5f);
                    if (physicsAnimatorSpring3 != null && (physicsAnimatorWithEndActions = physicsAnimatorSpring3.withEndActions(function0)) != null) {
                        physicsAnimatorWithEndActions.start();
                        return;
                    }
                }
            }
        }
        function0.invoke();
    }

    private final void cleanUp() {
        log(new BubbleEducationViewController$$ExternalSyntheticLambda0(1));
        ViewGroup viewGroup = this.rootView;
        if (viewGroup != null) {
            viewGroup.removeView(this.educationView);
        }
        ViewGroup viewGroup2 = this.rootView;
        if (viewGroup2 != null) {
            viewGroup2.removeView(getScrimView());
        }
        this.educationView = null;
        this.rootView = null;
        this.animator = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cleanUp$lambda$16() {
        return "cleanUp";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BubbleEducationController controller_delegate$lambda$3(BubbleEducationViewController bubbleEducationViewController) {
        return new BubbleEducationController(bubbleEducationViewController.context);
    }

    private final PhysicsAnimator<BubblePopupView> createAnimator() {
        BubblePopupView bubblePopupView = this.educationView;
        if (bubblePopupView == null) {
            return null;
        }
        PhysicsAnimator<BubblePopupView> companion = PhysicsAnimator.Companion.getInstance(bubblePopupView);
        companion.setDefaultSpringConfig(getSpringConfig());
        return companion;
    }

    private final BubblePopupView createEducationView(int i, ViewGroup viewGroup) {
        BubblePopupView bubblePopupView = (BubblePopupView) LayoutInflater.from(this.context).inflate(i, viewGroup, false);
        BubblePopupViewExtKt.setup(bubblePopupView);
        bubblePopupView.setAlpha(0.0f);
        bubblePopupView.setScaleX(0.5f);
        bubblePopupView.setScaleY(0.5f);
        return bubblePopupView;
    }

    private final BubbleEducationController getController() {
        return (BubbleEducationController) this.controller$delegate.getValue();
    }

    private final View getScrimView() {
        return (View) this.scrimView$delegate.getValue();
    }

    private final PhysicsAnimator.SpringConfig getSpringConfig() {
        return (PhysicsAnimator.SpringConfig) this.springConfig$delegate.getValue();
    }

    public static /* synthetic */ void hideEducation$default(BubbleEducationViewController bubbleEducationViewController, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new BubbleEducationViewController$$ExternalSyntheticLambda0(0);
        }
        bubbleEducationViewController.hideEducation(z, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String hideEducation$lambda$5(boolean z) {
        return KeyguardLogger$$ExternalSyntheticOutline0.m("hideEducation animated: ", z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hideEducation$lambda$6(BubbleEducationViewController bubbleEducationViewController, Function0 function0) {
        bubbleEducationViewController.cleanUp();
        function0.invoke();
        bubbleEducationViewController.listener.onEducationVisibilityChanged(false);
        return Unit.INSTANCE;
    }

    private final void log(Function0 function0) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String maybeShowManageEducation$lambda$11(BubbleViewProvider bubbleViewProvider) {
        return "maybeShowManageEducation bubble: " + bubbleViewProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View scrimView_delegate$lambda$2(final BubbleEducationViewController bubbleEducationViewController) {
        View view = new View(bubbleEducationViewController.context);
        view.setImportantForAccessibility(2);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.bubbles.bar.BubbleEducationViewController$scrimView$2$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BubbleEducationViewController.hideEducation$default(this.this$0, true, null, 2, null);
            }
        });
        return view;
    }

    private final void showManageEducation(ViewGroup viewGroup) {
        int i = 0;
        hideEducation$default(this, false, null, 2, null);
        log(new BubbleEducationViewController$$ExternalSyntheticLambda0(2));
        BubblePopupView bubblePopupViewCreateEducationView = createEducationView(R.layout.bubble_bar_manage_education, viewGroup);
        TypefaceUtils.Companion companion = TypefaceUtils.Companion;
        TypefaceUtils.Companion.setTypeface$default(companion, (TextView) bubblePopupViewCreateEducationView.findViewById(R.id.education_manage_title), TypefaceUtils.FontFamily.GSF_HEADLINE_SMALL_EMPHASIZED, 0, 4, null);
        TypefaceUtils.Companion.setTypeface$default(companion, (TextView) bubblePopupViewCreateEducationView.findViewById(R.id.education_manage_text), TypefaceUtils.FontFamily.GSF_BODY_MEDIUM, 0, 4, null);
        bubblePopupViewCreateEducationView.setPivotY(0.0f);
        if (!bubblePopupViewCreateEducationView.isLaidOut() || bubblePopupViewCreateEducationView.isLayoutRequested()) {
            bubblePopupViewCreateEducationView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.android.wm.shell.bubbles.bar.BubbleEducationViewController$showManageEducation$lambda$14$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    view.removeOnLayoutChangeListener(this);
                    view.setPivotX(view.getWidth() / 2.0f);
                }
            });
        } else {
            bubblePopupViewCreateEducationView.setPivotX(bubblePopupViewCreateEducationView.getWidth() / 2.0f);
        }
        bubblePopupViewCreateEducationView.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.bubbles.bar.BubbleEducationViewController$showManageEducation$2$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BubbleEducationViewController.hideEducation$default(this.this$0, true, null, 2, null);
            }
        });
        this.educationView = bubblePopupViewCreateEducationView;
        this.rootView = viewGroup;
        this.animator = createAnimator();
        viewGroup.addView(getScrimView());
        viewGroup.addView(this.educationView);
        BubbleEducationViewController$$ExternalSyntheticLambda2 bubbleEducationViewController$$ExternalSyntheticLambda2 = new BubbleEducationViewController$$ExternalSyntheticLambda2(i);
        bubbleEducationViewController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        animateTransition(true, bubbleEducationViewController$$ExternalSyntheticLambda2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String showManageEducation$lambda$12() {
        return "showManageEducation";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showManageEducation$lambda$15(BubbleEducationViewController bubbleEducationViewController) {
        bubbleEducationViewController.getController().setHasSeenManageEducation(true);
        bubbleEducationViewController.listener.onEducationVisibilityChanged(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showStackEducation$lambda$10(BubbleEducationViewController bubbleEducationViewController) {
        bubbleEducationViewController.getController().setHasSeenStackEducation(true);
        bubbleEducationViewController.listener.onEducationVisibilityChanged(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String showStackEducation$lambda$7(Point point) {
        return "showStackEducation at: " + point;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhysicsAnimator.SpringConfig springConfig_delegate$lambda$0() {
        return new PhysicsAnimator.SpringConfig(1500.0f, 0.75f);
    }

    private final void updateEducationPosition(BubblePopupView bubblePopupView, Point point, Rect rect) {
        BubblePopupDrawable.Config config;
        BubblePopupDrawable popupDrawable = bubblePopupView.getPopupDrawable();
        int iRoundToInt = (popupDrawable == null || (config = popupDrawable.getConfig()) == null) ? 0 : MathKt.roundToInt((config.getArrowWidth() / 2.0f) + config.getCornerRadius());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bubblePopupView.getLayoutParams();
        layoutParams.bottomMargin = rect.bottom - point.y;
        if (point.x < rect.centerX()) {
            layoutParams.leftMargin = point.x - iRoundToInt;
            layoutParams.gravity = 83;
            bubblePopupView.setArrowPosition(BubblePopupDrawable.ArrowPosition.Start.INSTANCE);
        } else {
            layoutParams.rightMargin = (rect.right - point.x) - iRoundToInt;
            layoutParams.gravity = 85;
            bubblePopupView.setArrowPosition(BubblePopupDrawable.ArrowPosition.End.INSTANCE);
        }
        bubblePopupView.setLayoutParams(layoutParams);
    }

    public final void hideEducation(boolean z, Function0 function0) {
        BubbleEducationViewController$$ExternalSyntheticLambda6 bubbleEducationViewController$$ExternalSyntheticLambda6 = new BubbleEducationViewController$$ExternalSyntheticLambda6();
        bubbleEducationViewController$$ExternalSyntheticLambda6.f$0 = z;
        VarHandle.storeStoreFence();
        log(bubbleEducationViewController$$ExternalSyntheticLambda6);
        if (!z) {
            cleanUp();
            function0.invoke();
            this.listener.onEducationVisibilityChanged(false);
        } else {
            BubbleEducationViewController$$ExternalSyntheticLambda7 bubbleEducationViewController$$ExternalSyntheticLambda7 = new BubbleEducationViewController$$ExternalSyntheticLambda7();
            bubbleEducationViewController$$ExternalSyntheticLambda7.f$0 = this;
            bubbleEducationViewController$$ExternalSyntheticLambda7.f$1 = function0;
            VarHandle.storeStoreFence();
            animateTransition(false, bubbleEducationViewController$$ExternalSyntheticLambda7);
        }
    }

    public final boolean isEducationVisible() {
        return (this.educationView == null || this.rootView == null) ? false : true;
    }

    public final void maybeShowManageEducation(BubbleViewProvider bubbleViewProvider, ViewGroup viewGroup) {
        BubbleEducationViewController$$ExternalSyntheticLambda8 bubbleEducationViewController$$ExternalSyntheticLambda8 = new BubbleEducationViewController$$ExternalSyntheticLambda8(1);
        bubbleEducationViewController$$ExternalSyntheticLambda8.f$0 = bubbleViewProvider;
        VarHandle.storeStoreFence();
        log(bubbleEducationViewController$$ExternalSyntheticLambda8);
        if (getController().shouldShowManageEducation(bubbleViewProvider)) {
            showManageEducation(viewGroup);
        }
    }

    public final void showStackEducation(final Point point, ViewGroup viewGroup, final Function0 function0) {
        BubblePopupDrawable.Config config;
        hideEducation$default(this, false, null, 2, null);
        BubbleEducationViewController$$ExternalSyntheticLambda8 bubbleEducationViewController$$ExternalSyntheticLambda8 = new BubbleEducationViewController$$ExternalSyntheticLambda8(0);
        bubbleEducationViewController$$ExternalSyntheticLambda8.f$0 = point;
        VarHandle.storeStoreFence();
        log(bubbleEducationViewController$$ExternalSyntheticLambda8);
        final Rect rect = new Rect();
        viewGroup.getBoundsOnScreen(rect);
        BubblePopupView bubblePopupViewCreateEducationView = createEducationView(R.layout.bubble_bar_stack_education, viewGroup);
        TypefaceUtils.Companion companion = TypefaceUtils.Companion;
        TypefaceUtils.Companion.setTypeface$default(companion, (TextView) bubblePopupViewCreateEducationView.findViewById(R.id.education_title), TypefaceUtils.FontFamily.GSF_HEADLINE_SMALL_EMPHASIZED, 0, 4, null);
        TypefaceUtils.Companion.setTypeface$default(companion, (TextView) bubblePopupViewCreateEducationView.findViewById(R.id.education_text), TypefaceUtils.FontFamily.GSF_BODY_MEDIUM, 0, 4, null);
        bubblePopupViewCreateEducationView.setArrowDirection(BubblePopupDrawable.ArrowDirection.DOWN);
        updateEducationPosition(bubblePopupViewCreateEducationView, point, rect);
        BubblePopupDrawable popupDrawable = bubblePopupViewCreateEducationView.getPopupDrawable();
        final float cornerRadius = (popupDrawable == null || (config = popupDrawable.getConfig()) == null) ? 0.0f : config.getCornerRadius();
        if (!bubblePopupViewCreateEducationView.isLaidOut() || bubblePopupViewCreateEducationView.isLayoutRequested()) {
            bubblePopupViewCreateEducationView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.android.wm.shell.bubbles.bar.BubbleEducationViewController$showStackEducation$lambda$9$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    view.removeOnLayoutChangeListener(this);
                    view.setPivotX(point.x < rect.centerX() ? cornerRadius : view.getWidth() - cornerRadius);
                    view.setPivotY(view.getHeight());
                }
            });
        } else {
            if (point.x >= rect.centerX()) {
                cornerRadius = bubblePopupViewCreateEducationView.getWidth() - cornerRadius;
            }
            bubblePopupViewCreateEducationView.setPivotX(cornerRadius);
            bubblePopupViewCreateEducationView.setPivotY(bubblePopupViewCreateEducationView.getHeight());
        }
        bubblePopupViewCreateEducationView.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.bubbles.bar.BubbleEducationViewController$showStackEducation$2$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        this.educationView = bubblePopupViewCreateEducationView;
        this.rootView = viewGroup;
        this.animator = createAnimator();
        viewGroup.addView(getScrimView());
        viewGroup.addView(this.educationView);
        BubbleEducationViewController$$ExternalSyntheticLambda2 bubbleEducationViewController$$ExternalSyntheticLambda2 = new BubbleEducationViewController$$ExternalSyntheticLambda2(3);
        bubbleEducationViewController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        animateTransition(true, bubbleEducationViewController$$ExternalSyntheticLambda2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void hideEducation(boolean z) {
        hideEducation$default(this, z, null, 2, null);
    }
}
