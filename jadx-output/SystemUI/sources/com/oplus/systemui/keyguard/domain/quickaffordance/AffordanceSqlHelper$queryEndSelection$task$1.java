package com.oplus.systemui.keyguard.domain.quickaffordance;

import android.util.Log;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AffordanceSqlHelper$queryEndSelection$task$1 implements Callable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AffordanceSqlHelper this$0;

    public /* synthetic */ AffordanceSqlHelper$queryEndSelection$task$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str = null;
        switch (this.$r8$classId) {
            case 0:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "AffordanceSqlHelper-->queryEndSelection: start");
                }
                Iterator<T> it = this.this$0.getInteractor().getCurrentSelections().entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str2 = (String) entry.getKey();
                    List<String> list = (List) entry.getValue();
                    if (Intrinsics.areEqual(str2, "bottom_end")) {
                        for (String str3 : list) {
                            if (str3 != null && str3.length() != 0) {
                                str = str3;
                            }
                        }
                    }
                }
                KgdLogUtil.i(AffordanceSqlHelper.TAG, "queryEndSelection: finish result: " + ((Object) str));
                break;
            default:
                KgdLogUtil.i(AffordanceSqlHelper.TAG, "queryStartSelection: start");
                Iterator<T> it2 = this.this$0.getInteractor().getCurrentSelections().entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    String str4 = (String) entry2.getKey();
                    List<String> list2 = (List) entry2.getValue();
                    if (Intrinsics.areEqual(str4, "bottom_start")) {
                        for (String str5 : list2) {
                            if (str5 != null && str5.length() != 0) {
                                str = str5;
                            }
                        }
                    }
                }
                KgdLogUtil.i(AffordanceSqlHelper.TAG, "queryStartSelection: finish result: " + ((Object) str));
                break;
        }
        return str;
    }
}
