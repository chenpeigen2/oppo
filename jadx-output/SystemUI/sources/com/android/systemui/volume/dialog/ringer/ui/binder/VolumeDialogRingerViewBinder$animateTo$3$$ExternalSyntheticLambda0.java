package com.android.systemui.volume.dialog.ringer.ui.binder;

import android.widget.ImageButton;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogRingerViewBinder$animateTo$3$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ ImageButton f$2;
    public /* synthetic */ float f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function2 function2 = this.f$0;
        float f = this.f$1;
        ImageButton imageButton = this.f$2;
        float f2 = this.f$3;
        Float f3 = (Float) obj;
        float fFloatValue = f3.floatValue();
        function2.invoke(f3, Boolean.valueOf(f > 0.0f));
        VolumeDialogRingerViewBinderKt.access$backgroundShape(imageButton).setCornerRadius((fFloatValue * f) + f2);
        imageButton.getBackground().invalidateSelf();
        return Unit.INSTANCE;
    }
}
