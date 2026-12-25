package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaOutputActionsInteractor$onBarClick$1$1$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaOutputActionsInteractor this$0;

    public /* synthetic */ MediaOutputActionsInteractor$onBarClick$1$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.mediaOutputDialogManager.dismiss();
                break;
            default:
                this.this$0.mediaOutputDialogManager.dismiss();
                break;
        }
        return Unit.INSTANCE;
    }
}
