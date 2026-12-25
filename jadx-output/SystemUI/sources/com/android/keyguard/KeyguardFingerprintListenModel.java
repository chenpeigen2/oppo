package com.android.keyguard;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.common.buffer.RingBuffer;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardFingerprintListenModel extends KeyguardListenModel {
    public static final Companion Companion = new Companion();
    public static final List<String> TABLE_HEADERS = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"timestamp", "time_millis", "userId", "listening", "allowOnCurrentOccludingActivity", "alternateBouncerShowing", "biometricAllowedForUser", "biometricPromptShowing", "bouncerIsOrWillShow", "canSkipBouncer", "credentialAttempted", "deviceInteractive", "dreaming", "fingerprintDisabled", "fingerprintLockedOut", "goingToSleep", "keyguardGoingAway", "keyguardIsVisible", "keyguardOccluded", "occludingAppRequestingFp", "shouldListenSidFingerprintState", "shouldListenForFingerprintAssistant", "strongAuthRequired", "switchingUser", "systemUser", "underDisplayFingerprint", "userDoesNotHaveTrust", "communalShowing"});
    public boolean allowOnCurrentOccludingActivity;
    public boolean alternateBouncerShowing;
    private final Lazy asStringList$delegate;
    public boolean biometricEnabledForUser;
    public boolean biometricPromptShowing;
    public boolean bouncerIsOrWillShow;
    public boolean canSkipBouncer;
    public boolean communalShowing;
    public boolean credentialAttempted;
    public boolean deviceInteractive;
    public boolean dreaming;
    public boolean fingerprintDisabled;
    public boolean fingerprintLockedOut;
    public boolean goingToSleep;
    public boolean keyguardGoingAway;
    public boolean keyguardIsVisible;
    public boolean keyguardOccluded;
    public boolean listening;
    public boolean occludingAppRequestingFp;
    public boolean shouldListenForFingerprintAssistant;
    public boolean strongerAuthRequired;
    public boolean switchingUser;
    public boolean systemUser;
    public long timeMillis;
    public boolean udfps;
    public boolean userDoesNotHaveTrust;
    public int userId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Buffer {
        private final RingBuffer buffer = new RingBuffer(20, new KeyguardFingerprintListenModel$Buffer$$ExternalSyntheticLambda1());

        public final void insert(KeyguardFingerprintListenModel keyguardFingerprintListenModel) {
            KeyguardFingerprintListenModel keyguardFingerprintListenModel2 = (KeyguardFingerprintListenModel) this.buffer.advance();
            keyguardFingerprintListenModel2.setTimeMillis(keyguardFingerprintListenModel.getTimeMillis());
            keyguardFingerprintListenModel2.setUserId(keyguardFingerprintListenModel.getUserId());
            keyguardFingerprintListenModel2.setListening(keyguardFingerprintListenModel.getListening());
            keyguardFingerprintListenModel2.setAllowOnCurrentOccludingActivity(keyguardFingerprintListenModel.getAllowOnCurrentOccludingActivity());
            keyguardFingerprintListenModel2.setAlternateBouncerShowing(keyguardFingerprintListenModel.getAlternateBouncerShowing());
            keyguardFingerprintListenModel2.setBiometricEnabledForUser(keyguardFingerprintListenModel.getBiometricEnabledForUser());
            keyguardFingerprintListenModel2.setBiometricPromptShowing(keyguardFingerprintListenModel.getBiometricPromptShowing());
            keyguardFingerprintListenModel2.setBouncerIsOrWillShow(keyguardFingerprintListenModel.getBouncerIsOrWillShow());
            keyguardFingerprintListenModel2.setCanSkipBouncer(keyguardFingerprintListenModel.getCanSkipBouncer());
            keyguardFingerprintListenModel2.setCredentialAttempted(keyguardFingerprintListenModel.getCredentialAttempted());
            keyguardFingerprintListenModel2.setDeviceInteractive(keyguardFingerprintListenModel.getDeviceInteractive());
            keyguardFingerprintListenModel2.setDreaming(keyguardFingerprintListenModel.getDreaming());
            keyguardFingerprintListenModel2.setFingerprintDisabled(keyguardFingerprintListenModel.getFingerprintDisabled());
            keyguardFingerprintListenModel2.setFingerprintLockedOut(keyguardFingerprintListenModel.getFingerprintLockedOut());
            keyguardFingerprintListenModel2.setGoingToSleep(keyguardFingerprintListenModel.getGoingToSleep());
            keyguardFingerprintListenModel2.setKeyguardGoingAway(keyguardFingerprintListenModel.getKeyguardGoingAway());
            keyguardFingerprintListenModel2.setKeyguardIsVisible(keyguardFingerprintListenModel.getKeyguardIsVisible());
            keyguardFingerprintListenModel2.setKeyguardOccluded(keyguardFingerprintListenModel.getKeyguardOccluded());
            keyguardFingerprintListenModel2.setOccludingAppRequestingFp(keyguardFingerprintListenModel.getOccludingAppRequestingFp());
            keyguardFingerprintListenModel2.setShouldListenForFingerprintAssistant(keyguardFingerprintListenModel.getShouldListenForFingerprintAssistant());
            keyguardFingerprintListenModel2.setStrongerAuthRequired(keyguardFingerprintListenModel.getStrongerAuthRequired());
            keyguardFingerprintListenModel2.setSwitchingUser(keyguardFingerprintListenModel.getSwitchingUser());
            keyguardFingerprintListenModel2.setSystemUser(keyguardFingerprintListenModel.getSystemUser());
            keyguardFingerprintListenModel2.setUdfps(keyguardFingerprintListenModel.getUdfps());
            keyguardFingerprintListenModel2.setUserDoesNotHaveTrust(keyguardFingerprintListenModel.getUserDoesNotHaveTrust());
            keyguardFingerprintListenModel2.setCommunalShowing(keyguardFingerprintListenModel.getCommunalShowing());
        }

        public final List<List<String>> toList() {
            return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(this.buffer), new KeyguardFingerprintListenModel$Buffer$$ExternalSyntheticLambda0()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Companion {
    }

    public KeyguardFingerprintListenModel(long j, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24) {
        this.timeMillis = j;
        this.userId = i;
        this.listening = z;
        this.allowOnCurrentOccludingActivity = z2;
        this.alternateBouncerShowing = z3;
        this.biometricEnabledForUser = z4;
        this.biometricPromptShowing = z5;
        this.bouncerIsOrWillShow = z6;
        this.canSkipBouncer = z7;
        this.credentialAttempted = z8;
        this.deviceInteractive = z9;
        this.dreaming = z10;
        this.fingerprintDisabled = z11;
        this.fingerprintLockedOut = z12;
        this.goingToSleep = z13;
        this.keyguardGoingAway = z14;
        this.keyguardIsVisible = z15;
        this.keyguardOccluded = z16;
        this.occludingAppRequestingFp = z17;
        this.shouldListenForFingerprintAssistant = z18;
        this.strongerAuthRequired = z19;
        this.switchingUser = z20;
        this.systemUser = z21;
        this.udfps = z22;
        this.userDoesNotHaveTrust = z23;
        this.communalShowing = z24;
        KeyguardFingerprintListenModel$$ExternalSyntheticLambda0 keyguardFingerprintListenModel$$ExternalSyntheticLambda0 = new KeyguardFingerprintListenModel$$ExternalSyntheticLambda0();
        keyguardFingerprintListenModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.asStringList$delegate = LazyKt__LazyJVMKt.lazy(keyguardFingerprintListenModel$$ExternalSyntheticLambda0);
    }

    public final KeyguardFingerprintListenModel copy(long j, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24) {
        return new KeyguardFingerprintListenModel(j, i, z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18, z19, z20, z21, z22, z23, z24);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardFingerprintListenModel)) {
            return false;
        }
        KeyguardFingerprintListenModel keyguardFingerprintListenModel = (KeyguardFingerprintListenModel) obj;
        return this.timeMillis == keyguardFingerprintListenModel.timeMillis && this.userId == keyguardFingerprintListenModel.userId && this.listening == keyguardFingerprintListenModel.listening && this.allowOnCurrentOccludingActivity == keyguardFingerprintListenModel.allowOnCurrentOccludingActivity && this.alternateBouncerShowing == keyguardFingerprintListenModel.alternateBouncerShowing && this.biometricEnabledForUser == keyguardFingerprintListenModel.biometricEnabledForUser && this.biometricPromptShowing == keyguardFingerprintListenModel.biometricPromptShowing && this.bouncerIsOrWillShow == keyguardFingerprintListenModel.bouncerIsOrWillShow && this.canSkipBouncer == keyguardFingerprintListenModel.canSkipBouncer && this.credentialAttempted == keyguardFingerprintListenModel.credentialAttempted && this.deviceInteractive == keyguardFingerprintListenModel.deviceInteractive && this.dreaming == keyguardFingerprintListenModel.dreaming && this.fingerprintDisabled == keyguardFingerprintListenModel.fingerprintDisabled && this.fingerprintLockedOut == keyguardFingerprintListenModel.fingerprintLockedOut && this.goingToSleep == keyguardFingerprintListenModel.goingToSleep && this.keyguardGoingAway == keyguardFingerprintListenModel.keyguardGoingAway && this.keyguardIsVisible == keyguardFingerprintListenModel.keyguardIsVisible && this.keyguardOccluded == keyguardFingerprintListenModel.keyguardOccluded && this.occludingAppRequestingFp == keyguardFingerprintListenModel.occludingAppRequestingFp && this.shouldListenForFingerprintAssistant == keyguardFingerprintListenModel.shouldListenForFingerprintAssistant && this.strongerAuthRequired == keyguardFingerprintListenModel.strongerAuthRequired && this.switchingUser == keyguardFingerprintListenModel.switchingUser && this.systemUser == keyguardFingerprintListenModel.systemUser && this.udfps == keyguardFingerprintListenModel.udfps && this.userDoesNotHaveTrust == keyguardFingerprintListenModel.userDoesNotHaveTrust && this.communalShowing == keyguardFingerprintListenModel.communalShowing;
    }

    public final boolean getAllowOnCurrentOccludingActivity() {
        return this.allowOnCurrentOccludingActivity;
    }

    public final boolean getAlternateBouncerShowing() {
        return this.alternateBouncerShowing;
    }

    public final List<String> getAsStringList() {
        return (List) this.asStringList$delegate.getValue();
    }

    public final boolean getBiometricEnabledForUser() {
        return this.biometricEnabledForUser;
    }

    public final boolean getBiometricPromptShowing() {
        return this.biometricPromptShowing;
    }

    public final boolean getBouncerIsOrWillShow() {
        return this.bouncerIsOrWillShow;
    }

    public final boolean getCanSkipBouncer() {
        return this.canSkipBouncer;
    }

    public final boolean getCommunalShowing() {
        return this.communalShowing;
    }

    public final boolean getCredentialAttempted() {
        return this.credentialAttempted;
    }

    public final boolean getDeviceInteractive() {
        return this.deviceInteractive;
    }

    public final boolean getDreaming() {
        return this.dreaming;
    }

    public final boolean getFingerprintDisabled() {
        return this.fingerprintDisabled;
    }

    public final boolean getFingerprintLockedOut() {
        return this.fingerprintLockedOut;
    }

    public final boolean getGoingToSleep() {
        return this.goingToSleep;
    }

    public final boolean getKeyguardGoingAway() {
        return this.keyguardGoingAway;
    }

    public final boolean getKeyguardIsVisible() {
        return this.keyguardIsVisible;
    }

    public final boolean getKeyguardOccluded() {
        return this.keyguardOccluded;
    }

    @Override // com.android.keyguard.KeyguardListenModel
    public boolean getListening() {
        return this.listening;
    }

    public final boolean getOccludingAppRequestingFp() {
        return this.occludingAppRequestingFp;
    }

    public final boolean getShouldListenForFingerprintAssistant() {
        return this.shouldListenForFingerprintAssistant;
    }

    public final boolean getStrongerAuthRequired() {
        return this.strongerAuthRequired;
    }

    public final boolean getSwitchingUser() {
        return this.switchingUser;
    }

    public final boolean getSystemUser() {
        return this.systemUser;
    }

    @Override // com.android.keyguard.KeyguardListenModel
    public long getTimeMillis() {
        return this.timeMillis;
    }

    public final boolean getUdfps() {
        return this.udfps;
    }

    public final boolean getUserDoesNotHaveTrust() {
        return this.userDoesNotHaveTrust;
    }

    @Override // com.android.keyguard.KeyguardListenModel
    public int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.communalShowing) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.userId, Long.hashCode(this.timeMillis) * 31, 31), 31, this.listening), 31, this.allowOnCurrentOccludingActivity), 31, this.alternateBouncerShowing), 31, this.biometricEnabledForUser), 31, this.biometricPromptShowing), 31, this.bouncerIsOrWillShow), 31, this.canSkipBouncer), 31, this.credentialAttempted), 31, this.deviceInteractive), 31, this.dreaming), 31, this.fingerprintDisabled), 31, this.fingerprintLockedOut), 31, this.goingToSleep), 31, this.keyguardGoingAway), 31, this.keyguardIsVisible), 31, this.keyguardOccluded), 31, this.occludingAppRequestingFp), 31, this.shouldListenForFingerprintAssistant), 31, this.strongerAuthRequired), 31, this.switchingUser), 31, this.systemUser), 31, this.udfps), 31, this.userDoesNotHaveTrust);
    }

    public final void setAllowOnCurrentOccludingActivity(boolean z) {
        this.allowOnCurrentOccludingActivity = z;
    }

    public final void setAlternateBouncerShowing(boolean z) {
        this.alternateBouncerShowing = z;
    }

    public final void setBiometricEnabledForUser(boolean z) {
        this.biometricEnabledForUser = z;
    }

    public final void setBiometricPromptShowing(boolean z) {
        this.biometricPromptShowing = z;
    }

    public final void setBouncerIsOrWillShow(boolean z) {
        this.bouncerIsOrWillShow = z;
    }

    public final void setCanSkipBouncer(boolean z) {
        this.canSkipBouncer = z;
    }

    public final void setCommunalShowing(boolean z) {
        this.communalShowing = z;
    }

    public final void setCredentialAttempted(boolean z) {
        this.credentialAttempted = z;
    }

    public final void setDeviceInteractive(boolean z) {
        this.deviceInteractive = z;
    }

    public final void setDreaming(boolean z) {
        this.dreaming = z;
    }

    public final void setFingerprintDisabled(boolean z) {
        this.fingerprintDisabled = z;
    }

    public final void setFingerprintLockedOut(boolean z) {
        this.fingerprintLockedOut = z;
    }

    public final void setGoingToSleep(boolean z) {
        this.goingToSleep = z;
    }

    public final void setKeyguardGoingAway(boolean z) {
        this.keyguardGoingAway = z;
    }

    public final void setKeyguardIsVisible(boolean z) {
        this.keyguardIsVisible = z;
    }

    public final void setKeyguardOccluded(boolean z) {
        this.keyguardOccluded = z;
    }

    @Override // com.android.keyguard.KeyguardListenModel
    public void setListening(boolean z) {
        this.listening = z;
    }

    public final void setOccludingAppRequestingFp(boolean z) {
        this.occludingAppRequestingFp = z;
    }

    public final void setShouldListenForFingerprintAssistant(boolean z) {
        this.shouldListenForFingerprintAssistant = z;
    }

    public final void setStrongerAuthRequired(boolean z) {
        this.strongerAuthRequired = z;
    }

    public final void setSwitchingUser(boolean z) {
        this.switchingUser = z;
    }

    public final void setSystemUser(boolean z) {
        this.systemUser = z;
    }

    @Override // com.android.keyguard.KeyguardListenModel
    public void setTimeMillis(long j) {
        this.timeMillis = j;
    }

    public final void setUdfps(boolean z) {
        this.udfps = z;
    }

    public final void setUserDoesNotHaveTrust(boolean z) {
        this.userDoesNotHaveTrust = z;
    }

    @Override // com.android.keyguard.KeyguardListenModel
    public void setUserId(int i) {
        this.userId = i;
    }

    public String toString() {
        long j = this.timeMillis;
        int i = this.userId;
        boolean z = this.listening;
        boolean z2 = this.allowOnCurrentOccludingActivity;
        boolean z3 = this.alternateBouncerShowing;
        boolean z4 = this.biometricEnabledForUser;
        boolean z5 = this.biometricPromptShowing;
        boolean z6 = this.bouncerIsOrWillShow;
        boolean z7 = this.canSkipBouncer;
        boolean z8 = this.credentialAttempted;
        boolean z9 = this.deviceInteractive;
        boolean z10 = this.dreaming;
        boolean z11 = this.fingerprintDisabled;
        boolean z12 = this.fingerprintLockedOut;
        boolean z13 = this.goingToSleep;
        boolean z14 = this.keyguardGoingAway;
        boolean z15 = this.keyguardIsVisible;
        boolean z16 = this.keyguardOccluded;
        boolean z17 = this.occludingAppRequestingFp;
        boolean z18 = this.shouldListenForFingerprintAssistant;
        boolean z19 = this.strongerAuthRequired;
        boolean z20 = this.switchingUser;
        boolean z21 = this.systemUser;
        boolean z22 = this.udfps;
        boolean z23 = this.userDoesNotHaveTrust;
        boolean z24 = this.communalShowing;
        StringBuilder sb = new StringBuilder("KeyguardFingerprintListenModel(timeMillis=");
        sb.append(j);
        sb.append(", userId=");
        sb.append(i);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", listening=", ", allowOnCurrentOccludingActivity=", sb, z, z2);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", alternateBouncerShowing=", ", biometricEnabledForUser=", sb, z3, z4);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", biometricPromptShowing=", ", bouncerIsOrWillShow=", sb, z5, z6);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", canSkipBouncer=", ", credentialAttempted=", sb, z7, z8);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", deviceInteractive=", ", dreaming=", sb, z9, z10);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", fingerprintDisabled=", ", fingerprintLockedOut=", sb, z11, z12);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", goingToSleep=", ", keyguardGoingAway=", sb, z13, z14);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", keyguardIsVisible=", ", keyguardOccluded=", sb, z15, z16);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", occludingAppRequestingFp=", ", shouldListenForFingerprintAssistant=", sb, z17, z18);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", strongerAuthRequired=", ", switchingUser=", sb, z19, z20);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", systemUser=", ", udfps=", sb, z21, z22);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", userDoesNotHaveTrust=", ", communalShowing=", sb, z23, z24);
        sb.append(")");
        return sb.toString();
    }
}
