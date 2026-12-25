package com.oplus.systemui.subdisplay.security;

import android.widget.RelativeLayout;
import com.android.systemui.R;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusSubDisplayKeyguardPatternView f$0;

    public /* synthetic */ OplusSubDisplayKeyguardPatternViewController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusSubDisplayKeyguardPatternView oplusSubDisplayKeyguardPatternView = this.f$0;
        switch (i) {
            case 0:
                return (RelativeLayout) oplusSubDisplayKeyguardPatternView.findViewById(R.id.click_area);
            case 1:
                return (AutoConfigTextView) oplusSubDisplayKeyguardPatternView.findViewById(R.id.cancel);
            default:
                return (SubCOUILockPatternView) oplusSubDisplayKeyguardPatternView.findViewById(R.id.colorLockPatternView);
        }
    }
}
