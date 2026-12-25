package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.text.AnnotatedString;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextStringSimpleNode$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ TextStringSimpleNode$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(TextStringSimpleNode.$r8$lambda$tc6s5g_tcHUQ9VnmVaCUhlAqDdo((TextStringSimpleNode) obj2, (List) obj));
            case 1:
                TextStringSimpleNode.m954$r8$lambda$tBv9C3abrInt782H2RghIuKRV8((TextStringSimpleNode) obj2, (AnnotatedString) obj);
                return Boolean.TRUE;
            case 2:
                return Boolean.valueOf(TextStringSimpleNode.$r8$lambda$G7A2WsqaqwhxGSoXSfcPvDQYCYo((TextStringSimpleNode) obj2, ((Boolean) obj).booleanValue()));
            default:
                ((Placeable.PlacementScope) obj).place((Placeable) obj2, 0, 0, 0.0f);
                return Unit.INSTANCE;
        }
    }
}
