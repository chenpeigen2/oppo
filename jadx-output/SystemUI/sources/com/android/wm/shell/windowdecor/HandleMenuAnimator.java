package com.android.wm.shell.windowdecor;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.DesktopExperienceFlags;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.core.view.ViewGroupKt;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HandleMenuAnimator {
    private static final long BODY_ALPHA_OPEN_DELAY = 133;
    private static final long BODY_ALPHA_OPEN_DURATION = 150;
    private static final long BODY_CLOSE_DURATION = 50;
    private static final long BODY_CONTENT_ALPHA_OPEN_DURATION = 167;
    private static final long BODY_ELEVATION_OPEN_DURATION = 83;
    private static final long BODY_SCALE_OPEN_DELAY = 50;
    private static final long BODY_SCALE_OPEN_DURATION = 180;
    public static final Companion Companion = new Companion(null);
    private static final long ELEVATION_OPEN_DELAY = 33;
    private static final float HALF_INITIAL_SCALE = 0.5f;
    private static final long HANDLE_MENU_OPEN_CLOSE_DURATION = 600;
    private static final long HEADER_CLOSE_DELAY = 20;
    private static final long HEADER_CLOSE_DURATION = 50;
    private static final long HEADER_CONTENT_ALPHA_OPEN_DELAY = 67;
    private static final long HEADER_CONTENT_ALPHA_OPEN_DURATION = 100;
    private static final long HEADER_CONTENT_OPACITY_CLOSE_DELAY = 25;
    private static final long HEADER_CONTENT_OPACITY_CLOSE_DURATION = 25;
    private static final long HEADER_ELEVATION_OPEN_DURATION = 83;
    private static final long HEADER_FREEFORM_SCALE_OPEN_DURATION = 217;
    private static final float HEADER_ICON_NAME_SWAP_FRACTION = 0.1f;
    private static final float HEADER_MENU_NAME_LATE_FADE_IN_FRACTION = 0.8f;
    private static final long HEADER_MENU_OPEN_CLOSE_DURATION = 600;
    private static final long HEADER_NONFREEFORM_SCALE_OPEN_DURATION = 150;
    private static final long MENU_Y_TRANSLATION_OPEN_DURATION = 150;
    private static final float NONFREEFORM_HEADER_INITIAL_SCALE_X = 0.6f;
    private static final float NONFREEFORM_HEADER_INITIAL_SCALE_Y = 0.05f;
    private static final float WIDTH_SWAP_FRACTION = 0.19f;
    private final ViewGroup appInfoPill;
    private final float appInfoPillHeight;
    private final float captionHeight;
    private final Context context;
    private final float handleHeight;
    private final View handleMenu;
    private final float handleMenuWidth;
    private final float handleWidth;
    private final int headerAppIconHeight;
    private final int marginMenuLeftRightPadding;
    private final int marginMenuTop;
    private final int menuAppIconHeight;
    private final int menuItemElevation;
    private final int menuWidth;
    private final ViewGroup moreActionsPill;
    private final ViewGroup openInAppOrBrowserPill;
    private AnimatorSet runningAnimation;
    private final float windowDecorHeight;
    private final ViewGroup windowingPill;
    private final List<Animator> animators = new ArrayList();
    private final ArgbEvaluator argbEvaluator = ArgbEvaluator.getInstance();

    public HandleMenuAnimator(Context context, View view, int i, float f) {
        this.context = context;
        this.handleMenu = view;
        this.menuWidth = i;
        this.captionHeight = f;
        this.appInfoPill = (ViewGroup) view.requireViewById(R.id.app_info_pill);
        this.windowingPill = (ViewGroup) view.requireViewById(R.id.windowing_pill);
        this.moreActionsPill = (ViewGroup) view.requireViewById(R.id.more_actions_pill);
        this.openInAppOrBrowserPill = (ViewGroup) view.requireViewById(R.id.open_in_app_or_browser_pill);
        this.windowDecorHeight = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_fullscreen_decor_caption_height);
        this.handleHeight = context.getResources().getDimensionPixelSize(R.dimen.app_handle_height);
        this.handleWidth = context.getResources().getDimensionPixelSize(R.dimen.app_handle_width);
        this.handleMenuWidth = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_width);
        this.appInfoPillHeight = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_app_info_pill_height);
        this.marginMenuTop = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_margin_top);
        this.marginMenuLeftRightPadding = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_padding_left_bottom_right);
        this.menuItemElevation = context.getResources().getDimensionPixelSize(R.dimen.app_menu_elevation);
        this.menuAppIconHeight = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_icon_radius);
        this.headerAppIconHeight = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_caption_icon_radius);
    }

    private final void animateAppInfoPillFadeOut() {
        for (View view : ViewGroupKt.getChildren(this.appInfoPill)) {
            List<Animator> list = this.animators;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f);
            objectAnimatorOfFloat.setStartDelay(25L);
            objectAnimatorOfFloat.setDuration(25L);
            list.add(objectAnimatorOfFloat);
        }
    }

    private final void animateAppInfoPillOpen() {
        List<Animator> list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.appInfoPill, (Property<ViewGroup, Float>) View.TRANSLATION_Z, 1.0f);
        objectAnimatorOfFloat.setStartDelay(ELEVATION_OPEN_DELAY);
        objectAnimatorOfFloat.setDuration(83L);
        list.add(objectAnimatorOfFloat);
        for (View view : ViewGroupKt.getChildren(this.appInfoPill)) {
            List<Animator> list2 = this.animators;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
            objectAnimatorOfFloat2.setStartDelay(HEADER_CONTENT_ALPHA_OPEN_DELAY);
            objectAnimatorOfFloat2.setDuration(100L);
            list2.add(objectAnimatorOfFloat2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit animateCaptionHandleExpandToOpen$lambda$1(final HandleMenuAnimator handleMenuAnimator) {
        handleMenuAnimator.appInfoPill.post(new Runnable() { // from class: com.android.wm.shell.windowdecor.HandleMenuAnimator$animateCaptionHandleExpandToOpen$animationCallback$1$1
            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.appInfoPill.requireViewById(R.id.collapse_menu_button).sendAccessibilityEvent(8);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit animateCaptionHeaderExpandToOpen$lambda$0(final HandleMenuAnimator handleMenuAnimator) {
        handleMenuAnimator.appInfoPill.post(new Runnable() { // from class: com.android.wm.shell.windowdecor.HandleMenuAnimator$animateCaptionHeaderExpandToOpen$animationCallback$1$1
            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.appInfoPill.requireViewById(R.id.collapse_menu_button).sendAccessibilityEvent(8);
            }
        });
        return Unit.INSTANCE;
    }

    private final void animateMoreActionsPillOpen() {
        List<Animator> list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f, 1.0f);
        objectAnimatorOfFloat.setStartDelay(50L);
        objectAnimatorOfFloat.setDuration(BODY_SCALE_OPEN_DURATION);
        list.add(objectAnimatorOfFloat);
        List<Animator> list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f, 1.0f);
        objectAnimatorOfFloat2.setStartDelay(50L);
        objectAnimatorOfFloat2.setDuration(BODY_SCALE_OPEN_DURATION);
        list2.add(objectAnimatorOfFloat2);
        List<Animator> list3 = this.animators;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.ALPHA, 1.0f);
        objectAnimatorOfFloat3.setStartDelay(BODY_ALPHA_OPEN_DELAY);
        objectAnimatorOfFloat3.setDuration(150L);
        list3.add(objectAnimatorOfFloat3);
        List<Animator> list4 = this.animators;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.TRANSLATION_Z, 1.0f);
        objectAnimatorOfFloat4.setStartDelay(ELEVATION_OPEN_DELAY);
        objectAnimatorOfFloat4.setDuration(83L);
        list4.add(objectAnimatorOfFloat4);
        for (View view : ViewGroupKt.getChildren(this.moreActionsPill)) {
            List<Animator> list5 = this.animators;
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
            objectAnimatorOfFloat5.setStartDelay(BODY_ALPHA_OPEN_DELAY);
            objectAnimatorOfFloat5.setDuration(167L);
            objectAnimatorOfFloat5.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
            list5.add(objectAnimatorOfFloat5);
        }
    }

    private final void animateOpenInAppOrBrowserPill() {
        List<Animator> list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f, 1.0f);
        objectAnimatorOfFloat.setStartDelay(50L);
        objectAnimatorOfFloat.setDuration(BODY_SCALE_OPEN_DURATION);
        list.add(objectAnimatorOfFloat);
        List<Animator> list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f, 1.0f);
        objectAnimatorOfFloat2.setStartDelay(50L);
        objectAnimatorOfFloat2.setDuration(BODY_SCALE_OPEN_DURATION);
        list2.add(objectAnimatorOfFloat2);
        List<Animator> list3 = this.animators;
        ViewGroup viewGroup = this.openInAppOrBrowserPill;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, 1.0f);
        objectAnimatorOfFloat3.setStartDelay(BODY_ALPHA_OPEN_DELAY);
        objectAnimatorOfFloat3.setDuration(150L);
        list3.add(objectAnimatorOfFloat3);
        List<Animator> list4 = this.animators;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) View.TRANSLATION_Z, 1.0f);
        objectAnimatorOfFloat4.setStartDelay(ELEVATION_OPEN_DELAY);
        objectAnimatorOfFloat4.setDuration(83L);
        list4.add(objectAnimatorOfFloat4);
        View viewRequireViewById = this.openInAppOrBrowserPill.requireViewById(R.id.open_in_app_or_browser_button);
        List<Animator> list5 = this.animators;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(viewRequireViewById, (Property<View, Float>) property, 1.0f);
        objectAnimatorOfFloat5.setStartDelay(BODY_ALPHA_OPEN_DELAY);
        objectAnimatorOfFloat5.setDuration(167L);
        objectAnimatorOfFloat5.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        list5.add(objectAnimatorOfFloat5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateRestOfTheMenu(float f) {
        float fMax = Math.max(0.0f, (f - 0.33333334f) * 2.0f);
        float fMax2 = Math.max(0.0f, (f - 0.6666667f) * 3.0f);
        this.windowingPill.setAlpha(fMax);
        this.windowingPill.setElevation(this.menuItemElevation * fMax);
        Iterator<Object> it = ViewGroupKt.getChildren(this.windowingPill).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setAlpha(fMax2);
        }
        this.moreActionsPill.setAlpha(fMax);
        this.moreActionsPill.setElevation(this.menuItemElevation * fMax);
        Iterator<Object> it2 = ViewGroupKt.getChildren(this.moreActionsPill).iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).setAlpha(fMax2);
        }
        this.openInAppOrBrowserPill.setAlpha(fMax);
        this.openInAppOrBrowserPill.setElevation(this.menuItemElevation * fMax);
        Iterator<Object> it3 = ViewGroupKt.getChildren(this.openInAppOrBrowserPill).iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).setAlpha(fMax2);
        }
    }

    private final void animateWindowingPillOpen() {
        List<Animator> list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f, 1.0f);
        objectAnimatorOfFloat.setStartDelay(50L);
        objectAnimatorOfFloat.setDuration(BODY_SCALE_OPEN_DURATION);
        list.add(objectAnimatorOfFloat);
        List<Animator> list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f, 1.0f);
        objectAnimatorOfFloat2.setStartDelay(50L);
        objectAnimatorOfFloat2.setDuration(BODY_SCALE_OPEN_DURATION);
        list2.add(objectAnimatorOfFloat2);
        List<Animator> list3 = this.animators;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) View.ALPHA, 1.0f);
        objectAnimatorOfFloat3.setStartDelay(BODY_ALPHA_OPEN_DELAY);
        objectAnimatorOfFloat3.setDuration(150L);
        list3.add(objectAnimatorOfFloat3);
        List<Animator> list4 = this.animators;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) View.TRANSLATION_Z, 1.0f);
        objectAnimatorOfFloat4.setStartDelay(ELEVATION_OPEN_DELAY);
        objectAnimatorOfFloat4.setDuration(83L);
        list4.add(objectAnimatorOfFloat4);
        for (View view : ViewGroupKt.getChildren(this.windowingPill)) {
            List<Animator> list5 = this.animators;
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
            objectAnimatorOfFloat5.setStartDelay(BODY_ALPHA_OPEN_DELAY);
            objectAnimatorOfFloat5.setDuration(167L);
            objectAnimatorOfFloat5.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
            list5.add(objectAnimatorOfFloat5);
        }
    }

    private final void appInfoCollapseToHandle() {
        List<Animator> list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.6f);
        objectAnimatorOfFloat.setStartDelay(HEADER_CLOSE_DELAY);
        objectAnimatorOfFloat.setDuration(50L);
        list.add(objectAnimatorOfFloat);
        List<Animator> list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_Y, NONFREEFORM_HEADER_INITIAL_SCALE_Y);
        objectAnimatorOfFloat2.setStartDelay(HEADER_CLOSE_DELAY);
        objectAnimatorOfFloat2.setDuration(50L);
        list2.add(objectAnimatorOfFloat2);
        float f = (-this.captionHeight) / 2.0f;
        List<Animator> list3 = this.animators;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.appInfoPill, (Property<ViewGroup, Float>) View.TRANSLATION_Y, f);
        objectAnimatorOfFloat3.setStartDelay(HEADER_CLOSE_DELAY);
        objectAnimatorOfFloat3.setDuration(50L);
        list3.add(objectAnimatorOfFloat3);
    }

    private final void appInfoPillCollapse() {
        List<Animator> list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.0f);
        objectAnimatorOfFloat.setStartDelay(HEADER_CLOSE_DELAY);
        objectAnimatorOfFloat.setDuration(50L);
        list.add(objectAnimatorOfFloat);
        List<Animator> list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.0f);
        objectAnimatorOfFloat2.setStartDelay(HEADER_CLOSE_DELAY);
        objectAnimatorOfFloat2.setDuration(50L);
        list2.add(objectAnimatorOfFloat2);
    }

    private final void appInfoPillExpand() {
        List<Animator> list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f, 1.0f);
        objectAnimatorOfFloat.setDuration(HEADER_FREEFORM_SCALE_OPEN_DURATION);
        list.add(objectAnimatorOfFloat);
        List<Animator> list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f, 1.0f);
        objectAnimatorOfFloat2.setDuration(HEADER_FREEFORM_SCALE_OPEN_DURATION);
        list2.add(objectAnimatorOfFloat2);
    }

    private final void captionHandleExpandIntoAppInfoPill() {
        List<Animator> list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.6f, 1.0f);
        objectAnimatorOfFloat.setDuration(150L);
        list.add(objectAnimatorOfFloat);
        List<Animator> list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.appInfoPill, (Property<ViewGroup, Float>) View.SCALE_Y, NONFREEFORM_HEADER_INITIAL_SCALE_Y, 1.0f);
        objectAnimatorOfFloat2.setDuration(150L);
        list2.add(objectAnimatorOfFloat2);
        float f = (-this.captionHeight) / 2.0f;
        List<Animator> list3 = this.animators;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.handleMenu, (Property<View, Float>) View.TRANSLATION_Y, f, 0.0f);
        objectAnimatorOfFloat3.setDuration(150L);
        list3.add(objectAnimatorOfFloat3);
    }

    private final void moreActionsPillClose() {
        List<Animator> list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f);
        objectAnimatorOfFloat.setDuration(50L);
        list.add(objectAnimatorOfFloat);
        List<Animator> list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f);
        objectAnimatorOfFloat2.setDuration(50L);
        list2.add(objectAnimatorOfFloat2);
        List<Animator> list3 = this.animators;
        ViewGroup viewGroup = this.moreActionsPill;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, 0.0f);
        objectAnimatorOfFloat3.setDuration(50L);
        list3.add(objectAnimatorOfFloat3);
        List<Animator> list4 = this.animators;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) property, 0.0f);
        objectAnimatorOfFloat4.setDuration(50L);
        list4.add(objectAnimatorOfFloat4);
        float f = (-this.captionHeight) / 2.0f;
        List<Animator> list5 = this.animators;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.TRANSLATION_Y, f);
        objectAnimatorOfFloat5.setDuration(50L);
        list5.add(objectAnimatorOfFloat5);
    }

    private final void openInAppOrBrowserPillClose() {
        List<Animator> list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f);
        objectAnimatorOfFloat.setDuration(50L);
        list.add(objectAnimatorOfFloat);
        List<Animator> list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f);
        objectAnimatorOfFloat2.setDuration(50L);
        list2.add(objectAnimatorOfFloat2);
        List<Animator> list3 = this.animators;
        ViewGroup viewGroup = this.openInAppOrBrowserPill;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, 0.0f);
        objectAnimatorOfFloat3.setDuration(50L);
        list3.add(objectAnimatorOfFloat3);
        List<Animator> list4 = this.animators;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) property, 0.0f);
        objectAnimatorOfFloat4.setDuration(50L);
        list4.add(objectAnimatorOfFloat4);
        float f = (-this.captionHeight) / 2.0f;
        List<Animator> list5 = this.animators;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) View.TRANSLATION_Y, f);
        objectAnimatorOfFloat5.setDuration(50L);
        list5.add(objectAnimatorOfFloat5);
    }

    private final void prepareMenuForAnimation() {
        Iterator<Object> it = ViewGroupKt.getChildren(this.appInfoPill).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setAlpha(0.0f);
        }
        this.windowingPill.setAlpha(0.0f);
        this.moreActionsPill.setAlpha(0.0f);
        this.openInAppOrBrowserPill.setAlpha(0.0f);
        this.handleMenu.setPivotX(this.menuWidth / 2.0f);
        this.handleMenu.setPivotY(0.0f);
        this.windowingPill.setPivotX(this.menuWidth / 2.0f);
        this.windowingPill.setPivotY(this.appInfoPill.getMeasuredHeight());
        this.moreActionsPill.setPivotX(this.menuWidth / 2.0f);
        this.moreActionsPill.setPivotY(this.appInfoPill.getMeasuredHeight());
        this.openInAppOrBrowserPill.setPivotX(this.menuWidth / 2.0f);
        this.openInAppOrBrowserPill.setPivotY(this.appInfoPill.getMeasuredHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runAnimations(final Function0 function0) {
        AnimatorSet animatorSet = this.runningAnimation;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(this.animators);
        this.animators.clear();
        animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.windowdecor.HandleMenuAnimator$runAnimations$lambda$56$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Function0 function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                this.runningAnimation = null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        animatorSet2.start();
        this.runningAnimation = animatorSet2;
    }

    public static /* synthetic */ void runAnimations$default(HandleMenuAnimator handleMenuAnimator, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        handleMenuAnimator.runAnimations(function0);
    }

    private final void setupHandleAnimator(final View view, final boolean z) {
        ValueAnimator valueAnimatorOfFloat = z ? ValueAnimator.ofFloat(0.0f, 1.0f) : ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(600L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.EMPHASIZED);
        float f = this.handleMenuWidth;
        float f2 = this.handleWidth;
        float f3 = (((int) (f - f2)) * WIDTH_SWAP_FRACTION) + f2;
        final float f4 = f3 / f;
        final float f5 = f3 - f2;
        final float f6 = ((f3 / f) * this.appInfoPillHeight) - this.handleHeight;
        if (z) {
            this.handleMenu.setAlpha(0.0f);
            this.handleMenu.setVisibility(0);
        }
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.HandleMenuAnimator.setupHandleAnimator.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z2 = fFloatValue <= HandleMenuAnimator.WIDTH_SWAP_FRACTION;
                view.setVisibility(z2 ? 0 : 8);
                boolean z3 = z;
                HandleMenuAnimator handleMenuAnimator = this;
                if (z3) {
                    handleMenuAnimator.handleMenu.setAlpha(z2 ? 0.0f : 1.0f);
                } else {
                    handleMenuAnimator.handleMenu.setVisibility(z2 ? 8 : 0);
                }
                if (z2) {
                    float f7 = fFloatValue / HandleMenuAnimator.WIDTH_SWAP_FRACTION;
                    float f8 = f6 * f7;
                    float f9 = f5 * f7;
                    float f10 = (this.handleHeight + f8) / this.handleHeight;
                    float f11 = (this.handleWidth + f9) / this.handleWidth;
                    view.setPivotY(this.windowDecorHeight / 2.0f);
                    view.setPivotX(this.handleWidth / 2.0f);
                    view.setScaleX(f11);
                    view.setScaleY(f10);
                    view.setTranslationY((f8 / 2.0f) * f7);
                    return;
                }
                float f12 = (fFloatValue - HandleMenuAnimator.WIDTH_SWAP_FRACTION) / 0.81f;
                float f13 = (((f6 * fFloatValue) + this.handleHeight) / 2.0f) + (this.captionHeight / 2.0f);
                float f14 = f4;
                float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f14, f12, f14);
                this.handleMenu.setTranslationY((1.0f - f12) * (f13 - (((this.appInfoPillHeight * fM) / 2.0f) + this.marginMenuTop)));
                this.handleMenu.setPivotY(0.0f);
                this.handleMenu.setPivotX(this.handleMenu.getWidth() / 2.0f);
                this.handleMenu.setScaleX(fM);
                this.handleMenu.setScaleY(fM);
                Iterator<Object> it = ViewGroupKt.getChildren(this.appInfoPill).iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setAlpha(fFloatValue);
                }
                this.appInfoPill.setElevation(this.menuItemElevation * fFloatValue);
                this.animateRestOfTheMenu(f12);
            }
        });
        this.animators.add(valueAnimatorOfFloat);
    }

    private final void setupHeaderAnimator(View view, boolean z) {
        ValueAnimator valueAnimatorOfFloat = z ? ValueAnimator.ofFloat(0.0f, 1.0f) : ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(600L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.EMPHASIZED);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.open_menu_button);
        final View viewFindViewById = linearLayout.findViewById(R.id.application_icon);
        final TextView textView = (TextView) linearLayout.findViewById(R.id.application_name);
        final View viewFindViewById2 = linearLayout.findViewById(R.id.expand_menu_button);
        final View viewFindViewById3 = this.appInfoPill.findViewById(R.id.application_icon);
        final TextView textView2 = (TextView) this.appInfoPill.findViewById(R.id.application_name);
        final int defaultColor = textView.getTextColors().getDefaultColor();
        final int defaultColor2 = textView2.getTextColors().getDefaultColor();
        final boolean z2 = textView.getVisibility() == 8 || textView.getText() == null || textView.getText().length() == 0;
        final float f = this.headerAppIconHeight / this.menuAppIconHeight;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.HandleMenuAnimator.setupHeaderAnimator.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = viewFindViewById;
                if (fFloatValue < 0.1f) {
                    float f2 = fFloatValue / 0.1f;
                    float f3 = 1.0f - f2;
                    view2.setAlpha(f3);
                    textView.setAlpha(f3);
                    viewFindViewById2.setAlpha(f3);
                    viewFindViewById3.setAlpha(f2);
                    if (!z2) {
                        textView2.setAlpha(f2);
                    }
                } else {
                    view2.setAlpha(0.0f);
                    textView.setAlpha(0.0f);
                    viewFindViewById2.setAlpha(0.0f);
                    viewFindViewById3.setAlpha(1.0f);
                    if (!z2) {
                        textView2.setAlpha(1.0f);
                    }
                }
                float f4 = f;
                float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f4, fFloatValue, f4);
                this.handleMenu.setPivotY(0.0f);
                this.handleMenu.setPivotX((1.0f / f) * this.marginMenuLeftRightPadding);
                this.handleMenu.setScaleX(fM);
                this.handleMenu.setScaleY(fM);
                float f5 = 1.0f - fFloatValue;
                this.handleMenu.setTranslationY(((-this.marginMenuTop) / 2.0f) * f5);
                this.handleMenu.setTranslationX((1.0f / f) * (this.marginMenuLeftRightPadding / 3.0f) * f5);
                this.appInfoPill.getBackground().setAlpha((int) (255.0f * fFloatValue));
                this.appInfoPill.setElevation(this.menuItemElevation * fFloatValue);
                float f6 = 1.0f / fM;
                textView2.setScaleX(f6);
                textView2.setScaleY(f6);
                textView2.setTranslationX((1.0f - fFloatValue) * this.marginMenuLeftRightPadding * 3.0f);
                textView2.setTextColor(ColorStateList.valueOf(((Integer) this.argbEvaluator.evaluate(fFloatValue, Integer.valueOf(defaultColor), Integer.valueOf(defaultColor2))).intValue()));
                if (z2) {
                    TextView textView3 = textView2;
                    if (fFloatValue > 0.19999999f) {
                        textView3.setAlpha((fFloatValue - 0.19999999f) / 0.8f);
                    } else {
                        textView3.setAlpha(0.0f);
                    }
                }
                this.appInfoPill.findViewById(R.id.collapse_menu_button).setAlpha((fFloatValue - 0.1f) / 0.9f);
                this.animateRestOfTheMenu(fFloatValue);
            }
        });
        this.animators.add(valueAnimatorOfFloat);
    }

    private final void windowingPillClose() {
        List<Animator> list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f);
        objectAnimatorOfFloat.setDuration(50L);
        list.add(objectAnimatorOfFloat);
        List<Animator> list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f);
        objectAnimatorOfFloat2.setDuration(50L);
        list2.add(objectAnimatorOfFloat2);
        List<Animator> list3 = this.animators;
        ViewGroup viewGroup = this.windowingPill;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, 0.0f);
        objectAnimatorOfFloat3.setDuration(50L);
        list3.add(objectAnimatorOfFloat3);
        List<Animator> list4 = this.animators;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) property, 0.0f);
        objectAnimatorOfFloat4.setDuration(50L);
        list4.add(objectAnimatorOfFloat4);
    }

    public final void animateCaptionHandleExpandToOpen(View view) {
        int i = 1;
        if (DesktopExperienceFlags.ENABLE_DRAWING_APP_HANDLE.isTrue()) {
            setupHandleAnimator(view, true);
        } else {
            prepareMenuForAnimation();
            captionHandleExpandIntoAppInfoPill();
            animateAppInfoPillOpen();
            animateWindowingPillOpen();
            animateMoreActionsPillOpen();
            animateOpenInAppOrBrowserPill();
        }
        final HandleMenuAnimator$$ExternalSyntheticLambda0 handleMenuAnimator$$ExternalSyntheticLambda0 = new HandleMenuAnimator$$ExternalSyntheticLambda0(i);
        handleMenuAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (this.handleMenu.isAttachedToWindow()) {
            runAnimations(handleMenuAnimator$$ExternalSyntheticLambda0);
        } else {
            this.handleMenu.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.android.wm.shell.windowdecor.HandleMenuAnimator.animateCaptionHandleExpandToOpen.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    HandleMenuAnimator.this.runAnimations(handleMenuAnimator$$ExternalSyntheticLambda0);
                    HandleMenuAnimator.this.handleMenu.removeOnAttachStateChangeListener(this);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                }
            });
        }
    }

    public final void animateCaptionHeaderExpandToOpen(View view) {
        if (DesktopExperienceFlags.ENABLE_DRAWING_APP_HANDLE.isTrue()) {
            setupHeaderAnimator(view, true);
        } else {
            prepareMenuForAnimation();
            appInfoPillExpand();
            animateAppInfoPillOpen();
            animateWindowingPillOpen();
            animateMoreActionsPillOpen();
            animateOpenInAppOrBrowserPill();
        }
        final HandleMenuAnimator$$ExternalSyntheticLambda0 handleMenuAnimator$$ExternalSyntheticLambda0 = new HandleMenuAnimator$$ExternalSyntheticLambda0(0);
        handleMenuAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (this.handleMenu.isAttachedToWindow()) {
            runAnimations(handleMenuAnimator$$ExternalSyntheticLambda0);
        } else {
            this.handleMenu.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.android.wm.shell.windowdecor.HandleMenuAnimator.animateCaptionHeaderExpandToOpen.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    HandleMenuAnimator.this.runAnimations(handleMenuAnimator$$ExternalSyntheticLambda0);
                    HandleMenuAnimator.this.handleMenu.removeOnAttachStateChangeListener(this);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                }
            });
        }
    }

    public final void animateCollapseIntoHandleClose(View view, Function0 function0) {
        if (DesktopExperienceFlags.ENABLE_DRAWING_APP_HANDLE.isTrue()) {
            setupHandleAnimator(view, false);
        } else {
            appInfoCollapseToHandle();
            animateAppInfoPillFadeOut();
            windowingPillClose();
            moreActionsPillClose();
            openInAppOrBrowserPillClose();
        }
        runAnimations(function0);
    }

    public final void animateCollapseIntoHeaderClose(View view, Function0 function0) {
        if (DesktopExperienceFlags.ENABLE_DRAWING_APP_HANDLE.isTrue()) {
            setupHeaderAnimator(view, false);
        } else {
            appInfoPillCollapse();
            animateAppInfoPillFadeOut();
            windowingPillClose();
            moreActionsPillClose();
            openInAppOrBrowserPillClose();
        }
        runAnimations(function0);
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
