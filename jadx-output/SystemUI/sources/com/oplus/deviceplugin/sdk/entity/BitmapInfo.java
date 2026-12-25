package com.oplus.deviceplugin.sdk.entity;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes6.dex */
public final class BitmapInfo {
    private final byte[] bitmapBytes;
    private final String deviceId;
    private final String iconUri;

    public BitmapInfo(String str, String str2, byte[] bArr) {
        this.deviceId = str;
        this.iconUri = str2;
        this.bitmapBytes = bArr;
    }

    public static /* synthetic */ BitmapInfo copy$default(BitmapInfo bitmapInfo, String str, String str2, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bitmapInfo.deviceId;
        }
        if ((i & 2) != 0) {
            str2 = bitmapInfo.iconUri;
        }
        if ((i & 4) != 0) {
            bArr = bitmapInfo.bitmapBytes;
        }
        return bitmapInfo.copy(str, str2, bArr);
    }

    public final String component1() {
        return this.deviceId;
    }

    public final String component2() {
        return this.iconUri;
    }

    public final byte[] component3() {
        return this.bitmapBytes;
    }

    public final BitmapInfo copy(String str, String str2, byte[] bArr) {
        return new BitmapInfo(str, str2, bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!BitmapInfo.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        BitmapInfo bitmapInfo = (BitmapInfo) obj;
        if (!Intrinsics.areEqual(this.deviceId, bitmapInfo.deviceId) || !Intrinsics.areEqual(this.iconUri, bitmapInfo.iconUri)) {
            return false;
        }
        byte[] bArr = this.bitmapBytes;
        byte[] bArr2 = bitmapInfo.bitmapBytes;
        if (bArr != null) {
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (bArr2 != null) {
            return false;
        }
        return true;
    }

    public final byte[] getBitmapBytes() {
        return this.bitmapBytes;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getIconUri() {
        return this.iconUri;
    }

    public int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.deviceId.hashCode() * 31, 31, this.iconUri);
        byte[] bArr = this.bitmapBytes;
        return iM + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        String str = this.deviceId;
        String str2 = this.iconUri;
        return DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("BitmapInfo(deviceId=", str, ", iconUri=", str2, ", bitmapBytes="), Arrays.toString(this.bitmapBytes), ")");
    }

    public /* synthetic */ BitmapInfo(String str, String str2, byte[] bArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : bArr);
    }
}
