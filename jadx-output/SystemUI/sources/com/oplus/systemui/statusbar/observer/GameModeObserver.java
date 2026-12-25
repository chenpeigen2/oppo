package com.oplus.systemui.statusbar.observer;

import android.content.Context;
import android.net.Uri;
import com.oplusos.systemui.common.observer.AbstractObserver;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class GameModeObserver extends AbstractObserver {
    public static final Companion Companion = new Companion();
    private static final String IN_GAME_MODE = "debug_gamemode_value";
    private static final String TAG = "GameModeObserver";
    public boolean isInGameMode;
    private final GameModeObserver$miniGameModeObserver$1 miniGameModeObserver = new MiniGameModeObserver() { // from class: com.oplus.systemui.statusbar.observer.GameModeObserver$miniGameModeObserver$1
        @Override // com.oplus.systemui.statusbar.observer.MiniGameModeObserver, com.oplusos.systemui.common.observer.AbstractObserver
        public final void onChange(boolean z) throws NumberFormatException {
            super.onChange(z);
            GameModeObserver gameModeObserver = this.this$0;
            gameModeObserver.updateGameModeState();
            gameModeObserver.onChange(z);
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "debug_gamemode_value";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toGlobalUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onChange(boolean z) throws NumberFormatException {
        updateGameModeState();
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) throws NumberFormatException {
        super.onRegister(context);
        register(context, false);
        updateGameModeState();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void unregister(Context context) {
        unregister(context);
        super.unregister(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateGameModeState() throws java.lang.NumberFormatException {
        /*
            r9 = this;
            android.content.Context r0 = r9.getContext()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L9
            goto L45
        L9:
            com.oplusos.systemui.common.multiuser.MultiUserContentHelper$Companion r3 = com.oplusos.systemui.common.multiuser.MultiUserContentHelper.Companion
            java.lang.String r4 = "debug_gamemode_value"
            java.lang.String r0 = r3.getGlobalStringValue(r0, r4)
            kotlin.jvm.internal.Ref$IntRef r3 = new kotlin.jvm.internal.Ref$IntRef
            r3.<init>()
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            r5 = 4
            r6 = 0
            java.lang.String r7 = "GameModeObserver"
            java.lang.String r8 = "Notification"
            if (r4 != 0) goto L32
            if (r0 == 0) goto L29
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L2d
            goto L2a
        L29:
            r0 = r2
        L2a:
            r3.element = r0     // Catch: java.lang.NumberFormatException -> L2d
            goto L32
        L2d:
            com.oplus.systemui.statusbar.observer.GameModeObserver$isInDebugGameMode$1 r0 = com.oplus.systemui.statusbar.observer.GameModeObserver$isInDebugGameMode$1.INSTANCE
            com.oplusos.systemui.common.util.LogUtil.i$default(r8, r7, r6, r0, r5)
        L32:
            com.oplus.systemui.statusbar.observer.GameModeObserver$isInDebugGameMode$2 r0 = new com.oplus.systemui.statusbar.observer.GameModeObserver$isInDebugGameMode$2
            r0.<init>()
            r0.$value = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            com.oplusos.systemui.common.util.LogUtil.i$default(r8, r7, r6, r0, r5)
            int r0 = r3.element
            r0 = r0 & r1
            if (r0 == 0) goto L45
            goto L4d
        L45:
            com.oplus.systemui.statusbar.observer.GameModeObserver$miniGameModeObserver$1 r0 = r9.miniGameModeObserver
            boolean r0 = r0.isInMiniGameMode
            if (r0 == 0) goto L4c
            goto L4d
        L4c:
            r1 = r2
        L4d:
            r9.isInGameMode = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.observer.GameModeObserver.updateGameModeState():void");
    }
}
