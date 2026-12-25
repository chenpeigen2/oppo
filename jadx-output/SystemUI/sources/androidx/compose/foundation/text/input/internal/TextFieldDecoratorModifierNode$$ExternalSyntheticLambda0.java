package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.autofill.FillableData;
import androidx.compose.ui.text.AnnotatedString;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldDecoratorModifierNode$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ TextFieldDecoratorModifierNode f$1;

    public /* synthetic */ TextFieldDecoratorModifierNode$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zM860$r8$lambda$wW_DchS7zQXPSG8I2BVSWm4c8;
        switch (this.$r8$classId) {
            case 0:
                zM860$r8$lambda$wW_DchS7zQXPSG8I2BVSWm4c8 = TextFieldDecoratorModifierNode.m860$r8$lambda$wW_DchS7zQXPSG8I2BVSWm4c8(this.f$0, this.f$1, (FillableData) obj);
                break;
            case 1:
                zM860$r8$lambda$wW_DchS7zQXPSG8I2BVSWm4c8 = TextFieldDecoratorModifierNode.m858$r8$lambda$_iOV_EmyCJxfhcW_hw_T55XuBE(this.f$0, this.f$1, (AnnotatedString) obj);
                break;
            default:
                zM860$r8$lambda$wW_DchS7zQXPSG8I2BVSWm4c8 = TextFieldDecoratorModifierNode.m856$r8$lambda$9a8WLu234ZWihEh72DCu45uhcs(this.f$0, this.f$1, (AnnotatedString) obj);
                break;
        }
        return Boolean.valueOf(zM860$r8$lambda$wW_DchS7zQXPSG8I2BVSWm4c8);
    }
}
