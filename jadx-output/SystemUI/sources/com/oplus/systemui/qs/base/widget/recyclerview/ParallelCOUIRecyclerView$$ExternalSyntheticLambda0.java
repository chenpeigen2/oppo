package com.oplus.systemui.qs.base.widget.recyclerview;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.qs.base.widget.recyclerview.ParallelCOUIRecyclerView;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ParallelCOUIRecyclerView$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchMethodException, SecurityException {
        ParallelCOUIRecyclerView.Companion companion = ParallelCOUIRecyclerView.Companion;
        Method declaredMethod = View.class.getDeclaredMethod("draw", Canvas.class, ViewGroup.class, Long.TYPE);
        if (declaredMethod == null) {
            return null;
        }
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
