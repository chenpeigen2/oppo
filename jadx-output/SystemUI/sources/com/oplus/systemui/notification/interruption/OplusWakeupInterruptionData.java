package com.oplus.systemui.notification.interruption;

import android.content.Context;
import android.content.SharedPreferences;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusWakeupInterruptionData {
    public static final Companion Companion = new Companion();
    public static final String OPLUS_WAKEUP_INTERRUPTION_PACKAGES = "wakeup_interruption_packages";
    public static final String OPLUS_WAKEUP_INTERRUPTION_PREFERENCE = "wakeup_interruption_settings";
    public static final String OPLUS_WAKEUP_INTERRUPTION_SWITCH = "wakeup_interruption_switch";
    public static final String OPLUS_WAKEUP_INTERRUPTION_VERSION = "wakeup_interruption_version";
    public static final String SEPARATOR = ",";
    public static final String TAG = "OplusWakeupInterruptionData";
    private static volatile OplusWakeupInterruptionData sInstance;
    public boolean interruptSwitch;
    private final Context mContext;
    public long versionID;
    private ArrayList<String> wakeupInterruptionPackages;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusWakeupInterruptionData getInstance(Context context) {
            OplusWakeupInterruptionData oplusWakeupInterruptionData;
            OplusWakeupInterruptionData oplusWakeupInterruptionData2 = OplusWakeupInterruptionData.sInstance;
            if (oplusWakeupInterruptionData2 != null) {
                return oplusWakeupInterruptionData2;
            }
            synchronized (OplusWakeupInterruptionData.class) {
                oplusWakeupInterruptionData = OplusWakeupInterruptionData.sInstance;
                if (oplusWakeupInterruptionData == null) {
                    oplusWakeupInterruptionData = new OplusWakeupInterruptionData(context);
                    OplusWakeupInterruptionData.sInstance = oplusWakeupInterruptionData;
                }
            }
            return oplusWakeupInterruptionData;
        }
    }

    public OplusWakeupInterruptionData(Context context) {
        this.interruptSwitch = true;
        this.wakeupInterruptionPackages = new ArrayList<>(CollectionsKt__CollectionsJVMKt.listOf("com.clarocolombia.miclaro"));
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        SharedPreferences sharedPreferences = applicationContext != null ? applicationContext.getSharedPreferences(OPLUS_WAKEUP_INTERRUPTION_PREFERENCE, 0) : null;
        long j = sharedPreferences != null ? sharedPreferences.getLong(OPLUS_WAKEUP_INTERRUPTION_VERSION, 0L) : 0L;
        if (j <= this.versionID) {
            return;
        }
        this.versionID = j;
        this.interruptSwitch = sharedPreferences != null ? sharedPreferences.getBoolean(OPLUS_WAKEUP_INTERRUPTION_SWITCH, true) : true;
        String string = sharedPreferences != null ? sharedPreferences.getString(OPLUS_WAKEUP_INTERRUPTION_PACKAGES, null) : null;
        List listEmptyList = (string == null || (listEmptyList = StringsKt__StringsKt.split$default(string, new String[]{","}, 0, 6)) == null) ? CollectionsKt__CollectionsKt.emptyList() : listEmptyList;
        this.wakeupInterruptionPackages.clear();
        List list = listEmptyList;
        if (list.isEmpty()) {
            return;
        }
        this.wakeupInterruptionPackages = new ArrayList<>(list);
    }

    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter) {
        printWriter.println("OplusWakeupInterruptionData:");
        printWriter.println("\tverionID=" + this.versionID);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tswitch=", this.interruptSwitch);
        printWriter.println("\tWakeupInterruptionPackages=" + this.wakeupInterruptionPackages);
    }

    public final long getVersionID() {
        return this.versionID;
    }

    public final ArrayList<String> getWakeupInterruptionPackages() {
        return this.wakeupInterruptionPackages;
    }

    public final void saveWakeupInterruptionData(long j, boolean z, ArrayList<String> arrayList) {
        if (j < this.versionID) {
            LogUtil.i$default(TAG, "the version is lower than current", null, null, 12);
            return;
        }
        int size = arrayList.size();
        long length = 0;
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            length += str.getBytes(Charsets.UTF_8).length;
        }
        if (length > 1048576) {
            LogUtil.i$default(TAG, "isExceedingSize", null, null, 12);
            return;
        }
        Context context = this.mContext;
        SharedPreferences sharedPreferences = context != null ? context.getSharedPreferences(OPLUS_WAKEUP_INTERRUPTION_PREFERENCE, 0) : null;
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, ",", null, null, null, 62);
        SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
        if (editorEdit != null) {
            editorEdit.putLong(OPLUS_WAKEUP_INTERRUPTION_VERSION, j);
        }
        if (editorEdit != null) {
            editorEdit.putBoolean(OPLUS_WAKEUP_INTERRUPTION_SWITCH, z);
        }
        if (editorEdit != null) {
            editorEdit.putString(OPLUS_WAKEUP_INTERRUPTION_PACKAGES, strJoinToString$default);
        }
        if (editorEdit != null) {
            editorEdit.apply();
        }
        updateWakeupInterruptionFromRUS(j, z, arrayList);
    }

    public final void updateWakeupInterruptionFromRUS(long j, boolean z, List<String> list) {
        if (j > this.versionID) {
            this.versionID = j;
            this.interruptSwitch = z;
            this.wakeupInterruptionPackages.clear();
            List<String> list2 = list;
            if (list2.isEmpty()) {
                return;
            }
            this.wakeupInterruptionPackages = new ArrayList<>(list2);
        }
    }
}
