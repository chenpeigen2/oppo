package com.google.android.setupdesign.template;

import android.util.AttributeSet;
import android.util.Log;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupcompat.template.Mixin;
import com.google.android.setupdesign.util.ItemStyler;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FloatingActionButtonMixin implements Mixin {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FloatingActionButtonMixin";
    private View.OnClickListener listener;
    private final TemplateLayout templateLayout;
    public boolean tryInflatingActionButton;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public FloatingActionButtonMixin(TemplateLayout templateLayout, AttributeSet attributeSet, int i) {
        this.templateLayout = templateLayout;
    }

    private final FrameLayout getContainerView() {
        return (FrameLayout) this.templateLayout.findManagedViewById(R.id.sud_layout_floating_action_button_container);
    }

    public static /* synthetic */ void getTryInflatingActionButton$annotations() {
    }

    public final MaterialButton getActionButton() {
        if (!this.tryInflatingActionButton) {
            this.tryInflatingActionButton = true;
            ViewStub viewStub = (ViewStub) this.templateLayout.findManagedViewById(R.id.sud_floating_action_button_stub);
            if (viewStub == null) {
                return null;
            }
            try {
                inflateButton(viewStub);
            } catch (InflateException e) {
                Log.w(TAG, "Incorrect theme", e);
                return null;
            }
        }
        MaterialButton materialButton = (MaterialButton) this.templateLayout.findManagedViewById(R.id.sud_floating_action_button);
        if (materialButton == null) {
            Log.w(TAG, "Can't find the action button.");
        }
        return materialButton;
    }

    public final View.OnClickListener getOnClickListener() {
        return this.listener;
    }

    public final boolean getTryInflatingActionButton() {
        return this.tryInflatingActionButton;
    }

    public final int getVisibility() {
        MaterialButton actionButton = getActionButton();
        if (actionButton != null) {
            return actionButton.getVisibility();
        }
        return 8;
    }

    public final void inflateButton(ViewStub viewStub) {
        viewStub.setLayoutInflater(LayoutInflater.from(this.templateLayout.getContext()));
        viewStub.inflate();
        MaterialButton materialButton = (MaterialButton) this.templateLayout.findManagedViewById(R.id.sud_floating_action_button);
        if (materialButton == null) {
            Log.w(TAG, "Can't find the action button.");
        }
        if (materialButton == null) {
            return;
        }
        ItemStyler.applyFocusRingDrawable(materialButton.getContext(), materialButton, ItemStyler.FocusIndicatorShape.CIRCLE);
    }

    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.listener = onClickListener;
        MaterialButton actionButton = getActionButton();
        if (actionButton != null) {
            FloatingActionButtonMixin$$ExternalSyntheticLambda0 floatingActionButtonMixin$$ExternalSyntheticLambda0 = new FloatingActionButtonMixin$$ExternalSyntheticLambda0();
            floatingActionButtonMixin$$ExternalSyntheticLambda0.f$0 = onClickListener;
            VarHandle.storeStoreFence();
            actionButton.setOnClickListener(floatingActionButtonMixin$$ExternalSyntheticLambda0);
        }
    }

    public final void setTryInflatingActionButton(boolean z) {
        this.tryInflatingActionButton = z;
    }

    public final void setVisibility(int i) {
        MaterialButton actionButton = getActionButton();
        if (actionButton != null) {
            actionButton.setVisibility(i);
        }
        FrameLayout containerView = getContainerView();
        if (containerView != null) {
            containerView.setVisibility(i);
        }
    }
}
