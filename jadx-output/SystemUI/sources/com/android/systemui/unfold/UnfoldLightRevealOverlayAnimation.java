package com.android.systemui.unfold;

import android.content.ContentResolver;
import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.input.InputManagerGlobal;
import android.os.Handler;
import android.os.Trace;
import android.view.DisplayInfo;
import com.android.systemui.statusbar.LinearLightRevealEffect;
import com.android.systemui.unfold.FullscreenLightRevealAnimationController;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.unfold.util.ScaleAwareTransitionProgressProvider;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.ThreadFactory;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import javax.inject.Provider;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UnfoldLightRevealOverlayAnimation implements FullscreenLightRevealAnimation {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String OVERLAY_TITLE = "unfold-animation-overlay";

    @Deprecated
    public static final String TAG = "UnfoldLightRevealOverlayAnimation";
    public ExecutorImpl bgExecutor;
    private final ContentResolver contentResolver;
    private final Context context;
    public FullscreenLightRevealAnimationController controller;
    private final DeviceStateManager deviceStateManager;
    private final FullscreenLightRevealAnimationController.Factory fullscreenLightRevealAnimationControllerFactory;
    public boolean isFolded;
    public boolean isUnfoldHandled;
    private AddOverlayReason overlayAddReason;
    private final ThreadFactory threadFactory;
    private final TransitionListener transitionListener;
    private final Handler unfoldProgressHandler;
    private final Provider unfoldTransitionBgProgressProvider;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class AddOverlayReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AddOverlayReason[] $VALUES;
        public static final AddOverlayReason FOLD;
        public static final AddOverlayReason UNFOLD;

        static {
            AddOverlayReason addOverlayReason = new AddOverlayReason("FOLD", 0);
            FOLD = addOverlayReason;
            AddOverlayReason addOverlayReason2 = new AddOverlayReason("UNFOLD", 1);
            UNFOLD = addOverlayReason2;
            AddOverlayReason[] addOverlayReasonArr = {addOverlayReason, addOverlayReason2};
            $VALUES = addOverlayReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(addOverlayReasonArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static AddOverlayReason valueOf(String str) {
            return (AddOverlayReason) Enum.valueOf(AddOverlayReason.class, str);
        }

        public static AddOverlayReason[] values() {
            return (AddOverlayReason[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FoldListener extends DeviceStateManager.FoldStateListener {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation$FoldListener$1, reason: invalid class name */
        public final class AnonymousClass1 implements Consumer {
            public /* synthetic */ UnfoldLightRevealOverlayAnimation this$0;

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue()) {
                    FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = this.this$0.controller;
                    if (fullscreenLightRevealAnimationController == null) {
                        fullscreenLightRevealAnimationController = null;
                    }
                    fullscreenLightRevealAnimationController.ensureOverlayRemoved();
                    this.this$0.isUnfoldHandled = false;
                }
                this.this$0.isFolded = bool.booleanValue();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransitionListener implements UnfoldTransitionProgressProvider.TransitionProgressListener {
        public /* synthetic */ UnfoldLightRevealOverlayAnimation this$0;

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionFinished() {
            UnfoldLightRevealOverlayAnimation unfoldLightRevealOverlayAnimation = this.this$0;
            UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0 unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0 = new UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0(1);
            unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0.f$0 = unfoldLightRevealOverlayAnimation;
            VarHandle.storeStoreFence();
            unfoldLightRevealOverlayAnimation.executeInBackground(unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionProgress(float f) {
            UnfoldLightRevealOverlayAnimation unfoldLightRevealOverlayAnimation = this.this$0;
            UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2 unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2 = new UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2();
            unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2.f$0 = unfoldLightRevealOverlayAnimation;
            unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2.f$1 = f;
            VarHandle.storeStoreFence();
            unfoldLightRevealOverlayAnimation.executeInBackground(unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionStarted() {
            UnfoldLightRevealOverlayAnimation unfoldLightRevealOverlayAnimation = this.this$0;
            FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = unfoldLightRevealOverlayAnimation.controller;
            if (fullscreenLightRevealAnimationController == null) {
                fullscreenLightRevealAnimationController = null;
            }
            if (fullscreenLightRevealAnimationController.isOverlayVisible()) {
                UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0 unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0 = new UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0(0);
                unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0.f$0 = unfoldLightRevealOverlayAnimation;
                VarHandle.storeStoreFence();
                unfoldLightRevealOverlayAnimation.executeInBackground(unfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0);
            }
            InputManagerGlobal.getInstance().cancelCurrentTouch();
        }
    }

    /* renamed from: $r8$lambda$nSfYyplv0eXcsMma3nE8KB9K-NY, reason: not valid java name */
    public static Unit m6888$r8$lambda$nSfYyplv0eXcsMma3nE8KB9KNY(UnfoldLightRevealOverlayAnimation unfoldLightRevealOverlayAnimation, Runnable runnable) {
        Trace.beginSection("UnfoldLightRevealOverlayAnimation#onScreenTurningOn");
        try {
            FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = null;
            if (unfoldLightRevealOverlayAnimation.isFolded || unfoldLightRevealOverlayAnimation.isUnfoldHandled || !ScaleAwareTransitionProgressProvider.Companion.areAnimationsEnabled(unfoldLightRevealOverlayAnimation.contentResolver)) {
                FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController2 = unfoldLightRevealOverlayAnimation.controller;
                if (fullscreenLightRevealAnimationController2 != null) {
                    fullscreenLightRevealAnimationController = fullscreenLightRevealAnimationController2;
                }
                fullscreenLightRevealAnimationController.ensureOverlayRemoved();
                runnable.run();
            } else {
                unfoldLightRevealOverlayAnimation.overlayAddReason = AddOverlayReason.UNFOLD;
                FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController3 = unfoldLightRevealOverlayAnimation.controller;
                if (fullscreenLightRevealAnimationController3 == null) {
                    fullscreenLightRevealAnimationController3 = null;
                }
                fullscreenLightRevealAnimationController3.addOverlay(unfoldLightRevealOverlayAnimation.calculateRevealAmount(null), runnable);
                unfoldLightRevealOverlayAnimation.isUnfoldHandled = true;
            }
            Trace.endSection();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public UnfoldLightRevealOverlayAnimation(Context context, ContentResolver contentResolver, Handler handler, Provider provider, DeviceStateManager deviceStateManager, ThreadFactory threadFactory, FullscreenLightRevealAnimationController.Factory factory) {
        this.context = context;
        this.contentResolver = contentResolver;
        this.unfoldProgressHandler = handler;
        this.unfoldTransitionBgProgressProvider = provider;
        this.deviceStateManager = deviceStateManager;
        this.threadFactory = threadFactory;
        this.fullscreenLightRevealAnimationControllerFactory = factory;
        TransitionListener transitionListener = new TransitionListener();
        transitionListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.transitionListener = transitionListener;
        this.isUnfoldHandled = true;
        this.overlayAddReason = AddOverlayReason.UNFOLD;
    }

    public final float calculateRevealAmount(Float f) {
        AddOverlayReason addOverlayReason = this.overlayAddReason;
        float f2 = 1.0f;
        if (f != null) {
            if (addOverlayReason == AddOverlayReason.FOLD) {
                return 1.0f;
            }
            return f.floatValue();
        }
        int iOrdinal = addOverlayReason.ordinal();
        if (iOrdinal != 0) {
            f2 = 0.0f;
            if (iOrdinal == 1) {
                return 0.0f;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
        return f2;
    }

    public final void executeInBackground(Function0 function0) {
        if (this.unfoldProgressHandler.getLooper().isCurrentThread()) {
            function0.invoke();
            return;
        }
        Handler handler = this.unfoldProgressHandler;
        UnfoldLightRevealOverlayAnimation$sam$java_lang_Runnable$0 unfoldLightRevealOverlayAnimation$sam$java_lang_Runnable$0 = new UnfoldLightRevealOverlayAnimation$sam$java_lang_Runnable$0();
        unfoldLightRevealOverlayAnimation$sam$java_lang_Runnable$0.function = function0;
        VarHandle.storeStoreFence();
        handler.post(unfoldLightRevealOverlayAnimation$sam$java_lang_Runnable$0);
    }

    @Override // com.android.systemui.unfold.FullscreenLightRevealAnimation
    public final void init() {
        final int i = 0;
        final int i2 = 1;
        FullscreenLightRevealAnimationController fullscreenLightRevealAnimationControllerCreate = this.fullscreenLightRevealAnimationControllerFactory.create(new Function1() { // from class: com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Object obj2;
                switch (i) {
                    case 0:
                        Iterator it = ((List) obj).iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                int naturalWidth = ((DisplayInfo) next).getNaturalWidth();
                                do {
                                    Object next2 = it.next();
                                    int naturalWidth2 = ((DisplayInfo) next2).getNaturalWidth();
                                    if (naturalWidth < naturalWidth2) {
                                        next = next2;
                                        naturalWidth = naturalWidth2;
                                    }
                                } while (it.hasNext());
                            }
                            obj2 = next;
                        } else {
                            obj2 = null;
                        }
                        return (DisplayInfo) obj2;
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        FullscreenLightRevealAnimationController.Companion.getClass();
                        return new LinearLightRevealEffect(iIntValue == 0 || iIntValue == 2);
                }
            }
        }, new Function1() { // from class: com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Object obj2;
                switch (i2) {
                    case 0:
                        Iterator it = ((List) obj).iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                int naturalWidth = ((DisplayInfo) next).getNaturalWidth();
                                do {
                                    Object next2 = it.next();
                                    int naturalWidth2 = ((DisplayInfo) next2).getNaturalWidth();
                                    if (naturalWidth < naturalWidth2) {
                                        next = next2;
                                        naturalWidth = naturalWidth2;
                                    }
                                } while (it.hasNext());
                            }
                            obj2 = next;
                        } else {
                            obj2 = null;
                        }
                        return (DisplayInfo) obj2;
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        FullscreenLightRevealAnimationController.Companion.getClass();
                        return new LinearLightRevealEffect(iIntValue == 0 || iIntValue == 2);
                }
            }
        }, OVERLAY_TITLE);
        this.controller = fullscreenLightRevealAnimationControllerCreate;
        if (fullscreenLightRevealAnimationControllerCreate == null) {
            fullscreenLightRevealAnimationControllerCreate = null;
        }
        fullscreenLightRevealAnimationControllerCreate.init();
        ThreadFactory threadFactory = this.threadFactory;
        Handler handler = this.unfoldProgressHandler;
        ((ThreadFactoryImpl) threadFactory).getClass();
        ExecutorImpl executorImpl = new ExecutorImpl(handler.getLooper());
        this.bgExecutor = executorImpl;
        DeviceStateManager deviceStateManager = this.deviceStateManager;
        Context context = this.context;
        FoldListener.AnonymousClass1 anonymousClass1 = new FoldListener.AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        deviceStateManager.registerCallback(executorImpl, new FoldListener(context, anonymousClass1));
        ((UnfoldTransitionProgressProvider) this.unfoldTransitionBgProgressProvider.get()).addCallback(this.transitionListener);
    }

    @Override // com.android.systemui.unfold.FullscreenLightRevealAnimation
    public void onScreenTurningOn(Runnable runnable) {
        UnfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0 unfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0 = new UnfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0();
        unfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0.f$0 = this;
        unfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        executeInBackground(unfoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0);
    }
}
