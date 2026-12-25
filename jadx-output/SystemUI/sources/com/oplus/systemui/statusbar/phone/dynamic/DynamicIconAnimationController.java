package com.oplus.systemui.statusbar.phone.dynamic;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.statusbar.phone.dynamic.icon.OplusStatusBarIconView;
import com.oplus.systemui.statusbar.phone.dynamic.icon.SecurePaymentIconView;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.binder.DynamicIconGroupViewBinderKt;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.TipModel;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DynamicIconAnimationController extends ViewController implements DarkIconDispatcher.DarkReceiver {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DynamicIconAnimationController";
    private AnimatorSet animationSet;
    private final ArrayList<Animator> animatorList;
    private final DarkIconDispatcher darkIconDispatcher;
    private DynamicContentLayout dynamicIconContent;
    private final View endSideContainer;
    private OplusStatusBarIconView icon;
    private final View.OnLayoutChangeListener layoutListener;
    private ViewGroup systemIcons;
    private TextView textView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DynamicIconAnimationController(View view, View view2, DarkIconDispatcher darkIconDispatcher) {
        super(view);
        this.endSideContainer = view2;
        this.darkIconDispatcher = darkIconDispatcher;
        this.animatorList = new ArrayList<>();
        DynamicIconAnimationController$layoutListener$1 dynamicIconAnimationController$layoutListener$1 = new DynamicIconAnimationController$layoutListener$1();
        dynamicIconAnimationController$layoutListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.layoutListener = dynamicIconAnimationController$layoutListener$1;
    }

    public final void hide(boolean z) {
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("hide: animate=", z), null, 8);
        AnimatorSet animatorSet = this.animationSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.animatorList.clear();
        if (z) {
            DynamicContentLayout dynamicContentLayout = this.dynamicIconContent;
            if (dynamicContentLayout != null && dynamicContentLayout.isShown()) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.setDuration(200L);
                DynamicIconAnimationController$hide$dynamicIconDisappear$1$1 dynamicIconAnimationController$hide$dynamicIconDisappear$1$1 = new DynamicIconAnimationController$hide$dynamicIconDisappear$1$1(0);
                dynamicIconAnimationController$hide$dynamicIconDisappear$1$1.this$0 = this;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addUpdateListener(dynamicIconAnimationController$hide$dynamicIconDisappear$1$1);
                this.animatorList.add(valueAnimatorOfFloat);
            }
            ViewGroup viewGroup = this.systemIcons;
            if (viewGroup != null && viewGroup.isShown()) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.systemIcons, (Property<ViewGroup, Float>) View.ALPHA, 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(300L);
                this.animatorList.add(objectAnimatorOfFloat);
            }
        }
        if (this.animatorList.isEmpty()) {
            hideImmediately$1();
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(this.animatorList);
        DynamicIconAnimationController$hide$lambda$10$$inlined$doOnEnd$1 dynamicIconAnimationController$hide$lambda$10$$inlined$doOnEnd$1 = new DynamicIconAnimationController$hide$lambda$10$$inlined$doOnEnd$1();
        dynamicIconAnimationController$hide$lambda$10$$inlined$doOnEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet2.addListener(dynamicIconAnimationController$hide$lambda$10$$inlined$doOnEnd$1);
        animatorSet2.start();
        this.animationSet = animatorSet2;
    }

    public final void hideImmediately$1() {
        OplusStatusBarIconView oplusStatusBarIconView = this.icon;
        if (oplusStatusBarIconView != null) {
            DynamicContentLayout dynamicContentLayout = this.dynamicIconContent;
            if (dynamicContentLayout != null) {
                dynamicContentLayout.removeView(oplusStatusBarIconView);
            }
            this.icon = null;
        }
        DynamicContentLayout dynamicContentLayout2 = this.dynamicIconContent;
        if (dynamicContentLayout2 != null) {
            dynamicContentLayout2.setNeedRelayout(false);
        }
        TextView textView = this.textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.textView;
        if (textView2 != null) {
            textView2.setAlpha(0.0f);
        }
        ViewGroup viewGroup = this.systemIcons;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public void onDarkChanged(ArrayList<Rect> arrayList, float f, int i) {
        TextView textView = this.textView;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        this.dynamicIconContent = (DynamicContentLayout) this.mView.findViewById(R.id.dynamic_icon_content);
        this.systemIcons = (ViewGroup) this.endSideContainer.findViewById(R.id.system_icons);
        DynamicContentLayout dynamicContentLayout = this.dynamicIconContent;
        this.textView = dynamicContentLayout != null ? (TextView) dynamicContentLayout.findViewById(R.id.dynamic_icon_text) : null;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.darkIconDispatcher.addDarkReceiver(this);
        this.endSideContainer.addOnLayoutChangeListener(this.layoutListener);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.animationSet;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.animationSet) != null) {
            animatorSet.cancel();
        }
        this.animationSet = null;
        this.darkIconDispatcher.removeDarkReceiver(this);
        this.endSideContainer.removeOnLayoutChangeListener(this.layoutListener);
    }

    public final void setDynamicIconVisible(boolean z) {
        DynamicContentLayout dynamicContentLayout = this.dynamicIconContent;
        if (dynamicContentLayout != null) {
            dynamicContentLayout.setVisibility(z ? 0 : 4);
        }
    }

    public final void show(TipModel tipModel, boolean z) throws Resources.NotFoundException {
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, "show: " + tipModel + " animate=" + z, null, 8);
        AnimatorSet animatorSet = this.animationSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (this.icon == null) {
            Context context = getContext();
            int type = tipModel.getType();
            String slot = tipModel.getSlot();
            OplusStatusBarIconView securePaymentIconView = type == 0 ? new SecurePaymentIconView(context, slot, false) : new OplusStatusBarIconView(context, slot, false);
            DynamicIconAnimationController$addIconOnAttachStateChangeListener$1 dynamicIconAnimationController$addIconOnAttachStateChangeListener$1 = new DynamicIconAnimationController$addIconOnAttachStateChangeListener$1();
            dynamicIconAnimationController$addIconOnAttachStateChangeListener$1.this$0 = this;
            VarHandle.storeStoreFence();
            securePaymentIconView.addOnAttachStateChangeListener(dynamicIconAnimationController$addIconOnAttachStateChangeListener$1);
            DynamicContentLayout dynamicContentLayout = this.dynamicIconContent;
            if (dynamicContentLayout != null) {
                dynamicContentLayout.addView(securePaymentIconView, 0, new LinearLayout.LayoutParams(-2, -2));
            }
            this.icon = securePaymentIconView;
        }
        OplusStatusBarIconView oplusStatusBarIconView = this.icon;
        if (oplusStatusBarIconView != null) {
            oplusStatusBarIconView.applyDynamicIcon(DynamicIconGroupViewBinderKt.toDynamicIcon(tipModel), z);
            oplusStatusBarIconView.setVisibility(0);
        }
        TextView textView = this.textView;
        if (textView != null) {
            textView.setText(tipModel.getText());
        }
        TextView textView2 = this.textView;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.ongoing_appops_chip_icon_size);
        DynamicContentLayout dynamicContentLayout2 = this.dynamicIconContent;
        if (dynamicContentLayout2 != null) {
            dynamicContentLayout2.setMaxWidth(this.endSideContainer.getWidth() - dimensionPixelSize);
        }
        DynamicContentLayout dynamicContentLayout3 = this.dynamicIconContent;
        int i = 1;
        if (dynamicContentLayout3 != null) {
            dynamicContentLayout3.setNeedRelayout(true);
        }
        this.animatorList.clear();
        if (z) {
            ViewGroup viewGroup = this.systemIcons;
            DynamicContentLayout dynamicContentLayout4 = this.dynamicIconContent;
            ArrayList<Animator> arrayList = this.animatorList;
            if (viewGroup != null && viewGroup.isShown()) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.systemIcons, (Property<ViewGroup, Float>) View.ALPHA, 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(200L);
                arrayList.add(objectAnimatorOfFloat);
            }
            if (dynamicContentLayout4 != null && dynamicContentLayout4.isShown()) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(300L);
                DynamicIconAnimationController$hide$dynamicIconDisappear$1$1 dynamicIconAnimationController$hide$dynamicIconDisappear$1$1 = new DynamicIconAnimationController$hide$dynamicIconDisappear$1$1(i);
                dynamicIconAnimationController$hide$dynamicIconDisappear$1$1.this$0 = this;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addUpdateListener(dynamicIconAnimationController$hide$dynamicIconDisappear$1$1);
                arrayList.add(valueAnimatorOfFloat);
            }
        }
        if (this.animatorList.isEmpty()) {
            showImmediately();
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(this.animatorList);
        DynamicIconAnimationController$show$lambda$4$$inlined$doOnStart$1 dynamicIconAnimationController$show$lambda$4$$inlined$doOnStart$1 = new DynamicIconAnimationController$show$lambda$4$$inlined$doOnStart$1();
        dynamicIconAnimationController$show$lambda$4$$inlined$doOnStart$1.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet2.addListener(dynamicIconAnimationController$show$lambda$4$$inlined$doOnStart$1);
        DynamicIconAnimationController$show$lambda$4$$inlined$doOnEnd$1 dynamicIconAnimationController$show$lambda$4$$inlined$doOnEnd$1 = new DynamicIconAnimationController$show$lambda$4$$inlined$doOnEnd$1();
        dynamicIconAnimationController$show$lambda$4$$inlined$doOnEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet2.addListener(dynamicIconAnimationController$show$lambda$4$$inlined$doOnEnd$1);
        animatorSet2.start();
        this.animationSet = animatorSet2;
    }

    public final void showImmediately() {
        ViewGroup viewGroup = this.systemIcons;
        if (viewGroup != null) {
            viewGroup.setAlpha(0.0f);
        }
        OplusStatusBarIconView oplusStatusBarIconView = this.icon;
        if (oplusStatusBarIconView != null) {
            oplusStatusBarIconView.setVisibility(0);
        }
        OplusStatusBarIconView oplusStatusBarIconView2 = this.icon;
        if (oplusStatusBarIconView2 != null) {
            oplusStatusBarIconView2.setAlpha(1.0f);
        }
        TextView textView = this.textView;
        if (textView != null) {
            textView.setAlpha(1.0f);
        }
        TextView textView2 = this.textView;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
    }
}
