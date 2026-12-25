package com.android.systemui.media.controls.domain.pipeline;

import androidx.media3.session.CommandButton;
import androidx.media3.session.SessionToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Media3ActionFactory$getCustomActionBlocking$1 implements Runnable {
    public /* synthetic */ CommandButton $customAction;
    public /* synthetic */ String $packageName;
    public /* synthetic */ SessionToken $token;
    public /* synthetic */ Media3ActionFactory this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.executeAction(this.$packageName, this.$token, -1, this.$customAction);
    }
}
