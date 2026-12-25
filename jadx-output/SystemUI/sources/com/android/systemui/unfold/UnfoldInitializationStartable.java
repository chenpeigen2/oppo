package com.android.systemui.unfold;

import com.android.systemui.CoreStartable;
import com.android.systemui.unfold.progress.UnfoldTransitionProgressForwarder;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Optional;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UnfoldInitializationStartable implements CoreStartable {
    private final Optional<FoldStateLogger> foldStateLoggerOptional;
    private final Optional<FoldStateLoggingProvider> foldStateLoggingProviderOptional;
    private final Optional<UnfoldTransitionProgressProvider> unfoldBgTransitionProgressProviderOptional;
    private final Optional<SysUIUnfoldComponent> unfoldComponentOptional;
    private final Optional<UnfoldTransitionProgressForwarder> unfoldTransitionProgressForwarder;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.UnfoldInitializationStartable$start$1, reason: invalid class name */
    public final class AnonymousClass1 implements Consumer {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            SysUIUnfoldComponent sysUIUnfoldComponent = (SysUIUnfoldComponent) obj;
            Iterator<T> it = sysUIUnfoldComponent.getFullScreenLightRevealAnimations().iterator();
            while (it.hasNext()) {
                ((FullscreenLightRevealAnimation) it.next()).init();
            }
            sysUIUnfoldComponent.getUnfoldTransitionWallpaperController().init();
            sysUIUnfoldComponent.getUnfoldHapticsPlayer();
            sysUIUnfoldComponent.getNaturalRotationUnfoldProgressProvider().init();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.UnfoldInitializationStartable$start$2, reason: invalid class name */
    public final class AnonymousClass2 implements Consumer {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((FoldStateLoggingProviderImpl) ((FoldStateLoggingProvider) obj)).init();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.UnfoldInitializationStartable$start$3, reason: invalid class name */
    public final class AnonymousClass3 implements Consumer {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((FoldStateLogger) obj).init();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.UnfoldInitializationStartable$start$4, reason: invalid class name */
    public final class AnonymousClass4 implements Consumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass4(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    Optional optional = ((UnfoldInitializationStartable) this.this$0).unfoldTransitionProgressForwarder;
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(1);
                    anonymousClass4.this$0 = (UnfoldTransitionProgressProvider) obj;
                    VarHandle.storeStoreFence();
                    optional.ifPresent(anonymousClass4);
                    break;
                default:
                    ((UnfoldTransitionProgressProvider) this.this$0).addCallback((UnfoldTransitionProgressForwarder) obj);
                    break;
            }
        }
    }

    public UnfoldInitializationStartable(Optional<SysUIUnfoldComponent> optional, Optional<FoldStateLoggingProvider> optional2, Optional<FoldStateLogger> optional3, Optional<UnfoldTransitionProgressProvider> optional4, Optional<UnfoldTransitionProgressForwarder> optional5) {
        this.unfoldComponentOptional = optional;
        this.foldStateLoggingProviderOptional = optional2;
        this.foldStateLoggerOptional = optional3;
        this.unfoldBgTransitionProgressProviderOptional = optional4;
        this.unfoldTransitionProgressForwarder = optional5;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.unfoldComponentOptional.ifPresent(AnonymousClass1.INSTANCE);
        this.foldStateLoggingProviderOptional.ifPresent(AnonymousClass2.INSTANCE);
        this.foldStateLoggerOptional.ifPresent(AnonymousClass3.INSTANCE);
        Optional<UnfoldTransitionProgressProvider> optional = this.unfoldBgTransitionProgressProviderOptional;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(0);
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(anonymousClass4);
    }
}
