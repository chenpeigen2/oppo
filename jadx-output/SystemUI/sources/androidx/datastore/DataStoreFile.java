package androidx.datastore;

import android.content.Context;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import java.io.File;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DataStoreFile {
    public static final File dataStoreFile(Context context, String str) {
        return new File(context.getApplicationContext().getFilesDir(), FileProvider$$ExternalSyntheticOutline0.m("datastore/", str));
    }
}
