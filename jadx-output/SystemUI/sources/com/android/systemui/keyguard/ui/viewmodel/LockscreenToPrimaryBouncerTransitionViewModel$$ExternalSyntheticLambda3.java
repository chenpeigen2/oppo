package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenToPrimaryBouncerTransitionViewModel f$0;

    public /* synthetic */ LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel = this.f$0;
        Float f = (Float) obj;
        switch (i) {
            case 0:
                f.getClass();
                return LockscreenToPrimaryBouncerTransitionViewModel.$r8$lambda$hpGu_7qF8yVAkScwdperNe5H1cw(lockscreenToPrimaryBouncerTransitionViewModel, ((Boolean) obj2).booleanValue());
            default:
                return LockscreenToPrimaryBouncerTransitionViewModel.$r8$lambda$AhXD_Jlf9QqTfEpcoi5sYRLOx5g(lockscreenToPrimaryBouncerTransitionViewModel, f.floatValue(), ((Boolean) obj2).booleanValue());
        }
    }
}
