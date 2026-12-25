package com.oplus.systemui.aod.bitmoji.triggers;

import android.media.AudioAttributes;
import com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MusicTrigger extends AudioTrigger {
    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger
    public final boolean checkAudioAttributes(AudioAttributes audioAttributes) {
        return audioAttributes.getContentType() == 2 && audioAttributes.getUsage() == 1;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{"tunes"};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        return "tunes";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        return "music";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public String getTriggerId() {
        return "music";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger
    public final String tagStartCountToCheckPlay() {
        return "Bitmoji#MusicTrigger";
    }
}
