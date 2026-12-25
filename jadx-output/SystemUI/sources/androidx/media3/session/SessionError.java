package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SessionError {
    public static final String FIELD_CODE;
    public static final String FIELD_EXTRAS;
    public static final String FIELD_MESSAGE;
    public final int code;
    public final Bundle extras;
    public final String message;

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_CODE = Integer.toString(0, 36);
        FIELD_MESSAGE = Integer.toString(1, 36);
        FIELD_EXTRAS = Integer.toString(2, 36);
    }

    public SessionError(Bundle bundle, String str, int i) {
        boolean z = true;
        if (i >= 0 && i != 1) {
            z = false;
        }
        Preconditions.checkArgument(z);
        this.code = i;
        this.message = str;
        this.extras = bundle;
    }

    public static SessionError fromBundle(Bundle bundle) {
        int i = bundle.getInt(FIELD_CODE, 1000);
        String string = bundle.getString(FIELD_MESSAGE, "");
        Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(bundle.getBundle(FIELD_EXTRAS));
        if (bundleConvertToNullIfInvalid == null) {
            bundleConvertToNullIfInvalid = Bundle.EMPTY;
        }
        return new SessionError(bundleConvertToNullIfInvalid, string, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionError)) {
            return false;
        }
        SessionError sessionError = (SessionError) obj;
        return this.code == sessionError.code && Objects.equals(this.message, sessionError.message);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.code), this.message);
    }

    public SessionError(int i) {
        this(Bundle.EMPTY, "no error message provided", i);
    }
}
