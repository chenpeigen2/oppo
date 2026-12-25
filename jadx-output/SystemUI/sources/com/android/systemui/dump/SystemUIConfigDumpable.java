package com.android.systemui.dump;

import android.content.Context;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.recordissue.IssueRecordingState;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Provider;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemUIConfigDumpable implements Dumpable {
    private final Context context;
    private final Map<Class<?>, Provider> startables;

    public SystemUIConfigDumpable(DumpManager dumpManager, Context context, Map<Class<?>, Provider> map) {
        this.context = context;
        this.startables = map;
        dumpManager.registerCriticalDumpable("SystemUiServiceComponents", this);
    }

    public static void dumpServiceList(PrintWriter printWriter, String str, String[] strArr) {
        printWriter.print(str);
        printWriter.print(IssueRecordingState.TAG_TITLE_DELIMITER);
        if (strArr == null) {
            printWriter.println("N/A");
            return;
        }
        printWriter.print(strArr.length);
        printWriter.println(" services");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            printWriter.print("  ");
            printWriter.print(i);
            printWriter.print(IssueRecordingState.TAG_TITLE_DELIMITER);
            printWriter.println(strArr[i]);
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("SystemUiServiceComponents configuration:");
        printWriter.print("vendor component: ");
        printWriter.println(this.context.getResources().getString(R.string.config_systemUIVendorServiceComponent));
        Set<Class<?>> setKeySet = this.startables.keySet();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setKeySet, 10));
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((Class) it.next()).getSimpleName());
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        mutableList.add(this.context.getResources().getString(R.string.config_systemUIVendorServiceComponent));
        dumpServiceList(printWriter, "global", (String[]) mutableList.toArray(new String[0]));
        dumpServiceList(printWriter, "per-user", this.context.getResources().getStringArray(R.array.config_systemUIServiceComponentsPerUser));
    }
}
