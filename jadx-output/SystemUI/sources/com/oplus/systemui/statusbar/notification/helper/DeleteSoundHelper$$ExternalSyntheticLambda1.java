package com.oplus.systemui.statusbar.notification.helper;

import android.media.SoundPool;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutorService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class DeleteSoundHelper$$ExternalSyntheticLambda1 implements SoundPool.OnLoadCompleteListener {
    public /* synthetic */ DeleteSoundHelper f$0;

    @Override // android.media.SoundPool.OnLoadCompleteListener
    public final void onLoadComplete(SoundPool soundPool, int i, int i2) {
        DeleteSoundHelper deleteSoundHelper = this.f$0;
        ExecutorService executorService = deleteSoundHelper.mSoundEexecutor;
        DeleteSoundHelper$$ExternalSyntheticLambda2 deleteSoundHelper$$ExternalSyntheticLambda2 = new DeleteSoundHelper$$ExternalSyntheticLambda2(2);
        deleteSoundHelper$$ExternalSyntheticLambda2.f$0 = deleteSoundHelper;
        VarHandle.storeStoreFence();
        executorService.execute(deleteSoundHelper$$ExternalSyntheticLambda2);
    }
}
