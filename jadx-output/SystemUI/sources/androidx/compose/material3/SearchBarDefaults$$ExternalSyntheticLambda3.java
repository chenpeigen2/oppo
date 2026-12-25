package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.input.VisualTransformation;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarDefaults$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ String f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ MutableInteractionSource f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ TextFieldColors f$6;
    public /* synthetic */ boolean f$7;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ComposableLambda composableLambdaRememberComposableLambda;
        String str = this.f$0;
        boolean z = this.f$1;
        MutableInteractionSource mutableInteractionSource = this.f$2;
        Function2 function2 = this.f$3;
        Function2 function22 = this.f$4;
        Function2 function23 = this.f$5;
        TextFieldColors textFieldColors = this.f$6;
        boolean z2 = this.f$7;
        Function2 function24 = (Function2) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changedInstance(function24) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-813926844, iIntValue, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.kt:2497)");
            }
            TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE;
            VisualTransformation none = VisualTransformation.Companion.getNone();
            int i = 3;
            ComposableLambda composableLambdaRememberComposableLambda2 = null;
            if (function22 == null) {
                composer.startReplaceGroup(1691265870);
                composer.endReplaceGroup();
                composableLambdaRememberComposableLambda = null;
            } else {
                composer.startReplaceGroup(1691265871);
                SearchBarDefaults$$ExternalSyntheticLambda8 searchBarDefaults$$ExternalSyntheticLambda8 = new SearchBarDefaults$$ExternalSyntheticLambda8(i);
                searchBarDefaults$$ExternalSyntheticLambda8.f$0 = function22;
                VarHandle.storeStoreFence();
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1718822048, true, searchBarDefaults$$ExternalSyntheticLambda8, composer, 54);
                composer.endReplaceGroup();
            }
            if (function23 == null) {
                composer.startReplaceGroup(1691490155);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1691490156);
                SearchBarDefaults$$ExternalSyntheticLambda8 searchBarDefaults$$ExternalSyntheticLambda82 = new SearchBarDefaults$$ExternalSyntheticLambda8(4);
                searchBarDefaults$$ExternalSyntheticLambda82.f$0 = function23;
                VarHandle.storeStoreFence();
                composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-305306680, true, searchBarDefaults$$ExternalSyntheticLambda82, composer, 54);
                composer.endReplaceGroup();
            }
            Shape inputFieldShape = SearchBarDefaults.INSTANCE.getInputFieldShape(composer, 6);
            PaddingValues paddingValuesM1713contentPaddingWithoutLabela9UjIt4$default = TextFieldDefaults.m1713contentPaddingWithoutLabela9UjIt4$default(textFieldDefaults);
            SearchBarDefaults$$ExternalSyntheticLambda24 searchBarDefaults$$ExternalSyntheticLambda24 = new SearchBarDefaults$$ExternalSyntheticLambda24();
            searchBarDefaults$$ExternalSyntheticLambda24.f$0 = textFieldColors;
            searchBarDefaults$$ExternalSyntheticLambda24.f$1 = z;
            searchBarDefaults$$ExternalSyntheticLambda24.f$2 = z2;
            VarHandle.storeStoreFence();
            textFieldDefaults.DecorationBox(str, function24, z, true, none, mutableInteractionSource, false, null, function2, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, null, null, null, inputFieldShape, textFieldColors, paddingValuesM1713contentPaddingWithoutLabela9UjIt4$default, ComposableLambdaKt.rememberComposableLambda(-1197464330, true, searchBarDefaults$$ExternalSyntheticLambda24, composer, 54), composer, ((iIntValue << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 27648, 113246208, 14528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
