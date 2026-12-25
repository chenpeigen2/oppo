package com.android.systemui.qs.tiles.impl.screenrecord.domain.interactor;

import android.app.Dialog;
import android.util.Log;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.screenrecord.domain.interactor.ScreenRecordTileUserActionInteractor$handleInput$2$1;
import com.android.systemui.qs.tiles.impl.screenrecord.domain.model.ScreenRecordTileModel;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import com.android.systemui.screenrecord.data.repository.ScreenRecordRepository;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordTileUserActionInteractor implements QSTileUserActionInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String INTERACTION_JANK_TAG = "screen_record";

    @Deprecated
    public static final String TAG = "ScreenRecordTileUserActionInteractor";
    private final ActivityStarter activityStarter;
    private final CoroutineContext backgroundContext;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final KeyguardDismissUtil keyguardDismissUtil;
    private final KeyguardInteractor keyguardInteractor;
    private final CoroutineContext mainContext;
    private final CoroutineDispatcher mainDispatcher;
    private final MediaProjectionMetricsLogger mediaProjectionMetricsLogger;
    private final PanelInteractor panelInteractor;
    private final ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor;
    private final ScreenCaptureUiInteractor screenCaptureUiInteractor;
    private final ScreenRecordRepository screenRecordRepository;
    private final ScreenRecordUxController screenRecordUxController;
    private final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScreenRecordTileUserActionInteractor(CoroutineContext coroutineContext, CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext2, ScreenRecordRepository screenRecordRepository, ScreenRecordUxController screenRecordUxController, KeyguardInteractor keyguardInteractor, ActivityStarter activityStarter, KeyguardDismissUtil keyguardDismissUtil, DialogTransitionAnimator dialogTransitionAnimator, PanelInteractor panelInteractor, ScreenCaptureUiInteractor screenCaptureUiInteractor, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, ScreenRecordingServiceInteractor screenRecordingServiceInteractor, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor) {
        this.mainContext = coroutineContext;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundContext = coroutineContext2;
        this.screenRecordRepository = screenRecordRepository;
        this.screenRecordUxController = screenRecordUxController;
        this.keyguardInteractor = keyguardInteractor;
        this.activityStarter = activityStarter;
        this.keyguardDismissUtil = keyguardDismissUtil;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.panelInteractor = panelInteractor;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
        this.mediaProjectionMetricsLogger = mediaProjectionMetricsLogger;
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
        this.screenCaptureRecordFeaturesInteractor = screenCaptureRecordFeaturesInteractor;
    }

    public static final void access$showPrompt(ScreenRecordTileUserActionInteractor screenRecordTileUserActionInteractor, Expandable expandable, int i) {
        screenRecordTileUserActionInteractor.getClass();
        ScreenRecordTileUserActionInteractor$handleInput$2$1.AnonymousClass1 anonymousClass1 = new ScreenRecordTileUserActionInteractor$handleInput$2$1.AnonymousClass1(1);
        anonymousClass1.this$0 = screenRecordTileUserActionInteractor;
        VarHandle.storeStoreFence();
        Dialog dialogCreateScreenRecordDialog = screenRecordTileUserActionInteractor.screenRecordUxController.createScreenRecordDialog(anonymousClass1);
        if (dialogCreateScreenRecordDialog == null) {
            Log.w(TAG, "showPrompt: dialog was null");
            return;
        }
        boolean z = (expandable == null || screenRecordTileUserActionInteractor.keyguardInteractor.isKeyguardCurrentlyShowing()) ? false : true;
        ScreenRecordTileUserActionInteractor$showPrompt$dismissAction$1 screenRecordTileUserActionInteractor$showPrompt$dismissAction$1 = new ScreenRecordTileUserActionInteractor$showPrompt$dismissAction$1();
        screenRecordTileUserActionInteractor$showPrompt$dismissAction$1.$shouldAnimateFromExpandable = z;
        screenRecordTileUserActionInteractor$showPrompt$dismissAction$1.$expandable = expandable;
        screenRecordTileUserActionInteractor$showPrompt$dismissAction$1.$dialog = dialogCreateScreenRecordDialog;
        screenRecordTileUserActionInteractor$showPrompt$dismissAction$1.this$0 = screenRecordTileUserActionInteractor;
        screenRecordTileUserActionInteractor$showPrompt$dismissAction$1.$userId = i;
        VarHandle.storeStoreFence();
        screenRecordTileUserActionInteractor.keyguardDismissUtil.executeWhenUnlocked(screenRecordTileUserActionInteractor$showPrompt$dismissAction$1, false, true);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            ScreenRecordModel screenRecordModel = ((ScreenRecordTileModel) qSTileInput.getData()).getScreenRecordModel();
            if (this.screenCaptureRecordFeaturesInteractor.getShouldShowNewRecordingToolbar()) {
                if (screenRecordModel instanceof ScreenRecordModel.DoingNothing) {
                    Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new ScreenRecordTileUserActionInteractor$handleInput$2$1(this, null), continuation);
                    if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objWithContext;
                    }
                } else {
                    this.screenRecordingServiceInteractor.stopRecording(5);
                }
            } else if (screenRecordModel instanceof ScreenRecordModel.Starting) {
                Log.d(TAG, "Cancelling countdown");
                Object objWithContext2 = BuildersKt.withContext(this.backgroundContext, new ScreenRecordTileUserActionInteractor$handleInput$2$2(this, null), continuation);
                if (objWithContext2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objWithContext2;
                }
            } else if (screenRecordModel instanceof ScreenRecordModel.Recording) {
                Object objWithContext3 = BuildersKt.withContext(this.backgroundContext, new ScreenRecordTileUserActionInteractor$handleInput$2$3(this, null), continuation);
                if (objWithContext3 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objWithContext3;
                }
            } else {
                if (!(screenRecordModel instanceof ScreenRecordModel.DoingNothing)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                Object objWithContext4 = BuildersKt.withContext(this.mainContext, new ScreenRecordTileUserActionInteractor$handleInput$2$4(this, qSTileInput, null), continuation);
                if (objWithContext4 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objWithContext4;
                }
            }
        } else if (!(action instanceof QSTileUserAction.LongClick) && !(action instanceof QSTileUserAction.ToggleClick)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return Unit.INSTANCE;
    }
}
