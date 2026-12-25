package com.android.systemui.volume.dialog.ui.viewmodel;

import android.view.View;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogViewModel$addTouchableBounds$2$1 implements Function1 {
    public /* synthetic */ View[] $views;
    public /* synthetic */ VolumeDialogViewModel this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.this$0.touchableBoundsViews.removeAll(ArraysKt___ArraysKt.toSet(this.$views));
        return Unit.INSTANCE;
    }
}
