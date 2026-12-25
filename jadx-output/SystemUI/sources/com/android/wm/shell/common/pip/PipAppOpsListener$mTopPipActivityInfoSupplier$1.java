package com.android.wm.shell.common.pip;

import android.content.ComponentName;
import android.content.Context;
import android.util.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final /* synthetic */ class PipAppOpsListener$mTopPipActivityInfoSupplier$1 extends FunctionReferenceImpl implements Function1 {
    public PipAppOpsListener$mTopPipActivityInfoSupplier$1(Object obj) {
        super(1, obj, PipUtils.class, "getTopPipActivity", "getTopPipActivity(Landroid/content/Context;)Landroid/util/Pair;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Pair<ComponentName, Integer> invoke(Context context) {
        return PipUtils.getTopPipActivity(context);
    }
}
