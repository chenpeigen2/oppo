package androidx.media3.common;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import java.io.IOException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class ParserException extends IOException {
    public final boolean contentIsMalformed;
    public final int dataType;

    public ParserException(Throwable th) {
        super("Could not decode image data", th);
        this.contentIsMalformed = true;
        this.dataType = 1;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder();
        sb.append(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.contentIsMalformed);
        sb.append(", dataType=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.dataType, "}", sb);
    }
}
