package com.android.systemui.qs.tiles.impl.cell.domain.interactor;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.dialog.InternetDialogManager;
import com.android.systemui.statusbar.connectivity.AccessPointController;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MobileDataTileUserActionInteractor implements QSTileUserActionInteractor {
    private final AccessPointController accessPointController;
    private final Context context;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final InternetDialogManager internetDialogManager;
    private final Intent longClickIntent = new Intent("android.settings.MANAGE_ALL_SIM_PROFILES_SETTINGS");
    private final CoroutineDispatcher mainDispatcher;
    private final MobileConnectionsRepository mobileConnectionsRepository;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;
    private final SystemUIDialog.Factory systemUIDialogFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.cell.domain.interactor.MobileDataTileUserActionInteractor$handleClick$2, reason: invalid class name */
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
            return MobileDataTileUserActionInteractor.this.new AnonymousClass2(this.$expandable, continuation);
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
            MobileDataTileUserActionInteractor.this.internetDialogManager.create(true, ((AccessPointControllerImpl) MobileDataTileUserActionInteractor.this.accessPointController).canConfigMobileData(), ((AccessPointControllerImpl) MobileDataTileUserActionInteractor.this.accessPointController).canConfigWifi(), this.$expandable);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.cell.domain.interactor.MobileDataTileUserActionInteractor$handleSecondaryClick$2, reason: invalid class name and case insensitive filesystem */
    final class C15162 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15162(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MobileDataTileUserActionInteractor.this.new C15162(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15162) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            MobileDataTileUserActionInteractor.access$showEnableConfirmationDialog(MobileDataTileUserActionInteractor.this, this.$expandable);
            return Unit.INSTANCE;
        }
    }

    public MobileDataTileUserActionInteractor(Context context, MobileConnectionsRepository mobileConnectionsRepository, QSTileIntentUserInputHandler qSTileIntentUserInputHandler, SystemUIDialog.Factory factory, CoroutineDispatcher coroutineDispatcher, DialogTransitionAnimator dialogTransitionAnimator, InternetDialogManager internetDialogManager, AccessPointController accessPointController) {
        this.context = context;
        this.mobileConnectionsRepository = mobileConnectionsRepository;
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
        this.systemUIDialogFactory = factory;
        this.mainDispatcher = coroutineDispatcher;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.internetDialogManager = internetDialogManager;
        this.accessPointController = accessPointController;
    }

    public static final void access$showEnableConfirmationDialog(MobileDataTileUserActionInteractor mobileDataTileUserActionInteractor, Expandable expandable) {
        SystemUIDialog systemUIDialogCreate = mobileDataTileUserActionInteractor.systemUIDialogFactory.create();
        systemUIDialogCreate.setTitle(mobileDataTileUserActionInteractor.context.getString(R.string.mobile_data_enable_title));
        systemUIDialogCreate.setMessage(mobileDataTileUserActionInteractor.context.getString(R.string.mobile_data_enable_message));
        MobileDataTileUserActionInteractor$showEnableConfirmationDialog$1 mobileDataTileUserActionInteractor$showEnableConfirmationDialog$1 = new MobileDataTileUserActionInteractor$showEnableConfirmationDialog$1();
        mobileDataTileUserActionInteractor$showEnableConfirmationDialog$1.this$0 = mobileDataTileUserActionInteractor;
        VarHandle.storeStoreFence();
        systemUIDialogCreate.setPositiveButton(R.string.mobile_data_enable_turn_on, mobileDataTileUserActionInteractor$showEnableConfirmationDialog$1);
        systemUIDialogCreate.setNegativeButton(android.R.string.cancel, MobileDataTileUserActionInteractor$showEnableConfirmationDialog$2.INSTANCE, true);
        DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable != null ? expandable.dialogTransitionController(null) : null;
        if (controllerDialogTransitionController == null) {
            systemUIDialogCreate.show();
            return;
        }
        TransitionAnimator.Companion.getClass();
        DialogTransitionAnimator dialogTransitionAnimator = mobileDataTileUserActionInteractor.dialogTransitionAnimator;
        DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
        dialogTransitionAnimator.show((Dialog) systemUIDialogCreate, controllerDialogTransitionController, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MobileConnectionRepository getDataRepo() {
        Integer num = (Integer) this.mobileConnectionsRepository.getDefaultDataSubId().getValue();
        if (num == null) {
            return null;
        }
        return this.mobileConnectionsRepository.getRepoForSubId(num.intValue());
    }

    public final Intent getLongClickIntent() {
        return this.longClickIntent;
    }

    public final CoroutineDispatcher getMainDispatcher() {
        return this.mainDispatcher;
    }

    public final Object handleClick(Expandable expandable, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new AnonymousClass2(expandable, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            Object objHandleClick = handleClick(((QSTileUserAction.Click) qSTileInput.getAction()).getExpandable(), continuation);
            return objHandleClick == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleClick : Unit.INSTANCE;
        }
        if (action instanceof QSTileUserAction.LongClick) {
            this.qsTileIntentUserActionHandler.handle(((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable(), this.longClickIntent, false);
            return Unit.INSTANCE;
        }
        if (action instanceof QSTileUserAction.ToggleClick) {
            Object objHandleSecondaryClick = handleSecondaryClick(((QSTileUserAction.ToggleClick) qSTileInput.getAction()).getExpandable(), continuation);
            return objHandleSecondaryClick == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleSecondaryClick : Unit.INSTANCE;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final Object handleSecondaryClick(Expandable expandable, Continuation continuation) {
        MobileConnectionRepository dataRepo = getDataRepo();
        if (dataRepo == null) {
            return Unit.INSTANCE;
        }
        if (((Boolean) dataRepo.getDataEnabled().getValue()).booleanValue()) {
            dataRepo.setDataEnabled(false);
            return Unit.INSTANCE;
        }
        Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new C15162(expandable, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
