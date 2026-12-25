package com.oplus.systemui.plugins.qs.dagger;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.customize.SeparateQsTileListLogBuffer;
import com.oplus.systemui.plugins.qs.customize.viewmodel.SepQSHostAdapter;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileConfigRepoSwitcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SeparateQSModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final LogBuffer providePanelAnimationLogBuffer(OplusSeparateQSPlugin.IStub iStub) {
            return iStub.createLogBuffer("SeparateQSLog", 1000);
        }

        public final SepQSHostAdapter provideSepQSTileHost(OplusSeparateQSPlugin.IStub iStub, TileConfigRepoSwitcher tileConfigRepoSwitcher, CoroutineScope coroutineScope, SeparateQsTileListLogBuffer separateQsTileListLogBuffer) {
            return new SepQSHostAdapter(iStub.bindQSHost(), tileConfigRepoSwitcher, coroutineScope, separateQsTileListLogBuffer);
        }

        public final LogBuffer provideSeparateQSTileListLogBuffer(OplusSeparateQSPlugin.IStub iStub) {
            return iStub.createLogBuffer("SeparateQSTileListLog", 1000);
        }
    }
}
