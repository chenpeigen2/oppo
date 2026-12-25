package com.oplus.systemui.subdisplay.security;

import com.android.systemui.R;
import com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardFixedPinViewController;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusSubDisplayKeyguardFixedPinViewController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusSubDisplayKeyguardFixedPinView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusSubDisplayKeyguardFixedPinView oplusSubDisplayKeyguardFixedPinView = this.f$0;
        OplusSubDisplayKeyguardFixedPinViewController.Companion companion = OplusSubDisplayKeyguardFixedPinViewController.Companion;
        return (SubPinSimpleLockInputWidget) oplusSubDisplayKeyguardFixedPinView.findViewById(R.id.pinSixSimpleLockInput);
    }
}
