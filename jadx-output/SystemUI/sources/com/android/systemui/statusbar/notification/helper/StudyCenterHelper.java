package com.android.systemui.statusbar.notification.helper;

import android.content.Context;
import android.util.Log;
import com.oplus.confinemode.OplusConfineModeManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StudyCenterHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StudyCenterHelper";
    private static volatile StudyCenterHelper instance;
    private final StudyCenterHelper$confineModeObserver$1 confineModeObserver;
    private Context context;
    public volatile boolean isStudyCenterMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final StudyCenterHelper getInstance() {
            StudyCenterHelper studyCenterHelper;
            StudyCenterHelper studyCenterHelper2 = StudyCenterHelper.instance;
            if (studyCenterHelper2 != null) {
                return studyCenterHelper2;
            }
            synchronized (this) {
                studyCenterHelper = StudyCenterHelper.instance;
                if (studyCenterHelper == null) {
                    studyCenterHelper = new StudyCenterHelper();
                    StudyCenterHelper.instance = studyCenterHelper;
                }
            }
            return studyCenterHelper;
        }
    }

    public StudyCenterHelper() {
        StudyCenterHelper$confineModeObserver$1 studyCenterHelper$confineModeObserver$1 = new StudyCenterHelper$confineModeObserver$1();
        studyCenterHelper$confineModeObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.confineModeObserver = studyCenterHelper$confineModeObserver$1;
    }

    public final void registerObserver(Context context) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "StudyCenterHelper-->Register StudyCenterHelper.");
        }
        this.context = context;
        OplusConfineModeManager.getInstance().registerConfineModeObserver(context, this.confineModeObserver);
    }
}
