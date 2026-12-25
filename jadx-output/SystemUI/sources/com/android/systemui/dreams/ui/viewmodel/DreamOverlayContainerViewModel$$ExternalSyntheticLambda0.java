package com.android.systemui.dreams.ui.viewmodel;

import com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamOverlayContainerViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DreamOverlayContainerViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                DreamOverlayContainerViewModel dreamOverlayContainerViewModel = (DreamOverlayContainerViewModel) obj;
                return dreamOverlayContainerViewModel.dialogDelegateFactory.create(dreamOverlayContainerViewModel);
            case 1:
                ((DreamOverlayContainerViewModel) obj).showDialog();
                return Unit.INSTANCE;
            default:
                return ((DreamEdgeSwipeViewModel.Factory) obj).create();
        }
    }
}
