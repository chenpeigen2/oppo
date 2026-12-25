package androidx.compose.material3;

import androidx.compose.foundation.style.ResolvedStyle;
import androidx.compose.foundation.style.Style;
import androidx.compose.foundation.style.StyleScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OutlinedTextFieldDefaults$$ExternalSyntheticLambda8 implements Style {
    public /* synthetic */ TextFieldColors f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ float f$3;

    @Override // androidx.compose.foundation.style.Style
    public final void applyStyle(StyleScope styleScope) {
        TextFieldColors textFieldColors = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        float f = this.f$3;
        ResolvedStyle resolvedStyle = (ResolvedStyle) styleScope;
        resolvedStyle.m640background8_81llA(textFieldColors.m1665containerColorXeAY9LY(z, z2, true));
        resolvedStyle.m642bordercXLIe8U(f, textFieldColors.m1710indicatorColorXeAY9LY(z, z2, true));
    }
}
