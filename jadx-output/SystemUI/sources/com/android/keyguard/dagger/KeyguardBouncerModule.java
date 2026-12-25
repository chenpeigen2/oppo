package com.android.keyguard.dagger;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.keyguard.KeyguardSecurityViewFlipper;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface KeyguardBouncerModule {
    static KeyguardSecurityContainer providesKeyguardSecurityContainer(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) layoutInflater.inflate(R.layout.keyguard_security_container_view, viewGroup, false);
        viewGroup.addView(keyguardSecurityContainer);
        return keyguardSecurityContainer;
    }

    static KeyguardSecurityViewFlipper providesKeyguardSecurityViewFlipper(KeyguardSecurityContainer keyguardSecurityContainer) {
        return (KeyguardSecurityViewFlipper) keyguardSecurityContainer.findViewById(R.id.view_flipper);
    }
}
