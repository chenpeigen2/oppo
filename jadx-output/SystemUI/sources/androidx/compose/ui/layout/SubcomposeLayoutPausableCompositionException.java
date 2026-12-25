package androidx.compose.ui.layout;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.IntList;
import androidx.compose.ui.layout.SLOperation;
import com.android.systemui.recordissue.IssueRecordingState;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SubcomposeLayoutPausableCompositionException extends IllegalStateException {
    private final IntList operations;
    private final Object slotId;

    public SubcomposeLayoutPausableCompositionException(IntList intList, Object obj, Throwable th) {
        super(th);
        this.operations = intList;
        this.slotId = obj;
    }

    public static /* synthetic */ void getMessage$annotations() {
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder("\n            |slotid=");
        sb.append(this.slotId);
        sb.append(". Last operations:\n            |");
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        for (int i = this.operations._size - 1; i >= 0; i += -1) {
            int i2 = this.operations.get(i);
            SLOperation.Companion companion = SLOperation.Companion;
            listCreateListBuilder.add(i + IssueRecordingState.TAG_TITLE_DELIMITER + (i2 == companion.m3865getCancelPausedPrecompositionNjRlDlw() ? "CancelPausedPrecomposition" : i2 == companion.m3871getReuseForceSyncDeactivationNjRlDlw() ? "ReuseForceSyncDeactivation" : i2 == companion.m3872getReuseScheduleOutOfFrameDeactivationNjRlDlw() ? "ReuseScheduleOutOfFrameDeactivation" : i2 == companion.m3873getReuseSyncDeactivationNjRlDlw() ? "ReuseSyncDeactivation" : i2 == companion.m3870getReuseDeactivationViaHostNjRlDlw() ? "ReuseDeactivationViaHost" : i2 == companion.m3881getTookFromPrecomposeMapNjRlDlw() ? "TookFromPrecomposeMap" : i2 == companion.m3877getSubcomposeNjRlDlw() ? "Subcompose" : i2 == companion.m3879getSubcomposeNewNjRlDlw() ? "SubcomposeNew" : i2 == companion.m3880getSubcomposePausableNjRlDlw() ? "SubcomposePausable" : i2 == companion.m3878getSubcomposeForceReuseNjRlDlw() ? "SubcomposeForceReuse" : i2 == companion.m3866getDeactivateOutOfFrameNjRlDlw() ? "DeactivateOutOfFrame" : i2 == companion.m3867getDeactivateOutOfFrameCancelledNjRlDlw() ? "DeactivateOutOfFrameCancelled" : i2 == companion.m3875getSlotToReusedFromOnDeactivateNjRlDlw() ? "SlotToReusedFromOnDeactivate" : i2 == companion.m3876getSlotToReusedFromOnReuseNjRlDlw() ? "SlotToReusedFromOnReuse" : i2 == companion.m3874getReusedNjRlDlw() ? "Reused" : i2 == companion.m3869getResumePausedNjRlDlw() ? "ResumePaused" : i2 == companion.m3868getPausePausedNjRlDlw() ? "PausePaused" : i2 == companion.m3864getApplyPausedNjRlDlw() ? "ApplyPaused" : ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "Unexpected ")));
        }
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), OplusKeyguardSimInputViewController.LINE_BREAKS, null, null, null, 62));
        sb.append("\n            ");
        return StringsKt__IndentKt.trimMargin(sb.toString(), "|");
    }
}
