package com.android.wm.shell.bubbles.bar;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.BitmapInfo;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.bar.BubbleBarMenuView;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class BubbleBarMenuViewController {
    private static final long MENU_ANIMATION_DURATION = 600;
    private static final float WIDTH_SWAP_FRACTION = 0.4f;

    @Nullable
    private Bubble mBubble;
    private final Context mContext;
    private final BubbleBarHandleView mHandleView;

    @Nullable
    private Listener mListener;

    @Nullable
    private ValueAnimator mMenuAnimator;

    @Nullable
    private BubbleBarMenuView mMenuView;
    private final ViewGroup mRootView;

    @Nullable
    private View mScrimView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    interface Listener {
        void onDismissBubble(Bubble bubble);

        void onMenuVisibilityChanged(boolean z);

        void onMoveToFullscreen(Bubble bubble);

        void onOpenAppSettings(Bubble bubble);

        void onUnBubbleConversation(Bubble bubble);
    }

    public BubbleBarMenuViewController(Context context, BubbleBarHandleView bubbleBarHandleView, ViewGroup viewGroup) {
        this.mContext = context;
        this.mRootView = viewGroup;
        this.mHandleView = bubbleBarHandleView;
    }

    private void animateTransition(boolean z, final Runnable runnable) {
        if (this.mMenuView == null) {
            return;
        }
        float fFloatValue = z ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = this.mMenuAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) this.mMenuAnimator.getAnimatedValue()).floatValue();
            this.mMenuAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z ? 1.0f : 0.0f);
        valueAnimatorOfFloat.setDuration(MENU_ANIMATION_DURATION);
        valueAnimatorOfFloat.setInterpolator(Interpolators.EMPHASIZED);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarMenuViewController.1
            boolean mCancelled = false;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.mCancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BubbleBarMenuViewController.this.mMenuAnimator = null;
                if (this.mCancelled) {
                    return;
                }
                runnable.run();
            }
        });
        this.mMenuAnimator = valueAnimatorOfFloat;
        setupAnimatorListener(valueAnimatorOfFloat);
        valueAnimatorOfFloat.start();
    }

    private ArrayList<BubbleBarMenuView.MenuAction> createMenuActions(Bubble bubble) throws Resources.NotFoundException {
        ArrayList<BubbleBarMenuView.MenuAction> arrayList = new ArrayList<>();
        Resources resources = this.mContext.getResources();
        int color = this.mContext.getColor(R.color.primary_text_holo_light);
        if (bubble.isChat()) {
            DrawableProvider drawableProviderForResource = DrawableProvider.forResource(com.android.wm.shell.R.drawable.bubble_ic_stop_bubble);
            String string = resources.getString(com.android.wm.shell.R.string.bubbles_dont_bubble_conversation);
            BubbleBarMenuViewController$$ExternalSyntheticLambda6 bubbleBarMenuViewController$$ExternalSyntheticLambda6 = new BubbleBarMenuViewController$$ExternalSyntheticLambda6(0);
            bubbleBarMenuViewController$$ExternalSyntheticLambda6.f$0 = this;
            bubbleBarMenuViewController$$ExternalSyntheticLambda6.f$1 = bubble;
            VarHandle.storeStoreFence();
            arrayList.add(new BubbleBarMenuView.MenuAction(drawableProviderForResource, string, color, bubbleBarMenuViewController$$ExternalSyntheticLambda6));
            BitmapInfo rawAppBadge = bubble.getRawAppBadge();
            DrawableProvider drawableProviderForInfo = rawAppBadge != null ? DrawableProvider.forInfo(rawAppBadge) : null;
            String string2 = resources.getString(com.android.wm.shell.R.string.bubbles_app_settings, bubble.getAppName());
            BubbleBarMenuViewController$$ExternalSyntheticLambda6 bubbleBarMenuViewController$$ExternalSyntheticLambda62 = new BubbleBarMenuViewController$$ExternalSyntheticLambda6(1);
            bubbleBarMenuViewController$$ExternalSyntheticLambda62.f$0 = this;
            bubbleBarMenuViewController$$ExternalSyntheticLambda62.f$1 = bubble;
            VarHandle.storeStoreFence();
            arrayList.add(new BubbleBarMenuView.MenuAction(drawableProviderForInfo, string2, bubbleBarMenuViewController$$ExternalSyntheticLambda62));
        }
        DrawableProvider drawableProviderForResource2 = DrawableProvider.forResource(com.android.wm.shell.R.drawable.ic_remove_no_shadow);
        String string3 = resources.getString(com.android.wm.shell.R.string.bubble_dismiss_text);
        BubbleBarMenuViewController$$ExternalSyntheticLambda6 bubbleBarMenuViewController$$ExternalSyntheticLambda63 = new BubbleBarMenuViewController$$ExternalSyntheticLambda6(2);
        bubbleBarMenuViewController$$ExternalSyntheticLambda63.f$0 = this;
        bubbleBarMenuViewController$$ExternalSyntheticLambda63.f$1 = bubble;
        VarHandle.storeStoreFence();
        arrayList.add(new BubbleBarMenuView.MenuAction(drawableProviderForResource2, string3, color, bubbleBarMenuViewController$$ExternalSyntheticLambda63));
        if (BubbleFlagHelper.enableBubbleToFullscreen()) {
            DrawableProvider drawableProviderForResource3 = DrawableProvider.forResource(com.android.wm.shell.R.drawable.desktop_mode_ic_handle_menu_fullscreen);
            String string4 = resources.getString(com.android.wm.shell.R.string.bubble_fullscreen_text);
            BubbleBarMenuViewController$$ExternalSyntheticLambda6 bubbleBarMenuViewController$$ExternalSyntheticLambda64 = new BubbleBarMenuViewController$$ExternalSyntheticLambda6(3);
            bubbleBarMenuViewController$$ExternalSyntheticLambda64.f$0 = this;
            bubbleBarMenuViewController$$ExternalSyntheticLambda64.f$1 = bubble;
            VarHandle.storeStoreFence();
            arrayList.add(new BubbleBarMenuView.MenuAction(drawableProviderForResource3, string4, color, bubbleBarMenuViewController$$ExternalSyntheticLambda64));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createMenuActions$10(Bubble bubble, View view) {
        hideMenu(true);
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onDismissBubble(bubble);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createMenuActions$11(Bubble bubble, View view) {
        hideMenu(true);
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onMoveToFullscreen(bubble);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createMenuActions$8(Bubble bubble, View view) {
        hideMenu(true);
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onUnBubbleConversation(bubble);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createMenuActions$9(Bubble bubble, View view) {
        hideMenu(true);
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onOpenAppSettings(bubble);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideMenu$2() {
        this.mHandleView.restoreAnimationDefaults();
        this.mMenuView.setVisibility(8);
        this.mScrimView.setVisibility(8);
        this.mHandleView.setVisibility(0);
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onMenuVisibilityChanged(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideMenu$3(boolean z) {
        BubbleBarMenuViewController$$ExternalSyntheticLambda0 bubbleBarMenuViewController$$ExternalSyntheticLambda0 = new BubbleBarMenuViewController$$ExternalSyntheticLambda0(1);
        bubbleBarMenuViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (z) {
            animateTransition(false, bubbleBarMenuViewController$$ExternalSyntheticLambda0);
        } else {
            bubbleBarMenuViewController$$ExternalSyntheticLambda0.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupAnimatorListener$5(float f, float f2, int i, float f3, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        boolean z = fFloatValue <= 0.4f;
        this.mHandleView.setVisibility(z ? 0 : 8);
        this.mMenuView.setVisibility(z ? 8 : 0);
        if (z) {
            this.mHandleView.animateHandleForMenu(fFloatValue / 0.4f, f, f2, i);
            return;
        }
        this.mMenuView.setTranslationY(this.mHandleView.getHandlePaddingTop());
        this.mMenuView.setPivotY(0.0f);
        this.mMenuView.setPivotX(r7.getWidth() / 2.0f);
        float f4 = (fFloatValue - 0.4f) / 0.6f;
        this.mMenuView.animateFromStartScale(DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f3, f4, f3), f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMenu$6() {
        hideMenu(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMenu$7(View view) {
        hideMenu(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showMenu$0() {
        this.mMenuView.setVisibility(0);
        this.mHandleView.setVisibility(8);
        this.mMenuView.getChildAt(0).requestAccessibilityFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showMenu$1(boolean z) {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onMenuVisibilityChanged(true);
        }
        this.mScrimView.setVisibility(0);
        BubbleBarMenuViewController$$ExternalSyntheticLambda0 bubbleBarMenuViewController$$ExternalSyntheticLambda0 = new BubbleBarMenuViewController$$ExternalSyntheticLambda0(0);
        bubbleBarMenuViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (z) {
            animateTransition(true, bubbleBarMenuViewController$$ExternalSyntheticLambda0);
        } else {
            bubbleBarMenuViewController$$ExternalSyntheticLambda0.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: runOnMenuIsMeasured, reason: merged with bridge method [inline-methods] */
    public void lambda$runOnMenuIsMeasured$4(Runnable runnable) {
        if (this.mMenuView.getWidth() != 0 && this.mMenuView.getHeight() != 0) {
            runnable.run();
            return;
        }
        BubbleBarMenuView bubbleBarMenuView = this.mMenuView;
        BubbleBarMenuViewController$$ExternalSyntheticLambda2 bubbleBarMenuViewController$$ExternalSyntheticLambda2 = new BubbleBarMenuViewController$$ExternalSyntheticLambda2();
        bubbleBarMenuViewController$$ExternalSyntheticLambda2.f$0 = this;
        bubbleBarMenuViewController$$ExternalSyntheticLambda2.f$1 = runnable;
        VarHandle.storeStoreFence();
        bubbleBarMenuView.post(bubbleBarMenuViewController$$ExternalSyntheticLambda2);
    }

    private void setupAnimatorListener(ValueAnimator valueAnimator) {
        int width = this.mMenuView.getWidth() - this.mHandleView.getHandleWidth();
        int handleHeight = this.mHandleView.getHandleHeight();
        float handleWidth = (width * 0.4f) + this.mHandleView.getHandleWidth();
        float titleItemHeight = (this.mMenuView.getTitleItemHeight() * handleWidth) / this.mMenuView.getWidth();
        int color = this.mContext.getColor(R.color.ripple_material_dark);
        float width2 = handleWidth / this.mMenuView.getWidth();
        float f = titleItemHeight - handleHeight;
        BubbleBarMenuViewController$$ExternalSyntheticLambda11 bubbleBarMenuViewController$$ExternalSyntheticLambda11 = new BubbleBarMenuViewController$$ExternalSyntheticLambda11();
        bubbleBarMenuViewController$$ExternalSyntheticLambda11.f$0 = this;
        bubbleBarMenuViewController$$ExternalSyntheticLambda11.f$1 = handleWidth - this.mHandleView.getHandleWidth();
        bubbleBarMenuViewController$$ExternalSyntheticLambda11.f$2 = f;
        bubbleBarMenuViewController$$ExternalSyntheticLambda11.f$3 = color;
        bubbleBarMenuViewController$$ExternalSyntheticLambda11.f$4 = width2;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(bubbleBarMenuViewController$$ExternalSyntheticLambda11);
    }

    private void setupMenu() {
        BubbleBarMenuView bubbleBarMenuView = (BubbleBarMenuView) LayoutInflater.from(this.mContext).inflate(com.android.wm.shell.R.layout.bubble_bar_menu_view, this.mRootView, false);
        this.mMenuView = bubbleBarMenuView;
        BubbleBarMenuViewController$$ExternalSyntheticLambda0 bubbleBarMenuViewController$$ExternalSyntheticLambda0 = new BubbleBarMenuViewController$$ExternalSyntheticLambda0(2);
        bubbleBarMenuViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        bubbleBarMenuView.setOnCloseListener(bubbleBarMenuViewController$$ExternalSyntheticLambda0);
        this.mMenuView.setElevation(2.0f);
        Bubble bubble = this.mBubble;
        if (bubble != null) {
            this.mMenuView.updateInfo(bubble);
            this.mMenuView.updateActions(createMenuActions(this.mBubble));
        }
        View view = new View(this.mContext);
        this.mScrimView = view;
        view.setImportantForAccessibility(2);
        View view2 = this.mScrimView;
        BubbleBarMenuViewController$$ExternalSyntheticLambda5 bubbleBarMenuViewController$$ExternalSyntheticLambda5 = new BubbleBarMenuViewController$$ExternalSyntheticLambda5();
        bubbleBarMenuViewController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        view2.setOnClickListener(bubbleBarMenuViewController$$ExternalSyntheticLambda5);
        this.mRootView.addView(this.mScrimView);
        this.mRootView.addView(this.mMenuView);
    }

    public void hideMenu(boolean z) {
        if (this.mMenuView == null || this.mScrimView == null) {
            return;
        }
        BubbleBarMenuViewController$$ExternalSyntheticLambda3 bubbleBarMenuViewController$$ExternalSyntheticLambda3 = new BubbleBarMenuViewController$$ExternalSyntheticLambda3(1);
        bubbleBarMenuViewController$$ExternalSyntheticLambda3.f$0 = this;
        bubbleBarMenuViewController$$ExternalSyntheticLambda3.f$1 = z;
        VarHandle.storeStoreFence();
        lambda$runOnMenuIsMeasured$4(bubbleBarMenuViewController$$ExternalSyntheticLambda3);
    }

    public boolean isMenuVisible() {
        BubbleBarMenuView bubbleBarMenuView = this.mMenuView;
        return bubbleBarMenuView != null && bubbleBarMenuView.getVisibility() == 0;
    }

    public void setListener(@Nullable Listener listener) {
        this.mListener = listener;
    }

    public void showMenu(boolean z) {
        if (this.mMenuView == null || this.mScrimView == null) {
            setupMenu();
        }
        BubbleBarMenuViewController$$ExternalSyntheticLambda3 bubbleBarMenuViewController$$ExternalSyntheticLambda3 = new BubbleBarMenuViewController$$ExternalSyntheticLambda3(0);
        bubbleBarMenuViewController$$ExternalSyntheticLambda3.f$0 = this;
        bubbleBarMenuViewController$$ExternalSyntheticLambda3.f$1 = z;
        VarHandle.storeStoreFence();
        lambda$runOnMenuIsMeasured$4(bubbleBarMenuViewController$$ExternalSyntheticLambda3);
    }

    public void updateMenu(@NonNull Bubble bubble) {
        this.mBubble = bubble;
    }
}
