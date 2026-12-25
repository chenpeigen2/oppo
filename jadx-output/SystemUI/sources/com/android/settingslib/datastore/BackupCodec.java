package com.android.settingslib.datastore;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.io.InputStream;
import java.io.OutputStream;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface BackupCodec {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final BackupCodec fromId(byte b) {
            if (b == 0) {
                return new BackupNoOpCodec();
            }
            if (b == 1) {
                return BackupZipCodec.Companion.getBEST_COMPRESSION();
            }
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(b, "Unknown codec id "));
            return null;
        }
    }

    static BackupCodec fromId(byte b) {
        return Companion.fromId(b);
    }

    InputStream decode(InputStream inputStream);

    OutputStream encode(OutputStream outputStream);

    byte getId();

    String getName();
}
