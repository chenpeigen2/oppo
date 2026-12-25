package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class f extends Lambda implements Function1 {
    public final /* synthetic */ RectangleDeviceCardView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(RectangleDeviceCardView rectangleDeviceCardView) {
        super(1);
        this.a = rectangleDeviceCardView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.a.x.setAlpha(((Number) obj).floatValue());
        return Unit.INSTANCE;
    }
}
