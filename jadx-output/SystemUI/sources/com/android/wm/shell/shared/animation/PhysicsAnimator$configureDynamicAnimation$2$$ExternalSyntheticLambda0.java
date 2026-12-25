package com.android.wm.shell.shared.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PhysicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ FloatPropertyCompat f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ DynamicAnimation f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(PhysicsAnimator.AnonymousClass2.onAnimationEnd$lambda$0(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (PhysicsAnimator.InternalListener) obj));
    }
}
