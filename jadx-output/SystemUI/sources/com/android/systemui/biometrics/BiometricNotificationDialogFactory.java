package com.android.systemui.biometrics;

import android.annotation.Nullable;
import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.hardware.face.FaceManager;
import android.hardware.fingerprint.FingerprintManager;
import com.android.systemui.R;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class BiometricNotificationDialogFactory {
    public final ShadeDialogContextInteractor mDialogContextInteractor;
    public final FaceManager mFaceManager;
    public final FingerprintManager mFingerprintManager;
    public final Resources mResources;
    public final SystemUIDialog.Factory mSystemUIDialogFactory;

    public BiometricNotificationDialogFactory(Resources resources, SystemUIDialog.Factory factory, ShadeDialogContextInteractor shadeDialogContextInteractor, @Nullable FingerprintManager fingerprintManager, @Nullable FaceManager faceManager) {
        this.mResources = resources;
        this.mSystemUIDialogFactory = factory;
        this.mDialogContextInteractor = shadeDialogContextInteractor;
        this.mFingerprintManager = fingerprintManager;
        this.mFaceManager = faceManager;
    }

    public final SystemUIDialog createReenrollDialog(int i, BiometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0, BiometricSourceType biometricSourceType, boolean z) {
        SystemUIDialog systemUIDialogCreate = this.mSystemUIDialogFactory.create(this.mDialogContextInteractor.getContext());
        if (biometricSourceType == BiometricSourceType.FACE) {
            systemUIDialogCreate.setTitle(this.mResources.getString(R.string.face_re_enroll_dialog_title));
            systemUIDialogCreate.setMessage(this.mResources.getString(R.string.face_re_enroll_dialog_content));
        } else if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            systemUIDialogCreate.setTitle(this.mResources.getString(R.string.fingerprint_re_enroll_dialog_title));
            List enrolledFingerprints = this.mFingerprintManager.getEnrolledFingerprints();
            if (enrolledFingerprints == null || enrolledFingerprints.size() == 1) {
                systemUIDialogCreate.setMessage(this.mResources.getString(R.string.fingerprint_re_enroll_dialog_content_singular));
            } else {
                systemUIDialogCreate.setMessage(this.mResources.getString(R.string.fingerprint_re_enroll_dialog_content));
            }
        }
        BiometricNotificationDialogFactory$$ExternalSyntheticLambda0 biometricNotificationDialogFactory$$ExternalSyntheticLambda0 = new BiometricNotificationDialogFactory$$ExternalSyntheticLambda0();
        biometricNotificationDialogFactory$$ExternalSyntheticLambda0.f$0 = this;
        biometricNotificationDialogFactory$$ExternalSyntheticLambda0.f$1 = i;
        biometricNotificationDialogFactory$$ExternalSyntheticLambda0.f$2 = biometricSourceType;
        biometricNotificationDialogFactory$$ExternalSyntheticLambda0.f$3 = biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        systemUIDialogCreate.setPositiveButton(R.string.biometric_re_enroll_dialog_confirm, biometricNotificationDialogFactory$$ExternalSyntheticLambda0);
        if (!z) {
            systemUIDialogCreate.setNegativeButton(R.string.biometric_re_enroll_dialog_cancel, new BiometricNotificationDialogFactory$$ExternalSyntheticLambda1(), true);
        }
        systemUIDialogCreate.setCanceledOnTouchOutside(!z);
        return systemUIDialogCreate;
    }

    public final SystemUIDialog createReenrollFailureDialog(BiometricSourceType biometricSourceType) {
        SystemUIDialog systemUIDialogCreate = this.mSystemUIDialogFactory.create(this.mDialogContextInteractor.getContext());
        if (biometricSourceType == BiometricSourceType.FACE) {
            systemUIDialogCreate.setMessage(this.mResources.getString(R.string.face_reenroll_failure_dialog_content));
        } else if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            systemUIDialogCreate.setMessage(this.mResources.getString(R.string.fingerprint_reenroll_failure_dialog_content));
        }
        systemUIDialogCreate.setPositiveButton(R.string.ok, new BiometricNotificationDialogFactory$$ExternalSyntheticLambda1());
        return systemUIDialogCreate;
    }
}
