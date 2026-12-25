package com.android.wm.shell.bubbles;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.internal.util.ContrastColorUtil;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.TypefaceUtils;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StackEducationView extends LinearLayout {
    private static final long ANIMATE_DURATION = 200;
    private static final long ANIMATE_DURATION_SHORT = 40;
    public static final Companion Companion = new Companion(null);
    public static final String PREF_STACK_EDUCATION = "HasSeenBubblesOnboarding";
    private final Lazy descTextView$delegate;
    private boolean isHiding;
    private final Manager manager;
    private final BubblePositioner positioner;
    private final Lazy titleTextView$delegate;
    private final Lazy view$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Manager {
        void updateWindowFlagsForBackpress(boolean z);
    }

    public StackEducationView(Context context, BubblePositioner bubblePositioner, Manager manager) {
        super(context);
        this.positioner = bubblePositioner;
        this.manager = manager;
        StackEducationView$$ExternalSyntheticLambda0 stackEducationView$$ExternalSyntheticLambda0 = new StackEducationView$$ExternalSyntheticLambda0(0);
        stackEducationView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.view$delegate = LazyKt__LazyJVMKt.lazy(stackEducationView$$ExternalSyntheticLambda0);
        StackEducationView$$ExternalSyntheticLambda0 stackEducationView$$ExternalSyntheticLambda02 = new StackEducationView$$ExternalSyntheticLambda0(1);
        stackEducationView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.titleTextView$delegate = LazyKt__LazyJVMKt.lazy(stackEducationView$$ExternalSyntheticLambda02);
        StackEducationView$$ExternalSyntheticLambda0 stackEducationView$$ExternalSyntheticLambda03 = new StackEducationView$$ExternalSyntheticLambda0(2);
        stackEducationView$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.descTextView$delegate = LazyKt__LazyJVMKt.lazy(stackEducationView$$ExternalSyntheticLambda03);
        LayoutInflater.from(context).inflate(R.layout.bubble_stack_user_education, this);
        TypefaceUtils.Companion companion = TypefaceUtils.Companion;
        TypefaceUtils.Companion.setTypeface$default(companion, getTitleTextView(), TypefaceUtils.FontFamily.GSF_HEADLINE_SMALL_EMPHASIZED, 0, 4, null);
        TypefaceUtils.Companion.setTypeface$default(companion, getDescTextView(), TypefaceUtils.FontFamily.GSF_BODY_MEDIUM, 0, 4, null);
        setVisibility(8);
        setElevation(getResources().getDimensionPixelSize(R.dimen.bubble_elevation));
        setLayoutDirection(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView descTextView_delegate$lambda$2(StackEducationView stackEducationView) {
        return (TextView) stackEducationView.requireViewById(R.id.stack_education_description);
    }

    private final TextView getDescTextView() {
        return (TextView) this.descTextView$delegate.getValue();
    }

    private final TextView getTitleTextView() {
        return (TextView) this.titleTextView$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getView() {
        return (View) this.view$delegate.getValue();
    }

    private final void setDrawableDirection(boolean z) {
        getView().setBackgroundResource(z ? R.drawable.bubble_stack_user_education_bg : R.drawable.bubble_stack_user_education_bg_rtl);
    }

    private final void setTextColor() {
        TypedArray typedArrayObtainStyledAttributes = ((LinearLayout) this).mContext.obtainStyledAttributes(new int[]{android.R.attr.colorAccent, android.R.attr.textColorPrimaryInverse});
        int color = typedArrayObtainStyledAttributes.getColor(0, -16777216);
        int color2 = typedArrayObtainStyledAttributes.getColor(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        int iEnsureTextContrast = ContrastColorUtil.ensureTextContrast(color2, color, true);
        getTitleTextView().setTextColor(iEnsureTextContrast);
        getDescTextView().setTextColor(iEnsureTextContrast);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView titleTextView_delegate$lambda$1(StackEducationView stackEducationView) {
        return (TextView) stackEducationView.requireViewById(R.id.stack_education_title);
    }

    private final void updateStackEducationSeen() {
        getContext().getSharedPreferences(getContext().getPackageName(), 0).edit().putBoolean("HasSeenBubblesOnboarding", true).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View view_delegate$lambda$0(StackEducationView stackEducationView) {
        return stackEducationView.requireViewById(R.id.stack_education_layout);
    }

    public final void hide(boolean z) {
        if (getVisibility() != 0 || this.isHiding) {
            return;
        }
        this.isHiding = true;
        this.manager.updateWindowFlagsForBackpress(false);
        animate().alpha(0.0f).setDuration(z ? ANIMATE_DURATION_SHORT : 200L).withEndAction(new Runnable() { // from class: com.android.wm.shell.bubbles.StackEducationView.hide.1
            @Override // java.lang.Runnable
            public final void run() {
                StackEducationView.this.setVisibility(8);
            }
        });
    }

    public final boolean isHiding() {
        return this.isHiding;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setFocusableInTouchMode(true);
        setOnKeyListener(new View.OnKeyListener() { // from class: com.android.wm.shell.bubbles.StackEducationView.onAttachedToWindow.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 1 || i != 4 || StackEducationView.this.isHiding()) {
                    return false;
                }
                StackEducationView.this.hide(false);
                return true;
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setOnKeyListener(null);
        this.manager.updateWindowFlagsForBackpress(false);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setLayoutDirection(getResources().getConfiguration().getLayoutDirection());
        setTextColor();
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        setDrawableDirection(i == 0);
    }

    public final boolean show(final PointF pointF) {
        this.isHiding = false;
        if (getVisibility() == 0) {
            return false;
        }
        this.manager.updateWindowFlagsForBackpress(true);
        getLayoutParams().width = (this.positioner.isLargeScreen() || this.positioner.isLandscape()) ? getContext().getResources().getDimensionPixelSize(R.dimen.bubbles_user_education_width) : -1;
        final boolean zIsStackOnLeft = this.positioner.isStackOnLeft(pointF);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getView().getLayoutParams();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bubble_user_education_margin_horizontal);
        marginLayoutParams.leftMargin = zIsStackOnLeft ? 0 : dimensionPixelSize;
        if (!zIsStackOnLeft) {
            dimensionPixelSize = 0;
        }
        marginLayoutParams.rightMargin = dimensionPixelSize;
        final int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.bubble_user_education_stack_padding);
        setAlpha(0.0f);
        setVisibility(0);
        setDrawableDirection(zIsStackOnLeft);
        post(new Runnable() { // from class: com.android.wm.shell.bubbles.StackEducationView.show.2
            @Override // java.lang.Runnable
            public final void run() {
                StackEducationView.this.requestFocus();
                View view = StackEducationView.this.getView();
                boolean z = zIsStackOnLeft;
                StackEducationView stackEducationView = StackEducationView.this;
                int i = dimensionPixelSize2;
                PointF pointF2 = pointF;
                if (z) {
                    view.setPadding(stackEducationView.positioner.getBubbleSize() + i, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
                    view.setTranslationX(0.0f);
                } else {
                    view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), stackEducationView.positioner.getBubbleSize() + i, view.getPaddingBottom());
                    view.setTranslationX((stackEducationView.positioner.getScreenRect().right - view.getWidth()) - i);
                }
                view.setTranslationY((pointF2.y + (stackEducationView.positioner.getBubbleSize() / 2)) - (view.getHeight() / 2));
                StackEducationView.this.animate().setDuration(200L).setInterpolator(Interpolators.FAST_OUT_SLOW_IN).alpha(1.0f);
            }
        });
        updateStackEducationSeen();
        return true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
