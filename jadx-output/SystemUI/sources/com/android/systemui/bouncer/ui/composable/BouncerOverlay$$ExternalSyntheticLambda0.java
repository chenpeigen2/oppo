package com.android.systemui.bouncer.ui.composable;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerOverlay$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BouncerOverlay f$0;

    public /* synthetic */ BouncerOverlay$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        BouncerOverlay bouncerOverlay = this.f$0;
        switch (i) {
            case 0:
                return bouncerOverlay.actionsViewModelFactory.create();
            default:
                return bouncerOverlay.contentViewModelFactory.create();
        }
    }
}
