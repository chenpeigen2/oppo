package com.android.systemui.biometrics;

import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricSourceType;
import android.hardware.face.Face;
import android.hardware.face.FaceManager;
import android.hardware.fingerprint.Fingerprint;
import android.hardware.fingerprint.FingerprintManager;
import android.util.Log;
import com.oplus.compatui.FantasyWindowDBConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BiometricNotificationDialogFactory$$ExternalSyntheticLambda0 implements DialogInterface.OnClickListener {
    public /* synthetic */ BiometricNotificationDialogFactory f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ BiometricSourceType f$2;
    public /* synthetic */ BiometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 f$3;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        final BiometricNotificationDialogFactory biometricNotificationDialogFactory = this.f$0;
        int i2 = this.f$1;
        BiometricSourceType biometricSourceType = this.f$2;
        final BiometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 = this.f$3;
        BiometricSourceType biometricSourceType2 = BiometricSourceType.FACE;
        if (biometricSourceType == biometricSourceType2) {
            FaceManager faceManager = biometricNotificationDialogFactory.mFaceManager;
            if (faceManager == null) {
                Log.e("BiometricNotificationDialogFactory", "Not launching enrollment. Face manager was null!");
                biometricNotificationDialogFactory.createReenrollFailureDialog(biometricSourceType2).show();
                return;
            } else if (faceManager.hasEnrolledTemplates(i2)) {
                biometricNotificationDialogFactory.mFaceManager.removeAll(i2, new FaceManager.RemovalCallback() { // from class: com.android.systemui.biometrics.BiometricNotificationDialogFactory.2
                    public boolean mDidShowFailureDialog;
                    public final /* synthetic */ BiometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 val$activityStarter;

                    public AnonymousClass2(final BiometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda02) {
                        biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 = biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda02;
                    }

                    public final void onRemovalError(Face face, int i3, CharSequence charSequence) {
                        Log.e("BiometricNotificationDialogFactory", "Not launching enrollment.Failed to remove existing face(s).");
                        if (this.mDidShowFailureDialog) {
                            return;
                        }
                        this.mDidShowFailureDialog = true;
                        BiometricNotificationDialogFactory.this.createReenrollFailureDialog(BiometricSourceType.FACE).show();
                    }

                    public final void onRemovalSucceeded(Face face, int i3) {
                        if (this.mDidShowFailureDialog || i3 != 0) {
                            return;
                        }
                        Intent intent = new Intent("android.settings.FACE_ENROLL");
                        intent.setPackage(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS);
                        intent.setFlags(268435456);
                        biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0.startActivity(intent);
                    }
                });
                return;
            } else {
                biometricNotificationDialogFactory.createReenrollFailureDialog(biometricSourceType2).show();
                return;
            }
        }
        BiometricSourceType biometricSourceType3 = BiometricSourceType.FINGERPRINT;
        if (biometricSourceType == biometricSourceType3) {
            FingerprintManager fingerprintManager = biometricNotificationDialogFactory.mFingerprintManager;
            if (fingerprintManager == null) {
                Log.e("BiometricNotificationDialogFactory", "Not launching enrollment. Fingerprint manager was null!");
                biometricNotificationDialogFactory.createReenrollFailureDialog(biometricSourceType3).show();
            } else if (fingerprintManager.hasEnrolledTemplates(i2)) {
                biometricNotificationDialogFactory.mFingerprintManager.removeAll(i2, new FingerprintManager.RemovalCallback() { // from class: com.android.systemui.biometrics.BiometricNotificationDialogFactory.1
                    public boolean mDidShowFailureDialog;
                    public final /* synthetic */ BiometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 val$activityStarter;

                    public AnonymousClass1(final BiometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda02) {
                        biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0 = biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda02;
                    }

                    public final void onRemovalError(Fingerprint fingerprint, int i3, CharSequence charSequence) {
                        Log.e("BiometricNotificationDialogFactory", "Not launching enrollment.Failed to remove existing face(s).");
                        if (this.mDidShowFailureDialog) {
                            return;
                        }
                        this.mDidShowFailureDialog = true;
                        BiometricNotificationDialogFactory.this.createReenrollFailureDialog(BiometricSourceType.FINGERPRINT).show();
                    }

                    public final void onRemovalSucceeded(Fingerprint fingerprint, int i3) {
                        if (this.mDidShowFailureDialog || i3 != 0) {
                            return;
                        }
                        Intent intent = new Intent("android.settings.FINGERPRINT_ENROLL");
                        intent.setPackage(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS);
                        intent.setFlags(268435456);
                        biometricNotificationBroadcastReceiver$$ExternalSyntheticLambda0.startActivity(intent);
                    }
                });
            } else {
                biometricNotificationDialogFactory.createReenrollFailureDialog(biometricSourceType3).show();
            }
        }
    }
}
