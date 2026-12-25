package com.android.systemui.screencapture.record.smallscreen.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.LoadingIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.screencapture.record.smallscreen.player.ui.compose.VideoPlayer;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingImmediateVideoViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingVideoViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingWaitingVideoViewModel;
import com.android.systemui.screenrecord.shared.model.ScreenRecording;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SmallScreenPostRecordingActivity extends ComponentActivity {
    public static final Companion Companion = new Companion();
    private static final String NOTIFICATION_ID = "notification_id";
    private static final String SHOULD_WAIT_FOR_VIDEO = "should_show_video_saved";
    private final PostRecordingActionsViewModel.Factory actionsViewModelFactory;
    private final PostRecordingImmediateVideoViewModel.Factory immediateViewModelFactory;
    private final PostRecordSnackbarDialogs postRecordSnackbarDialogs;
    private final SystemUIDialogFactory systemUIDialogFactory;
    private final VideoPlayer videoPlayer;
    private final PostRecordingWaitingVideoViewModel.Factory waitingViewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public final Intent showRecording(Context context, Uri uri, int i) {
            Intent dataAndType = new Intent(context, (Class<?>) SmallScreenPostRecordingActivity.class).setFlags(268435457).setDataAndType(uri, "video/mp4");
            dataAndType.putExtra("notification_id", i);
            return dataAndType;
        }

        public final Intent waitForRecording(Context context, Uri uri, int i) {
            Intent dataAndType = new Intent(context, (Class<?>) SmallScreenPostRecordingActivity.class).setFlags(268435457).setDataAndType(uri, "video/mp4");
            dataAndType.putExtra(SmallScreenPostRecordingActivity.SHOULD_WAIT_FOR_VIDEO, true);
            dataAndType.putExtra("notification_id", i);
            return dataAndType;
        }
    }

    public static Unit $r8$lambda$9dxiUQzVaKk6yrjQHCsrNN0CDsU(SmallScreenPostRecordingActivity smallScreenPostRecordingActivity, ScreenRecording screenRecording, Composer composer, int i) {
        Composer composer2;
        Composer composer3 = composer;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-244571452, i, -1, "com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.Content.<anonymous>.<anonymous>.<anonymous> (SmallScreenPostRecordingActivity.kt:162)");
        }
        Modifier.Companion companion = Modifier.Companion;
        int i2 = 1;
        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
        Alignment.Companion companion2 = Alignment.Companion;
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
        ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
        Function0 constructor = companion3.getConstructor();
        if (composer3.getApplier() == null) {
            ComposablesKt.invalidApplier();
            throw null;
        }
        composer3.startReusableNode();
        if (composer3.getInserting()) {
            composer3.createNode(constructor);
        } else {
            composer3.useNode();
        }
        Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer3);
        ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
        Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        if (screenRecording instanceof ScreenRecording.Saving) {
            composer3.startReplaceGroup(-673719687);
            LoadingIndicatorKt.m1467LoadingIndicator3IgeMak(SizeKt.m504size3ABfNKs(boxScopeInstance.align(companion, companion2.getCenter()), Dp.m4514constructorimpl(72.0f)), 0L, null, composer3, 0, 6);
            composer3.endReplaceGroup();
            composer2 = composer3;
        } else if (screenRecording instanceof ScreenRecording.NotSaved) {
            composer3.startReplaceGroup(-673712082);
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.screenrecord_save_error, composer3, 0), PaddingKt.m464padding3ABfNKs(boxScopeInstance.align(companion, companion2.getCenter()), Dp.m4514constructorimpl(64.0f)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262140);
            Composer composer4 = composer;
            composer4.endReplaceGroup();
            composer2 = composer4;
        } else {
            if (!(screenRecording instanceof ScreenRecording.Saved)) {
                throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer3, -673721684);
            }
            composer3.startReplaceGroup(590073707);
            Object objRememberedValue = composer3.rememberedValue();
            Composer.Companion companion4 = Composer.Companion;
            if (objRememberedValue == companion4.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());
                composer3.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            VideoPlayer videoPlayer = smallScreenPostRecordingActivity.videoPlayer;
            Uri uri = ((ScreenRecording.Saved) screenRecording).getUri();
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
            Object objRememberedValue2 = composer3.rememberedValue();
            Object obj = objRememberedValue2;
            if (objRememberedValue2 == companion4.getEmpty()) {
                SmallScreenPostRecordingActivity$$ExternalSyntheticLambda2 smallScreenPostRecordingActivity$$ExternalSyntheticLambda2 = new SmallScreenPostRecordingActivity$$ExternalSyntheticLambda2(i2);
                smallScreenPostRecordingActivity$$ExternalSyntheticLambda2.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composer3.updateRememberedValue(smallScreenPostRecordingActivity$$ExternalSyntheticLambda2);
                obj = smallScreenPostRecordingActivity$$ExternalSyntheticLambda2;
            }
            Modifier modifierM159clickableO2vRcR0$default = ClickableKt.m159clickableO2vRcR0$default(modifierFillMaxSize$default2, null, null, false, null, null, (Function0) obj, 28);
            SmallScreenPostRecordingActivity$$ExternalSyntheticLambda12 smallScreenPostRecordingActivity$$ExternalSyntheticLambda12 = new SmallScreenPostRecordingActivity$$ExternalSyntheticLambda12();
            smallScreenPostRecordingActivity$$ExternalSyntheticLambda12.f$0 = smallScreenPostRecordingActivity;
            smallScreenPostRecordingActivity$$ExternalSyntheticLambda12.f$1 = mutableState;
            VarHandle.storeStoreFence();
            videoPlayer.Content(uri, modifierM159clickableO2vRcR0$default, ComposableLambdaKt.rememberComposableLambda(1591015185, true, smallScreenPostRecordingActivity$$ExternalSyntheticLambda12, composer3, 54), composer3, 384, 0);
            composer3.endReplaceGroup();
            composer2 = composer3;
        }
        composer2.endNode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static PostRecordingVideoViewModel $r8$lambda$Op9GJ4dKB8XF5ihLTTIr96GwWYg(Intent intent, boolean z, SmallScreenPostRecordingActivity smallScreenPostRecordingActivity) {
        int intExtra = intent.getIntExtra("notification_id", 0);
        if (z) {
            PostRecordingWaitingVideoViewModel.Factory factory = smallScreenPostRecordingActivity.waitingViewModelFactory;
            Uri data = intent.getData();
            data.getClass();
            return factory.create(data, intExtra);
        }
        PostRecordingImmediateVideoViewModel.Factory factory2 = smallScreenPostRecordingActivity.immediateViewModelFactory;
        Uri data2 = intent.getData();
        data2.getClass();
        return factory2.create(data2, intExtra);
    }

    /* renamed from: $r8$lambda$i0iwUcA5paNgVHEqUqnWyoGZ-GY, reason: not valid java name */
    public static PostRecordingActionsViewModel m6610$r8$lambda$i0iwUcA5paNgVHEqUqnWyoGZGY(SmallScreenPostRecordingActivity smallScreenPostRecordingActivity) {
        PostRecordingActionsViewModel.Factory factory = smallScreenPostRecordingActivity.actionsViewModelFactory;
        Uri data = smallScreenPostRecordingActivity.getIntent().getData();
        data.getClass();
        return factory.create(data, smallScreenPostRecordingActivity.getDisplayId());
    }

    public SmallScreenPostRecordingActivity(VideoPlayer videoPlayer, PostRecordingActionsViewModel.Factory factory, PostRecordingWaitingVideoViewModel.Factory factory2, PostRecordingImmediateVideoViewModel.Factory factory3, PostRecordSnackbarDialogs postRecordSnackbarDialogs, SystemUIDialogFactory systemUIDialogFactory) {
        this.videoPlayer = videoPlayer;
        this.actionsViewModelFactory = factory;
        this.waitingViewModelFactory = factory2;
        this.immediateViewModelFactory = factory3;
        this.postRecordSnackbarDialogs = postRecordSnackbarDialogs;
        this.systemUIDialogFactory = systemUIDialogFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x03fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Content$1(androidx.compose.runtime.Composer r29, int r30) {
        /*
            Method dump skipped, instructions count: 1252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.Content$1(androidx.compose.runtime.Composer, int):void");
    }

    public final void VideoPlayerControls(VideoPlayerControlsViewModel videoPlayerControlsViewModel, Modifier modifier, boolean z, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        boolean z2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-504197876);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(videoPlayerControlsViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-504197876, i2, -1, "com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.VideoPlayerControls (SmallScreenPostRecordingActivity.kt:264)");
            }
            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            SmallScreenPostRecordingActivity$$ExternalSyntheticLambda14 smallScreenPostRecordingActivity$$ExternalSyntheticLambda14 = new SmallScreenPostRecordingActivity$$ExternalSyntheticLambda14();
            smallScreenPostRecordingActivity$$ExternalSyntheticLambda14.f$0 = videoPlayerControlsViewModel;
            VarHandle.storeStoreFence();
            modifier2 = modifier;
            z2 = z;
            AnimatedVisibilityKt.AnimatedVisibility(z2, modifier2, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(1527988196, true, smallScreenPostRecordingActivity$$ExternalSyntheticLambda14, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 6) & 14) | 200064 | (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT), 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            z2 = z;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SmallScreenPostRecordingActivity$$ExternalSyntheticLambda15 smallScreenPostRecordingActivity$$ExternalSyntheticLambda15 = new SmallScreenPostRecordingActivity$$ExternalSyntheticLambda15();
            smallScreenPostRecordingActivity$$ExternalSyntheticLambda15.f$0 = this;
            smallScreenPostRecordingActivity$$ExternalSyntheticLambda15.f$1 = videoPlayerControlsViewModel;
            smallScreenPostRecordingActivity$$ExternalSyntheticLambda15.f$2 = modifier2;
            smallScreenPostRecordingActivity$$ExternalSyntheticLambda15.f$3 = z2;
            smallScreenPostRecordingActivity$$ExternalSyntheticLambda15.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(smallScreenPostRecordingActivity$$ExternalSyntheticLambda15);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getData() == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Data URI is missing");
            return;
        }
        SmallScreenPostRecordingActivity$$ExternalSyntheticLambda0 smallScreenPostRecordingActivity$$ExternalSyntheticLambda0 = new SmallScreenPostRecordingActivity$$ExternalSyntheticLambda0(0);
        smallScreenPostRecordingActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentActivityKt.setContent(this, null, ComposableLambdaKt.composableLambdaInstance(-561472439, true, smallScreenPostRecordingActivity$$ExternalSyntheticLambda0));
    }
}
