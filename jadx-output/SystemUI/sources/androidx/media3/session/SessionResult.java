package androidx.media3.session;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SessionResult {
    public static final String FIELD_COMPLETION_TIME_MS;
    public static final String FIELD_EXTRAS;
    public static final String FIELD_RESULT_CODE;
    public static final String FIELD_SESSION_ERROR;
    public final long completionTimeMs;
    public final Bundle extras;
    public final int resultCode;
    public final SessionError sessionError;

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_RESULT_CODE = Integer.toString(0, 36);
        FIELD_EXTRAS = Integer.toString(1, 36);
        FIELD_COMPLETION_TIME_MS = Integer.toString(2, 36);
        FIELD_SESSION_ERROR = Integer.toString(3, 36);
    }

    public SessionResult(int i, Bundle bundle, long j, SessionError sessionError) {
        Preconditions.checkArgument(sessionError == null || i < 0);
        this.resultCode = i;
        this.extras = new Bundle(bundle);
        this.completionTimeMs = j;
        if (sessionError == null && i < 0) {
            sessionError = new SessionError(i);
        }
        this.sessionError = sessionError;
    }

    public static SessionResult fromBundle(Bundle bundle) {
        int i = bundle.getInt(FIELD_RESULT_CODE, -1);
        Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(bundle.getBundle(FIELD_EXTRAS));
        long j = bundle.getLong(FIELD_COMPLETION_TIME_MS, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(FIELD_SESSION_ERROR);
        SessionError sessionErrorFromBundle = bundle2 != null ? SessionError.fromBundle(bundle2) : i != 0 ? new SessionError(i) : null;
        if (bundleConvertToNullIfInvalid == null) {
            bundleConvertToNullIfInvalid = Bundle.EMPTY;
        }
        return new SessionResult(i, bundleConvertToNullIfInvalid, j, sessionErrorFromBundle);
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(FIELD_RESULT_CODE, this.resultCode);
        bundle.putBundle(FIELD_EXTRAS, this.extras);
        bundle.putLong(FIELD_COMPLETION_TIME_MS, this.completionTimeMs);
        SessionError sessionError = this.sessionError;
        if (sessionError != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt(SessionError.FIELD_CODE, sessionError.code);
            bundle2.putString(SessionError.FIELD_MESSAGE, sessionError.message);
            if (!sessionError.extras.isEmpty()) {
                bundle2.putBundle(SessionError.FIELD_EXTRAS, sessionError.extras);
            }
            bundle.putBundle(FIELD_SESSION_ERROR, bundle2);
        }
        return bundle;
    }

    public SessionResult(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
