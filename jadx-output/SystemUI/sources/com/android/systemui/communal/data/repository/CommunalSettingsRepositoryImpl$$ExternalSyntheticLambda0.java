package com.android.systemui.communal.data.repository;

import android.content.res.Resources;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CommunalSettingsRepositoryImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalSettingsRepositoryImpl f$0;

    public /* synthetic */ CommunalSettingsRepositoryImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Resources.NotFoundException {
        int integer;
        int i = this.$r8$classId;
        CommunalSettingsRepositoryImpl communalSettingsRepositoryImpl = this.f$0;
        switch (i) {
            case 0:
                integer = communalSettingsRepositoryImpl.resources.getInteger(17695119);
                break;
            default:
                integer = CommunalSettingsRepositoryImpl.$r8$lambda$gMEJsvbnvqrCR4Bnu9ZXumKmUqM(communalSettingsRepositoryImpl);
                break;
        }
        return Integer.valueOf(integer);
    }
}
