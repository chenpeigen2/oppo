package com.android.keyguard.utils;

import android.hardware.fingerprint.OplusFingerprint;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusSwitchUserUtilEx {
    public volatile boolean mMultiUserDifferentFinger;
    public volatile int targetUserId;

    public boolean getMMultiUserDifferentFinger() {
        return this.mMultiUserDifferentFinger;
    }

    public long getSwitchUserStartTime() {
        return -1L;
    }

    public int getTargetUserId() {
        return this.targetUserId;
    }

    public boolean isMultiUserBeginSwitch() {
        return false;
    }

    public int numOfMainUserFingerprints(List<OplusFingerprint> list) {
        return 0;
    }

    public int numOfSubUserFingerprints(List<OplusFingerprint> list) {
        return 0;
    }

    public boolean onUserSwitchingByFp() {
        return false;
    }

    public boolean onUserSwitchingByQuick() {
        return false;
    }

    public void setFingerprintLists() {
    }

    public void setMMultiUserDifferentFinger(boolean z) {
        this.mMultiUserDifferentFinger = z;
    }

    public void setMultiUserBeginSwitch(boolean z) {
    }

    public void setTargetUserId(int i) {
        this.targetUserId = i;
    }
}
