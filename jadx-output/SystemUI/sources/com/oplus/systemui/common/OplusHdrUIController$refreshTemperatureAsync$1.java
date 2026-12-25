package com.oplus.systemui.common;

import android.os.Handler;
import com.oplus.systemui.common.util.TemperatureUtil;
import java.lang.invoke.VarHandle;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusHdrUIController$refreshTemperatureAsync$1 implements Runnable {
    public /* synthetic */ OplusHdrUIController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.common.OplusHdrUIController$refreshTemperatureAsync$1$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ float $temperature;
        public /* synthetic */ OplusHdrUIController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusHdrUIController oplusHdrUIController = this.this$0;
            oplusHdrUIController.notifyHdrEffectChangedCallbacks(oplusHdrUIController.isHdrEffectEnabled());
            Pair pair = this.this$0.sTemperatureCache;
            if (pair != null) {
                this.this$0.reapplyWindowByStateChange(((Number) pair.getSecond()).floatValue() < 43.0f, this.$temperature < 43.0f);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        float currentTemperature = TemperatureUtil.getCurrentTemperature(this.this$0.context);
        this.this$0.sTemperatureCache = new Pair(Long.valueOf(System.currentTimeMillis()), Float.valueOf(currentTemperature));
        Handler handler = this.this$0.mainHandler;
        OplusHdrUIController oplusHdrUIController = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = oplusHdrUIController;
        anonymousClass1.$temperature = currentTemperature;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }
}
