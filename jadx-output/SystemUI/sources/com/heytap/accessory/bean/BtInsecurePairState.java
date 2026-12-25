package com.heytap.accessory.bean;

import android.text.TextUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BtInsecurePairState {
    private String mMac;
    private PairState mPairState;

    public BtInsecurePairState(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mMac = str;
        this.mPairState.setPaired(true);
    }

    public String getMac() {
        String str = this.mMac;
        return str == null ? "" : str;
    }

    public boolean isPaired() {
        return this.mPairState.isPaired();
    }

    public void setMac(String str) {
        this.mMac = str;
    }

    public void setPaired(boolean z) {
        this.mPairState.setPaired(z);
    }

    public BtInsecurePairState() {
        this.mPairState = new PairState();
    }
}
