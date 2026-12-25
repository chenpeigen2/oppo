package com.oplus.systemui.aod.bitmoji.triggers;

import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import com.android.internal.util.IndentingPrintWriter;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.oplus.flexibletask.settings.FlexibleSettingsObserver;
import com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GameTrigger extends DelayTrigger {
    public GameObserver mObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GameObserver extends ContentObserver {
        public boolean mIsGameModeOn;

        public GameObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            boolean z2 = Settings.Global.getInt(GameTrigger.this.mContext.getContentResolver(), FlexibleSettingsObserver.IN_GAME_STATE, 0) == 1;
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("GameMode change: ", LogUtil.TAG_AOD, GameTrigger.this.mTag, z2);
            }
            if (this.mIsGameModeOn != z2) {
                this.mIsGameModeOn = z2;
                GameTrigger.this.onTriggerChanged("gaming", z2);
            }
        }
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void dumpDetail(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        indentingPrintWriter.println("isGameModeOn=" + this.mObserver.mIsGameModeOn);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{"gaming"};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        return "gaming";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        return "game";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public int getPriority() {
        return 3;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public String getTriggerId() {
        return "gaming";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void init() {
        super.init();
        this.mContext.getContentResolver().registerContentObserver(Settings.Global.getUriFor(FlexibleSettingsObserver.IN_GAME_STATE), false, this.mObserver);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public final boolean isActiveInner() {
        return this.mObserver.mIsGameModeOn;
    }
}
