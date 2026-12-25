package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.composer.gapbuffer.GapAnchor;
import androidx.compose.runtime.composer.gapbuffer.SlotWriter;
import androidx.compose.runtime.tooling.ComposeStackTrace;
import androidx.compose.runtime.tooling.ComposeStackTraceBuilderKt;
import androidx.compose.runtime.tooling.ComposeStackTraceFrame;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OperationKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ GapAnchor f$0;
    public /* synthetic */ SlotWriter f$1;
    public /* synthetic */ OperationErrorContext f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        GapAnchor gapAnchor = this.f$0;
        SlotWriter slotWriter = this.f$1;
        OperationErrorContext operationErrorContext = this.f$2;
        if (gapAnchor != null) {
            slotWriter.seek(gapAnchor);
        }
        List listBuildTrace = ComposeStackTraceBuilderKt.buildTrace(slotWriter, null, slotWriter.getCurrentGroup(), null);
        ComposeStackTraceFrame composeStackTraceFrame = (ComposeStackTraceFrame) CollectionsKt___CollectionsKt.lastOrNull(listBuildTrace);
        Integer groupOffset = composeStackTraceFrame != null ? composeStackTraceFrame.getGroupOffset() : null;
        List<ComposeStackTraceFrame> listBuildStackTrace = operationErrorContext.buildStackTrace(groupOffset);
        if (groupOffset != null && !listBuildStackTrace.isEmpty()) {
            ComposeStackTraceFrame composeStackTraceFrame2 = (ComposeStackTraceFrame) CollectionsKt___CollectionsKt.first((List) listBuildStackTrace);
            listBuildStackTrace = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(composeStackTraceFrame2.copy(composeStackTraceFrame2.groupKey, composeStackTraceFrame2.sourceInfo, groupOffset)), (Iterable) CollectionsKt___CollectionsKt.drop(listBuildStackTrace, 1));
        }
        return new ComposeStackTrace(CollectionsKt___CollectionsKt.plus((Collection) listBuildTrace, (Iterable) listBuildStackTrace), operationErrorContext.getSourceInformationEnabled());
    }
}
