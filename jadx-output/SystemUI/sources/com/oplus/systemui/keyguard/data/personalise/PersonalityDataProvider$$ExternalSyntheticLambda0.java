package com.oplus.systemui.keyguard.data.personalise;

import com.google.gson.GsonBuilder;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PersonalityDataProvider$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PersonalityDataProvider$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GsonBuilder gsonBuilder = (GsonBuilder) obj;
        switch (this.$r8$classId) {
            case 0:
                return PersonalityDataProvider.extractWallpaperColorInfo$lambda$23(gsonBuilder);
            case 1:
                return PersonalityDataProvider.getStyleData$lambda$40$lambda$39(gsonBuilder);
            case 2:
                return PersonalityDataProvider.getStyleData$lambda$43$lambda$42(gsonBuilder);
            case 3:
                return PersonalityDataProvider.getStyleData$lambda$45$lambda$44(gsonBuilder);
            case 4:
                return PersonalityDataProvider.getStyleData$lambda$46(gsonBuilder);
            case 5:
                return PersonalityDataProvider.getStyleData$lambda$48(gsonBuilder);
            case 6:
                return PersonalityDataProvider.extractWallpaperColorInfo$lambda$25$lambda$24(gsonBuilder);
            case 7:
                return PersonalityDataProvider.extractWallpaperColorInfo$lambda$27(gsonBuilder);
            case 8:
                return PersonalityDataProvider.extractWallpaperColorInfo$lambda$29(gsonBuilder);
            case 9:
                return PersonalityDataProvider.updateStyleDataIfNeed$lambda$32$lambda$31(gsonBuilder);
            case 10:
                return PersonalityDataProvider.updateStyleDataIfNeed$lambda$33(gsonBuilder);
            case 11:
                return PersonalityDataProvider.removeDepthScenery$lambda$2(gsonBuilder);
            case 12:
                return PersonalityDataProvider.insertSelection$lambda$54$lambda$53(gsonBuilder);
            case 13:
                return PersonalityDataProvider.insertSelection$lambda$56$lambda$55(gsonBuilder);
            default:
                return PersonalityDataProvider.getStyleData$lambda$35$lambda$34(gsonBuilder);
        }
    }
}
