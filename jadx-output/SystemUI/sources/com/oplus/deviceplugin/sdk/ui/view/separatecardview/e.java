package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class e extends Lambda implements Function0 {
    public final /* synthetic */ RectangleDeviceCardView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(RectangleDeviceCardView rectangleDeviceCardView) {
        super(0);
        this.a = rectangleDeviceCardView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.x.setVisibility(0);
        return Unit.INSTANCE;
    }
}
