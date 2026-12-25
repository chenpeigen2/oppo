package com.android.systemui.qs.pipeline.domain.interactor;

import com.android.systemui.shade.ShadeController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PanelInteractorImpl implements PanelInteractor {
    private final ShadeController shadeController;

    public PanelInteractorImpl(ShadeController shadeController) {
        this.shadeController = shadeController;
    }

    public final void animateCollapseQs() {
        this.shadeController.postAnimateCollapseQs();
    }

    public final void collapsePanels() {
        this.shadeController.postAnimateCollapseShade();
    }

    public final void forceCollapsePanels() {
        this.shadeController.postAnimateForceCollapseShade();
    }

    public final void openPanels() {
        this.shadeController.postAnimateExpandQs();
    }
}
