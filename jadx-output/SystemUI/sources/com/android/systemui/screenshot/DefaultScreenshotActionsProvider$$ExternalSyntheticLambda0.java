package com.android.systemui.screenshot;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultScreenshotActionsProvider f$0;

    public /* synthetic */ DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DefaultScreenshotActionsProvider defaultScreenshotActionsProvider = this.f$0;
        switch (i) {
            case 0:
                defaultScreenshotActionsProvider.onDeferrableActionTapped(new DefaultScreenshotActionsProvider$onScrollChipReady$1$1(defaultScreenshotActionsProvider, null));
                return Unit.INSTANCE;
            case 1:
                return DefaultScreenshotActionsProvider.$r8$lambda$Vls9pviTZKXzhH95T4SibC5VakQ(defaultScreenshotActionsProvider);
            case 2:
                return DefaultScreenshotActionsProvider.m6634$r8$lambda$SBpPgE4hSrPEsfwZ9m40LmAcmc(defaultScreenshotActionsProvider);
            case 3:
                return DefaultScreenshotActionsProvider.$r8$lambda$jF_h0r36a4xcbGRE3216Y7TGeTU(defaultScreenshotActionsProvider);
            case 4:
                return DefaultScreenshotActionsProvider.m6633$r8$lambda$rx4zbmA9WKxAuVUGlhkR9Wgk(defaultScreenshotActionsProvider);
            default:
                return DefaultScreenshotActionsProvider.$r8$lambda$Llj0_oK7rl2toPmFqNEHecGG07g(defaultScreenshotActionsProvider);
        }
    }
}
