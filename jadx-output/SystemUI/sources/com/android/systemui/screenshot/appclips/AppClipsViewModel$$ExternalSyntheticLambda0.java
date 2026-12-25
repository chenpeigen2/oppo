package com.android.systemui.screenshot.appclips;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AppClipsViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return "Backlinks triggered";
            case 1:
                return "getBacklinksDataFromAssistContent: app has provided a uri";
            case 2:
                return "getBacklinksDataFromAssistContent: using app provided uri";
            case 3:
                return "getBacklinksDataFromAssistContent: app has provided an intent";
            case 4:
                return "getBacklinksDataFromAssistContent: using app provided intent";
            case 5:
                return "getBacklinksDataFromAssistContent: using fallback";
            case 6:
                return "getInfoThatResolvesIntent: could not resolve backlink intent";
            case 7:
                return "getInfoThatResolvesIntent: could not find activity info for backlink intent";
            default:
                return "getInfoThatResolvesIntent: ignoring resolved backlink app as it cannot start through launcher";
        }
    }
}
