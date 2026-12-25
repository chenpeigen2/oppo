package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.tooling.ComposeStackTraceFrame;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface OperationErrorContext {
    List<ComposeStackTraceFrame> buildStackTrace(Integer num);

    boolean getSourceInformationEnabled();
}
