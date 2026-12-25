package com.android.systemui.scene.session.ui.composable;

import androidx.compose.runtime.RememberObserver;
import com.android.systemui.scene.session.shared.SessionStorage;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SessionImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Map f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Object[] f$2;
    public /* synthetic */ Object f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Map map = this.f$0;
        String str = this.f$1;
        Object[] objArr = this.f$2;
        Object obj = this.f$3;
        map.put(str, new SessionStorage.StorageEntry(objArr, obj));
        if (obj instanceof RememberObserver) {
            ((RememberObserver) obj).onRemembered();
        }
        return Unit.INSTANCE;
    }
}
