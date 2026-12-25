package com.android.systemui.recordissue;

import android.R;
import android.content.res.TypedArray;
import android.widget.Switch;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CustomTraceSettingsDialogDelegate$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CustomTraceSettingsDialogDelegate f$0;
    public /* synthetic */ Switch f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TypedArray typedArrayObtainStyledAttributes = this.f$1.getContext().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        return Float.valueOf(f);
    }
}
