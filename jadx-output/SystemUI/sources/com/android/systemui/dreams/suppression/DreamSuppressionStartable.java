package com.android.systemui.dreams.suppression;

import android.os.PowerManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.dreams.suppression.data.repository.ActivityRecognitionRepository;
import com.android.systemui.dreams.suppression.shared.model.DreamSuppression;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DreamSuppressionStartable implements CoreStartable {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "DreamSuppressionStartable";
    private final ActivityRecognitionRepository activityRecognitionRepository;
    private final BatteryInteractor batteryInteractor;
    private final CoroutineScope bgScope;
    private Job inVehicleJob;
    private final LogBuffer logBuffer;
    private final Logger logger;
    private final PowerManager powerManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.suppression.DreamSuppressionStartable$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DreamSuppressionStartable.this.new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            DreamSuppressionStartable dreamSuppressionStartable = DreamSuppressionStartable.this;
            if (z) {
                DreamSuppressionStartable.access$startInVehicleDetection(dreamSuppressionStartable);
            } else {
                DreamSuppressionStartable.access$stopInVehicleDetection(dreamSuppressionStartable);
            }
            return Unit.INSTANCE;
        }
    }

    public DreamSuppressionStartable(CoroutineScope coroutineScope, ActivityRecognitionRepository activityRecognitionRepository, BatteryInteractor batteryInteractor, PowerManager powerManager, LogBuffer logBuffer) {
        this.bgScope = coroutineScope;
        this.activityRecognitionRepository = activityRecognitionRepository;
        this.batteryInteractor = batteryInteractor;
        this.powerManager = powerManager;
        this.logBuffer = logBuffer;
        this.logger = new Logger(logBuffer, TAG);
    }

    public static final void access$startInVehicleDetection(DreamSuppressionStartable dreamSuppressionStartable) {
        if (dreamSuppressionStartable.inVehicleJob != null) {
            return;
        }
        Logger.i$default(dreamSuppressionStartable.logger, "Starting in-vehicle detection", null, 2, null);
        dreamSuppressionStartable.inVehicleJob = BuildersKt.launch$default(dreamSuppressionStartable.bgScope, null, null, new DreamSuppressionStartable$startInVehicleDetection$1(dreamSuppressionStartable, null), 3);
    }

    public static final void access$stopInVehicleDetection(DreamSuppressionStartable dreamSuppressionStartable) {
        if (dreamSuppressionStartable.inVehicleJob == null) {
            return;
        }
        Logger.i$default(dreamSuppressionStartable.logger, "Stopping in-vehicle detection", null, 2, null);
        Job job = dreamSuppressionStartable.inVehicleJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        dreamSuppressionStartable.inVehicleJob = null;
        dreamSuppressionStartable.powerManager.suppressAmbientDisplay(DreamSuppression.InVehicle.INSTANCE.getToken(), false);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        FlowKt.launchIn(FlowKt.onEach(this.batteryInteractor.isCharging(), new AnonymousClass1(null)), this.bgScope);
    }
}
