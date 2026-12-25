package com.android.keyguard;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class KeyguardSimInputView extends KeyguardPinBasedInputView {
    private KeyguardEsimArea disableESimButton;
    private ImageView simImageView;

    public KeyguardSimInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputView, com.android.keyguard.KeyguardAbsKeyInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.simImageView = (ImageView) findViewById(R.id.keyguard_sim);
        this.disableESimButton = (KeyguardEsimArea) findViewById(R.id.keyguard_esim_area);
        super.onFinishInflate();
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputView
    public final void reloadColors() {
        super.reloadColors();
        int color = getContext().getColor(android.R.color.secondary_device_default_settings_light);
        ImageView imageView = this.simImageView;
        if (imageView != null) {
            imageView.getDrawable().setTint(color);
        }
    }

    public final void setESimLocked(int i, boolean z) {
        KeyguardEsimArea keyguardEsimArea = this.disableESimButton;
        if (keyguardEsimArea != null) {
            keyguardEsimArea.setSubscriptionId(i);
        }
        KeyguardEsimArea keyguardEsimArea2 = this.disableESimButton;
        if (keyguardEsimArea2 != null) {
            keyguardEsimArea2.setVisibility(z ? 0 : 8);
        }
        ImageView imageView = this.simImageView;
        if (imageView != null) {
            imageView.setVisibility(z ? 8 : 0);
        }
    }
}
