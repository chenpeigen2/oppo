package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PreparationCoordinator$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipelineEntry f$0;

    public /* synthetic */ PreparationCoordinator$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        PipelineEntry pipelineEntry = this.f$0;
        switch (i) {
            case 0:
                return " inflate bundle with " + ((BundleEntry) pipelineEntry).getChildren().size() + " children";
            case 1:
                return "inflate group: " + ((GroupEntry) pipelineEntry).getKey();
            default:
                return "inflate notifEntry: " + ((NotificationEntry) pipelineEntry).getKey();
        }
    }
}
