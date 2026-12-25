package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.util.Util;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MediaLibraryService$LibraryParams {
    public static final String FIELD_EXTRAS;
    public static final String FIELD_OFFLINE;
    public static final String FIELD_RECENT;
    public static final String FIELD_SUGGESTED;

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_EXTRAS = Integer.toString(0, 36);
        FIELD_RECENT = Integer.toString(1, 36);
        FIELD_OFFLINE = Integer.toString(2, 36);
        FIELD_SUGGESTED = Integer.toString(3, 36);
    }

    public static MediaLibraryService$LibraryParams fromBundle(Bundle bundle) {
        Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(bundle.getBundle(FIELD_EXTRAS));
        bundle.getBoolean(FIELD_RECENT, false);
        bundle.getBoolean(FIELD_OFFLINE, false);
        bundle.getBoolean(FIELD_SUGGESTED, false);
        if (bundleConvertToNullIfInvalid == null) {
            bundleConvertToNullIfInvalid = Bundle.EMPTY;
        }
        MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams = new MediaLibraryService$LibraryParams();
        new Bundle(bundleConvertToNullIfInvalid);
        VarHandle.storeStoreFence();
        return mediaLibraryService$LibraryParams;
    }
}
