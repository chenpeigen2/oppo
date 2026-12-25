package androidx.compose.foundation.text.contextmenu;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ProcessTextApi23Impl {
    public static final ProcessTextApi23Impl INSTANCE = new ProcessTextApi23Impl();
    private static Function1 processTextActivitiesQuery = new ProcessTextApi23Impl$$ExternalSyntheticLambda0();
    private static Function5 onClickProcessTextItem = new ProcessTextApi23Impl$$ExternalSyntheticLambda1();

    public static /* synthetic */ void getOnClickProcessTextItem$annotations() {
    }

    public static /* synthetic */ void getProcessTextActivitiesQuery$annotations() {
    }

    public final Intent createProcessTextIntentForResolveInfo(ResolveInfo resolveInfo, boolean z) {
        Intent intentPutExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z);
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        return intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
    }

    public final Function5 getOnClickProcessTextItem() {
        return onClickProcessTextItem;
    }

    public final Function1 getProcessTextActivitiesQuery() {
        return processTextActivitiesQuery;
    }

    public final List<ResolveInfo> queryProcessTextActivities(Context context) {
        return (List) processTextActivitiesQuery.invoke(context);
    }

    public final void setOnClickProcessTextItem(Function5 function5) {
        onClickProcessTextItem = function5;
    }

    public final void setProcessTextActivitiesQuery(Function1 function1) {
        processTextActivitiesQuery = function1;
    }
}
