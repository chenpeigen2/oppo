package com.android.systemui.screenshot;

import android.os.IBinder;
import com.android.systemui.screenshot.ICrossProfileService;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActionIntentExecutor$getCrossProfileConnector$1 implements Function {
    public static final ActionIntentExecutor$getCrossProfileConnector$1 INSTANCE = new ActionIntentExecutor$getCrossProfileConnector$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ICrossProfileService.Stub.asInterface((IBinder) obj);
    }
}
