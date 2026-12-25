package com.android.keyguard.dagger;

import android.view.ViewGroup;
import com.android.keyguard.KeyguardBouncerContainerController;
import com.android.keyguard.KeyguardSecurityContainerController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface KeyguardBouncerComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        KeyguardBouncerComponent create(ViewGroup viewGroup);
    }

    KeyguardBouncerContainerController getKeyguardBouncerContainerController();

    KeyguardSecurityContainerController getSecurityContainerController();
}
