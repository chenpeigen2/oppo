package com.android.systemui.bouncer.ui.composable;

import android.widget.EditText;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsProperties_androidKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinInputDisplayKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ PinBouncerViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        PinBouncerViewModel pinBouncerViewModel = this.f$1;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str);
        SemanticsPropertiesKt.setText(semanticsPropertyReceiver, new AnnotatedString(StringsKt__StringsJVMKt.repeat(PinBouncerKt.getPinInputBullet(), pinBouncerViewModel.getEnteredPinLength())));
        String qualifiedName = Reflection.getOrCreateKotlinClass(EditText.class).getQualifiedName();
        qualifiedName.getClass();
        SemanticsProperties_androidKt.setAccessibilityClassName(semanticsPropertyReceiver, qualifiedName);
        SemanticsPropertiesKt.setEditable(semanticsPropertyReceiver, true);
        SemanticsPropertiesKt.password(semanticsPropertyReceiver);
        return Unit.INSTANCE;
    }
}
