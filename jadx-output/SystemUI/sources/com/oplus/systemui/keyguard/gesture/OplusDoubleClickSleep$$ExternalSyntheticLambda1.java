package com.oplus.systemui.keyguard.gesture;

import com.oplus.keyguard.utils.QuickPaintUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusDoubleClickSleep$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ OplusDoubleClickSleep f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OplusDoubleClickSleep oplusDoubleClickSleep = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        int i3 = this.f$3;
        Boolean bool = (Boolean) obj;
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("DoubleClickSleep", "tryQuickPaintByStylus, isQuickPaintEnabled=" + bool + ", wallpaperType=" + i + ", capsuleTop=" + i2 + ", capsuleBottom=" + i3);
        }
        if (bool.booleanValue()) {
            QuickPaintUtil.startQuickPaint(oplusDoubleClickSleep.mContext);
        }
        return Unit.INSTANCE;
    }
}
