package com.google.android.setupdesign.template;

import android.annotation.TargetApi;
import android.os.PersistableBundle;
import android.util.Log;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.car.app.navigation.model.Maneuver;
import com.android.systemui.R;
import com.google.android.setupcompat.template.Mixin;
import com.google.android.setupdesign.GlifLayout;
import com.google.android.setupdesign.util.ItemStyler;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FloatingBackButtonMixin implements Mixin {
    static final String KEY_BACK_BUTTON_ON_CLICK_COUNT = "BackButton_onClickCount";
    public View.OnClickListener listener;
    public final GlifLayout templateLayout;
    boolean tryInflatingBackButton = false;
    public int clickCount = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface BackButtonListener {
    }

    public FloatingBackButtonMixin(GlifLayout glifLayout) {
        this.templateLayout = glifLayout;
    }

    public Button getBackButton() {
        GlifLayout glifLayout = this.templateLayout;
        Button button = (Button) glifLayout.findManagedViewById(R.id.sud_floating_back_button);
        if (button == null) {
            Log.w("FloatingBackButtonMixin", "Can't find the back button.");
        }
        if (button != null) {
            return button;
        }
        if (!this.tryInflatingBackButton) {
            this.tryInflatingBackButton = true;
            ViewStub viewStub = (ViewStub) glifLayout.findManagedViewById(R.id.sud_floating_back_button_stub);
            if (viewStub != null) {
                try {
                    inflateButton(viewStub);
                } catch (InflateException e) {
                    Log.w("FloatingBackButtonMixin", "Incorrect theme:" + e.toString());
                    return null;
                }
            }
        }
        Button button2 = (Button) glifLayout.findManagedViewById(R.id.sud_floating_back_button);
        if (button2 == null) {
            Log.w("FloatingBackButtonMixin", "Can't find the back button.");
        }
        return button2;
    }

    public BackButtonListener getBackButtonListener() {
        return null;
    }

    public FrameLayout getContainerView() {
        return (FrameLayout) this.templateLayout.findManagedViewById(R.id.sud_layout_floating_back_button_container);
    }

    @TargetApi(Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED)
    public PersistableBundle getMetrics() {
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt(KEY_BACK_BUTTON_ON_CLICK_COUNT, this.clickCount);
        return persistableBundle;
    }

    public View.OnClickListener getOnClickListener() {
        return this.listener;
    }

    public int getVisibility() {
        if (getBackButton() != null) {
            return getBackButton().getVisibility();
        }
        return 8;
    }

    public void inflateButton(ViewStub viewStub) {
        GlifLayout glifLayout = this.templateLayout;
        viewStub.setLayoutInflater(LayoutInflater.from(glifLayout.getContext()));
        viewStub.inflate();
        Button button = (Button) glifLayout.findManagedViewById(R.id.sud_floating_back_button);
        View viewFindManagedViewById = glifLayout.findManagedViewById(R.id.suc_layout_title);
        if (button != null) {
            ItemStyler.applyFocusRingDrawable(button.getContext(), button, ItemStyler.FocusIndicatorShape.CIRCLE);
            if (viewFindManagedViewById != null) {
                button.setAccessibilityTraversalBefore(viewFindManagedViewById.getId());
            }
        }
    }

    public void setOnBackPressedCallback(BackButtonListener backButtonListener) {
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        Button backButton = getBackButton();
        if (backButton != null) {
            this.listener = onClickListener;
            FloatingBackButtonMixin$$ExternalSyntheticLambda0 floatingBackButtonMixin$$ExternalSyntheticLambda0 = new FloatingBackButtonMixin$$ExternalSyntheticLambda0();
            floatingBackButtonMixin$$ExternalSyntheticLambda0.f$0 = this;
            floatingBackButtonMixin$$ExternalSyntheticLambda0.f$1 = onClickListener;
            VarHandle.storeStoreFence();
            backButton.setOnClickListener(floatingBackButtonMixin$$ExternalSyntheticLambda0);
        }
    }

    public void setVisibility(int i) {
        Button backButton = getBackButton();
        if (backButton != null) {
            backButton.setVisibility(i);
            getContainerView().setVisibility(i);
        }
    }
}
