package com.android.systemui.qs.tiles.impl.irecording.domain.interactor;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.irecording.data.model.IssueRecordingModel;
import com.android.systemui.recordissue.IssueRecordingService;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.recordissue.RecordIssueDialogDelegate;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IssueRecordingUserActionInteractor implements QSTileUserActionInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "IssueRecordingUserActionInteractor";
    private final RecordIssueDialogDelegate.Factory delegateFactory;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final KeyguardDismissUtil keyguardDismissUtil;
    private final KeyguardStateController keyguardStateController;
    private final CoroutineContext mainCoroutineContext;
    private final PanelInteractor panelInteractor;
    private final ScreenRecordUxController screenRecordUxController;
    private final IssueRecordingState state;
    private final UserContextProvider userContextProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.irecording.domain.interactor.IssueRecordingUserActionInteractor$handleInput$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ QSTileInput $input;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(QSTileInput qSTileInput, Continuation continuation) {
            super(2, continuation);
            this.$input = qSTileInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return IssueRecordingUserActionInteractor.this.new AnonymousClass2(this.$input, continuation);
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
            IssueRecordingUserActionInteractor.access$showPrompt(IssueRecordingUserActionInteractor.this, ((QSTileUserAction.Click) this.$input.getAction()).getExpandable());
            return Unit.INSTANCE;
        }
    }

    public IssueRecordingUserActionInteractor(CoroutineContext coroutineContext, IssueRecordingState issueRecordingState, KeyguardDismissUtil keyguardDismissUtil, KeyguardStateController keyguardStateController, DialogTransitionAnimator dialogTransitionAnimator, PanelInteractor panelInteractor, UserContextProvider userContextProvider, RecordIssueDialogDelegate.Factory factory, ScreenRecordUxController screenRecordUxController) {
        this.mainCoroutineContext = coroutineContext;
        this.state = issueRecordingState;
        this.keyguardDismissUtil = keyguardDismissUtil;
        this.keyguardStateController = keyguardStateController;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.panelInteractor = panelInteractor;
        this.userContextProvider = userContextProvider;
        this.delegateFactory = factory;
        this.screenRecordUxController = screenRecordUxController;
    }

    public static final void access$sendStartIntent(IssueRecordingUserActionInteractor issueRecordingUserActionInteractor) throws PendingIntent.CanceledException {
        issueRecordingUserActionInteractor.getClass();
        PendingIntent service = PendingIntent.getService(issueRecordingUserActionInteractor.userContextProvider.getUserContext(), 2, IssueRecordingService.Companion.getStartIntent(issueRecordingUserActionInteractor.userContextProvider.getUserContext(), issueRecordingUserActionInteractor.state.getTraceConfig(), issueRecordingUserActionInteractor.state.getRecordScreen(), issueRecordingUserActionInteractor.state.getTakeBugreport()), 201326592);
        BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
        broadcastOptionsMakeBasic.setInteractive(true);
        service.send(broadcastOptionsMakeBasic.toBundle());
    }

    public static final void access$showPrompt(IssueRecordingUserActionInteractor issueRecordingUserActionInteractor, Expandable expandable) {
        RecordIssueDialogDelegate.Factory factory = issueRecordingUserActionInteractor.delegateFactory;
        IssueRecordingUserActionInteractor$showPrompt$dialog$1 issueRecordingUserActionInteractor$showPrompt$dialog$1 = new IssueRecordingUserActionInteractor$showPrompt$dialog$1(0);
        issueRecordingUserActionInteractor$showPrompt$dialog$1.this$0 = issueRecordingUserActionInteractor;
        VarHandle.storeStoreFence();
        SystemUIDialog systemUIDialogCreateDialog = factory.create(issueRecordingUserActionInteractor$showPrompt$dialog$1).createDialog();
        IssueRecordingUserActionInteractor$showPrompt$dismissAction$1 issueRecordingUserActionInteractor$showPrompt$dismissAction$1 = new IssueRecordingUserActionInteractor$showPrompt$dismissAction$1();
        issueRecordingUserActionInteractor$showPrompt$dismissAction$1.$expandable = expandable;
        issueRecordingUserActionInteractor$showPrompt$dismissAction$1.this$0 = issueRecordingUserActionInteractor;
        issueRecordingUserActionInteractor$showPrompt$dismissAction$1.$dialog = systemUIDialogCreateDialog;
        VarHandle.storeStoreFence();
        issueRecordingUserActionInteractor.keyguardDismissUtil.executeWhenUnlocked(issueRecordingUserActionInteractor$showPrompt$dismissAction$1, false, true);
    }

    public static final void access$startIssueRecordingService(IssueRecordingUserActionInteractor issueRecordingUserActionInteractor) {
        ScreenRecordUxController screenRecordUxController = issueRecordingUserActionInteractor.screenRecordUxController;
        IssueRecordingUserActionInteractor$showPrompt$dialog$1 issueRecordingUserActionInteractor$showPrompt$dialog$1 = new IssueRecordingUserActionInteractor$showPrompt$dialog$1(1);
        issueRecordingUserActionInteractor$showPrompt$dialog$1.this$0 = issueRecordingUserActionInteractor;
        VarHandle.storeStoreFence();
        IssueRecordingUserActionInteractor$showPrompt$dialog$1 issueRecordingUserActionInteractor$showPrompt$dialog$12 = new IssueRecordingUserActionInteractor$showPrompt$dialog$1(2);
        issueRecordingUserActionInteractor$showPrompt$dialog$12.this$0 = issueRecordingUserActionInteractor;
        VarHandle.storeStoreFence();
        screenRecordUxController.startCountdown(0L, 1000L, issueRecordingUserActionInteractor$showPrompt$dialog$1, issueRecordingUserActionInteractor$showPrompt$dialog$12);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) throws PendingIntent.CanceledException {
        if (!(qSTileInput.getAction() instanceof QSTileUserAction.Click)) {
            QSTileUserAction action = qSTileInput.getAction();
            StringBuilder sb = new StringBuilder("the RecordIssueTile doesn't handle ");
            sb.append(action);
            sb.append(" events yet.");
            Boxing.boxInt(0);
        } else {
            if (!((IssueRecordingModel) qSTileInput.getData()).isRecording) {
                Object objWithContext = BuildersKt.withContext(this.mainCoroutineContext, new AnonymousClass2(qSTileInput, null), continuation);
                return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
            }
            sendStopIntent();
        }
        return Unit.INSTANCE;
    }

    public final void sendStopIntent() throws PendingIntent.CanceledException {
        PendingIntent service = PendingIntent.getService(this.userContextProvider.getUserContext(), 2, IssueRecordingService.Companion.getStopIntent(this.userContextProvider.getUserContext()), 201326592);
        BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
        broadcastOptionsMakeBasic.setInteractive(true);
        service.send(broadcastOptionsMakeBasic.toBundle());
    }
}
