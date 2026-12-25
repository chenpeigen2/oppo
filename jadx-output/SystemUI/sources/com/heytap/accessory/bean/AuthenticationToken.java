package com.heytap.accessory.bean;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AuthenticationToken {
    private static final String KEY_ENCODING_FORMAT = "ISO-8859-1";
    private int mAuthType;
    private byte[] mKey;

    public AuthenticationToken(int i, byte[] bArr) {
        if (bArr != null) {
            this.mKey = Arrays.copyOf(bArr, bArr.length);
        }
        this.mAuthType = i;
    }

    public int getAuthenticationType() {
        return this.mAuthType;
    }

    public byte[] getKey() {
        return this.mKey;
    }

    public String toString() {
        String str;
        try {
            byte[] bArr = this.mKey;
            str = bArr != null ? new String(bArr, KEY_ENCODING_FORMAT) : null;
        } catch (UnsupportedEncodingException unused) {
            str = "Failed to encode Key!! charsetISO-8859-1 is not supported";
        }
        return "Type:" + this.mAuthType + " Key:" + str;
    }
}
