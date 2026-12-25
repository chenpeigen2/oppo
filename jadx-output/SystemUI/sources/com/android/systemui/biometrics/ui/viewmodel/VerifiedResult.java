package com.android.systemui.biometrics.ui.viewmodel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class VerifiedResult {
    private final byte[] attestation;
    private final String result;

    public VerifiedResult(byte[] bArr, String str) {
        this.attestation = bArr;
        this.result = str;
    }

    public final byte[] getAttestation() {
        return this.attestation;
    }

    public final String getResult() {
        return this.result;
    }
}
