package com.android.systemui.statusbar.notification;

import android.view.View;
import com.android.systemui.statusbar.notification.collection.provider.SectionHeaderVisibilityProvider;
import com.android.systemui.statusbar.notification.collection.render.NodeController;
import com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OnboardingAffordanceManager {
    private NodeController _nodeController;
    private final MutableStateFlow _view;
    private final String label;
    private final SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider;
    private final StateFlow view;

    public OnboardingAffordanceManager(String str, SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider) {
        this.label = str;
        this.sectionHeaderVisibilityProvider = sectionHeaderVisibilityProvider;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._view = MutableStateFlow;
        this.view = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final NodeController getNodeController() {
        NodeController nodeController = this._nodeController;
        if (nodeController == null || !this.sectionHeaderVisibilityProvider.getSectionHeadersVisible()) {
            return null;
        }
        return nodeController;
    }

    public final StateFlow getView() {
        return this.view;
    }

    public final void setOnboardingAffordanceView(OnboardingAffordanceView onboardingAffordanceView) {
        if (Intrinsics.areEqual(onboardingAffordanceView, this._view.getValue())) {
            return;
        }
        this._view.setValue(onboardingAffordanceView);
        this._nodeController = onboardingAffordanceView != null ? new AffordanceNodeController(this.label, onboardingAffordanceView) : null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class AffordanceNodeController implements NodeController {
        private final String nodeLabel;
        private final OnboardingAffordanceView view;

        public AffordanceNodeController(String str, OnboardingAffordanceView onboardingAffordanceView) {
            this.nodeLabel = str;
            this.view = onboardingAffordanceView;
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public /* bridge */ /* synthetic */ void addChildAt(NodeController nodeController, int i) {
            super.addChildAt(nodeController, i);
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public /* bridge */ /* synthetic */ View getChildAt(int i) {
            return super.getChildAt(i);
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public /* bridge */ /* synthetic */ int getChildCount() {
            return super.getChildCount();
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public String getNodeLabel() {
            return this.nodeLabel;
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public /* bridge */ /* synthetic */ void moveChildTo(NodeController nodeController, int i) {
            super.moveChildTo(nodeController, i);
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public final boolean offerToKeepInParentForAnimation() {
            return false;
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public final void onViewAdded() {
            getView().setContentVisibleAnimated(true);
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public /* bridge */ /* synthetic */ void removeChild(NodeController nodeController, boolean z) {
            super.removeChild(nodeController, z);
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public final boolean removeFromParentIfKeptForAnimation() {
            return false;
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public final void resetKeepInParentForAnimation() {
        }

        @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
        public OnboardingAffordanceView getView() {
            return this.view;
        }
    }
}
