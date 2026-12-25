package com.android.systemui.media.controls.ui.controller;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeyguardMediaController$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardMediaController f$0;

    public /* synthetic */ KeyguardMediaController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        KeyguardMediaController keyguardMediaController = this.f$0;
        switch (i) {
            case 0:
                return Float.valueOf(KeyguardMediaController.setComposeContent$lambda$12$lambda$2$lambda$1(keyguardMediaController));
            case 1:
                return Boolean.valueOf(KeyguardMediaController.setComposeContent$lambda$12$lambda$5$lambda$4(keyguardMediaController));
            case 2:
                return KeyguardMediaController.setComposeContent$lambda$12$lambda$7$lambda$6(keyguardMediaController);
            default:
                return Boolean.valueOf(keyguardMediaController.getVisible());
        }
    }
}
