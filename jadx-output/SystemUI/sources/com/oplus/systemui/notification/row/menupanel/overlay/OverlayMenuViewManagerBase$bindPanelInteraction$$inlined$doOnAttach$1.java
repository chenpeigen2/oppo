package com.oplus.systemui.notification.row.menupanel.overlay;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ int $generation$inlined;
    public /* synthetic */ Object $panel$inlined;
    public final /* synthetic */ int $r8$classId = 0;
    public /* synthetic */ OverlayMenuShowRequest $request$inlined;
    public /* synthetic */ OverlayMenuPanelView $this_doOnAttach;
    public /* synthetic */ OverlayMenuViewManagerBase this$0;

    public OverlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1(View view, OverlayMenuViewManagerBase overlayMenuViewManagerBase, OverlayMenuPanelView overlayMenuPanelView, OverlayMenuShowRequest overlayMenuShowRequest, int i) {
        this.$panel$inlined = view;
        this.this$0 = overlayMenuViewManagerBase;
        this.$this_doOnAttach = overlayMenuPanelView;
        this.$request$inlined = overlayMenuShowRequest;
        this.$generation$inlined = i;
    }

    private final void onViewAttachedToWindow$com$oplus$systemui$notification$row$menupanel$overlay$OverlayMenuViewManagerBase$bindPanelInteraction$lambda$13$$inlined$doOnDetach$1(View view) {
    }

    private final void onViewDetachedFromWindow$com$oplus$systemui$notification$row$menupanel$overlay$OverlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.$r8$classId) {
            case 0:
                this.$this_doOnAttach.removeOnAttachStateChangeListener(this);
                OverlayMenuPanelView overlayMenuPanelView = (OverlayMenuPanelView) this.$panel$inlined;
                if (!overlayMenuPanelView.isAttachedToWindow()) {
                    OverlayMenuViewManagerBase.access$onPanelDetached(this.this$0, (OverlayMenuPanelView) this.$panel$inlined, this.$generation$inlined);
                    break;
                } else {
                    overlayMenuPanelView.addOnAttachStateChangeListener(new OverlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1(overlayMenuPanelView, this.this$0, (OverlayMenuPanelView) this.$panel$inlined, this.$request$inlined, this.$generation$inlined));
                    break;
                }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.$r8$classId) {
            case 0:
                break;
            default:
                ((View) this.$panel$inlined).removeOnAttachStateChangeListener(this);
                OverlayMenuViewManagerBase.access$onPanelDetached(this.this$0, this.$this_doOnAttach, this.$generation$inlined);
                break;
        }
    }

    public /* synthetic */ OverlayMenuViewManagerBase$bindPanelInteraction$$inlined$doOnAttach$1() {
    }
}
