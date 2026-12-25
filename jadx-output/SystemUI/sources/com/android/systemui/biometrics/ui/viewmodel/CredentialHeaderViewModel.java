package com.android.systemui.biometrics.ui.viewmodel;

import android.graphics.drawable.Drawable;
import android.hardware.biometrics.PromptContentView;
import com.android.systemui.biometrics.shared.model.BiometricUserInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface CredentialHeaderViewModel {
    PromptContentView getContentView();

    String getDescription();

    Drawable getIcon();

    String getLogoDescription();

    boolean getShowEmergencyCallButton();

    String getSubtitle();

    String getTitle();

    BiometricUserInfo getUser();
}
