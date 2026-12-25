package com.oplus.systemui.common.appsettings;

import android.content.Context;
import android.os.Handler;
import com.oplus.systemui.common.appsettings.OplusAppSettingsParser;
import com.oplus.systemui.statusbar.observer.GameModeObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusGameModeAppSettingsHandler extends OplusAbstractAppSettingsHandler {
    private final Executor bgExecutor;
    private volatile OplusAppSettingsParser.LinearParseResult cachedParsed;
    public volatile int currentFlag;
    public final int defaultFlag;
    private final OplusGameModeAppSettingsHandler$gameModeObserver$1 gameModeObserver;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.systemui.common.appsettings.OplusGameModeAppSettingsHandler$gameModeObserver$1] */
    public OplusGameModeAppSettingsHandler(Context context, String str, final String str2, final String str3, Handler handler, Executor executor, int i) {
        super(context, str, str2, str3, handler, executor);
        this.bgExecutor = executor;
        this.defaultFlag = i;
        this.currentFlag = i;
        this.gameModeObserver = new GameModeObserver() { // from class: com.oplus.systemui.common.appsettings.OplusGameModeAppSettingsHandler$gameModeObserver$1
            @Override // com.oplus.systemui.statusbar.observer.GameModeObserver, com.oplusos.systemui.common.observer.AbstractObserver
            public final void onChange(boolean z) throws NumberFormatException {
                super.onChange(z);
                OplusGameModeAppSettingsHandler$gameModeObserver$1$onChange$1 oplusGameModeAppSettingsHandler$gameModeObserver$1$onChange$1 = new OplusGameModeAppSettingsHandler$gameModeObserver$1$onChange$1();
                oplusGameModeAppSettingsHandler$gameModeObserver$1$onChange$1.this$0 = this;
                VarHandle.storeStoreFence();
                LogUtil.i$default(str2, str3, null, oplusGameModeAppSettingsHandler$gameModeObserver$1$onChange$1, 4);
                OplusGameModeAppSettingsHandler oplusGameModeAppSettingsHandler = this;
                Executor executor2 = oplusGameModeAppSettingsHandler.bgExecutor;
                OplusGameModeAppSettingsHandler$gameModeObserver$1$onChange$2 oplusGameModeAppSettingsHandler$gameModeObserver$1$onChange$2 = new OplusGameModeAppSettingsHandler$gameModeObserver$1$onChange$2();
                oplusGameModeAppSettingsHandler$gameModeObserver$1$onChange$2.this$0 = oplusGameModeAppSettingsHandler;
                oplusGameModeAppSettingsHandler$gameModeObserver$1$onChange$2.this$1 = this;
                VarHandle.storeStoreFence();
                executor2.execute(oplusGameModeAppSettingsHandler$gameModeObserver$1$onChange$2);
            }
        };
    }

    public final void clearParsedCache() {
        this.cachedParsed = null;
    }

    public final OplusAppSettingsParser.LinearParseResult getCachedParsed() {
        return this.cachedParsed;
    }

    public final int getCurrentFlag() {
        return this.currentFlag;
    }

    @Override // com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler
    public void onAppSettingsValueChanged(String str) {
        this.cachedParsed = OplusAppSettingsParser.INSTANCE.parseLinearValue(str);
        syncFlagWithGameMode(this.gameModeObserver.isInGameMode);
    }

    public abstract void onFlagApplied(OplusAppSettingsParser.LinearParseResult linearParseResult);

    public abstract void onFlagReset();

    @Override // com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler
    public void onStart() {
        register(getContext(), false);
    }

    public final void setCachedParsed(OplusAppSettingsParser.LinearParseResult linearParseResult) {
        this.cachedParsed = linearParseResult;
    }

    public final void setCurrentFlag(int i) {
        this.currentFlag = i;
    }

    public final void syncFlagWithGameMode(boolean z) {
        if (z) {
            OplusAppSettingsParser.LinearParseResult linearParseResult = this.cachedParsed;
            if (linearParseResult == null) {
                return;
            }
            this.currentFlag = (int) linearParseResult.getFlag();
            onFlagApplied(linearParseResult);
            return;
        }
        int i = this.currentFlag;
        int i2 = this.defaultFlag;
        if (i != i2) {
            this.currentFlag = i2;
            onFlagReset();
        }
    }
}
