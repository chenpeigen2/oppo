package com.android.systemui.qs;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FooterActionsController {
    private final FgsManagerController fgsManagerController;

    public FooterActionsController(FgsManagerController fgsManagerController) {
        this.fgsManagerController = fgsManagerController;
    }

    public final void init() {
        ((FgsManagerControllerImpl) this.fgsManagerController).init();
    }
}
