package com.android.systemui.util.settings.repository;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SettingsForUserRepository$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ SettingsForUserRepository f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(this.f$0.userSettings.getBoolForUser(this.f$1, this.f$2, this.f$3));
    }
}
