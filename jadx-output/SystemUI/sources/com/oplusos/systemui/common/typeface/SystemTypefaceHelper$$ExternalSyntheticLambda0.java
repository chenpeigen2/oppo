package com.oplusos.systemui.common.typeface;

import android.graphics.Typeface;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SystemTypefaceHelper$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ SystemTypefaceHelper.FontParams f$1;

    public /* synthetic */ SystemTypefaceHelper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ((SystemTypefaceHelper) this.f$0).createVariationSettingsTypeface(Typeface.SANS_SERIF, this.f$1);
            default:
                Typeface typeface = (Typeface) this.f$0;
                SystemTypefaceHelper.FontParams fontParams = this.f$1;
                return new SystemTypefaceHelper.ComposeFontInfo(AndroidTypeface_androidKt.FontFamily(typeface), new FontWeight(fontParams.getWeight()), fontParams.getWidth());
        }
    }
}
