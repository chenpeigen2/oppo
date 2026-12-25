package com.android.settingslib.media.session;

import android.media.session.MediaSessionManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaSessionManager f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.removeOnActiveSessionsChangedListener((MediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0) this.f$1);
                break;
            default:
                this.f$0.unregisterRemoteSessionCallback((MediaSessionManagerExtKt$defaultRemoteSessionChanged$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
