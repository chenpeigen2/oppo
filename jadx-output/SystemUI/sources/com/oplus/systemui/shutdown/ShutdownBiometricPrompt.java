package com.oplus.systemui.shutdown;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.os.CancellationSignal;
import android.provider.Settings;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShutdownBiometricPrompt {
    public static final Companion Companion = new Companion();
    public static final String SHUTDOWN_NEED_VERIFICATION = "oplus_shutdown_need_verification_password";
    private static final String TAG = "ShutdownBiometricPrompt";
    private final BiometricPrompt.Builder bpBuilder;
    public final Executor mExecutor = Executors.newSingleThreadExecutor();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AuthenticationCallback {
        void onAuthenticationError();

        void onAuthenticationSucceeded();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Integer canAuthenticate(Context context) {
            BiometricManager biometricManager = (BiometricManager) context.getSystemService(BiometricManager.class);
            if (biometricManager != null) {
                return Integer.valueOf(biometricManager.canAuthenticate(33023));
            }
            return null;
        }

        public final ShutdownBiometricPrompt create(Context context) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "ShutdownBiometricPrompt-->create ShutdownBiometricPrompt");
            }
            return new ShutdownBiometricPrompt(new BiometricPrompt.Builder(context).setUseDefaultTitle().setConfirmationRequired(true));
        }

        public final boolean isEnable(Context context) {
            if (Settings.Secure.getIntForUser(context.getContentResolver(), ShutdownBiometricPrompt.SHUTDOWN_NEED_VERIFICATION, 0, -2) == 0) {
                return false;
            }
            return shutdownCanAuthenticate(context);
        }

        public final boolean shutdownCanAuthenticate(Context context) {
            Integer numCanAuthenticate = canAuthenticate(context);
            return numCanAuthenticate == null || numCanAuthenticate.intValue() != 11;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InnerAuthenticationCallback extends BiometricPrompt.AuthenticationCallback {
        private final AuthenticationCallback callback;

        public InnerAuthenticationCallback(AuthenticationCallback authenticationCallback) {
            this.callback = authenticationCallback;
        }

        public final AuthenticationCallback getCallback() {
            return this.callback;
        }

        @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
        public void onAuthenticationError(int i, CharSequence charSequence) {
            this.callback.onAuthenticationError();
        }

        @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
        public final void onAuthenticationFailed() {
            this.callback.getClass();
        }

        @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
        public void onAuthenticationHelp(int i, CharSequence charSequence) {
            this.callback.getClass();
        }

        @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
        public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
            this.callback.onAuthenticationSucceeded();
        }
    }

    public ShutdownBiometricPrompt(BiometricPrompt.Builder builder) {
        this.bpBuilder = builder;
    }

    public static final Integer canAuthenticate(Context context) {
        return Companion.canAuthenticate(context);
    }

    public static final ShutdownBiometricPrompt create(Context context) {
        return Companion.create(context);
    }

    public static final boolean isEnable(Context context) {
        return Companion.isEnable(context);
    }

    public static final boolean shutdownCanAuthenticate(Context context) {
        return Companion.shutdownCanAuthenticate(context);
    }

    public final void authenticate(boolean z, CancellationSignal cancellationSignal, AuthenticationCallback authenticationCallback) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "ShutdownBiometricPrompt-->authenticate");
        }
        this.bpBuilder.setAllowedAuthenticators((z ? 255 : 0) | 32768);
        this.bpBuilder.setAllowBackgroundAuthentication(true);
        this.bpBuilder.setUseDefaultTitle();
        BiometricPrompt biometricPromptBuild = this.bpBuilder.build();
        Executor executor = this.mExecutor;
        if (executor == null) {
            executor = null;
        }
        biometricPromptBuild.authenticate(cancellationSignal, executor, new InnerAuthenticationCallback(authenticationCallback));
    }

    public final BiometricPrompt.Builder getBpBuilder() {
        return this.bpBuilder;
    }
}
