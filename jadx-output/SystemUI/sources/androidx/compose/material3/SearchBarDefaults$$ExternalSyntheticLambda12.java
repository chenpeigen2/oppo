package androidx.compose.material3;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarDefaults$$ExternalSyntheticLambda12 implements Function2 {
    public /* synthetic */ SearchBarDefaults f$0;
    public /* synthetic */ TextFieldState f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ Function2 f$11;
    public /* synthetic */ Function2 f$12;
    public /* synthetic */ InputTransformation f$13;
    public /* synthetic */ ScrollState f$15;
    public /* synthetic */ Shape f$16;
    public /* synthetic */ TextFieldColors f$17;
    public /* synthetic */ MutableInteractionSource f$18;
    public /* synthetic */ KeyboardOptions f$19;
    public /* synthetic */ SearchBarState f$2;
    public /* synthetic */ TextFieldLineLimits f$20;
    public /* synthetic */ int f$21;
    public /* synthetic */ int f$22;
    public /* synthetic */ int f$23;
    public /* synthetic */ int f$24;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ TextStyle f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function2 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SearchBarDefaults searchBarDefaults = this.f$0;
        TextFieldState textFieldState = this.f$1;
        SearchBarState searchBarState = this.f$2;
        Function1 function1 = this.f$3;
        Modifier modifier = this.f$4;
        boolean z = this.f$5;
        boolean z2 = this.f$6;
        TextStyle textStyle = this.f$7;
        Function2 function2 = this.f$8;
        Function2 function22 = this.f$9;
        Function2 function23 = this.f$10;
        Function2 function24 = this.f$11;
        Function2 function25 = this.f$12;
        InputTransformation inputTransformation = this.f$13;
        ScrollState scrollState = this.f$15;
        Shape shape = this.f$16;
        TextFieldColors textFieldColors = this.f$17;
        MutableInteractionSource mutableInteractionSource = this.f$18;
        KeyboardOptions keyboardOptions = this.f$19;
        TextFieldLineLimits textFieldLineLimits = this.f$20;
        int i = this.f$21;
        int i2 = this.f$22;
        int i3 = this.f$23;
        int i4 = this.f$24;
        ((Integer) obj2).getClass();
        searchBarDefaults.InputField(textFieldState, searchBarState, function1, modifier, z, z2, textStyle, function2, function22, function23, function24, function25, inputTransformation, null, scrollState, shape, textFieldColors, mutableInteractionSource, keyboardOptions, textFieldLineLimits, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }
}
