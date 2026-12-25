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
/* loaded from: classes2.dex */
public final class KeyguardActiveUnlockModel extends KeyguardListenModel {
    public static final Companion Companion = new Companion();
    public static final List<String> TABLE_HEADERS = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"timestamp", "time_millis", "userId", "listening", "awakeKeyguard", "authInterruptActive", "fpLockedOut", "primaryAuthRequired", "switchingUser", "triggerActiveUnlockForAssistant", "userCanDismissLockScreen"});
    private final Lazy asStringList$delegate;
    public boolean authInterruptActive;
    public boolean awakeKeyguard;
    public boolean fpLockedOut;
    public boolean listening;
    public boolean primaryAuthRequired;
    public boolean switchingUser;
    public long timeMillis;
    public boolean triggerActiveUnlockForAssistant;
    public boolean userCanDismissLockScreen;
    public int userId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Buffer {
        private final RingBuffer buffer = new RingBuffer(20, new KeyguardActiveUnlockModel$Buffer$$ExternalSyntheticLambda1());

        public final void insert(KeyguardActiveUnlockModel keyguardActiveUnlockModel) {
            KeyguardActiveUnlockModel keyguardActiveUnlockModel2 = (KeyguardActiveUnlockModel) this.buffer.advance();
            keyguardActiveUnlockModel2.setTimeMillis(keyguardActiveUnlockModel.getTimeMillis());
            keyguardActiveUnlockModel2.setUserId(keyguardActiveUnlockModel.getUserId());
            keyguardActiveUnlockModel2.setListening(keyguardActiveUnlockModel.getListening());
            keyguardActiveUnlockModel2.setAwakeKeyguard(keyguardActiveUnlockModel.getAwakeKeyguard());
            keyguardActiveUnlockModel2.setAuthInterruptActive(keyguardActiveUnlockModel.getAuthInterruptActive());
            keyguardActiveUnlockModel2.setFpLockedOut(keyguardActiveUnlockModel.getFpLockedOut());
            keyguardActiveUnlockModel2.setPrimaryAuthRequired(keyguardActiveUnlockModel.getPrimaryAuthRequired());
            keyguardActiveUnlockModel2.setSwitchingUser(keyguardActiveUnlockModel.getSwitchingUser());
            keyguardActiveUnlockModel2.setTriggerActiveUnlockForAssistant(keyguardActiveUnlockModel.getTriggerActiveUnlockForAssistant());
            keyguardActiveUnlockModel2.setUserCanDismissLockScreen(keyguardActiveUnlockModel.getUserCanDismissLockScreen());
        }

        public final List<List<String>> toList() {
            return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(this.buffer), new KeyguardActiveUnlockModel$Buffer$$ExternalSyntheticLambda0()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Companion {
    }

    public KeyguardActiveUnlockModel(long j, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.timeMillis = j;
        this.userId = i;
        this.listening = z;
        this.awakeKeyguard = z2;
        this.authInterruptActive = z3;
        this.fpLockedOut = z4;
        this.primaryAuthRequired = z5;
        this.switchingUser = z6;
        this.triggerActiveUnlockForAssistant = z7;
        this.userCanDismissLockScreen = z8;
        KeyguardActiveUnlockModel$$ExternalSyntheticLambda1 keyguardActiveUnlockModel$$ExternalSyntheticLambda1 = new KeyguardActiveUnlockModel$$ExternalSyntheticLambda1();
        keyguardActiveUnlockModel$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.asStringList$delegate = LazyKt__LazyJVMKt.lazy(keyguardActiveUnlockModel$$ExternalSyntheticLambda1);
    }

    public final KeyguardActiveUnlockModel copy(long j, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        return new KeyguardActiveUnlockModel(j, i, z, z2, z3, z4, z5, z6, z7, z8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardActiveUnlockModel)) {
            return false;
        }
        KeyguardActiveUnlockModel keyguardActiveUnlockModel = (KeyguardActiveUnlockModel) obj;
        return this.timeMillis == keyguardActiveUnlockModel.timeMillis && this.userId == keyguardActiveUnlockModel.userId && this.listening == keyguardActiveUnlockModel.listening && this.awakeKeyguard == keyguardActiveUnlockModel.awakeKeyguard && this.authInterruptActive == keyguardActiveUnlockModel.authInterruptActive && this.fpLockedOut == keyguardActiveUnlockModel.fpLockedOut && this.primaryAuthRequired == keyguardActiveUnlockModel.primaryAuthRequired && this.switchingUser == keyguardActiveUnlockModel.switchingUser && this.triggerActiveUnlockForAssistant == keyguardActiveUnlockModel.triggerActiveUnlockForAssistant && this.userCanDismissLockScreen == keyguardActiveUnlockModel.userCanDismissLockScreen;
    }

    public final List<String> getAsStringList() {
        return (List) this.asStringList$delegate.getValue();
    }

    public final boolean getAuthInterruptActive() {
        return this.authInterruptActive;
    }

    public final boolean getAwakeKeyguard() {
        return this.awakeKeyguard;
    }

    public final boolean getFpLockedOut() {
        return this.fpLockedOut;
    }

    @Override // com.android.keyguard.KeyguardListenModel
    public boolean getListening() {
        return this.listening;
    }

    public final boolean getPrimaryAuthRequired() {
        return this.primaryAuthRequired;
    }

    public final boolean getSwitchingUser() {
        return this.switchingUser;
    }

    @Override // com.android.keyguard.KeyguardListenModel
    public long getTimeMillis() {
        return this.timeMillis;
    }

    public final boolean getTriggerActiveUnlockForAssistant() {
        return this.triggerActiveUnlockForAssistant;
    }

    public final boolean getUserCanDismissLockScreen() {
        return this.userCanDismissLockScreen;
    }

    @Override // com.android.keyguard.KeyguardListenModel
    public int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.userCanDismissLockScreen) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.userId, Long.hashCode(this.timeMillis) * 31, 31), 31, this.listening), 31, this.awakeKeyguard), 31, this.authInterruptActive), 31, this.fpLockedOut), 31, this.primaryAuthRequired), 31, this.switchingUser), 31, this.triggerActiveUnlockForAssistant);
    }

    public final void setAuthInterruptActive(boolean z) {
        this.authInterruptActive = z;
    }

    public final void setAwakeKeyguard(boolean z) {
        this.awakeKeyguard = z;
    }

    public final void setFpLockedOut(boolean z) {
        this.fpLockedOut = z;
    }

    @Override // com.android.keyguard.KeyguardListenModel
    public void setListening(boolean z) {
        this.listening = z;
    }

    public final void setPrimaryAuthRequired(boolean z) {
        this.primaryAuthRequired = z;
    }

    public final void setSwitchingUser(boolean z) {
        this.switchingUser = z;
    }

    @Override // com.android.keyguard.KeyguardListenModel
    public void setTimeMillis(long j) {
        this.timeMillis = j;
    }

    public final void setTriggerActiveUnlockForAssistant(boolean z) {
        this.triggerActiveUnlockForAssistant = z;
    }

    public final void setUserCanDismissLockScreen(boolean z) {
        this.userCanDismissLockScreen = z;
    }

    @Override // com.android.keyguard.KeyguardListenModel
    public void setUserId(int i) {
        this.userId = i;
    }

    public String toString() {
        long j = this.timeMillis;
        int i = this.userId;
        boolean z = this.listening;
        boolean z2 = this.awakeKeyguard;
        boolean z3 = this.authInterruptActive;
        boolean z4 = this.fpLockedOut;
        boolean z5 = this.primaryAuthRequired;
        boolean z6 = this.switchingUser;
        boolean z7 = this.triggerActiveUnlockForAssistant;
        boolean z8 = this.userCanDismissLockScreen;
        StringBuilder sb = new StringBuilder("KeyguardActiveUnlockModel(timeMillis=");
        sb.append(j);
        sb.append(", userId=");
        sb.append(i);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", listening=", ", awakeKeyguard=", sb, z, z2);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", authInterruptActive=", ", fpLockedOut=", sb, z3, z4);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", primaryAuthRequired=", ", switchingUser=", sb, z5, z6);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", triggerActiveUnlockForAssistant=", ", userCanDismissLockScreen=", sb, z7, z8);
        sb.append(")");
        return sb.toString();
    }
}
