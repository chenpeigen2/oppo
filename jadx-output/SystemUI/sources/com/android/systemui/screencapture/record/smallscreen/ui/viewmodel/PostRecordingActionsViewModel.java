package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screencapture.record.largescreen.data.repository.ParentUriRepository;
import com.android.systemui.screencapture.record.shared.model.ScreenRecordEvent;
import com.android.systemui.screenrecord.service.ActivityStartingReceiver;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PostRecordingActionsViewModel extends HydratedActivatable implements DrawableLoaderViewModel {
    private final ActivityStarter activityStarter;
    private final BroadcastSender broadcastSender;
    private final Context context;
    public final int displayId;
    private final DrawableLoaderViewModel drawableLoaderViewModel;
    private final MutableState parentUri$delegate;
    private final ParentUriRepository parentUriRepository;
    private final ScreenCaptureUiInteractor screenCaptureUiInteractor;
    private final UiEventLogger uiEventLogger;
    private final UserTracker userTracker;
    private final Uri videoUri;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        PostRecordingActionsViewModel create(Uri uri, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostRecordingActionsViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel$startVideoActivity$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC15551 implements Runnable {
        public /* synthetic */ Intent $intent;
        public /* synthetic */ PostRecordingActionsViewModel this$0;

        @Override // java.lang.Runnable
        public final void run() {
            BroadcastSender broadcastSender = this.this$0.broadcastSender;
            ActivityStartingReceiver.Companion companion = ActivityStartingReceiver.Companion;
            Context context = this.this$0.context;
            Intent intent = this.$intent;
            int i = this.this$0.displayId;
            Integer numValueOf = Integer.valueOf(i);
            Bundle bundle = null;
            if (i == -1) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                activityOptionsMakeBasic.setLaunchDisplayId(iIntValue);
                bundle = activityOptionsMakeBasic.toBundle();
            }
            broadcastSender.sendBroadcastAsUser(companion.wrapIntent(context, intent, bundle), this.this$0.userTracker.getUserHandle());
        }
    }

    public PostRecordingActionsViewModel(Uri uri, int i, Context context, BroadcastSender broadcastSender, UserTracker userTracker, DrawableLoaderViewModel drawableLoaderViewModel, ScreenCaptureUiInteractor screenCaptureUiInteractor, ParentUriRepository parentUriRepository, UiEventLogger uiEventLogger, ActivityStarter activityStarter) {
        super(3, null, false);
        this.videoUri = uri;
        this.displayId = i;
        this.context = context;
        this.broadcastSender = broadcastSender;
        this.userTracker = userTracker;
        this.drawableLoaderViewModel = drawableLoaderViewModel;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
        this.parentUriRepository = parentUriRepository;
        this.uiEventLogger = uiEventLogger;
        this.activityStarter = activityStarter;
        this.parentUri$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    }

    private final void setParentUri(Uri uri) {
        this.parentUri$delegate.setValue(uri);
    }

    public final void edit() {
        this.uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_POST_RECORDING_EDIT);
        startVideoActivity("android.intent.action.EDIT", this.context.getString(R.string.screen_record_edit), false, "video/mp4", this.videoUri);
    }

    public final void executeDismissingKeyguard(Runnable runnable) {
        this.activityStarter.executeRunnableDismissingKeyguard(runnable, null, true, true, false);
    }

    public final Uri getParentUri() {
        return (Uri) this.parentUri$delegate.getValue();
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel
    public Object loadDrawable(Context context, int i, Continuation continuation) {
        return this.drawableLoaderViewModel.loadDrawable(context, i, continuation);
    }

    /* renamed from: new, reason: not valid java name */
    public final void m6615new() {
        this.uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_POST_RECORDING_NEW);
        this.screenCaptureUiInteractor.show(new ScreenCaptureUiParameters.Record((ScreenCaptureUiParameters.Record.LargeScreenCaptureUiParameters) null), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel$onActivated$1 r0 = (com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel$onActivated$1 r0 = new com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel$onActivated$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel r4 = (com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L46
        L2d:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L34:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.screencapture.record.largescreen.data.repository.ParentUriRepository r5 = r4.parentUriRepository
            android.net.Uri r2 = r4.videoUri
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.getParentDirectoryUri(r2, r0)
            if (r5 != r1) goto L46
            return r1
        L46:
            android.net.Uri r5 = (android.net.Uri) r5
            r4.setParentUri(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void share() {
        this.uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_POST_RECORDING_SHARE);
        startVideoActivity("android.intent.action.SEND", this.context.getString(R.string.screenrecord_share_label), true, "video/mp4", this.videoUri);
    }

    public final void startVideoActivity(String str, String str2, boolean z, String str3, Uri uri) {
        Intent intentPutExtra = new Intent(str).setDataAndType(uri, str3).addFlags(268435456).addFlags(1).addFlags(2).putExtra("android.intent.extra.STREAM", this.videoUri);
        if (z) {
            intentPutExtra = Intent.createChooser(intentPutExtra, str2).addFlags(268435456).addFlags(1).addFlags(2);
        }
        RunnableC15551 runnableC15551 = new RunnableC15551();
        runnableC15551.this$0 = this;
        runnableC15551.$intent = intentPutExtra;
        VarHandle.storeStoreFence();
        executeDismissingKeyguard(runnableC15551);
    }
}
