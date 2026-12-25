package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.style.ResolvedStyle;
import androidx.compose.foundation.style.Style;
import androidx.compose.foundation.style.StyleScope;
import androidx.compose.foundation.style.StyleStateKt;
import androidx.compose.ui.graphics.Shape;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OutlinedTextFieldDefaults$$ExternalSyntheticLambda0 implements Style {
    public /* synthetic */ Shape f$0;
    public /* synthetic */ TextFieldColors f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ FiniteAnimationSpec f$5;
    public /* synthetic */ float f$6;

    @Override // androidx.compose.foundation.style.Style
    public final void applyStyle(StyleScope styleScope) {
        Shape shape = this.f$0;
        TextFieldColors textFieldColors = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        float f = this.f$4;
        FiniteAnimationSpec finiteAnimationSpec = this.f$5;
        float f2 = this.f$6;
        ResolvedStyle resolvedStyle = (ResolvedStyle) styleScope;
        resolvedStyle.shape(shape);
        resolvedStyle.m640background8_81llA(textFieldColors.m1665containerColorXeAY9LY(z, z2, false));
        resolvedStyle.m642bordercXLIe8U(f, textFieldColors.m1710indicatorColorXeAY9LY(z, z2, false));
        OutlinedTextFieldDefaults$$ExternalSyntheticLambda7 outlinedTextFieldDefaults$$ExternalSyntheticLambda7 = new OutlinedTextFieldDefaults$$ExternalSyntheticLambda7();
        outlinedTextFieldDefaults$$ExternalSyntheticLambda7.f$0 = finiteAnimationSpec;
        outlinedTextFieldDefaults$$ExternalSyntheticLambda7.f$1 = textFieldColors;
        outlinedTextFieldDefaults$$ExternalSyntheticLambda7.f$2 = z;
        outlinedTextFieldDefaults$$ExternalSyntheticLambda7.f$3 = z2;
        outlinedTextFieldDefaults$$ExternalSyntheticLambda7.f$4 = f2;
        VarHandle.storeStoreFence();
        StyleStateKt.focused(resolvedStyle, outlinedTextFieldDefaults$$ExternalSyntheticLambda7);
    }
}
