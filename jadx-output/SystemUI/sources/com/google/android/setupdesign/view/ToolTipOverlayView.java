package com.google.android.setupdesign.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.ToolTipBlobDrawable;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ToolTipOverlayView extends FrameLayout {
    public static final Companion Companion = new Companion();
    private static final Logger logger = new Logger("ToolTipOverlayView");
    public View anchorView;
    private final Lazy isRtl$delegate;
    private Function0 onDismissRequested;
    private FrameLayout parentView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupdesign.view.ToolTipOverlayView$onAttachedToWindow$1, reason: invalid class name */
    public final class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ ToolTipOverlayView this$0;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ToolTipOverlayView toolTipOverlayView = this.this$0;
            if (toolTipOverlayView.anchorView == null || !toolTipOverlayView.getAnchorView().isAttachedToWindow()) {
                ToolTipOverlayView.logger.w("Anchor view is not initialized or not attached to window, skipping layout");
                return true;
            }
            int width = this.this$0.parentView.getWidth();
            int height = this.this$0.parentView.getHeight();
            int i = width < height ? height : width;
            if (width != i || height != i) {
                ViewGroup.LayoutParams layoutParams = this.this$0.parentView.getLayoutParams();
                layoutParams.width = i;
                layoutParams.height = i;
                this.this$0.parentView.setLayoutParams(layoutParams);
                return false;
            }
            this.this$0.getViewTreeObserver().removeOnPreDrawListener(this);
            int[] iArr = new int[2];
            this.this$0.getAnchorView().getLocationOnScreen(iArr);
            int width2 = this.this$0.getAnchorView().getWidth();
            int height2 = this.this$0.getAnchorView().getHeight();
            int[] iArr2 = new int[2];
            this.this$0.getLocationOnScreen(iArr2);
            int i2 = iArr[0] - iArr2[0];
            int i3 = iArr[1] - iArr2[1];
            float f = width2 / 2.0f;
            float f2 = i2 + f;
            float f3 = (height2 / 2.0f) + i3;
            float f4 = i / 2.0f;
            double d = ToolTipOverlayView.access$isRtl(this.this$0) ? -30.0d : 30.0d;
            double radians = Math.toRadians(d);
            double dimension = (f4 - f) - this.this$0.getResources().getDimension(R.dimen.sud_setup_tooltip_diagonal_padding);
            this.this$0.parentView.setX((f2 - f4) - ((float) (Math.sin(radians) * dimension)));
            this.this$0.parentView.setY((f3 - f4) + ((float) (Math.cos(radians) * dimension)));
            float x = f2 - this.this$0.parentView.getX();
            float y = f3 - this.this$0.parentView.getY();
            Drawable background = this.this$0.parentView.getBackground();
            ToolTipBlobDrawable toolTipBlobDrawable = background instanceof ToolTipBlobDrawable ? (ToolTipBlobDrawable) background : null;
            if (toolTipBlobDrawable != null) {
                ToolTipOverlayView toolTipOverlayView2 = this.this$0;
                toolTipBlobDrawable.setAlignmentAngleDeg(d);
                toolTipBlobDrawable.setCutoutCx(x);
                toolTipBlobDrawable.setCutoutCy(y);
                toolTipBlobDrawable.setCutoutRadius(f - toolTipOverlayView2.getAnchorView().getPaddingStart());
            }
            ToolTipOverlayView.access$startEnterAnimation(this.this$0);
            return true;
        }
    }

    public ToolTipOverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.sud_setup_tooltip_overlay, (ViewGroup) this, true);
        this.parentView = (FrameLayout) findViewById(R.id.tool_tip_container);
        MaterialButton materialButton = (MaterialButton) findViewById(R.id.button_primary_tooltip);
        ToolTipOverlayView$$ExternalSyntheticLambda1 toolTipOverlayView$$ExternalSyntheticLambda1 = new ToolTipOverlayView$$ExternalSyntheticLambda1();
        toolTipOverlayView$$ExternalSyntheticLambda1.f$0 = materialButton;
        toolTipOverlayView$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        materialButton.setOnClickListener(toolTipOverlayView$$ExternalSyntheticLambda1);
        ToolTipOverlayView$$ExternalSyntheticLambda2 toolTipOverlayView$$ExternalSyntheticLambda2 = new ToolTipOverlayView$$ExternalSyntheticLambda2();
        toolTipOverlayView$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(toolTipOverlayView$$ExternalSyntheticLambda2);
        this.parentView.setClickable(true);
        ToolTipOverlayView$$ExternalSyntheticLambda3 toolTipOverlayView$$ExternalSyntheticLambda3 = new ToolTipOverlayView$$ExternalSyntheticLambda3();
        toolTipOverlayView$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.isRtl$delegate = LazyKt__LazyJVMKt.lazy(toolTipOverlayView$$ExternalSyntheticLambda3);
    }

    public static final boolean access$isRtl(ToolTipOverlayView toolTipOverlayView) {
        return ((Boolean) toolTipOverlayView.isRtl$delegate.getValue()).booleanValue();
    }

    public static final void access$startEnterAnimation(ToolTipOverlayView toolTipOverlayView) {
        Drawable background = toolTipOverlayView.parentView.getBackground();
        ToolTipBlobDrawable toolTipBlobDrawable = background instanceof ToolTipBlobDrawable ? (ToolTipBlobDrawable) background : null;
        if (toolTipBlobDrawable == null) {
            return;
        }
        toolTipBlobDrawable.setBlobScale(0.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator(0.0f));
        ToolTipOverlayView$$ExternalSyntheticLambda0 toolTipOverlayView$$ExternalSyntheticLambda0 = new ToolTipOverlayView$$ExternalSyntheticLambda0(0);
        toolTipOverlayView$$ExternalSyntheticLambda0.f$0 = toolTipBlobDrawable;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(toolTipOverlayView$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.start();
    }

    public final void animateOut() {
        Drawable background = this.parentView.getBackground();
        ToolTipBlobDrawable toolTipBlobDrawable = background instanceof ToolTipBlobDrawable ? (ToolTipBlobDrawable) background : null;
        if (toolTipBlobDrawable == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(toolTipBlobDrawable.getBlobScale(), 0.0f);
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat.setInterpolator(new AnticipateInterpolator());
        ToolTipOverlayView$$ExternalSyntheticLambda0 toolTipOverlayView$$ExternalSyntheticLambda0 = new ToolTipOverlayView$$ExternalSyntheticLambda0(1);
        toolTipOverlayView$$ExternalSyntheticLambda0.f$0 = toolTipBlobDrawable;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(toolTipOverlayView$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.setupdesign.view.ToolTipOverlayView$animateOut$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Function0 onDismissRequested = this.this$0.getOnDismissRequested();
                if (onDismissRequested != null) {
                    onDismissRequested.invoke();
                }
            }
        });
        valueAnimatorOfFloat.start();
        this.parentView.animate().alpha(0.0f).setDuration(400L).start();
    }

    public final View getAnchorView() {
        View view = this.anchorView;
        if (view != null) {
            return view;
        }
        return null;
    }

    public final Function0 getOnDismissRequested() {
        return this.onDismissRequested;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        logger.atInfo("onAttachToWindow");
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnPreDrawListener(anonymousClass1);
        FrameLayout frameLayout = this.parentView;
        ToolTipBlobDrawable toolTipBlobDrawable = new ToolTipBlobDrawable();
        toolTipBlobDrawable.setColorFilter(new PorterDuffColorFilter(getContext().getColor(R.color.sud_color_secondary_container), PorterDuff.Mode.SRC_IN));
        frameLayout.setBackground(toolTipBlobDrawable);
    }

    public final void setAnchorView(View view) {
        this.anchorView = view;
    }

    public final void setOnDismissRequested(Function0 function0) {
        this.onDismissRequested = function0;
    }

    public final void setPrimaryButtonText(String str) {
        MaterialButton materialButton = (MaterialButton) findViewById(R.id.button_primary_tooltip);
        if (materialButton != null) {
            materialButton.setText(str);
        }
    }

    public final void setPrimaryText(String str) {
        RichTextView richTextView = (RichTextView) findViewById(R.id.text_primary_tooltip);
        if (richTextView != null) {
            richTextView.setText(str);
        }
    }

    public final void setSecondaryText(String str) {
        RichTextView richTextView = (RichTextView) findViewById(R.id.text_secondary_tooltip);
        if (richTextView != null) {
            richTextView.setText(str);
        }
    }

    public ToolTipOverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ ToolTipOverlayView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public ToolTipOverlayView(Context context) {
        this(context, null, 6, 0);
    }
}
