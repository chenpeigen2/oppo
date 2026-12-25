package com.android.keyguard;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardUnfoldTransition$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardUnfoldTransition f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ KeyguardUnfoldTransition$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return KeyguardUnfoldTransition.$r8$lambda$WQqVaDetX1WLDzwwlpPR2BpFQ78(this.f$0, (UnfoldTransitionProgressProvider) this.f$1);
            case 1:
                return KeyguardUnfoldTransition.m5129$r8$lambda$oCFUYjMZwpltaOr1d0r8EOdPc(this.f$0, (UnfoldTransitionProgressProvider) this.f$1);
            default:
                return Boolean.valueOf(((StatusBarStateController) this.f$1).getState() == 1 && !this.f$0.statusViewCentered);
        }
    }
}
