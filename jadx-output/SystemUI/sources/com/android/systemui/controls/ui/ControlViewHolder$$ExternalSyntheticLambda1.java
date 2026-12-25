package com.android.systemui.controls.ui;

import android.content.res.ColorStateList;
import android.service.controls.Control;
import com.android.systemui.controls.ui.ControlViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ControlViewHolder$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ ControlViewHolder f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ CharSequence f$2;
    public /* synthetic */ RenderInfo f$3;
    public /* synthetic */ ColorStateList f$4;
    public /* synthetic */ Control f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ControlViewHolder controlViewHolder = this.f$0;
        boolean z = this.f$1;
        CharSequence charSequence = this.f$2;
        RenderInfo renderInfo = this.f$3;
        ColorStateList colorStateList = this.f$4;
        Control control = this.f$5;
        ControlViewHolder.Companion companion = ControlViewHolder.Companion;
        controlViewHolder.updateStatusRow$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(z, charSequence, renderInfo.getIcon(), colorStateList, control);
        return Unit.INSTANCE;
    }
}
