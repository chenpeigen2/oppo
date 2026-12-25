package com.android.systemui.util.settings.repository;

import android.content.pm.UserInfo;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserAwareSettingsRepository$intSetting$1$1 implements Function0 {
    public /* synthetic */ int $defaultValue;
    public /* synthetic */ String $name;
    public /* synthetic */ UserInfo $userInfo;
    public /* synthetic */ UserAwareSettingsRepository this$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Integer.valueOf(this.this$0.userSettings.getIntForUser(this.$name, this.$defaultValue, this.$userInfo.id));
    }
}
