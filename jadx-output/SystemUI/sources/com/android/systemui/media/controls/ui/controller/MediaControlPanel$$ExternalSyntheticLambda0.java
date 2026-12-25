package com.android.systemui.media.controls.ui.controller;

import android.content.Intent;
import android.view.View;
import com.android.systemui.media.controls.shared.model.SuggestedMediaDeviceData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaControlPanel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Intent intent = MediaControlPanel.SETTINGS_INTENT;
                ((SuggestedMediaDeviceData) obj).getConnect().invoke();
                break;
            case 1:
                MediaControlPanel mediaControlPanel = (MediaControlPanel) obj;
                if (!mediaControlPanel.mFalsingManager.isFalseTap(1)) {
                    mediaControlPanel.closeGuts(false);
                    break;
                }
                break;
            default:
                MediaControlPanel mediaControlPanel2 = (MediaControlPanel) obj;
                if (!mediaControlPanel2.mFalsingManager.isFalseTap(1)) {
                    mediaControlPanel2.mLogger.logLongPressSettings(mediaControlPanel2.mUid, mediaControlPanel2.mPackageName, mediaControlPanel2.mInstanceId);
                    mediaControlPanel2.mActivityStarter.startActivity(MediaControlPanel.SETTINGS_INTENT, true);
                    break;
                }
                break;
        }
    }
}
