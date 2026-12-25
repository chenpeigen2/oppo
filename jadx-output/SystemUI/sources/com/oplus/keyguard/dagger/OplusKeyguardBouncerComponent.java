package com.oplus.keyguard.dagger;

import android.view.ViewGroup;
import com.android.keyguard.KeyguardBouncerContainerController;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.dagger.KeyguardBouncerComponent;
import com.oplus.keyguard.KeyguardBouncerContainerControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusKeyguardBouncerComponent extends KeyguardBouncerComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends KeyguardBouncerComponent.Factory {
        @Override // com.android.keyguard.dagger.KeyguardBouncerComponent.Factory
        /* synthetic */ KeyguardBouncerComponent create(ViewGroup viewGroup);

        @Override // com.android.keyguard.dagger.KeyguardBouncerComponent.Factory
        OplusKeyguardBouncerComponent create(ViewGroup viewGroup);
    }

    @Override // com.android.keyguard.dagger.KeyguardBouncerComponent
    /* synthetic */ KeyguardBouncerContainerController getKeyguardBouncerContainerController();

    @Override // com.android.keyguard.dagger.KeyguardBouncerComponent
    KeyguardBouncerContainerControllerImpl getKeyguardBouncerContainerController();

    @Override // com.android.keyguard.dagger.KeyguardBouncerComponent
    /* synthetic */ KeyguardSecurityContainerController getSecurityContainerController();
}
