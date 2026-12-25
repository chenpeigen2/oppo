package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.style.ResolvedStyle;
import androidx.compose.foundation.style.Style;
import androidx.compose.foundation.style.StyleScope;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OutlinedTextFieldDefaults$$ExternalSyntheticLambda7 implements Style {
    public /* synthetic */ FiniteAnimationSpec f$0;
    public /* synthetic */ TextFieldColors f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ float f$4;

    @Override // androidx.compose.foundation.style.Style
    public final void applyStyle(StyleScope styleScope) {
        FiniteAnimationSpec finiteAnimationSpec = this.f$0;
        TextFieldColors textFieldColors = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        float f = this.f$4;
        OutlinedTextFieldDefaults$$ExternalSyntheticLambda8 outlinedTextFieldDefaults$$ExternalSyntheticLambda8 = new OutlinedTextFieldDefaults$$ExternalSyntheticLambda8();
        outlinedTextFieldDefaults$$ExternalSyntheticLambda8.f$0 = textFieldColors;
        outlinedTextFieldDefaults$$ExternalSyntheticLambda8.f$1 = z;
        outlinedTextFieldDefaults$$ExternalSyntheticLambda8.f$2 = z2;
        outlinedTextFieldDefaults$$ExternalSyntheticLambda8.f$3 = f;
        VarHandle.storeStoreFence();
        ((ResolvedStyle) styleScope).animate(finiteAnimationSpec, outlinedTextFieldDefaults$$ExternalSyntheticLambda8);
    }
}
