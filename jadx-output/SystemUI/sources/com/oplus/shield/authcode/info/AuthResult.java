package com.oplus.shield.authcode.info;

import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AuthResult {
    public final String mAuthCode;
    public final String mPackageName;
    public Map mPermissionTables;
    public final byte[] mPermitBits;
    public final int mResultCode;
    public String mSigSHA256;
    public long mUpdateTime;

    public AuthResult(String str, int i, byte[] bArr, String str2) {
        this.mPackageName = str;
        this.mResultCode = i;
        this.mPermitBits = bArr;
        this.mAuthCode = str2;
    }

    public String getAuthCode() {
        return this.mAuthCode;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public String getSigSHA256() {
        return this.mSigSHA256;
    }

    public void setSigSHA256(String str) {
        this.mSigSHA256 = str;
    }
}
