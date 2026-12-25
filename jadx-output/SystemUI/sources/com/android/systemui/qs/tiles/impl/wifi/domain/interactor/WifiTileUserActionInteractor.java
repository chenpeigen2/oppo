package com.android.systemui.qs.tiles.impl.wifi.domain.interactor;

import android.content.Intent;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.dialog.InternetDialogManager;
import com.android.systemui.statusbar.connectivity.AccessPointController;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.model.WifiToggleState;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WifiTileUserActionInteractor implements QSTileUserActionInteractor {
    private final AccessPointController accessPointController;
    private final InternetDialogManager internetDialogManager;
    private final Intent longClickIntent = new Intent("android.settings.WIFI_SETTINGS");
    private final CoroutineContext mainContext;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;
    private final WifiRepository wifiRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.wifi.domain.interactor.WifiTileUserActionInteractor$handleClick$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WifiTileUserActionInteractor.this.new AnonymousClass2(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            WifiTileUserActionInteractor.this.internetDialogManager.create(true, ((AccessPointControllerImpl) WifiTileUserActionInteractor.this.accessPointController).canConfigMobileData(), ((AccessPointControllerImpl) WifiTileUserActionInteractor.this.accessPointController).canConfigWifi(), this.$expandable);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.wifi.domain.interactor.WifiTileUserActionInteractor$handleLongClick$2, reason: invalid class name and case insensitive filesystem */
    final class C15272 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15272(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WifiTileUserActionInteractor.this.new C15272(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15272) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            WifiTileUserActionInteractor.this.qsTileIntentUserActionHandler.handle(this.$expandable, new Intent("android.settings.WIFI_SETTINGS"), false);
            return Unit.INSTANCE;
        }
    }

    public WifiTileUserActionInteractor(CoroutineContext coroutineContext, InternetDialogManager internetDialogManager, AccessPointController accessPointController, WifiRepository wifiRepository, QSTileIntentUserInputHandler qSTileIntentUserInputHandler) {
        this.mainContext = coroutineContext;
        this.internetDialogManager = internetDialogManager;
        this.accessPointController = accessPointController;
        this.wifiRepository = wifiRepository;
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
    }

    public final Intent getLongClickIntent() {
        return this.longClickIntent;
    }

    public final Object handleClick(Expandable expandable, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.mainContext, new AnonymousClass2(expandable, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            Object objHandleClick = handleClick(((QSTileUserAction.Click) qSTileInput.getAction()).getExpandable(), continuation);
            if (objHandleClick == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objHandleClick;
            }
        } else if (action instanceof QSTileUserAction.LongClick) {
            Object objHandleLongClick = handleLongClick(((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable(), continuation);
            if (objHandleLongClick == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objHandleLongClick;
            }
        } else {
            if (!(action instanceof QSTileUserAction.ToggleClick)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            handleSecondaryClick(((QSTileUserAction.ToggleClick) qSTileInput.getAction()).getExpandable());
        }
        return Unit.INSTANCE;
    }

    public final Object handleLongClick(Expandable expandable, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.mainContext, new C15272(expandable, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void handleSecondaryClick(Expandable expandable) {
        int iOrdinal = ((WifiToggleState) this.wifiRepository.getWifiToggleState().getValue()).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                this.wifiRepository.scanForWifi();
                return;
            } else if (iOrdinal == 2) {
                this.wifiRepository.pauseWifi();
                return;
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
        }
        boolean zBooleanValue = ((Boolean) this.wifiRepository.isWifiEnabled().getValue()).booleanValue();
        WifiRepository wifiRepository = this.wifiRepository;
        if (!zBooleanValue) {
            wifiRepository.enableWifi();
            return;
        }
        boolean zIsWifiConnectedWithValidSsid = wifiRepository.isWifiConnectedWithValidSsid();
        WifiRepository wifiRepository2 = this.wifiRepository;
        if (zIsWifiConnectedWithValidSsid) {
            wifiRepository2.pauseWifi();
        } else {
            wifiRepository2.scanForWifi();
        }
    }
}
