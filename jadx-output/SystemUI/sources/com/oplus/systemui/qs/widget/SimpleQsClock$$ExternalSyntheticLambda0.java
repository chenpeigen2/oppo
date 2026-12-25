package com.oplus.systemui.qs.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.oplus.systemui.qs.widget.SimpleQsClock;
import com.oplus.systemui.statusbar.util.StatusbarDetector;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SimpleQsClock$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ SimpleQsClock f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        SimpleQsClock simpleQsClock = this.f$1;
        SimpleQsClock.Companion companion = SimpleQsClock.Companion;
        SimpleQsClock$longPressDetector$2$1 simpleQsClock$longPressDetector$2$1 = new SimpleQsClock$longPressDetector$2$1();
        simpleQsClock$longPressDetector$2$1.this$0 = simpleQsClock;
        VarHandle.storeStoreFence();
        return new StatusbarDetector(context, simpleQsClock$longPressDetector$2$1, new Handler(Looper.getMainLooper()));
    }
}
