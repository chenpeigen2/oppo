package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.composer.gapbuffer.SlotWriter;
import androidx.compose.runtime.tooling.ComposeStackTraceBuilderKt;
import androidx.compose.runtime.tooling.ComposeStackTraceFrame;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OperationKt$withCurrentStackTrace$1 implements OperationErrorContext {
    public /* synthetic */ OperationErrorContext $parent;
    public /* synthetic */ SlotWriter $slots;

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.OperationErrorContext
    public final List buildStackTrace(Integer num) {
        List<ComposeStackTraceFrame> listBuildStackTrace = this.$parent.buildStackTrace(null);
        SlotWriter slotWriter = this.$slots;
        int parent = slotWriter.getParent();
        return parent < 0 ? listBuildStackTrace : CollectionsKt___CollectionsKt.plus((Collection) ComposeStackTraceBuilderKt.buildTrace(slotWriter, num, parent, Integer.valueOf(slotWriter.parent(parent))), (Iterable) listBuildStackTrace);
    }

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.OperationErrorContext
    public boolean getSourceInformationEnabled() {
        return this.$parent.getSourceInformationEnabled();
    }
}
