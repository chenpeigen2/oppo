package com.oplus.systemui.qs.detail.flashlight.binder;

import com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView;
import com.oplus.systemui.qs.detail.flashlight.ProgressSyncState;
import com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightDetailBinder$collectRestrictTip$2 implements FlowCollector {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $view;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                ((OplusQSFlashlightDetailView) this.$view).renderRestrictSecondaryText((Integer) obj);
                break;
            case 1:
                ((OplusQSFlashlightDetailView) this.$view).renderSwitchState(((Boolean) obj).booleanValue());
                break;
            case 2:
                ProgressSyncState progressSyncState = (ProgressSyncState) obj;
                ((OplusQSFlashlightDetailView) this.$view).applyProgressToUi(progressSyncState.getHorizontalProgress(), progressSyncState.getVerticalProgress(), progressSyncState.getRenderMode());
                break;
            default:
                ((FlashlightDetailViewModel) this.$view).getCardSwipeTouchHelper().setVerticalMaxProgress(((Number) obj).floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
