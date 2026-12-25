package com.android.systemui.bouncer.shared.model;

import com.android.systemui.R;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BouncerMessageStrings {
    public static final BouncerMessageStrings INSTANCE = new BouncerMessageStrings();
    private static final Pair<Integer, Integer> EmptyMessage = new Pair<>(0, 0);

    public static int defaultPrimaryMessage(AuthenticationMethodModel authenticationMethodModel, boolean z) {
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE)) {
            return z ? R.string.kg_unlock_with_pattern_or_fp : R.string.keyguard_enter_pattern;
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE)) {
            return z ? R.string.kg_unlock_with_password_or_fp : R.string.keyguard_enter_password;
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE)) {
            return z ? R.string.kg_unlock_with_pin_or_fp : R.string.keyguard_enter_pin;
        }
        return 0;
    }

    public final Pair<Integer, Integer> authRequiredAfterAdaptiveAuthRequest(AuthenticationMethodModel authenticationMethodModel, boolean z) {
        Integer numValueOf = Integer.valueOf(R.string.kg_prompt_after_adaptive_auth_lock);
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE)) {
            return new Pair<>(Integer.valueOf(z ? R.string.kg_unlock_with_pattern_or_fp : R.string.keyguard_enter_pattern), numValueOf);
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE)) {
            return new Pair<>(Integer.valueOf(z ? R.string.kg_unlock_with_password_or_fp : R.string.keyguard_enter_password), numValueOf);
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE)) {
            return new Pair<>(Integer.valueOf(z ? R.string.kg_unlock_with_pin_or_fp : R.string.keyguard_enter_pin), numValueOf);
        }
        return EmptyMessage;
    }

    public final Pair<Integer, Integer> authRequiredAfterAdminLockdown(AuthenticationMethodModel authenticationMethodModel) {
        Integer numValueOf = Integer.valueOf(R.string.kg_prompt_after_dpm_lock);
        return Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pattern), numValueOf) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_password), numValueOf) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pin), numValueOf) : EmptyMessage;
    }

    public final Pair<Integer, Integer> authRequiredAfterPrimaryAuthTimeout(AuthenticationMethodModel authenticationMethodModel) {
        return Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pattern), Integer.valueOf(R.string.kg_prompt_pattern_auth_timeout)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_password), Integer.valueOf(R.string.kg_prompt_password_auth_timeout)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pin), Integer.valueOf(R.string.kg_prompt_pin_auth_timeout)) : EmptyMessage;
    }

    public final Pair<Integer, Integer> authRequiredAfterReboot(AuthenticationMethodModel authenticationMethodModel) {
        return Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pattern), Integer.valueOf(R.string.kg_prompt_reason_restart_pattern)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_password), Integer.valueOf(R.string.kg_prompt_reason_restart_password)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pin), Integer.valueOf(R.string.kg_prompt_reason_restart_pin)) : EmptyMessage;
    }

    public final Pair<Integer, Integer> authRequiredAfterUserLockdown(AuthenticationMethodModel authenticationMethodModel) {
        return Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pattern), Integer.valueOf(R.string.kg_prompt_after_user_lockdown_pattern)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_password), Integer.valueOf(R.string.kg_prompt_after_user_lockdown_password)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pin), Integer.valueOf(R.string.kg_prompt_after_user_lockdown_pin)) : EmptyMessage;
    }

    public final Pair<Integer, Integer> authRequiredForMainlineUpdate(AuthenticationMethodModel authenticationMethodModel) {
        return Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pattern), Integer.valueOf(R.string.kg_prompt_after_update_pattern)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_password), Integer.valueOf(R.string.kg_prompt_after_update_password)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pin), Integer.valueOf(R.string.kg_prompt_after_update_pin)) : EmptyMessage;
    }

    public final Pair<Integer, Integer> authRequiredForSecureLockDevicePrimaryAuth(AuthenticationMethodModel authenticationMethodModel) {
        Integer numValueOf = Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device);
        return Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair<>(numValueOf, Integer.valueOf(R.string.keyguard_enter_pattern)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair<>(numValueOf, Integer.valueOf(R.string.keyguard_enter_password)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair<>(numValueOf, Integer.valueOf(R.string.keyguard_enter_pin)) : EmptyMessage;
    }

    public final Pair<Integer, Integer> authRequiredForSecureLockDeviceStrongBiometricAuth(boolean z, boolean z2) {
        Integer numValueOf = Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device);
        return (z && z2) ? new Pair<>(numValueOf, Integer.valueOf(R.string.kg_prompt_subtitle_for_secure_lock_device_biometric_auth_coex)) : z ? new Pair<>(numValueOf, Integer.valueOf(R.string.kg_prompt_subtitle_for_secure_lock_device_biometric_auth_fingerprint)) : z2 ? new Pair<>(numValueOf, Integer.valueOf(R.string.kg_prompt_subtitle_for_secure_lock_device_biometric_auth_face)) : EmptyMessage;
    }

    public final Pair<Integer, Integer> authRequiredForUnattendedUpdate(AuthenticationMethodModel authenticationMethodModel) {
        return Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pattern), Integer.valueOf(R.string.kg_prompt_added_security_pattern)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_password), Integer.valueOf(R.string.kg_prompt_added_security_password)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pin), Integer.valueOf(R.string.kg_prompt_added_security_pin)) : EmptyMessage;
    }

    public final Pair<Integer, Integer> authRequiredToSignIn(AuthenticationMethodModel authenticationMethodModel) {
        return Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pattern), Integer.valueOf(R.string.kg_prompt_reason_signin_pattern)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_password), Integer.valueOf(R.string.kg_prompt_reason_signin_password)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pin), Integer.valueOf(R.string.kg_prompt_reason_signin_pin)) : EmptyMessage;
    }

    public final Pair<Integer, Integer> class3AuthLockedOut(AuthenticationMethodModel authenticationMethodModel, boolean z) {
        Integer numValueOf = Integer.valueOf(R.string.kg_bio_too_many_attempts_pin);
        Integer numValueOf2 = Integer.valueOf(R.string.kg_bio_too_many_attempts_password);
        Integer numValueOf3 = Integer.valueOf(R.string.kg_bio_too_many_attempts_pattern);
        return z ? Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device), numValueOf3) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device), numValueOf2) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device), numValueOf) : EmptyMessage : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pattern), numValueOf3) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_password), numValueOf2) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.keyguard_enter_pin), numValueOf) : EmptyMessage;
    }

    public final Pair<Integer, Integer> defaultMessage(AuthenticationMethodModel authenticationMethodModel, boolean z, boolean z2, boolean z3) {
        return z3 ? Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Biometric.INSTANCE) ? authRequiredForSecureLockDeviceStrongBiometricAuth(z, z2) : authRequiredForSecureLockDevicePrimaryAuth(authenticationMethodModel) : new Pair<>(Integer.valueOf(defaultPrimaryMessage(authenticationMethodModel, z)), 0);
    }

    public final Pair<Integer, Integer> faceLockedOut(AuthenticationMethodModel authenticationMethodModel, boolean z) {
        Integer numValueOf = Integer.valueOf(R.string.kg_face_locked_out);
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE)) {
            return new Pair<>(Integer.valueOf(z ? R.string.kg_unlock_with_pattern_or_fp : R.string.keyguard_enter_pattern), numValueOf);
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE)) {
            return new Pair<>(Integer.valueOf(z ? R.string.kg_unlock_with_password_or_fp : R.string.keyguard_enter_password), numValueOf);
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE)) {
            return new Pair<>(Integer.valueOf(z ? R.string.kg_unlock_with_pin_or_fp : R.string.keyguard_enter_pin), numValueOf);
        }
        return EmptyMessage;
    }

    public final Pair<Integer, Integer> incorrectFaceInput(AuthenticationMethodModel authenticationMethodModel, boolean z) {
        Integer numValueOf = Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device);
        Integer numValueOf2 = Integer.valueOf(R.string.bouncer_face_not_recognized);
        return z ? Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Biometric.INSTANCE) ? new Pair<>(numValueOf, numValueOf2) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.kg_unlock_with_pattern_or_fp), numValueOf2) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.kg_unlock_with_password_or_fp), numValueOf2) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.kg_unlock_with_pin_or_fp), numValueOf2) : EmptyMessage : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Biometric.INSTANCE) ? new Pair<>(numValueOf, numValueOf2) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair<>(numValueOf2, Integer.valueOf(R.string.kg_bio_try_again_or_pattern)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair<>(numValueOf2, Integer.valueOf(R.string.kg_bio_try_again_or_password)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair<>(numValueOf2, Integer.valueOf(R.string.kg_bio_try_again_or_pin)) : EmptyMessage;
    }

    public final Pair<Integer, Integer> incorrectFingerprintInput(AuthenticationMethodModel authenticationMethodModel) {
        Integer numValueOf = Integer.valueOf(R.string.kg_fp_not_recognized);
        return Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Biometric.INSTANCE) ? new Pair<>(Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device), numValueOf) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair<>(numValueOf, Integer.valueOf(R.string.kg_bio_try_again_or_pattern)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair<>(numValueOf, Integer.valueOf(R.string.kg_bio_try_again_or_password)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair<>(numValueOf, Integer.valueOf(R.string.kg_bio_try_again_or_pin)) : EmptyMessage;
    }

    public final Pair<Integer, Integer> incorrectSecurityInput(AuthenticationMethodModel authenticationMethodModel, boolean z, boolean z2, boolean z3) {
        Integer numValueOf = Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device);
        if (!z3) {
            int i = Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? R.string.kg_wrong_pattern_try_again : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? R.string.kg_wrong_password_try_again : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? R.string.kg_wrong_pin_try_again : 0;
            if (z2) {
                return new Pair<>(numValueOf, Integer.valueOf(i));
            }
            if (i != 0) {
                return new Pair<>(Integer.valueOf(i), Integer.valueOf(z ? R.string.kg_wrong_input_try_fp_suggestion : 0));
            }
            return EmptyMessage;
        }
        int iDefaultPrimaryMessage = defaultPrimaryMessage(authenticationMethodModel, z);
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE)) {
            i = R.string.kg_primary_auth_duplicate_guess_pattern;
        } else if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE)) {
            i = R.string.kg_primary_auth_duplicate_guess_password;
        } else if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE)) {
            i = R.string.kg_primary_auth_duplicate_guess_pin;
        }
        return z2 ? new Pair<>(numValueOf, Integer.valueOf(i)) : new Pair<>(Integer.valueOf(iDefaultPrimaryMessage), Integer.valueOf(i));
    }

    public final Pair<Integer, Integer> nonStrongAuthTimeout(AuthenticationMethodModel authenticationMethodModel, boolean z) {
        Integer numValueOf = Integer.valueOf(R.string.kg_prompt_auth_timeout);
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE)) {
            return new Pair<>(Integer.valueOf(z ? R.string.kg_unlock_with_pattern_or_fp : R.string.keyguard_enter_pattern), numValueOf);
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE)) {
            return new Pair<>(Integer.valueOf(z ? R.string.kg_unlock_with_password_or_fp : R.string.keyguard_enter_password), numValueOf);
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE)) {
            return new Pair<>(Integer.valueOf(z ? R.string.kg_unlock_with_pin_or_fp : R.string.keyguard_enter_pin), numValueOf);
        }
        return EmptyMessage;
    }

    public final Pair<Integer, Integer> pendingFaceAuthConfirmationForSecureLockDevice() {
        return new Pair<>(Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device), Integer.valueOf(R.string.keyguard_face_successful_unlock_confirm_button));
    }

    public final LockoutMessageModel primaryAuthLockedOut(AuthenticationMethodModel authenticationMethodModel, long j) {
        int i = Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? R.string.kg_primary_auth_locked_out_pattern_shortlink : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? R.string.kg_primary_auth_locked_out_password_shortlink : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? R.string.kg_primary_auth_locked_out_pin_shortlink : 0;
        Pair pair = j <= 59 ? new Pair(Integer.valueOf(R.string.kg_too_many_failed_attempts_countdown_seconds), Long.valueOf(j)) : j <= 5400 ? new Pair(Integer.valueOf(R.string.kg_too_many_failed_attempts_countdown_minutes), Long.valueOf((j + 59) / 60)) : j <= 129600 ? new Pair(Integer.valueOf(R.string.kg_too_many_failed_attempts_countdown_hours), Long.valueOf((j + 3599) / 3600)) : j <= 31449600 ? new Pair(Integer.valueOf(R.string.kg_too_many_failed_attempts_countdown_days), Long.valueOf((j + 86399) / 86400)) : new Pair(Integer.valueOf(R.string.kg_too_many_failed_attempts_countdown_years), Long.valueOf((j + 31535999) / 31536000));
        return new LockoutMessageModel(((Number) pair.component1()).intValue(), i, ((Number) pair.component2()).longValue());
    }

    public final Pair<Integer, Integer> retryAuthenticationForSecureLockDevice(boolean z, boolean z2) {
        return authRequiredForSecureLockDeviceStrongBiometricAuth(z, z2);
    }

    public final Pair<Integer, Integer> trustAgentDisabled(AuthenticationMethodModel authenticationMethodModel, boolean z) {
        Integer numValueOf = Integer.valueOf(R.string.kg_trust_agent_disabled);
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE)) {
            return new Pair<>(Integer.valueOf(z ? R.string.kg_unlock_with_pattern_or_fp : R.string.keyguard_enter_pattern), numValueOf);
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE)) {
            return new Pair<>(Integer.valueOf(z ? R.string.kg_unlock_with_password_or_fp : R.string.keyguard_enter_password), numValueOf);
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE)) {
            return new Pair<>(Integer.valueOf(z ? R.string.kg_unlock_with_pin_or_fp : R.string.keyguard_enter_pin), numValueOf);
        }
        return EmptyMessage;
    }
}
