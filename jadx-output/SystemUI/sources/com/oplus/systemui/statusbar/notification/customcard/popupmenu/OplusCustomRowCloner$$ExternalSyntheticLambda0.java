package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomRowCloner;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusCustomRowCloner$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusCustomRowCloner f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        final OplusCustomRowCloner oplusCustomRowCloner = this.f$0;
        OplusCustomRowCloner.Companion companion = OplusCustomRowCloner.Companion;
        return new ViewOutlineProvider() { // from class: com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomRowCloner$smoothCornerV2OutlineProvider$2$1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                OplusCustomViewRoundClipView oplusCustomViewRoundClipView = view instanceof OplusCustomViewRoundClipView ? (OplusCustomViewRoundClipView) view : null;
                if (oplusCustomViewRoundClipView == null) {
                    return;
                }
                int clipLeftAmount = oplusCustomViewRoundClipView.getClipLeftAmount();
                int clipRightAmount = oplusCustomViewRoundClipView.getClipRightAmount();
                int height = oplusCustomViewRoundClipView.getHeight();
                if (outline != null) {
                    OplusCustomRowCloner oplusCustomRowCloner2 = oplusCustomRowCloner;
                    new OplusOutlineAdapter(outline, 1).setSmoothRoundRect(clipLeftAmount, 0, clipRightAmount, height, oplusCustomRowCloner2.radius, oplusCustomRowCloner2.weight);
                }
            }
        };
    }
}
