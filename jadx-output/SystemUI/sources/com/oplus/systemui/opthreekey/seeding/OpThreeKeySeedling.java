package com.oplus.systemui.opthreekey.seeding;

import android.content.Context;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.seeding.StartSeedlingService;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OpThreeKeySeedling {
    public static final Companion Companion = new Companion();
    private static final String KEY_RING_MODE_TYPE = "ringModeType";
    private static final String RING_MODE_EVENT = "ringModeEvent";
    private static final String TAG = "OpThreeKeySeedling";
    private final StartSeedlingService startSeedlingService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OpThreeKeySeedling(StartSeedlingService startSeedlingService) {
        this.startSeedlingService = startSeedlingService;
    }

    public final void updateThreeKeySeeding(Context context, int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "updateThreeKeySeeding threeKeyState: ", "OpThreeKeySeedling-->", "SystemUi--Volume");
        }
        this.startSeedlingService.updateData(context, RING_MODE_EVENT, CommunalWidgetHost$$ExternalSyntheticOutline0.m(i, KEY_RING_MODE_TYPE));
    }
}
