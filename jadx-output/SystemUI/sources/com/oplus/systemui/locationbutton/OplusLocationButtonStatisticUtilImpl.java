package com.oplus.systemui.locationbutton;

import android.content.Context;
import com.android.systemui.locationbutton.OplusLocationButtonStatisticUtil;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusLocationButtonStatisticUtilImpl extends OplusLocationButtonStatisticUtil {
    private static final String ACTION_CLICK = "location_button_click";
    private static final String ACTION_SHOW = "location_button_show";
    private static final String APPID = "20092";
    public static final Companion Companion = new Companion();
    private static final String KEY_PACKAGE_NAME = "package_name";
    private static final String LOG_TAG = "20092";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.android.systemui.locationbutton.OplusLocationButtonStatisticUtil
    public void trackButtonClick(Context context, String str) {
        ThreadManager companion = ThreadManager.Companion.getInstance();
        OplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0 oplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0 = new OplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0();
        oplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0.f$0 = str;
        oplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0.f$1 = context;
        oplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0.f$2 = ACTION_CLICK;
        VarHandle.storeStoreFence();
        companion.postInThread(oplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.locationbutton.OplusLocationButtonStatisticUtil
    public void trackButtonShow(Context context, String str) {
        ThreadManager companion = ThreadManager.Companion.getInstance();
        OplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0 oplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0 = new OplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0();
        oplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0.f$0 = str;
        oplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0.f$1 = context;
        oplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0.f$2 = ACTION_SHOW;
        VarHandle.storeStoreFence();
        companion.postInThread(oplusLocationButtonStatisticUtilImpl$$ExternalSyntheticLambda0);
    }
}
