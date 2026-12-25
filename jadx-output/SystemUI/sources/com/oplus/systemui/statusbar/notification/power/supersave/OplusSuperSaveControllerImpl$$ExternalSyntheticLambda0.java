package com.oplus.systemui.statusbar.notification.power.supersave;

import com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl;
import com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl.EnterTimerTaskListener;
import com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl.ExitTimerTaskListener;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusSuperSaveControllerImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusSuperSaveControllerImpl f$0;

    public /* synthetic */ OplusSuperSaveControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusSuperSaveControllerImpl oplusSuperSaveControllerImpl = this.f$0;
        switch (i) {
            case 0:
                return OplusSuperSaveControllerImpl.$r8$lambda$iHYiGv8SZ2NvWW3qhxU0VL_0_fg(oplusSuperSaveControllerImpl);
            case 1:
                OplusSuperSaveControllerImpl.Companion companion = OplusSuperSaveControllerImpl.Companion;
                return oplusSuperSaveControllerImpl.new ExitTimerTaskListener();
            default:
                OplusSuperSaveControllerImpl.Companion companion2 = OplusSuperSaveControllerImpl.Companion;
                return oplusSuperSaveControllerImpl.new EnterTimerTaskListener();
        }
    }
}
