package com.android.systemui.domain.interactor;

import com.android.systemui.settings.UserFileManager;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SharedPreferencesInteractor {
    private final CoroutineDispatcher bgDispatcher;
    private final UserFileManager userFileManager;
    private final SelectedUserInteractor userInteractor;

    public SharedPreferencesInteractor(UserFileManager userFileManager, SelectedUserInteractor selectedUserInteractor, CoroutineDispatcher coroutineDispatcher) {
        this.userFileManager = userFileManager;
        this.userInteractor = selectedUserInteractor;
        this.bgDispatcher = coroutineDispatcher;
    }

    public final Flow sharedPreferences(String str, int i) {
        Flow selectedUser = this.userInteractor.getSelectedUser();
        SharedPreferencesInteractor$sharedPreferences$$inlined$map$1 sharedPreferencesInteractor$sharedPreferences$$inlined$map$1 = new SharedPreferencesInteractor$sharedPreferences$$inlined$map$1();
        sharedPreferencesInteractor$sharedPreferences$$inlined$map$1.$this_unsafeTransform$inlined = selectedUser;
        sharedPreferencesInteractor$sharedPreferences$$inlined$map$1.this$0 = this;
        sharedPreferencesInteractor$sharedPreferences$$inlined$map$1.$fileName$inlined = str;
        sharedPreferencesInteractor$sharedPreferences$$inlined$map$1.$mode$inlined = i;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(sharedPreferencesInteractor$sharedPreferences$$inlined$map$1, this.bgDispatcher);
    }
}
