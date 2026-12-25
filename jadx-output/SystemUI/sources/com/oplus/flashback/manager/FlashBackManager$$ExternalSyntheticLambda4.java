package com.oplus.flashback.manager;

import android.content.res.Resources;
import com.oplus.flashback.model.data.FlashViewsImpl;
import com.oplus.flashbacksdk.FlashViewsManager;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashBackManager$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ FlashViewsImpl f$0;
    public /* synthetic */ FlashViewsManager.Companion.ViewAction f$1;

    @Override // java.lang.Runnable
    public final void run() throws JSONException, Resources.NotFoundException {
        this.f$0.applyViewAction(this.f$1);
    }
}
