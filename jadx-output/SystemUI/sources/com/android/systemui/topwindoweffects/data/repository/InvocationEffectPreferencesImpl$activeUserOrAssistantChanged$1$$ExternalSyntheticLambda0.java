package com.android.systemui.topwindoweffects.data.repository;

import android.app.role.RoleManager;
import android.os.UserHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((RoleManager) this.f$0).removeOnRoleHoldersChangedListenerAsUser((InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$listener$1) this.f$1, UserHandle.ALL);
                break;
            default:
                ((InvocationEffectPreferencesImpl) this.f$0).unregisterOnChangeListener((InvocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
