package com.android.systemui.lowlightclock;

import android.service.dreams.DreamService;
import com.android.systemui.lowlightclock.LowLightClockDreamServiceImpl;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LowLightClockDreamService extends DreamService {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Lazy dreamServiceDelegate$delegate;
    private final Lazy impl$delegate;
    private final LowLightClockDreamServiceImpl.Factory implFactory;

    public LowLightClockDreamService(LowLightClockDreamServiceImpl.Factory factory) {
        this.implFactory = factory;
        LowLightClockDreamService$$ExternalSyntheticLambda0 lowLightClockDreamService$$ExternalSyntheticLambda0 = new LowLightClockDreamService$$ExternalSyntheticLambda0(0);
        lowLightClockDreamService$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.dreamServiceDelegate$delegate = LazyKt__LazyJVMKt.lazy(lowLightClockDreamService$$ExternalSyntheticLambda0);
        LowLightClockDreamService$$ExternalSyntheticLambda0 lowLightClockDreamService$$ExternalSyntheticLambda02 = new LowLightClockDreamService$$ExternalSyntheticLambda0(1);
        lowLightClockDreamService$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.impl$delegate = LazyKt__LazyJVMKt.lazy(lowLightClockDreamService$$ExternalSyntheticLambda02);
    }

    private final DreamServiceDelegateImpl getDreamServiceDelegate() {
        return (DreamServiceDelegateImpl) this.dreamServiceDelegate$delegate.getValue();
    }

    private final LowLightClockDreamServiceImpl getImpl() {
        return (LowLightClockDreamServiceImpl) this.impl$delegate.getValue();
    }

    @Override // android.service.dreams.DreamService, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().onAttachedToWindow();
    }

    @Override // android.service.dreams.DreamService, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().onDetachedFromWindow();
    }

    @Override // android.service.dreams.DreamService
    public final void onDreamingStarted() {
        super.onDreamingStarted();
        getImpl().onDreamingStarted();
    }

    @Override // android.service.dreams.DreamService
    public final void onDreamingStopped() {
        super.onDreamingStopped();
        getImpl().getClass();
    }

    @Override // android.service.dreams.DreamService
    public final void onWakeUp() {
        getImpl().onWakeUp();
    }
}
