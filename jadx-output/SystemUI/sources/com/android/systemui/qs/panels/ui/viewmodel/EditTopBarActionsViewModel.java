package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.plugins.ActivityStarter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditTopBarActionsViewModel {
    private final ActivityStarter activityStarter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        EditTopBarActionsViewModel create();
    }

    public EditTopBarActionsViewModel(ActivityStarter activityStarter) {
        this.activityStarter = activityStarter;
    }

    public final List<EditTopBarActionViewModel> actions(boolean z) {
        return CollectionsKt__CollectionsJVMKt.build(CollectionsKt__CollectionsJVMKt.createListBuilder());
    }
}
