package com.oplus.systemui.subdisplay.keyguard;

import com.android.systemui.R;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.systemui.subdisplay.keyguard.SubDisplayKeyguardWindowView;
import com.oplus.systemui.subdisplay.security.SubLockViewHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SubDisplayKeyguardWindowView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SubDisplayKeyguardWindowView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                SubDisplayKeyguardWindowView.Companion companion = SubDisplayKeyguardWindowView.Companion;
                EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) ((SubDisplayKeyguardWindowView) obj).findViewById(R.id.lav_lock_view);
                if (effectiveAnimationView != null) {
                    return new SubLockViewHelper(effectiveAnimationView);
                }
                return null;
            case 1:
                return SubDisplayKeyguardWindowView.$r8$lambda$wlMNNqeYB7Ot5oQmjaecnz6IRT0((SubDisplayKeyguardWindowView) obj);
            default:
                Function0 function0 = (Function0) obj;
                SubDisplayKeyguardWindowView.Companion companion2 = SubDisplayKeyguardWindowView.Companion;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
        }
    }
}
