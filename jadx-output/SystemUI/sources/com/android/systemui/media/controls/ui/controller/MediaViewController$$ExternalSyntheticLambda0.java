package com.android.systemui.media.controls.ui.controller;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaViewController$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ MediaViewController f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MediaViewController mediaViewController = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        mediaViewController.currentWidth = iIntValue;
        mediaViewController.currentHeight = iIntValue2;
        mediaViewController.getSizeChangedListener().invoke();
        return Unit.INSTANCE;
    }
}
