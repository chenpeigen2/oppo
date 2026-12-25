package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.PlaybackState;
import com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LegacyMediaDataManagerImpl f$0;

    public /* synthetic */ LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.f$0;
        String str = (String) obj;
        switch (i) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                LegacyMediaDataManagerImpl.Companion companion = LegacyMediaDataManagerImpl.Companion;
                legacyMediaDataManagerImpl.mo6089setInactive(str, zBooleanValue, false);
                return Unit.INSTANCE;
            default:
                return LegacyMediaDataManagerImpl.m6088$r8$lambda$z6deMITCGo2B6O4kalKetiyC8(legacyMediaDataManagerImpl, str, (PlaybackState) obj2);
        }
    }
}
