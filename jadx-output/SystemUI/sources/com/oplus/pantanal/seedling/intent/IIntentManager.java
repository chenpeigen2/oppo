package com.oplus.pantanal.seedling.intent;

import android.content.Context;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingIntent;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IIntentManager {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class DefaultImpls {
    }

    static /* synthetic */ int sendSeedling$default(IIntentManager iIntentManager, Context context, SeedlingIntent seedlingIntent, IIntentResultCallBack iIntentResultCallBack, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: sendSeedling");
            return 0;
        }
        if ((i & 4) != 0) {
            iIntentResultCallBack = null;
        }
        return iIntentManager.sendSeedling(context, seedlingIntent, iIntentResultCallBack);
    }

    void registerResultCallBack(Context context, String[] strArr);

    int sendSeedling(Context context, SeedlingIntent seedlingIntent, IIntentResultCallBack iIntentResultCallBack);

    int sendSeedlings(Context context, List<SeedlingIntent> list);

    void unRegisterResultCallBack(Context context);
}
