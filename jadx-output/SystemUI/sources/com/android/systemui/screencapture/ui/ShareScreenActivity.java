package com.android.systemui.screencapture.ui;

import android.media.projection.IMediaProjection;
import android.media.projection.MediaProjectionConfig;
import android.os.Bundle;
import android.os.IBinder;
import android.os.UserHandle;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.screencapture.common.ScreenCaptureComponent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.sharescreen.domain.interactor.ShareScreenUiInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShareScreenActivity extends ComponentActivity {
    public static final Companion Companion = new Companion();
    public static final String EXTRA_HOST_APP_UID = "launched_from_host_uid";
    public static final String EXTRA_HOST_APP_USER_HANDLE = "launched_from_user_handle";
    public static final String EXTRA_PACKAGE_NAME = "package_name";
    private static final String TAG = "ShareScreenActivity";
    private final AccessibilityManager accessibilityManager;
    private final ScreenCaptureComponent.Builder builder;
    public boolean hasAnnouncedCancel;
    private ShareScreenUiInteractor interactor;
    private final MediaProjectionMetricsLogger mediaProjectionMetricsLogger;
    private final MutableTransitionState visibleState = new MutableTransitionState(Boolean.FALSE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0215  */
    /* renamed from: $r8$lambda$akeSmTK1zMoY_86T8rKuJZdA9-k, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit m6626$r8$lambda$akeSmTK1zMoY_86T8rKuJZdA9k(com.android.systemui.screencapture.ui.ShareScreenActivity r16, com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters.ShareScreen r17, int r18, com.android.systemui.screencapture.common.ScreenCaptureComponent r19, android.media.projection.IMediaProjection r20, boolean r21, android.os.UserHandle r22, java.lang.String r23, android.media.projection.MediaProjectionConfig r24, androidx.compose.runtime.Composer r25, int r26) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.ui.ShareScreenActivity.m6626$r8$lambda$akeSmTK1zMoY_86T8rKuJZdA9k(com.android.systemui.screencapture.ui.ShareScreenActivity, com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters$ShareScreen, int, com.android.systemui.screencapture.common.ScreenCaptureComponent, android.media.projection.IMediaProjection, boolean, android.os.UserHandle, java.lang.String, android.media.projection.MediaProjectionConfig, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public ShareScreenActivity(ScreenCaptureComponent.Builder builder, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, AccessibilityManager accessibilityManager) {
        this.builder = builder;
        this.mediaProjectionMetricsLogger = mediaProjectionMetricsLogger;
        this.accessibilityManager = accessibilityManager;
    }

    public final void announceCancellationIfNeeded() {
        if (this.hasAnnouncedCancel || !this.accessibilityManager.isEnabled()) {
            return;
        }
        String string = getString(R.string.screen_share_cancel_announcement);
        AccessibilityEvent accessibilityEvent = new AccessibilityEvent(64);
        accessibilityEvent.setClassName("android.widget.Toast");
        accessibilityEvent.setPackageName(getPackageName());
        accessibilityEvent.getText().add(string);
        this.accessibilityManager.sendAccessibilityEvent(accessibilityEvent);
        this.hasAnnouncedCancel = true;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.setTitle(TAG);
        window.setAttributes(attributes);
        getWindow().getAttributes().privateFlags |= 16;
        Window window2 = getWindow();
        window2.addFlags(16777216);
        window2.setWindowAnimations(-1);
        this.visibleState.setTargetState$animation_core(Boolean.TRUE);
        int intExtra = getIntent().getIntExtra("launched_from_host_uid", -1);
        String stringExtra = getIntent().getStringExtra("package_name");
        int i = 0;
        boolean booleanExtra = getIntent().getBooleanExtra("extra_media_projection_user_consent_required", false);
        Bundle extras = getIntent().getExtras();
        IBinder binder = extras != null ? extras.getBinder("android.media.projection.extra.EXTRA_MEDIA_PROJECTION") : null;
        UserHandle userHandle = (UserHandle) getIntent().getParcelableExtra("launched_from_user_handle", UserHandle.class);
        MediaProjectionConfig mediaProjectionConfig = (MediaProjectionConfig) getIntent().getParcelableExtra("android.media.projection.extra.EXTRA_MEDIA_PROJECTION_CONFIG", MediaProjectionConfig.class);
        if (intExtra == -1 || userHandle == null || stringExtra == null) {
            Log.d(TAG, "Invalid intent extras: uid=" + intExtra + ", hostUserHandle=" + userHandle + ", packageName=" + stringExtra);
            finish();
            return;
        }
        IMediaProjection iMediaProjectionAsInterface = binder != null ? IMediaProjection.Stub.asInterface(binder) : null;
        ScreenCaptureUiParameters.ShareScreen shareScreen = new ScreenCaptureUiParameters.ShareScreen(userHandle);
        ScreenCaptureComponent screenCaptureComponentBuild = this.builder.setScope(LifecycleOwnerKt.getLifecycleScope(this)).setParameters(shareScreen).build();
        ShareScreenActivity$$ExternalSyntheticLambda0 shareScreenActivity$$ExternalSyntheticLambda0 = new ShareScreenActivity$$ExternalSyntheticLambda0(i);
        shareScreenActivity$$ExternalSyntheticLambda0.f$0 = this;
        shareScreenActivity$$ExternalSyntheticLambda0.f$1 = shareScreen;
        shareScreenActivity$$ExternalSyntheticLambda0.f$2 = intExtra;
        shareScreenActivity$$ExternalSyntheticLambda0.f$3 = screenCaptureComponentBuild;
        shareScreenActivity$$ExternalSyntheticLambda0.f$4 = iMediaProjectionAsInterface;
        shareScreenActivity$$ExternalSyntheticLambda0.f$5 = booleanExtra;
        shareScreenActivity$$ExternalSyntheticLambda0.f$6 = userHandle;
        shareScreenActivity$$ExternalSyntheticLambda0.f$7 = stringExtra;
        shareScreenActivity$$ExternalSyntheticLambda0.f$8 = mediaProjectionConfig;
        VarHandle.storeStoreFence();
        ComponentActivityKt.setContent(this, null, ComposableLambdaKt.composableLambdaInstance(-1767099053, true, shareScreenActivity$$ExternalSyntheticLambda0));
    }

    @Override // android.app.Activity
    public final void onPause() {
        StateFlow sharingState;
        super.onPause();
        ShareScreenUiInteractor shareScreenUiInteractor = this.interactor;
        if (!(((shareScreenUiInteractor == null || (sharingState = shareScreenUiInteractor.getSharingState()) == null) ? null : (ShareScreenUiInteractor.SharingState) sharingState.getValue()) instanceof ShareScreenUiInteractor.SharingState.Approved) && isFinishing()) {
            ShareScreenUiInteractor shareScreenUiInteractor2 = this.interactor;
            if (shareScreenUiInteractor2 != null) {
                shareScreenUiInteractor2.onClose();
            }
            announceCancellationIfNeeded();
        }
    }
}
