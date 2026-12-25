package com.android.systemui.scene.session.ui.composable;

import androidx.compose.runtime.RememberObserver;
import com.android.systemui.scene.session.shared.SessionStorage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SessionImpl$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ SessionStorage.StorageEntry f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SessionStorage.StorageEntry storageEntry = this.f$0;
        Object obj = this.f$1;
        Object stored = storageEntry.getStored();
        if (stored instanceof RememberObserver) {
            ((RememberObserver) stored).onForgotten();
        }
        storageEntry.setStored(obj);
        if (obj instanceof RememberObserver) {
            ((RememberObserver) obj).onRemembered();
        }
        return Unit.INSTANCE;
    }
}
