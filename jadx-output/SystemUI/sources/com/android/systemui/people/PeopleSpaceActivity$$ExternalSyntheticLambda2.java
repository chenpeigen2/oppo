package com.android.systemui.people;

import com.android.systemui.people.PeopleSpaceActivity;
import com.android.systemui.people.ui.viewmodel.PeopleViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleSpaceActivity$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ PeopleSpaceActivity f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PeopleSpaceActivity peopleSpaceActivity = this.f$0;
        PeopleViewModel.Result result = (PeopleViewModel.Result) obj;
        PeopleSpaceActivity.Companion companion = PeopleSpaceActivity.Companion;
        if (result instanceof PeopleViewModel.Result.Success) {
            peopleSpaceActivity.setResult(-1, ((PeopleViewModel.Result.Success) result).getData());
        } else {
            peopleSpaceActivity.setResult(0);
        }
        peopleSpaceActivity.finish();
        return Unit.INSTANCE;
    }
}
