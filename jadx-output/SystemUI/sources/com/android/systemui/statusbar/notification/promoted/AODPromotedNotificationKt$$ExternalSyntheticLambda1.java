package com.android.systemui.statusbar.notification.promoted;

import android.os.Trace;
import android.util.Log;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AODPromotedNotificationKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ PromotedNotificationContentModel f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function0 f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        Function0 function0 = this.f$1;
        PromotedNotificationContentModel promotedNotificationContentModel = this.f$2;
        Function0 function02 = this.f$3;
        Function0 function03 = this.f$4;
        FrameLayoutWithMaxHeight frameLayoutWithMaxHeight = (FrameLayoutWithMaxHeight) obj;
        Object tag = frameLayoutWithMaxHeight.getTag(R.id.aod_promoted_notification_view_updater_tag);
        AODPromotedNotificationViewUpdater aODPromotedNotificationViewUpdater = tag instanceof AODPromotedNotificationViewUpdater ? (AODPromotedNotificationViewUpdater) tag : null;
        if (aODPromotedNotificationViewUpdater == null) {
            return Unit.INSTANCE;
        }
        try {
            String str = Trace.isTagEnabled(4096L) ? "AODPromotedNotification.update" : null;
            boolean z = str != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, str);
            }
            try {
                aODPromotedNotificationViewUpdater.update(promotedNotificationContentModel, ((Boolean) function02.invoke()).booleanValue(), ((Boolean) function03.invoke()).booleanValue());
                frameLayoutWithMaxHeight.setMaxHeight(i);
            } finally {
                if (z) {
                    Trace.traceEnd(4096L);
                }
            }
        } catch (Throwable th) {
            Log.wtf("AODPromotedNotification", "ViewUpdater update failed", th);
            function0.invoke();
            frameLayoutWithMaxHeight.setMaxHeight(0);
        }
        return Unit.INSTANCE;
    }
}
