package com.android.systemui.qs.panels.domain.startable;

import com.android.systemui.CoreStartable;
import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSLargeSpecsCommand implements CoreStartable {
    private final CommandRegistry commandRegistry;
    private final IconTilesInteractor iconTilesInteractor;

    public static RestoreLargeTilesCommand $r8$lambda$2ByxzP4_gzAU4HTNiCiDfpGX1GI(QSLargeSpecsCommand qSLargeSpecsCommand) {
        return new RestoreLargeTilesCommand(qSLargeSpecsCommand.iconTilesInteractor);
    }

    public static SetLargeTilesCommand $r8$lambda$FVDTsaTOUR8lkEoJAeDtZ7c0A9U(QSLargeSpecsCommand qSLargeSpecsCommand) {
        return new SetLargeTilesCommand(qSLargeSpecsCommand.iconTilesInteractor);
    }

    public QSLargeSpecsCommand(CommandRegistry commandRegistry, IconTilesInteractor iconTilesInteractor) {
        this.commandRegistry = commandRegistry;
        this.iconTilesInteractor = iconTilesInteractor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CommandRegistry commandRegistry = this.commandRegistry;
        QSLargeSpecsCommand$$ExternalSyntheticLambda0 qSLargeSpecsCommand$$ExternalSyntheticLambda0 = new QSLargeSpecsCommand$$ExternalSyntheticLambda0(0);
        qSLargeSpecsCommand$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand(SetLargeTilesCommand.COMMAND, qSLargeSpecsCommand$$ExternalSyntheticLambda0);
        CommandRegistry commandRegistry2 = this.commandRegistry;
        QSLargeSpecsCommand$$ExternalSyntheticLambda0 qSLargeSpecsCommand$$ExternalSyntheticLambda02 = new QSLargeSpecsCommand$$ExternalSyntheticLambda0(1);
        qSLargeSpecsCommand$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry2.registerCommand(RestoreLargeTilesCommand.COMMAND, qSLargeSpecsCommand$$ExternalSyntheticLambda02);
    }
}
