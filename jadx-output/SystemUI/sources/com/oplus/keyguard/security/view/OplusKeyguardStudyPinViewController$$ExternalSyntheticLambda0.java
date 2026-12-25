package com.oplus.keyguard.security.view;

import com.android.systemui.R;
import com.oplus.keyguard.security.view.OplusKeyguardStudyPinViewController;
import com.oplus.keyguard.security.widget.NormalSwitchWidget;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusKeyguardStudyPinViewController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusKeyguardStudyPinView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusKeyguardStudyPinView oplusKeyguardStudyPinView = this.f$0;
        OplusKeyguardStudyPinViewController.Companion companion = OplusKeyguardStudyPinViewController.Companion;
        return (NormalSwitchWidget) oplusKeyguardStudyPinView.findViewById(R.id.kgd_security_switch_widget);
    }
}
