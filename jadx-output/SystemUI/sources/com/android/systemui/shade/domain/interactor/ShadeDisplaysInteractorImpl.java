package com.android.systemui.shade.domain.interactor;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.window.WindowContext;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shade.data.repository.MutableShadeDisplaysRepository;
import com.android.systemui.shade.display.ShadeExpansionIntent;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.stack.NotificationStackRebindingHider;
import com.android.systemui.statusbar.phone.ConfigurationForwarder;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeDisplaysInteractorImpl implements ShadeDisplaysInteractor, CoreStartable {

    @Deprecated
    public static final String COLLAPSE_EXPAND_REASON = "Shade window move";
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "ShadeDisplaysInteractor";
    public static final long WAIT_TIMEOUT;
    private final ActiveNotificationsInteractor activeNotificationsInteractor;
    private final CoroutineScope bgScope;
    private final ConfigurationForwarder configForwarder;
    private final StateFlow displayId;
    private final LogBuffer logBuffer;
    private final CoroutineContext mainThreadContext;
    private final NotificationStackRebindingHider notificationStackRebindingHider;
    private final StateFlow pendingDisplayId;
    private final WindowContext shadeContext;
    private final Lazy shadeDisplayChangePerformanceTrackerLazy;
    private final Lazy shadeExpandedInteractorLazy;
    private final ShadeExpansionIntent shadeExpansionIntent;
    private final MutableShadeDisplaysRepository shadePositionRepository;
    private final Lazy waitInteractorLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        /* renamed from: getWAIT_TIMEOUT-UwyO8pc, reason: not valid java name */
        public final long m6668getWAIT_TIMEOUTUwyO8pc() {
            return ShadeDisplaysInteractorImpl.WAIT_TIMEOUT;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl$start$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C04371 extends SuspendLambda implements Function2 {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ ShadeDisplaysInteractorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04371(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeDisplaysInteractorImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04371 c04371 = new C04371(this.this$0, continuation);
                c04371.I$0 = ((Number) obj).intValue();
                return c04371;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04371) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl = this.this$0;
                    this.I$0 = i;
                    this.label = 1;
                    if (ShadeDisplaysInteractorImpl.access$moveShadeWindowTo(shadeDisplaysInteractorImpl, i, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeDisplaysInteractorImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow pendingDisplayId = ShadeDisplaysInteractorImpl.this.shadePositionRepository.getPendingDisplayId();
                C04371 c04371 = new C04371(ShadeDisplaysInteractorImpl.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(pendingDisplayId, c04371, this) == coroutine_suspended) {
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

    public static Unit $r8$lambda$pCFHtLylGX7v5iVaJt29JkfhUFQ(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, int i) {
        shadeDisplaysInteractorImpl.shadeContext.reparentToDisplay(i);
        LogBuffer logBuffer = shadeDisplaysInteractorImpl.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda0 shadeDisplaysInteractorImpl$$ExternalSyntheticLambda0 = new ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("ShadeDisplaysInteractor", logLevel, shadeDisplaysInteractorImpl$$ExternalSyntheticLambda0, null);
            logMessageObtain.setInt1(i);
            logBuffer.commit(logMessageObtain);
        }
        return Unit.INSTANCE;
    }

    static {
        Duration.Companion companion = Duration.Companion;
        WAIT_TIMEOUT = DurationKt.toDuration(1, DurationUnit.SECONDS);
    }

    public ShadeDisplaysInteractorImpl(MutableShadeDisplaysRepository mutableShadeDisplaysRepository, WindowContext windowContext, CoroutineScope coroutineScope, CoroutineContext coroutineContext, Lazy lazy, Lazy lazy2, ShadeExpansionIntent shadeExpansionIntent, ActiveNotificationsInteractor activeNotificationsInteractor, NotificationStackRebindingHider notificationStackRebindingHider, ConfigurationForwarder configurationForwarder, LogBuffer logBuffer, Lazy lazy3) {
        this.shadePositionRepository = mutableShadeDisplaysRepository;
        this.shadeContext = windowContext;
        this.bgScope = coroutineScope;
        this.mainThreadContext = coroutineContext;
        this.shadeDisplayChangePerformanceTrackerLazy = lazy;
        this.shadeExpandedInteractorLazy = lazy2;
        this.shadeExpansionIntent = shadeExpansionIntent;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.notificationStackRebindingHider = notificationStackRebindingHider;
        this.configForwarder = configurationForwarder;
        this.logBuffer = logBuffer;
        this.waitInteractorLazy = lazy3;
        this.displayId = mutableShadeDisplaysRepository.getDisplayId();
        this.pendingDisplayId = mutableShadeDisplaysRepository.getPendingDisplayId();
    }

    public static final void access$checkContextDisplayMatchesExpected(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, int i) {
        if (shadeDisplaysInteractorImpl.shadeContext.getDisplayId() != i) {
            Log.wtf("ShadeDisplaysInteractor", MutableVectorKt$$ExternalSyntheticOutline0.m("Shade context display id doesn't match the expected one after the move. actual=", shadeDisplaysInteractorImpl.shadeContext.getDisplayId(), i, " expected=", ". This means something wrong happened while trying to move the shade. "));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x01a4, code lost:
    
        if (r6.expand(com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl.COLLAPSE_EXPAND_REASON, r0) == r1) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0224, code lost:
    
        if (r12 != r1) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0183 A[PHI: r2 r6 r7 r8 r12 r13
  0x0183: PHI (r2v22 int) = (r2v20 int), (r2v23 int) binds: [B:47:0x017f, B:15:0x006f] A[DONT_GENERATE, DONT_INLINE]
  0x0183: PHI (r6v11 com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor$ShadeElement) = 
  (r6v8 com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor$ShadeElement)
  (r6v14 com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor$ShadeElement)
 binds: [B:47:0x017f, B:15:0x006f] A[DONT_GENERATE, DONT_INLINE]
  0x0183: PHI (r7v12 com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor$ShadeElement) = 
  (r7v9 com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor$ShadeElement)
  (r7v15 com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor$ShadeElement)
 binds: [B:47:0x017f, B:15:0x006f] A[DONT_GENERATE, DONT_INLINE]
  0x0183: PHI (r8v9 kotlin.jvm.functions.Function0) = (r8v6 kotlin.jvm.functions.Function0), (r8v11 kotlin.jvm.functions.Function0) binds: [B:47:0x017f, B:15:0x006f] A[DONT_GENERATE, DONT_INLINE]
  0x0183: PHI (r12v10 int) = (r12v8 int), (r12v11 int) binds: [B:47:0x017f, B:15:0x006f] A[DONT_GENERATE, DONT_INLINE]
  0x0183: PHI (r13v10 int) = (r13v8 int), (r13v11 int) binds: [B:47:0x017f, B:15:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r7v8, types: [kotlin.jvm.functions.Function0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$collapseAndExpandShadeIfNeeded(com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl r11, int r12, com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda4 r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl.access$collapseAndExpandShadeIfNeeded(com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl, int, com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda4, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$moveShadeWindowTo(com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl r9, int r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl.access$moveShadeWindowTo(com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$syncContextResourcesIfStale(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, Configuration configuration) {
        Resources resources = shadeDisplaysInteractorImpl.shadeContext.getResources();
        if (resources == null) {
            return;
        }
        Configuration configuration2 = resources.getConfiguration();
        configuration2.getClass();
        if ((configuration.diff(configuration2) & 15488) == 0 && configuration2.windowConfiguration.getRotation() == configuration.windowConfiguration.getRotation()) {
            return;
        }
        int i = configuration2.orientation;
        int rotation = configuration2.windowConfiguration.getRotation();
        int i2 = configuration2.smallestScreenWidthDp;
        int i3 = configuration2.screenWidthDp;
        int i4 = configuration2.screenHeightDp;
        int i5 = configuration.orientation;
        int rotation2 = configuration.windowConfiguration.getRotation();
        int i6 = configuration.smallestScreenWidthDp;
        int i7 = configuration.screenWidthDp;
        int i8 = configuration.screenHeightDp;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("shade resources stale, force updateConfiguration. res{ori=", i, rotation, " rot=", " sw=");
        RectList$$ExternalSyntheticOutline0.m(i2, i3, " ", SurfaceAnimValueHolder.PROPERTY_X, sbM);
        RectList$$ExternalSyntheticOutline0.m(i4, i5, "} new{ori=", " rot=", sbM);
        RectList$$ExternalSyntheticOutline0.m(rotation2, i6, " sw=", " ", sbM);
        RectList$$ExternalSyntheticOutline0.m(i7, i8, SurfaceAnimValueHolder.PROPERTY_X, "}res= ", sbM);
        sbM.append(resources);
        LogUtil.w$default(LogUtil.TAG_COMMON, "ShadeDisplaysInteractor", sbM.toString(), null, 8);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display display = shadeDisplaysInteractorImpl.shadeContext.getDisplay();
        if (display != null) {
            display.getMetrics(displayMetrics);
        } else {
            displayMetrics.setTo(resources.getDisplayMetrics());
        }
        try {
            resources.updateConfiguration(new Configuration(configuration), displayMetrics);
        } catch (IllegalStateException e) {
            LogUtil.e$default(LogUtil.TAG_COMMON, "ShadeDisplaysInteractor", FileProvider$$ExternalSyntheticOutline0.m("force updateConfiguration failed: ", e.getMessage()), null, 8);
        }
    }

    private final boolean getHasActiveNotifications() {
        return this.activeNotificationsInteractor.getAreAnyNotificationsPresentValue();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractor
    public StateFlow getDisplayId() {
        return this.displayId;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractor
    public StateFlow getPendingDisplayId() {
        return this.pendingDisplayId;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        WindowContext windowContext = this.shadeContext;
        ShadeDisplaysInteractorImpl$listenForWindowContextConfigChanges$1 shadeDisplaysInteractorImpl$listenForWindowContextConfigChanges$1 = new ShadeDisplaysInteractorImpl$listenForWindowContextConfigChanges$1();
        shadeDisplaysInteractorImpl$listenForWindowContextConfigChanges$1.this$0 = this;
        VarHandle.storeStoreFence();
        windowContext.registerComponentCallbacks(shadeDisplaysInteractorImpl$listenForWindowContextConfigChanges$1);
        CoroutineTracingKt.launchTraced$default(this.bgScope, "ShadeDisplaysInteractor", null, null, new AnonymousClass1(null), 6);
    }
}
