package com.oplus.systemui.statusbar.observer;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GameSpaceObserver extends ContentObserver {
    public static final Companion Companion = new Companion();
    private static final String GAME_SPACE_DISTURB_MODE = "disturb_for_game_space_mode_flag";
    private static final String TAG = "GameSpaceObserver";
    private final Context context;
    public boolean isInGameSpaceDisturb;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public GameSpaceObserver(Context context, Handler handler) {
        super(handler);
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean inGameSpaceDisturb() {
        return (Settings.Global.getInt(this.context.getContentResolver(), GAME_SPACE_DISTURB_MODE, 0) & 1) != 0;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        this.isInGameSpaceDisturb = inGameSpaceDisturb();
    }

    public final void setInGameSpaceDisturb(boolean z) {
        this.isInGameSpaceDisturb = z;
    }
}
