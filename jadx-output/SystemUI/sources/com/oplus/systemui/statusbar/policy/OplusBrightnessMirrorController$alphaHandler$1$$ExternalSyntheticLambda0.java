package com.oplus.systemui.statusbar.policy;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusBrightnessMirrorController$alphaHandler$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusBrightnessMirrorController f$0;

    public /* synthetic */ OplusBrightnessMirrorController$alphaHandler$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusBrightnessMirrorController oplusBrightnessMirrorController = this.f$0;
        switch (i) {
            case 0:
                oplusBrightnessMirrorController.mBrightnessMirror.setVisibility(4);
                break;
            default:
                oplusBrightnessMirrorController.handleMirrorInvisible();
                break;
        }
        return Unit.INSTANCE;
    }
}
