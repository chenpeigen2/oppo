package com.oplus.keyguard.security.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.keyguard.security.anim.OplusKsBaseSwitchable;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusKeyguardSecureLockDeviceView extends OplusKeyguardInputView {
    public OplusKeyguardSecureLockDeviceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public OplusKsSwitchable getSwitchable() {
        return new OplusKsBaseSwitchable(this, findViewById(R.id.keyguardMessageWidget), (View) null, (View) null, (View) null, (View) null, (View) null, (View) null, (View) null, (View) null, (OplusKeyguardOlockView) null, (View) null, (View) null, findViewById(R.id.secure_lock_device_tips), 512);
    }

    public final TextView getTipsView() {
        return (TextView) findViewById(R.id.secure_lock_device_tips);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView, com.android.keyguard.KeyguardInputView
    public CharSequence getTitle() {
        return getResources().getString(R.string.oplus_secure_lock_device);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setDefaultFocusHighlightEnabled(false);
    }
}
