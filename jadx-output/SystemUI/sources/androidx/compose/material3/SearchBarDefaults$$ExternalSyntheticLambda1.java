package androidx.compose.material3;

import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarDefaults$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ SearchBarDefaults$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                String str = (String) this.f$0;
                boolean z = this.f$1;
                String str2 = (String) this.f$2;
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str);
                if (z) {
                    SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, str2);
                }
                break;
            case 1:
                String str3 = (String) this.f$0;
                boolean z2 = this.f$1;
                String str4 = (String) this.f$2;
                SemanticsPropertyReceiver semanticsPropertyReceiver2 = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver2, str3);
                if (z2) {
                    SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver2, str4);
                }
                break;
            default:
                boolean z3 = this.f$1;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$0;
                SearchBarState searchBarState = (SearchBarState) this.f$2;
                if (((FocusStateImpl) ((FocusState) obj)).isFocused() && z3) {
                    BuildersKt.launch$default(coroutineScope, null, null, new SearchBarDefaults$InputField$3$1$1(searchBarState, null), 3);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
