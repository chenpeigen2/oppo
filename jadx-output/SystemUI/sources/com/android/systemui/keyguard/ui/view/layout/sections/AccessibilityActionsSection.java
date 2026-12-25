package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlayOverlappingView;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.AccessibilityActionsViewModel;
import com.android.systemui.util.Utils;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AccessibilityActionsSection extends KeyguardSection {
    private DisposableHandle accessibilityActionsViewHandle;
    private final AccessibilityActionsViewModel accessibilityActionsViewModel;
    private ConstraintLayout cachedConstraintLayout;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final Context context;

    public AccessibilityActionsSection(Context context, CommunalSettingsInteractor communalSettingsInteractor, AccessibilityActionsViewModel accessibilityActionsViewModel) {
        this.context = context;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.accessibilityActionsViewModel = accessibilityActionsViewModel;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
        if (this.communalSettingsInteractor.isCommunalFlagEnabled()) {
            this.cachedConstraintLayout = constraintLayout;
            UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView = new UdfpsAccessibilityOverlayOverlappingView(constraintLayout.getContext(), null);
            udfpsAccessibilityOverlayOverlappingView.setId(R.id.accessibility_actions_view);
            constraintLayout.addView(udfpsAccessibilityOverlayOverlappingView);
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) {
        constraintSet.connect(R.id.accessibility_actions_view, 3, 0, 3, Utils.getStatusBarHeaderHeightKeyguard(this.context));
        constraintSet.connect(R.id.accessibility_actions_view, 4, 0, 4);
        constraintSet.connect(R.id.accessibility_actions_view, 6, 0, 6);
        constraintSet.connect(R.id.accessibility_actions_view, 7, 0, 7);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        if (this.communalSettingsInteractor.isCommunalFlagEnabled()) {
            this.accessibilityActionsViewHandle = AccessibilityActionsViewBinder.INSTANCE.bind((UdfpsAccessibilityOverlayOverlappingView) constraintLayout.requireViewById(R.id.accessibility_actions_view), this.accessibilityActionsViewModel);
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
        DisposableHandle disposableHandle = this.accessibilityActionsViewHandle;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        this.accessibilityActionsViewHandle = null;
        ExtensionsKt.removeView(constraintLayout, R.id.accessibility_actions_view);
    }
}
