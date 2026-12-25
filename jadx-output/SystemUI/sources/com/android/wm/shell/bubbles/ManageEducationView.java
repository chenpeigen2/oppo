package com.android.wm.shell.bubbles;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.TypefaceUtils;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ManageEducationView extends LinearLayout {
    private static final long ANIMATE_DURATION = 200;
    public static final Companion Companion = new Companion(null);
    public static final String PREF_MANAGED_EDUCATION = "HasSeenBubblesManageOnboarding";
    private BubbleExpandedView bubbleExpandedView;
    private final Lazy gotItButton$delegate;
    private boolean isHiding;
    private final Lazy manageButton$delegate;
    private final Lazy manageView$delegate;
    private final BubblePositioner positioner;
    private Rect realManageButtonRect;

    public ManageEducationView(Context context, BubblePositioner bubblePositioner) {
        super(context);
        this.positioner = bubblePositioner;
        ManageEducationView$$ExternalSyntheticLambda0 manageEducationView$$ExternalSyntheticLambda0 = new ManageEducationView$$ExternalSyntheticLambda0(0);
        manageEducationView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.manageView$delegate = LazyKt__LazyJVMKt.lazy(manageEducationView$$ExternalSyntheticLambda0);
        ManageEducationView$$ExternalSyntheticLambda0 manageEducationView$$ExternalSyntheticLambda02 = new ManageEducationView$$ExternalSyntheticLambda0(1);
        manageEducationView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.manageButton$delegate = LazyKt__LazyJVMKt.lazy(manageEducationView$$ExternalSyntheticLambda02);
        ManageEducationView$$ExternalSyntheticLambda0 manageEducationView$$ExternalSyntheticLambda03 = new ManageEducationView$$ExternalSyntheticLambda0(2);
        manageEducationView$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.gotItButton$delegate = LazyKt__LazyJVMKt.lazy(manageEducationView$$ExternalSyntheticLambda03);
        this.realManageButtonRect = new Rect();
        LayoutInflater.from(context).inflate(R.layout.bubbles_manage_button_education, this);
        TypefaceUtils.Companion companion = TypefaceUtils.Companion;
        TypefaceUtils.Companion.setTypeface$default(companion, (TextView) findViewById(R.id.user_education_title), TypefaceUtils.FontFamily.GSF_HEADLINE_SMALL_EMPHASIZED, 0, 4, null);
        TypefaceUtils.Companion.setTypeface$default(companion, (TextView) findViewById(R.id.user_education_description), TypefaceUtils.FontFamily.GSF_BODY_MEDIUM, 0, 4, null);
        Button manageButton = getManageButton();
        TypefaceUtils.FontFamily fontFamily = TypefaceUtils.FontFamily.GSF_LABEL_LARGE_EMPHASIZED;
        TypefaceUtils.Companion.setTypeface$default(companion, manageButton, fontFamily, 0, 4, null);
        TypefaceUtils.Companion.setTypeface$default(companion, getGotItButton(), fontFamily, 0, 4, null);
        setVisibility(8);
        setElevation(getResources().getDimensionPixelSize(R.dimen.bubble_elevation));
        setLayoutDirection(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Button getGotItButton() {
        return (Button) this.gotItButton$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Button getManageButton() {
        return (Button) this.manageButton$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewGroup getManageView() {
        return (ViewGroup) this.manageView$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Button gotItButton_delegate$lambda$2(ManageEducationView manageEducationView) {
        return (Button) manageEducationView.requireViewById(R.id.got_it);
    }

    private final void layoutManageView(Rect rect, int i, boolean z) throws Resources.NotFoundException {
        boolean z2 = getResources().getConfiguration().getLayoutDirection() == 0;
        if (!this.positioner.isLargeScreen()) {
            z = z2;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bubble_user_education_padding_horizontal);
        setDrawableDirection(z);
        setGravity(z ? 3 : 5);
        getManageView().getLayoutParams().width = (!z2 || z) ? (z2 || !z) ? this.positioner.isLargeScreen() ? -2 : this.positioner.isLandscape() ? getResources().getDimensionPixelSize(R.dimen.bubbles_user_education_width) : -1 : rect.right + i + dimensionPixelSize : this.positioner.getScreenRect().right - ((rect.left - i) - dimensionPixelSize);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getManageView().getLayoutParams();
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bubble_user_education_margin_horizontal);
        marginLayoutParams.leftMargin = z ? 0 : dimensionPixelSize2;
        marginLayoutParams.rightMargin = z ? dimensionPixelSize2 : 0;
        ViewGroup manageView = getManageView();
        int i2 = (z2 && z) ? rect.left - i : dimensionPixelSize;
        if (!z2 && !z) {
            dimensionPixelSize = (this.positioner.getScreenRect().right - rect.right) - i;
        }
        manageView.setPadding(i2, manageView.getPaddingTop(), dimensionPixelSize, manageView.getPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Button manageButton_delegate$lambda$1(ManageEducationView manageEducationView) {
        return (Button) manageEducationView.requireViewById(R.id.manage_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewGroup manageView_delegate$lambda$0(ManageEducationView manageEducationView) {
        return (ViewGroup) manageEducationView.requireViewById(R.id.manage_education_view);
    }

    private final void setButtonColor() {
        TypedArray typedArrayObtainStyledAttributes = ((LinearLayout) this).mContext.obtainStyledAttributes(new int[]{android.R.^attr-private.clickColor});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        getManageButton().setTextColor(((LinearLayout) this).mContext.getColor(android.R.color.system_neutral1_900));
        getManageButton().setBackgroundDrawable(new ColorDrawable(color));
        getGotItButton().setBackgroundDrawable(new ColorDrawable(color));
    }

    private final void setDrawableDirection(boolean z) {
        getManageView().setBackgroundResource(z ? R.drawable.bubble_stack_user_education_bg : R.drawable.bubble_stack_user_education_bg_rtl);
    }

    private final void updateManageEducationSeen() {
        getContext().getSharedPreferences(getContext().getPackageName(), 0).edit().putBoolean("HasSeenBubblesManageOnboarding", true).apply();
    }

    public final void hide() {
        TaskView taskView;
        BubbleExpandedView bubbleExpandedView = this.bubbleExpandedView;
        if (bubbleExpandedView != null && (taskView = bubbleExpandedView.getTaskView()) != null) {
            taskView.setObscuredTouchRect(null);
        }
        if (getVisibility() != 0 || this.isHiding) {
            return;
        }
        animate().withStartAction(new Runnable() { // from class: com.android.wm.shell.bubbles.ManageEducationView.hide.1
            @Override // java.lang.Runnable
            public final void run() {
                ManageEducationView.this.isHiding = true;
            }
        }).alpha(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: com.android.wm.shell.bubbles.ManageEducationView.hide.2
            @Override // java.lang.Runnable
            public final void run() {
                ManageEducationView.this.isHiding = false;
                ManageEducationView.this.setVisibility(8);
            }
        });
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setLayoutDirection(getResources().getConfiguration().getLayoutDirection());
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        setDrawableDirection(i == 0);
    }

    public final void show(final BubbleExpandedView bubbleExpandedView, boolean z) {
        setButtonColor();
        if (getVisibility() == 0) {
            return;
        }
        this.bubbleExpandedView = bubbleExpandedView;
        TaskView taskView = bubbleExpandedView.getTaskView();
        if (taskView != null) {
            taskView.setObscuredTouchRect(new Rect(this.positioner.getScreenRect()));
        }
        setAlpha(0.0f);
        setVisibility(0);
        bubbleExpandedView.getManageButtonBoundsOnScreen(this.realManageButtonRect);
        layoutManageView(this.realManageButtonRect, bubbleExpandedView.getManageButtonMargin(), z);
        post(new Runnable() { // from class: com.android.wm.shell.bubbles.ManageEducationView.show.1
            @Override // java.lang.Runnable
            public final void run() {
                Button manageButton = ManageEducationView.this.getManageButton();
                final ManageEducationView manageEducationView = ManageEducationView.this;
                final BubbleExpandedView bubbleExpandedView2 = bubbleExpandedView;
                manageButton.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.bubbles.ManageEducationView.show.1.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        manageEducationView.hide();
                        bubbleExpandedView2.requireViewById(R.id.manage_button).performClick();
                    }
                });
                Button gotItButton = ManageEducationView.this.getGotItButton();
                final ManageEducationView manageEducationView2 = ManageEducationView.this;
                gotItButton.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.bubbles.ManageEducationView.show.1.2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        manageEducationView2.hide();
                    }
                });
                final ManageEducationView manageEducationView3 = ManageEducationView.this;
                manageEducationView3.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.bubbles.ManageEducationView.show.1.3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        manageEducationView3.hide();
                    }
                });
                Rect rect = new Rect();
                ManageEducationView.this.getManageButton().getDrawingRect(rect);
                ManageEducationView.this.getManageView().offsetDescendantRectToMyCoords(ManageEducationView.this.getManageButton(), rect);
                ManageEducationView.this.setTranslationY(r1.realManageButtonRect.top - rect.top);
                ManageEducationView.this.bringToFront();
                ManageEducationView.this.animate().setDuration(200L).setInterpolator(Interpolators.FAST_OUT_SLOW_IN).alpha(1.0f);
            }
        });
        updateManageEducationSeen();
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
