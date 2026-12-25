package com.oplus.systemui.qs.tiles;

import android.app.AutomaticZenRule;
import android.app.NotificationManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Switch;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.lifecycle.LifecycleKt;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BedtimeModeTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "bedtime";
    private static final String WELLBEING_PACKAGE = "com.google.android.apps.wellbeing";
    private static final String WIND_DOWN_ACTIVITY = "com.google.android.apps.wellbeing.winddown.ui.WindDownActivity";
    private static final String WIND_DOWN_CONDITION_ID = "condition://com.google.android.apps.wellbeing.azr/winddown";
    private final NotificationManager notificationManager;
    private final QSTileIntentUserInputHandler qsTileIntentUserInputHandler;
    private final ZenModeInteractor zenModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.BedtimeModeTile$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.tiles.BedtimeModeTile$1$1, reason: invalid class name and collision with other inner class name */
        public final class C08821 implements FlowCollector {
            public /* synthetic */ BedtimeModeTile this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0.refreshState(null);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BedtimeModeTile.this.new AnonymousClass1(continuation);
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
                StateFlow modes = BedtimeModeTile.this.zenModeInteractor.getModes();
                BedtimeModeTile bedtimeModeTile = BedtimeModeTile.this;
                C08821 c08821 = new C08821();
                c08821.this$0 = bedtimeModeTile;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (modes.collect(c08821, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BedtimeModeTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, ZenModeInteractor zenModeInteractor, QSTileIntentUserInputHandler qSTileIntentUserInputHandler, NotificationManager notificationManager) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.zenModeInteractor = zenModeInteractor;
        this.qsTileIntentUserInputHandler = qSTileIntentUserInputHandler;
        this.notificationManager = notificationManager;
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), null, null, new AnonymousClass1(null), 3);
    }

    public final ZenMode findBedtimeMode() {
        Object next;
        Object next2;
        Uri conditionId;
        Iterator it = ((Iterable) this.zenModeInteractor.getModes().getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ZenMode) next).getType() == 3) {
                break;
            }
        }
        if (next != null) {
            return (ZenMode) next;
        }
        Iterator it2 = ((Iterable) this.zenModeInteractor.getModes().getValue()).iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            AutomaticZenRule automaticZenRule = this.notificationManager.getAutomaticZenRules().get(((ZenMode) next2).getId());
            if (automaticZenRule != null && (conditionId = automaticZenRule.getConditionId()) != null && Intrinsics.areEqual(automaticZenRule.getPackageName(), WELLBEING_PACKAGE) && Intrinsics.areEqual(conditionId.toString(), WIND_DOWN_CONDITION_ID)) {
                break;
            }
        }
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            ZenMode zenMode = (ZenMode) next2;
            sbM16m.append("findBedtimeMode: findBedtimeMode by packageName conditionId, mode=" + (zenMode != null ? zenMode.getId() : null) + ", type=" + (zenMode != null ? Integer.valueOf(zenMode.getType()) : null) + ", active=" + (zenMode != null ? Boolean.valueOf(zenMode.isActive()) : null));
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        return (ZenMode) next2;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_bedtime_inactive);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return new Intent().setClassName(WELLBEING_PACKAGE, WIND_DOWN_ACTIVITY);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 268;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_bedtimemode);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        ZenMode zenModeFindBedtimeMode = findBedtimeMode();
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            sbM16m.append("handleClick: mode=" + (zenModeFindBedtimeMode != null ? zenModeFindBedtimeMode.getId() : null) + ", active=" + (zenModeFindBedtimeMode != null ? Boolean.valueOf(zenModeFindBedtimeMode.isActive()) : null));
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        if (zenModeFindBedtimeMode == null || !zenModeFindBedtimeMode.mRule.isEnabled()) {
            this.qsTileIntentUserInputHandler.handle(expandable, new Intent().setClassName(WELLBEING_PACKAGE, WIND_DOWN_ACTIVITY), false);
            return;
        }
        boolean zIsActive = zenModeFindBedtimeMode.isActive();
        ZenModeInteractor zenModeInteractor = this.zenModeInteractor;
        if (zIsActive) {
            zenModeInteractor.deactivateMode(zenModeFindBedtimeMode);
        } else {
            zenModeInteractor.activateMode(zenModeFindBedtimeMode);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        ZenMode zenModeFindBedtimeMode = findBedtimeMode();
        boolean z = false;
        if (zenModeFindBedtimeMode != null && zenModeFindBedtimeMode.isActive()) {
            z = true;
        }
        checkIfRestrictionEnforcedByAdminOnly("no_adjust_volume", booleanState);
        booleanState.label = getTileLabel();
        booleanState.value = z;
        booleanState.state = z ? 2 : 1;
        booleanState.icon = getDefaultIcon();
        booleanState.contentDescription = booleanState.label;
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isExpRegion() && this.mHost.getUserId() == 0;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = true;
        return booleanState;
    }
}
