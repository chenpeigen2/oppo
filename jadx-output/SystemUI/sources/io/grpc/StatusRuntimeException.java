package io.grpc;

import com.android.systemui.recordissue.IssueRecordingState;
import io.grpc.Status;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class StatusRuntimeException extends RuntimeException {
    private static final long serialVersionUID = 1950934672280720624L;
    private final boolean fillInStackTrace;
    private final Status status;
    private final Metadata trailers;

    /* JADX WARN: Illegal instructions before constructor call */
    public StatusRuntimeException(Status status, boolean z) {
        String string;
        String str = status.description;
        Status.Code code = status.code;
        if (str == null) {
            string = code.toString();
        } else {
            string = code + IssueRecordingState.TAG_TITLE_DELIMITER + str;
        }
        super(string, status.getCause());
        this.status = status;
        this.trailers = null;
        this.fillInStackTrace = z;
        fillInStackTrace();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this.fillInStackTrace ? super.fillInStackTrace() : this;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final Metadata getTrailers() {
        return this.trailers;
    }
}
