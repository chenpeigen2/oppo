package com.oplus.systemui.keyguard.ui.view.section;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController;
import com.oplus.systemui.keyguard.ui.binder.OplusKgdMaskViewBinder;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKgdMaskViewModel;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusKgdMaskSection extends KeyguardSection {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusBackgroundMaskSection";
    private View backgroundMaskView;
    private final Lazy gradientMaskController;
    private final NotificationShadeWindowViewController notificationShadeWindowViewController;
    private final OplusKgdMaskViewModel oplusKgdMaskViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusKgdMaskSection(NotificationShadeWindowViewController notificationShadeWindowViewController, OplusKgdMaskViewModel oplusKgdMaskViewModel, Lazy lazy) {
        this.notificationShadeWindowViewController = notificationShadeWindowViewController;
        this.oplusKgdMaskViewModel = oplusKgdMaskViewModel;
        this.gradientMaskController = lazy;
        NotificationShadeWindowView view = notificationShadeWindowViewController.getView();
        this.backgroundMaskView = view != null ? view.findViewById(R.id.oplus_background_mask) : null;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) {
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusBackgroundMaskSection-->".concat("bind backgroundMaskView=" + this.backgroundMaskView));
        }
        ((OplusKeyguardGradientMaskController) this.gradientMaskController.get()).enableMask();
        OplusKgdMaskViewBinder.INSTANCE.bind(this.backgroundMaskView, this.oplusKgdMaskViewModel);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
    }

    public final void setMaskViewAlpha(float f) {
        View view = this.backgroundMaskView;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final boolean setMaskViewAlphaIfNeeded(float f) {
        View view = this.backgroundMaskView;
        if (view == null || view.getAlpha() == f) {
            return false;
        }
        view.setAlpha(f);
        return true;
    }
}
