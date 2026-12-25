package com.innopeaktech.olivelink.server;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.util.UUID;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NativeLib {
    public static final NativeLib INSTANCE = new NativeLib();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PropertyChangeCallback {
        void onPropertyChange(long j, long j2, byte[] bArr);
    }

    static {
        System.loadLibrary("native");
    }

    private NativeLib() {
    }

    public final native long createProperty(long j, UUID uuid, long j2, long j3, String str, String str2, PropertyChangeCallback propertyChangeCallback);

    public final native long createServer(String str, UUID uuid, String str2, String str3, String str4, String str5);

    public final native void destroyProperty(long j, long j2);

    public final native void destroyServer(long j);

    public final native void loadPropertyValue(long j, long j2);

    public final native void logd(String str);

    public final native void loge(String str);

    public final native void logi(String str);

    public final native void logw(String str);

    public final void require(boolean z, String str) {
        if (z) {
            return;
        }
        a$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("Requirement not met: ", str));
    }

    public final native void setPropertyValue(long j, long j2, byte[] bArr);
}
