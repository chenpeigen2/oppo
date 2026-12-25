package com.android.systemui.media.controls.ui.controller;

import com.android.internal.logging.InstanceId;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControlPanel f$0;

    public /* synthetic */ MediaControlPanel$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InstanceId instanceId;
        int i = this.$r8$classId;
        MediaControlPanel mediaControlPanel = this.f$0;
        switch (i) {
            case 0:
                String str = mediaControlPanel.mPackageName;
                if (str != null && (instanceId = mediaControlPanel.mInstanceId) != null) {
                    mediaControlPanel.mLogger.logSeek(mediaControlPanel.mUid, str, instanceId);
                }
                break;
            default:
                mediaControlPanel.mMediaViewController.refreshState();
                break;
        }
        return Unit.INSTANCE;
    }
}
