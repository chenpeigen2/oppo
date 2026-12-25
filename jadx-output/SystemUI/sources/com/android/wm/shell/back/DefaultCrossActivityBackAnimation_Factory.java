package com.android.wm.shell.back;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DefaultCrossActivityBackAnimation_Factory implements Factory {
    private final Provider backgroundProvider;
    private final Provider bubbleControllerProvider;
    private final Provider contextProvider;
    private final Provider handlerProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;

    private DefaultCrossActivityBackAnimation_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.contextProvider = provider;
        this.backgroundProvider = provider2;
        this.rootTaskDisplayAreaOrganizerProvider = provider3;
        this.handlerProvider = provider4;
        this.bubbleControllerProvider = provider5;
    }

    public static DefaultCrossActivityBackAnimation_Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new DefaultCrossActivityBackAnimation_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static DefaultCrossActivityBackAnimation newInstance(Context context, BackAnimationBackground backAnimationBackground, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, Handler handler, Optional<BubbleController> optional) {
        return new DefaultCrossActivityBackAnimation(context, backAnimationBackground, rootTaskDisplayAreaOrganizer, handler, optional);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DefaultCrossActivityBackAnimation get() {
        return newInstance((Context) this.contextProvider.get(), (BackAnimationBackground) this.backgroundProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (Handler) this.handlerProvider.get(), (Optional) this.bubbleControllerProvider.get());
    }
}
