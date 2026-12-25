package com.android.systemui.brightness.data.model;

import com.android.systemui.log.table.TableLogBuffer;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LinearBrightnessExtKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TableLogBuffer f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ LinearBrightness f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TableLogBuffer tableLogBuffer = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        LinearBrightness linearBrightness = this.f$3;
        tableLogBuffer.logChange(str, str2, linearBrightness != null ? LinearBrightness.m5525getLoggableStringimpl(linearBrightness.floatValue) : null, true);
        return linearBrightness;
    }
}
