package com.oplus.keyguard.security.anim;

import android.view.View;
import com.oplus.keyguard.security.anim.OplusKsBaseSwitchable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusKsBaseSwitchable$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ View f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ View f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        View view = this.f$0;
        View view2 = this.f$1;
        View view3 = this.f$2;
        OplusKsBaseSwitchable.Companion companion = OplusKsBaseSwitchable.Companion;
        if (view != null) {
            view.setRenderEffect(null);
        }
        if (view != null) {
            view.invalidate();
        }
        view2.setRenderEffect(null);
        view2.setAlpha(1.0f);
        view2.setTranslationY(0.0f);
        view3.setVisibility(0);
        return Unit.INSTANCE;
    }
}
