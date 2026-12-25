package com.android.systemui.biometrics.domain.model;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.hardware.biometrics.FallbackOption;
import android.hardware.biometrics.PromptContentView;
import android.hardware.biometrics.PromptInfo;
import com.android.systemui.biometrics.Utils;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.BiometricUserInfo;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BiometricPromptRequest {
    private final String opPackageName;
    private final BiometricOperationInfo operationInfo;
    private final PromptInfo promptInfo;
    private final BiometricUserInfo userInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Biometric extends BiometricPromptRequest {
        private final BiometricModalities modalities;

        public Biometric(PromptInfo promptInfo, BiometricUserInfo biometricUserInfo, BiometricOperationInfo biometricOperationInfo, BiometricModalities biometricModalities, String str) {
            super(promptInfo, biometricUserInfo, biometricOperationInfo, str);
            this.modalities = biometricModalities;
        }

        public final BiometricModalities getModalities() {
            return this.modalities;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Credential extends BiometricPromptRequest {
        public final boolean biometricsRequested;
        public final boolean credentialAllowed;
        public final boolean credentialRequested;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Password extends Credential {
            public Password(PromptInfo promptInfo, BiometricUserInfo biometricUserInfo, BiometricOperationInfo biometricOperationInfo, String str) {
                super(promptInfo, biometricUserInfo, biometricOperationInfo, str);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Pattern extends Credential {
            public final boolean stealthMode;

            public Pattern(PromptInfo promptInfo, BiometricUserInfo biometricUserInfo, BiometricOperationInfo biometricOperationInfo, String str, boolean z) {
                super(promptInfo, biometricUserInfo, biometricOperationInfo, str);
                this.stealthMode = z;
            }

            public final boolean getStealthMode() {
                return this.stealthMode;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Pin extends Credential {
            public Pin(PromptInfo promptInfo, BiometricUserInfo biometricUserInfo, BiometricOperationInfo biometricOperationInfo, String str) {
                super(promptInfo, biometricUserInfo, biometricOperationInfo, str);
            }
        }

        public Credential(PromptInfo promptInfo, BiometricUserInfo biometricUserInfo, BiometricOperationInfo biometricOperationInfo, String str) {
            super(promptInfo, biometricUserInfo, biometricOperationInfo, str);
            this.biometricsRequested = Utils.isBiometricAllowed(promptInfo);
            this.credentialAllowed = Utils.isDeviceCredentialAllowed(promptInfo);
            this.credentialRequested = promptInfo.isDeviceCredentialAllowed();
        }

        public final boolean getBiometricsRequested() {
            return this.biometricsRequested;
        }

        public final boolean getCredentialAllowed() {
            return this.credentialAllowed;
        }

        public final boolean getCredentialRequested() {
            return this.credentialRequested;
        }
    }

    public BiometricPromptRequest(PromptInfo promptInfo, BiometricUserInfo biometricUserInfo, BiometricOperationInfo biometricOperationInfo, String str) {
        this.promptInfo = promptInfo;
        this.opPackageName = str;
        this.userInfo = biometricUserInfo;
        this.operationInfo = biometricOperationInfo;
    }

    public final boolean getAllowBackgroundAuthentication() {
        return this.promptInfo.isAllowBackgroundAuthentication();
    }

    public final ComponentName getComponentNameForConfirmDeviceCredentialActivity() {
        return this.promptInfo.getRealCallerForConfirmDeviceCredentialActivity();
    }

    public final PromptContentView getContentView() {
        return this.promptInfo.getContentView();
    }

    public final String getCredentialDescription() {
        CharSequence deviceCredentialDescription = this.promptInfo.getDeviceCredentialDescription();
        return (deviceCredentialDescription == null || deviceCredentialDescription.length() == 0) ? getDescription() : deviceCredentialDescription.toString();
    }

    public final String getCredentialSubtitle() {
        CharSequence deviceCredentialSubtitle = this.promptInfo.getDeviceCredentialSubtitle();
        return (deviceCredentialSubtitle == null || deviceCredentialSubtitle.length() == 0) ? getSubtitle() : deviceCredentialSubtitle.toString();
    }

    public final String getCredentialTitle() {
        CharSequence deviceCredentialTitle = this.promptInfo.getDeviceCredentialTitle();
        return (deviceCredentialTitle == null || deviceCredentialTitle.length() == 0) ? getTitle() : deviceCredentialTitle.toString();
    }

    public final String getDescription() {
        String string;
        CharSequence description = this.promptInfo.getDescription();
        return (description == null || (string = description.toString()) == null) ? "" : string;
    }

    public final List<FallbackOption> getFallbackOptions() {
        return this.promptInfo.getFallbackOptions();
    }

    public final Bitmap getLogoBitmap() {
        return this.promptInfo.getLogo();
    }

    public final String getLogoDescription() {
        return this.promptInfo.getLogoDescription();
    }

    public final String getNegativeButtonText() {
        String string;
        CharSequence negativeButtonText = this.promptInfo.getNegativeButtonText();
        return (negativeButtonText == null || (string = negativeButtonText.toString()) == null) ? "" : string;
    }

    public final String getOpPackageName() {
        return this.opPackageName;
    }

    public final BiometricOperationInfo getOperationInfo() {
        return this.operationInfo;
    }

    public final boolean getShowEmergencyCallButton() {
        return this.promptInfo.isShowEmergencyCallButton();
    }

    public final String getSubtitle() {
        String string;
        CharSequence subtitle = this.promptInfo.getSubtitle();
        return (subtitle == null || (string = subtitle.toString()) == null) ? "" : string;
    }

    public final String getTitle() {
        String string;
        CharSequence title = this.promptInfo.getTitle();
        return (title == null || (string = title.toString()) == null) ? "" : string;
    }

    public final BiometricUserInfo getUserInfo() {
        return this.userInfo;
    }
}
