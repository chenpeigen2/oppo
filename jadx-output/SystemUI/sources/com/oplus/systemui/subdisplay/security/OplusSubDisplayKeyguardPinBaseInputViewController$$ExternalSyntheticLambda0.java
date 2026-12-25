package com.oplus.systemui.subdisplay.security;

import android.view.View;
import com.android.systemui.R;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusSubDisplayKeyguardPinBaseInputViewController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusSubDisplayKeyguardPinBaseInputViewController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusSubDisplayKeyguardPinBaseInputViewController oplusSubDisplayKeyguardPinBaseInputViewController = this.f$0;
        switch (i) {
            case 0:
                View view = oplusSubDisplayKeyguardPinBaseInputViewController.mView;
                return (SubNumericKeyboardWidget) view.findViewById(((OplusSubDisplayKeyguardPinBaseInputView) view).getKeyboardWidgetId());
            default:
                return oplusSubDisplayKeyguardPinBaseInputViewController.mView.findViewById(R.id.click_area);
        }
    }
}
