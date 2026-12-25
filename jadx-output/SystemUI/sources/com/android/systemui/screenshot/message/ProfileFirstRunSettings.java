package com.android.systemui.screenshot.message;

import com.android.systemui.screenshot.message.ProfileMessageController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ProfileFirstRunSettings {
    boolean messageAlreadyDismissed(ProfileMessageController.FirstRunProfile firstRunProfile);

    void onMessageDismissed(ProfileMessageController.FirstRunProfile firstRunProfile);
}
