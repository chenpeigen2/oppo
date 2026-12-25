package com.android.systemui.keyguard.dagger;

import android.app.Presentation;
import android.view.Display;
import com.android.keyguard.ConnectedDisplayConstraintLayoutKeyguardPresentation;
import com.android.keyguard.ConnectedDisplayKeyguardPresentationFactory;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardConnectedDisplaysModule {
    public static final KeyguardConnectedDisplaysModule INSTANCE = new KeyguardConnectedDisplaysModule();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.dagger.KeyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1, reason: invalid class name */
    public final class AnonymousClass1 implements ConnectedDisplayKeyguardPresentationFactory {
        public /* synthetic */ ConnectedDisplayConstraintLayoutKeyguardPresentation.Factory $connectedDisplayConstraintLayoutKeyguardPresentationFactory;

        @Override // com.android.keyguard.ConnectedDisplayKeyguardPresentationFactory
        public final Presentation create(Display display) {
            return this.$connectedDisplayConstraintLayoutKeyguardPresentationFactory.create(display);
        }
    }

    public final ConnectedDisplayKeyguardPresentationFactory provideConnectedDisplaysPresentation(ConnectedDisplayConstraintLayoutKeyguardPresentation.Factory factory) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$connectedDisplayConstraintLayoutKeyguardPresentationFactory = factory;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
