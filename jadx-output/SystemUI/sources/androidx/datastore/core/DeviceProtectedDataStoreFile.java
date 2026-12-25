package androidx.datastore.core;

import android.content.Context;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.datastore.core.util.DirectBootUtil_androidKt;
import java.io.File;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DeviceProtectedDataStoreFile {
    public static final File deviceProtectedDataStoreFile(Context context, String str) {
        return new File(DirectBootUtil_androidKt.requireDeviceProtectedStorageContext(context).getFilesDir(), FileProvider$$ExternalSyntheticOutline0.m("datastore/", str));
    }
}
