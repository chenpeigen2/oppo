package com.oplus.keyguard.security.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import com.oplus.keyguard.security.anim.OplusKsBaseSwitchable;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusKeyguardStudyPinView extends OplusKeyguardFixedPinView {
    public OplusKeyguardStudyPinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardFixedPinView
    public OplusKsSwitchable getSwitchable() {
        return new OplusKsBaseSwitchable(this, findViewById(R.id.keyguardMessageWidget), getPinSimpleLockInputWidget(), (View) null, findViewById(R.id.pinColorNumericKeyboard), findViewById(R.id.kgd_normal_navigation_widget), findViewById(R.id.forgetPasswordButton), findViewById(R.id.showPasswordButton), (View) null, (View) null, (OplusKeyguardOlockView) null, (View) null, (View) null, (View) null, 32256);
    }
}
