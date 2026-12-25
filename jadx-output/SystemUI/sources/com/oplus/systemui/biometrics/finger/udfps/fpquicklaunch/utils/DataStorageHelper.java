package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils;

import android.content.Context;
import android.provider.Settings;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DataStorageHelper {
    public static final Companion Companion = new Companion();
    private static final String KEY_SHOW_DOWN_TO_EDIT_MESSAGE = "fp_ql_show_down_to_edit_message";
    private static final String KEY_SHOW_GUIDE_MESSAGE = "fp_ql_show_guide_message";
    private static final String KEY_SHOW_TOOL_TIPS = "fp_ql_show_tool_tips";
    private static final String QUICK_LAUNCH = "fp_ql";
    private static volatile DataStorageHelper instance;
    private final Context context;
    private Boolean isShownDownToEditMessage;
    private Boolean isShownGuideMessage;
    private Boolean isShownToolTips;
    private final DataStorageHelper$updateMonitorCallback$1 updateMonitorCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.DataStorageHelper$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DataStorageHelper this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(this.this$0.updateMonitorCallback);
                    break;
                default:
                    DataStorageHelper.access$updateDataWhenUserSwitched(this.this$0);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DataStorageHelper getInstance(Context context) {
            if (DataStorageHelper.instance == null) {
                synchronized (DataStorageHelper.class) {
                    if (DataStorageHelper.instance == null) {
                        DataStorageHelper.instance = new DataStorageHelper(context.getApplicationContext());
                    }
                }
            }
            DataStorageHelper dataStorageHelper = DataStorageHelper.instance;
            dataStorageHelper.getClass();
            return dataStorageHelper;
        }
    }

    public DataStorageHelper(Context context) {
        this.context = context;
        DataStorageHelper$updateMonitorCallback$1 dataStorageHelper$updateMonitorCallback$1 = new DataStorageHelper$updateMonitorCallback$1();
        dataStorageHelper$updateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = dataStorageHelper$updateMonitorCallback$1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
    }

    public static final void access$updateDataWhenUserSwitched(DataStorageHelper dataStorageHelper) {
        dataStorageHelper.isShownToolTips = Boolean.valueOf(dataStorageHelper.getBooleanData(KEY_SHOW_TOOL_TIPS, true));
        dataStorageHelper.isShownGuideMessage = Boolean.valueOf(dataStorageHelper.getBooleanData(KEY_SHOW_GUIDE_MESSAGE, true));
        dataStorageHelper.isShownDownToEditMessage = Boolean.valueOf(dataStorageHelper.getBooleanData(KEY_SHOW_DOWN_TO_EDIT_MESSAGE, true));
    }

    public static final DataStorageHelper getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public final boolean getBooleanData(String str, boolean z) {
        return Settings.Secure.getIntForUser(this.context.getContentResolver(), str, z ? 1 : 0, -2) == 1;
    }

    public final Context getContext() {
        return this.context;
    }

    public final long getLongData(String str, long j) {
        return Settings.Secure.getLongForUser(this.context.getContentResolver(), str, j, -2);
    }

    public final void isShownDownToEditMessage() {
        if (this.isShownDownToEditMessage == null) {
            this.isShownDownToEditMessage = Boolean.valueOf(getBooleanData(KEY_SHOW_DOWN_TO_EDIT_MESSAGE, true));
        }
    }

    public final boolean isShownGuideMessage() {
        if (this.isShownGuideMessage == null) {
            this.isShownGuideMessage = Boolean.valueOf(getBooleanData(KEY_SHOW_GUIDE_MESSAGE, true));
        }
        Boolean bool = this.isShownGuideMessage;
        bool.getClass();
        return bool.booleanValue();
    }

    public final boolean isShownToolTips() {
        if (this.isShownToolTips == null) {
            this.isShownToolTips = Boolean.valueOf(getBooleanData(KEY_SHOW_TOOL_TIPS, true));
        }
        Boolean bool = this.isShownToolTips;
        bool.getClass();
        return bool.booleanValue();
    }

    public final void saveBooleanData(String str, boolean z) {
        Settings.Secure.putIntForUser(this.context.getContentResolver(), str, z ? 1 : 0, -2);
    }

    public final void saveLongData(String str, long j) {
        Settings.Secure.putLongForUser(this.context.getContentResolver(), str, j, -2);
    }

    public final void switchUserResetShownToolTips() {
        this.isShownToolTips = null;
    }

    public final void updateDownToEditShow() {
        this.isShownDownToEditMessage = Boolean.FALSE;
        saveBooleanData(KEY_SHOW_DOWN_TO_EDIT_MESSAGE, false);
    }

    public final void updateGuideMessageShow() {
        this.isShownGuideMessage = Boolean.FALSE;
        saveBooleanData(KEY_SHOW_GUIDE_MESSAGE, false);
    }

    public final void updateToolTipsShow() {
        this.isShownToolTips = Boolean.FALSE;
        saveBooleanData(KEY_SHOW_TOOL_TIPS, false);
    }
}
