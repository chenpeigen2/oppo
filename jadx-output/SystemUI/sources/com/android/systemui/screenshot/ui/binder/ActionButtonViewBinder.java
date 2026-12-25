package com.android.systemui.screenshot.ui.binder;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.screenshot.ui.TransitioningIconDrawable;
import com.android.systemui.screenshot.ui.TransitioningIconDrawable$transitionAnimator$lambda$1$$inlined$doOnEnd$1;
import com.android.systemui.screenshot.ui.viewmodel.ActionButtonViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActionButtonViewBinder {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ui.binder.ActionButtonViewBinder$bind$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ ActionButtonViewModel $viewModel;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$viewModel.getOnClicked().invoke();
        }
    }

    public final void bind(View view, ActionButtonViewModel actionButtonViewModel) throws Resources.NotFoundException {
        ImageView imageView = (ImageView) view.requireViewById(R.id.overlay_action_chip_icon);
        TextView textView = (TextView) view.requireViewById(R.id.overlay_action_chip_text);
        if (imageView.getDrawable() == null) {
            TransitioningIconDrawable transitioningIconDrawable = new TransitioningIconDrawable();
            transitioningIconDrawable.alpha = 255;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.getClass();
            TransitioningIconDrawable$transitionAnimator$lambda$1$$inlined$doOnEnd$1 transitioningIconDrawable$transitionAnimator$lambda$1$$inlined$doOnEnd$1 = new TransitioningIconDrawable$transitionAnimator$lambda$1$$inlined$doOnEnd$1();
            transitioningIconDrawable$transitionAnimator$lambda$1$$inlined$doOnEnd$1.this$0 = transitioningIconDrawable;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addListener(transitioningIconDrawable$transitionAnimator$lambda$1$$inlined$doOnEnd$1);
            transitioningIconDrawable.transitionAnimator = valueAnimatorOfFloat;
            imageView.setImageDrawable(transitioningIconDrawable);
        }
        Drawable drawable = imageView.getDrawable();
        TransitioningIconDrawable transitioningIconDrawable2 = drawable instanceof TransitioningIconDrawable ? (TransitioningIconDrawable) drawable : null;
        if (transitioningIconDrawable2 != null) {
            transitioningIconDrawable2.setIcon(actionButtonViewModel.getAppearance().getIcon());
        }
        imageView.setImageDrawable(actionButtonViewModel.getAppearance().getIcon());
        if (!actionButtonViewModel.getAppearance().getTint()) {
            imageView.setImageTintList(null);
        }
        textView.setText(actionButtonViewModel.getAppearance().getLabel());
        Drawable customBackground = actionButtonViewModel.getAppearance().getCustomBackground();
        if (customBackground != null) {
            if (customBackground.canApplyTheme()) {
                customBackground.applyTheme(view.getRootView().getContext().getTheme());
            }
            view.setBackground(customBackground);
        }
        CharSequence label = actionButtonViewModel.getAppearance().getLabel();
        boolean z = label != null && label.length() > 0;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView.getLayoutParams();
        if (z) {
            layoutParams.setMarginStart(imageView.getResources().getDimensionPixelSize(R.dimen.overlay_action_chip_padding_start));
            layoutParams.setMarginEnd(imageView.getResources().getDimensionPixelSize(R.dimen.overlay_action_chip_spacing));
            layoutParams2.setMarginStart(0);
            layoutParams2.setMarginEnd(textView.getResources().getDimensionPixelSize(R.dimen.overlay_action_chip_padding_end));
        } else {
            int dimensionPixelSize = imageView.getResources().getDimensionPixelSize(R.dimen.overlay_action_chip_icon_only_padding_horizontal);
            layoutParams.setMarginStart(dimensionPixelSize);
            layoutParams.setMarginEnd(dimensionPixelSize);
        }
        imageView.setLayoutParams(layoutParams);
        textView.setLayoutParams(layoutParams2);
        if (actionButtonViewModel.getOnClicked() != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$viewModel = actionButtonViewModel;
            VarHandle.storeStoreFence();
            view.setOnClickListener(anonymousClass2);
        } else {
            view.setOnClickListener(null);
        }
        view.setTag(Integer.valueOf(actionButtonViewModel.getId()));
        view.setContentDescription(actionButtonViewModel.getAppearance().getDescription());
        view.setVisibility(0);
        view.setAlpha(1.0f);
    }
}
