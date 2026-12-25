package com.android.systemui.wallpapers;

import android.app.Presentation;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.WindowManager;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.keyguard.OplusDisplayPresentationManagerEx;
import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor;
import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractorImpl;
import com.android.systemui.wallpapers.ui.presentation.WallpaperPresentationFactory;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WallpaperPresentationManager implements SystemUIDisplaySubcomponent.LifecycleListener {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "WallpaperPresentation";
    private final CoroutineScope appCoroutineScope;
    private final Display display;
    private final CoroutineScope displayCoroutineScope;
    private final WallpaperPresentationManager$displayListener$1 displayListener;
    public int lastPresentationDensity;
    public int lastPresentationHeight;
    public int lastPresentationWidth;
    private final CoroutineDispatcher mainDispatcher;
    private final OplusDisplayPresentationManagerEx oplusPrestentationManagerEx;
    private Presentation presentation;
    private final Map<DisplayWallpaperPresentationInteractor.WallpaperPresentationType, WallpaperPresentationFactory> presentationFactories;
    private final DisplayWallpaperPresentationInteractor presentationInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final boolean getDEBUG() {
            return Log.isLoggable(DisplayWallpaperPresentationInteractorImpl.TAG, 3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wallpapers.WallpaperPresentationManager$start$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.wallpapers.WallpaperPresentationManager$start$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function3 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ WallpaperPresentationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(WallpaperPresentationManager wallpaperPresentationManager, Continuation continuation) {
                super(3, continuation);
                this.this$0 = wallpaperPresentationManager;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, (Continuation) obj3);
                anonymousClass1.L$0 = (FlowCollector) obj;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                WallpaperPresentationManager.Companion.getDEBUG();
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.wallpapers.WallpaperPresentationManager$start$2$2, reason: invalid class name and collision with other inner class name */
        public final class C06242 implements FlowCollector {
            public /* synthetic */ WallpaperPresentationManager this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                WallpaperPresentationManager wallpaperPresentationManager = this.this$0;
                WallpaperPresentationFactory wallpaperPresentationFactory = (WallpaperPresentationFactory) wallpaperPresentationManager.presentationFactories.get((DisplayWallpaperPresentationInteractor.WallpaperPresentationType) obj);
                if (wallpaperPresentationFactory != null) {
                    WallpaperPresentationManager.access$showPresentation(wallpaperPresentationManager, wallpaperPresentationFactory);
                } else {
                    WallpaperPresentationManager.Companion.getDEBUG();
                    wallpaperPresentationManager.hidePresentation();
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = WallpaperPresentationManager.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.onCompletion(WallpaperPresentationManager.this.presentationInteractor.getPresentationFactoryFlow(), new AnonymousClass1(WallpaperPresentationManager.this, null)));
                WallpaperPresentationManager wallpaperPresentationManager = WallpaperPresentationManager.this;
                C06242 c06242 = new C06242();
                c06242.this$0 = wallpaperPresentationManager;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (flowDistinctUntilChanged.collect(c06242, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wallpapers.WallpaperPresentationManager$stop$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17762 extends SuspendLambda implements Function2 {
        int label;

        public C17762(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WallpaperPresentationManager.this.new C17762(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17762) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            WallpaperPresentationManager wallpaperPresentationManager = WallpaperPresentationManager.this;
            String str = WallpaperPresentationManager.TAG;
            wallpaperPresentationManager.hidePresentation();
            return Unit.INSTANCE;
        }
    }

    public static String $r8$lambda$dQfJOG0_CQzIPMcc_HosAN3Sp98(Presentation presentation, WallpaperPresentationManager wallpaperPresentationManager) {
        return "Show presentation " + presentation + " for display " + wallpaperPresentationManager.display.getDisplayId();
    }

    /* renamed from: $r8$lambda$r3e8hMcOoZBNVEmoGzGH4D-Z7Uk, reason: not valid java name */
    public static String m6966$r8$lambda$r3e8hMcOoZBNVEmoGzGH4DZ7Uk(Presentation presentation, WallpaperPresentationManager wallpaperPresentationManager) {
        return "Hide presentation " + presentation + " for display " + wallpaperPresentationManager.display.getDisplayId();
    }

    public WallpaperPresentationManager(Display display, CoroutineScope coroutineScope, DisplayWallpaperPresentationInteractor displayWallpaperPresentationInteractor, OplusDisplayPresentationManagerEx oplusDisplayPresentationManagerEx, Map<DisplayWallpaperPresentationInteractor.WallpaperPresentationType, WallpaperPresentationFactory> map, CoroutineScope coroutineScope2, CoroutineDispatcher coroutineDispatcher) {
        this.display = display;
        this.displayCoroutineScope = coroutineScope;
        this.presentationInteractor = displayWallpaperPresentationInteractor;
        this.oplusPrestentationManagerEx = oplusDisplayPresentationManagerEx;
        this.presentationFactories = map;
        this.appCoroutineScope = coroutineScope2;
        this.mainDispatcher = coroutineDispatcher;
        WallpaperPresentationManager$displayListener$1 wallpaperPresentationManager$displayListener$1 = new WallpaperPresentationManager$displayListener$1();
        wallpaperPresentationManager$displayListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayListener = wallpaperPresentationManager$displayListener$1;
    }

    public static final void access$recreatePcCastPresentationIfMetricsChanged(WallpaperPresentationManager wallpaperPresentationManager) {
        int displayId = wallpaperPresentationManager.display.getDisplayId();
        if (wallpaperPresentationManager.presentation == null) {
            OplusLockIconView$$ExternalSyntheticOutline0.m(displayId, "recreatePcCastPresentationIfMetricsChanged: skip, presentation is null, displayId=", DisplayWallpaperPresentationInteractorImpl.TAG);
            return;
        }
        if (!wallpaperPresentationManager.oplusPrestentationManagerEx.isOplusPcDisplayCast(Integer.valueOf(displayId))) {
            OplusLockIconView$$ExternalSyntheticOutline0.m(displayId, "recreatePcCastPresentationIfMetricsChanged: skip, not pc cast, displayId=", DisplayWallpaperPresentationInteractorImpl.TAG);
            return;
        }
        DisplayInfo displayInfo = new DisplayInfo();
        if (!wallpaperPresentationManager.display.getDisplayInfo(displayInfo)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m(displayId, "recreatePcCastPresentationIfMetricsChanged: skip, getDisplayInfo failed, displayId=", DisplayWallpaperPresentationInteractorImpl.TAG);
            return;
        }
        int naturalWidth = displayInfo.getNaturalWidth();
        int naturalHeight = displayInfo.getNaturalHeight();
        int i = displayInfo.logicalDensityDpi;
        boolean z = true;
        if (naturalWidth <= 1 || naturalHeight <= 1 || i <= 0) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("recreatePcCastPresentationIfMetricsChanged: skip, invalid metrics ", naturalWidth, naturalHeight, SurfaceAnimValueHolder.PROPERTY_X, "@");
            sbM.append(i);
            sbM.append(", displayId=");
            sbM.append(displayId);
            KgdLogUtil.i(DisplayWallpaperPresentationInteractorImpl.TAG, sbM.toString());
            return;
        }
        int i2 = wallpaperPresentationManager.lastPresentationWidth;
        if (naturalWidth == i2 && naturalHeight == wallpaperPresentationManager.lastPresentationHeight && i == wallpaperPresentationManager.lastPresentationDensity) {
            z = false;
        }
        int i3 = wallpaperPresentationManager.lastPresentationHeight;
        int i4 = wallpaperPresentationManager.lastPresentationDensity;
        StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("recreatePcCastPresentationIfMetricsChanged: displayId=", displayId, ", changed=", ", last=", z);
        RectList$$ExternalSyntheticOutline0.m(i2, i3, SurfaceAnimValueHolder.PROPERTY_X, "@", sbM2);
        RectList$$ExternalSyntheticOutline0.m(i4, naturalWidth, ", current=", SurfaceAnimValueHolder.PROPERTY_X, sbM2);
        sbM2.append(naturalHeight);
        sbM2.append("@");
        sbM2.append(i);
        KgdLogUtil.i(DisplayWallpaperPresentationInteractorImpl.TAG, sbM2.toString());
        if (z) {
            wallpaperPresentationManager.showPcCastPresentation();
        }
    }

    public static final void access$showPresentation(WallpaperPresentationManager wallpaperPresentationManager, WallpaperPresentationFactory wallpaperPresentationFactory) {
        wallpaperPresentationManager.hidePresentation();
        if (!wallpaperPresentationManager.oplusPrestentationManagerEx.isKeyguardShowable(wallpaperPresentationManager.display)) {
            Log.i(DisplayWallpaperPresentationInteractorImpl.TAG, "intercept show presentation");
            return;
        }
        if (wallpaperPresentationManager.oplusPrestentationManagerEx.isOplusPcDisplayCast(Integer.valueOf(wallpaperPresentationManager.display.getDisplayId()))) {
            wallpaperPresentationManager.showPcCastPresentation();
            return;
        }
        Presentation presentationCreate = wallpaperPresentationFactory.create(wallpaperPresentationManager.display);
        Companion.getDEBUG();
        KgdLogUtil.i(DisplayWallpaperPresentationInteractorImpl.TAG, "Show presentation " + presentationCreate + " for display " + wallpaperPresentationManager.display.getDisplayId());
        try {
            presentationCreate.show();
        } catch (WindowManager.InvalidDisplayException unused) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(wallpaperPresentationManager.display.getDisplayId(), "Display not found. Not showing presentation for ", DisplayWallpaperPresentationInteractorImpl.TAG);
        }
        wallpaperPresentationManager.presentation = presentationCreate;
    }

    public final void hidePresentation() {
        Presentation presentation = this.presentation;
        if (presentation != null) {
            Companion.getDEBUG();
            WallpaperPresentationManager$$ExternalSyntheticLambda0 wallpaperPresentationManager$$ExternalSyntheticLambda0 = new WallpaperPresentationManager$$ExternalSyntheticLambda0(0);
            wallpaperPresentationManager$$ExternalSyntheticLambda0.f$0 = presentation;
            wallpaperPresentationManager$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            KgdLogUtil.i(DisplayWallpaperPresentationInteractorImpl.TAG, (String) wallpaperPresentationManager$$ExternalSyntheticLambda0.invoke());
            presentation.dismiss();
        }
        this.presentation = null;
    }

    public final void showPcCastPresentation() {
        hidePresentation();
        DisplayInfo displayInfo = new DisplayInfo();
        if (this.display.getDisplayInfo(displayInfo)) {
            this.lastPresentationWidth = displayInfo.getNaturalWidth();
            this.lastPresentationHeight = displayInfo.getNaturalHeight();
            this.lastPresentationDensity = displayInfo.logicalDensityDpi;
        }
        Presentation presentationCreatePresentation = this.oplusPrestentationManagerEx.createPresentation(this.display);
        this.presentation = presentationCreatePresentation;
        if (presentationCreatePresentation != null) {
            Companion.getDEBUG();
            WallpaperPresentationManager$$ExternalSyntheticLambda0 wallpaperPresentationManager$$ExternalSyntheticLambda0 = new WallpaperPresentationManager$$ExternalSyntheticLambda0(1);
            wallpaperPresentationManager$$ExternalSyntheticLambda0.f$0 = presentationCreatePresentation;
            wallpaperPresentationManager$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            KgdLogUtil.i(DisplayWallpaperPresentationInteractorImpl.TAG, (String) wallpaperPresentationManager$$ExternalSyntheticLambda0.invoke());
            try {
                presentationCreatePresentation.show();
            } catch (WindowManager.InvalidDisplayException unused) {
                RecordingInputConnection$$ExternalSyntheticOutline0.m(this.display.getDisplayId(), "Display not found. Not showing PcCast presentation for ", DisplayWallpaperPresentationInteractorImpl.TAG);
                this.presentation = null;
            }
        }
    }

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.LifecycleListener
    public final void start() {
        Companion.getDEBUG();
        KgdLogUtil.i(DisplayWallpaperPresentationInteractorImpl.TAG, ActionsConstraints$$ExternalSyntheticOutline0.m(this.display.getDisplayId(), "Display: ", " started."));
        this.oplusPrestentationManagerEx.registerDisplayListener(this.displayListener, new Handler(Looper.getMainLooper()));
        BuildersKt.launch$default(this.displayCoroutineScope, this.mainDispatcher, null, new AnonymousClass2(null), 2);
    }

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.LifecycleListener
    public final void stop() {
        Companion.getDEBUG();
        KgdLogUtil.i(DisplayWallpaperPresentationInteractorImpl.TAG, ActionsConstraints$$ExternalSyntheticOutline0.m(this.display.getDisplayId(), "Display: ", " stopped"));
        this.oplusPrestentationManagerEx.unregisterDisplayListener(this.displayListener);
        BuildersKt.launch$default(this.appCoroutineScope, this.mainDispatcher, null, new C17762(null), 2);
    }
}
