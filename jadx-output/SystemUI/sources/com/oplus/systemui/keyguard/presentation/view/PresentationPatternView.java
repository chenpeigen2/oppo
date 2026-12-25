package com.oplus.systemui.keyguard.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.systemui.keyguard.presentation.anim.OplusKsPresentationSwitchable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PresentationPatternView extends PresentationInputView {
    private View colorLockPatternView;

    public /* synthetic */ PresentationPatternView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public OplusKsSwitchable getSwitchable() {
        return new OplusKsPresentationSwitchable(this, findViewById(R.id.keyguardMessageWidget), null, this.colorLockPatternView, null);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.colorLockPatternView = findViewById(R.id.colorLockPatternView);
    }

    @Override // com.oplus.systemui.keyguard.presentation.view.PresentationInputView
    public final void resetPasswordText(boolean z) {
    }

    @Override // com.oplus.systemui.keyguard.presentation.view.PresentationInputView
    public final void setPasswordEntryEnabled(boolean z, boolean z2) {
        View view;
        if ((z2 || z) && (view = this.colorLockPatternView) != null) {
            view.setEnabled(z);
        }
    }

    public PresentationPatternView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public PresentationPatternView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public PresentationPatternView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public PresentationPatternView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
