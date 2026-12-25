package com.android.systemui.people.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.people.ui.viewmodel.PeopleViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleScreenKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                PeopleViewModel peopleViewModel = (PeopleViewModel) this.f$0;
                Function1 function1 = this.f$1;
                Modifier modifier = this.f$2;
                int i = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).intValue();
                PeopleScreenKt.PeopleScreen(peopleViewModel, function1, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                int i3 = this.f$3;
                List list = (List) this.f$0;
                Function1 function12 = this.f$1;
                Modifier modifier2 = this.f$2;
                int i4 = this.f$4;
                ((Integer) obj2).getClass();
                PeopleScreenKt.ConversationList(i3, list, function12, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
