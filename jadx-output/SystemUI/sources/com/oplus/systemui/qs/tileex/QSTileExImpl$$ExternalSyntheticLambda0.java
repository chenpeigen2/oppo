package com.oplus.systemui.qs.tileex;

import android.content.ComponentName;
import android.media.AudioManager;
import com.oplus.systemui.qs.tileex.QSTileExImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class QSTileExImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSTileExImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        QSTileExImpl qSTileExImpl = this.f$0;
        switch (i) {
            case 0:
                QSTileExImpl.Companion companion = QSTileExImpl.Companion;
                return qSTileExImpl.newUiFirstInteractor();
            case 1:
                QSTileExImpl.Companion companion2 = QSTileExImpl.Companion;
                return new ComponentName(qSTileExImpl.getContext(), qSTileExImpl.getContext().getPackageName());
            default:
                QSTileExImpl.Companion companion3 = QSTileExImpl.Companion;
                return (AudioManager) qSTileExImpl.getContext().getSystemService(AudioManager.class);
        }
    }
}
