package com.android.systemui.biometrics.ui.viewmodel;

import android.graphics.drawable.Drawable;
import android.hardware.biometrics.PromptContentView;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.biometrics.shared.model.BiometricUserInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricPromptHeaderViewModelImpl implements CredentialHeaderViewModel {
    private final PromptContentView contentView;
    private final String description;
    private final Drawable icon;
    private final String logoDescription;
    private final BiometricPromptRequest.Credential request;
    public final boolean showEmergencyCallButton;
    private final String subtitle;
    private final String title;
    private final BiometricUserInfo user;

    public BiometricPromptHeaderViewModelImpl(BiometricPromptRequest.Credential credential, BiometricUserInfo biometricUserInfo, String str, String str2, String str3, PromptContentView promptContentView, Drawable drawable, String str4, boolean z) {
        this.request = credential;
        this.user = biometricUserInfo;
        this.title = str;
        this.subtitle = str2;
        this.description = str3;
        this.contentView = promptContentView;
        this.icon = drawable;
        this.logoDescription = str4;
        this.showEmergencyCallButton = z;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel
    public PromptContentView getContentView() {
        return this.contentView;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel
    public String getDescription() {
        return this.description;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel
    public Drawable getIcon() {
        return this.icon;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel
    public String getLogoDescription() {
        return this.logoDescription;
    }

    public final BiometricPromptRequest.Credential getRequest() {
        return this.request;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel
    public boolean getShowEmergencyCallButton() {
        return this.showEmergencyCallButton;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel
    public String getSubtitle() {
        return this.subtitle;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel
    public String getTitle() {
        return this.title;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel
    public BiometricUserInfo getUser() {
        return this.user;
    }

    public /* synthetic */ BiometricPromptHeaderViewModelImpl(BiometricPromptRequest.Credential credential, BiometricUserInfo biometricUserInfo, String str, String str2, Drawable drawable, String str3, boolean z, int i) {
        this(credential, biometricUserInfo, str, "", str2, null, drawable, str3, z);
    }
}
