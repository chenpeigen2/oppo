package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CustomOverlayMenuViewManager$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;
    public /* synthetic */ CustomOverlayMenuViewManager f$1;

    public /* synthetic */ CustomOverlayMenuViewManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return OplusCustomViewCloner.Companion.newInstance(this.f$0, this.f$1.getWindowManager());
            case 1:
                return CustomOverlayMenuViewManager.$r8$lambda$13YiGf_0ePWowu9bdGLOglJ_JUc(this.f$0, this.f$1);
            default:
                return CustomOverlayMenuViewManager.$r8$lambda$agxm_iEuaX6no64Z2c_DFV568f0(this.f$0, this.f$1);
        }
    }
}
