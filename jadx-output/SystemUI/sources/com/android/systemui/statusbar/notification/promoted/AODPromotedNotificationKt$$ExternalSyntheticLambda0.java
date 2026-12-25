package com.android.systemui.statusbar.notification.promoted;

import android.content.Context;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AODPromotedNotificationKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        Function0 function0 = this.f$1;
        int i = this.f$2;
        Context context = (Context) obj;
        View view = (View) function1.invoke(context);
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        AODPromotedNotificationViewUpdater aODPromotedNotificationViewUpdater = null;
        try {
            String str = "AODPromotedNotification.findViews";
            if (!Trace.isTagEnabled(4096L)) {
                str = null;
            }
            boolean z = str != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, str);
            }
            try {
                aODPromotedNotificationViewUpdater = new AODPromotedNotificationViewUpdater(view);
            } finally {
                if (z) {
                    Trace.traceEnd(4096L);
                }
            }
        } catch (Throwable th) {
            Log.wtf("AODPromotedNotification", "ViewUpdater creation failed", th);
            function0.invoke();
        }
        if (aODPromotedNotificationViewUpdater == null) {
            i = 0;
        }
        FrameLayoutWithMaxHeight frameLayoutWithMaxHeight = new FrameLayoutWithMaxHeight(i, context);
        frameLayoutWithMaxHeight.addView(view);
        frameLayoutWithMaxHeight.setTag(R.id.aod_promoted_notification_view_updater_tag, aODPromotedNotificationViewUpdater);
        return frameLayoutWithMaxHeight;
    }
}
