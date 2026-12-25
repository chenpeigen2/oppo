package com.android.systemui.screencapture.sharescreen.domain.interactor;

import android.app.ActivityOptions;
import android.app.WaitResult;
import android.content.Context;
import android.media.projection.IAppContentProjectionCallback;
import android.media.projection.IAppContentProjectionSession;
import android.media.projection.IMediaProjection;
import android.media.projection.MediaProjectionConfig;
import android.media.projection.MediaProjectionManager;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureRecentTaskInteractor;
import com.android.systemui.screencapture.sharescreen.domain.interactor.ShareScreenUiInteractor;
import com.android.systemui.util.AsyncActivityLauncher;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShareScreenUiInteractor {
    public static final Companion Companion = new Companion();
    private static final String MEDIA_PROJECTION_LAUNCH_TOKEN = "media_projection_launch_token";
    private static final String TAG = "ShareScreenUiInteractor";
    private final MutableStateFlow _sharingState;
    private final AsyncActivityLauncher asyncActivityLauncher;
    private Integer authorizedDisplayId;
    private MediaProjectionConfig config;
    private final Context context;
    public UserHandle hostUserHandle;
    public int initialDisplayId;
    private final MediaProjectionServiceHelperWrapper mediaProjectionHelper;
    private String packageName;
    private IMediaProjection projection;
    private final ScreenCaptureRecentTaskInteractor recentTaskInteractor;
    public boolean reviewGrantedConsentRequired;
    private final StateFlow sharingState;
    public int uid;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class SharingState {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Approved extends SharingState {
            private final IMediaProjection projection;

            public Approved(IMediaProjection iMediaProjection) {
                this.projection = iMediaProjection;
            }

            public final IMediaProjection component1() {
                return this.projection;
            }

            public final Approved copy(IMediaProjection iMediaProjection) {
                return new Approved(iMediaProjection);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Approved) && Intrinsics.areEqual(this.projection, ((Approved) obj).projection);
            }

            public final IMediaProjection getProjection() {
                return this.projection;
            }

            public final int hashCode() {
                return this.projection.hashCode();
            }

            public String toString() {
                return "Approved(projection=" + this.projection + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Denied extends SharingState {
            public static final Denied INSTANCE = new Denied();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class NotStarted extends SharingState {
            public static final NotStarted INSTANCE = new NotStarted();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.sharescreen.domain.interactor.ShareScreenUiInteractor$onAppSharingApproved$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShareScreenUiInteractor.this.onAppSharingApproved(0, this);
        }
    }

    public static Unit $r8$lambda$aB3CelJiMif6dWdWlTdV23eMwOY(IMediaProjection iMediaProjection, ActivityOptions.LaunchCookie launchCookie, int i, ShareScreenUiInteractor shareScreenUiInteractor, WaitResult waitResult) {
        int i2 = waitResult.result;
        if (i2 == 0 || i2 == 2 || i2 == 3) {
            try {
                iMediaProjection.setLaunchCookie(launchCookie);
                iMediaProjection.setTaskId(i);
                shareScreenUiInteractor.mediaProjectionHelper.setReviewedConsentIfNeeded(2, shareScreenUiInteractor.reviewGrantedConsentRequired, iMediaProjection);
                shareScreenUiInteractor._sharingState.setValue(new SharingState.Approved(iMediaProjection));
            } catch (Exception e) {
                Log.e(TAG, "Error granting projection permission for task", e);
                shareScreenUiInteractor._sharingState.setValue(SharingState.Denied.INSTANCE);
            }
        } else {
            Log.w(TAG, "Failed to launch activity for task: taskId=" + i + ", result=" + i2);
            shareScreenUiInteractor._sharingState.setValue(SharingState.Denied.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    public ShareScreenUiInteractor(ScreenCaptureRecentTaskInteractor screenCaptureRecentTaskInteractor, AsyncActivityLauncher asyncActivityLauncher, MediaProjectionServiceHelperWrapper mediaProjectionServiceHelperWrapper, Context context) {
        this.recentTaskInteractor = screenCaptureRecentTaskInteractor;
        this.asyncActivityLauncher = asyncActivityLauncher;
        this.mediaProjectionHelper = mediaProjectionServiceHelperWrapper;
        this.context = context;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(SharingState.NotStarted.INSTANCE);
        this._sharingState = MutableStateFlow;
        this.sharingState = FlowKt.asStateFlow(MutableStateFlow);
        this.uid = -1;
        this.packageName = "";
        this.initialDisplayId = -1;
    }

    public final MediaProjectionConfig getConfig() {
        return this.config;
    }

    public final IMediaProjection getOrCreateProjection(int i) {
        Integer num;
        IMediaProjection iMediaProjection = this.projection;
        if (iMediaProjection != null && (num = this.authorizedDisplayId) != null && i == num.intValue()) {
            return iMediaProjection;
        }
        IMediaProjection iMediaProjectionCreateOrReuseProjection = this.mediaProjectionHelper.createOrReuseProjection(this.uid, this.packageName, this.reviewGrantedConsentRequired, i, 0);
        this.projection = iMediaProjectionCreateOrReuseProjection;
        this.authorizedDisplayId = Integer.valueOf(i);
        return iMediaProjectionCreateOrReuseProjection;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final StateFlow getSharingState() {
        return this.sharingState;
    }

    public final int getUid() {
        return this.uid;
    }

    public final void initialize(IMediaProjection iMediaProjection, boolean z, UserHandle userHandle, int i, String str, int i2, MediaProjectionConfig mediaProjectionConfig) {
        this.projection = iMediaProjection;
        this.authorizedDisplayId = iMediaProjection != null ? Integer.valueOf(i2) : null;
        this.reviewGrantedConsentRequired = z;
        this.hostUserHandle = userHandle;
        this.uid = i;
        this.packageName = str;
        this.initialDisplayId = i2;
        this.config = mediaProjectionConfig;
    }

    public final void onAppContentSharingApproved(int i, IAppContentProjectionCallback iAppContentProjectionCallback, boolean z) {
        try {
            IMediaProjection iMediaProjectionCreateProjectionForAppContent = ((MediaProjectionManager) this.context.getSystemService(MediaProjectionManager.class)).createProjectionForAppContent(this.uid, this.packageName, new IAppContentProjectionSession.Stub() { // from class: com.android.systemui.screencapture.sharescreen.domain.interactor.ShareScreenUiInteractor$onAppContentSharingApproved$appContentSession$1
                public void notifySessionStop() {
                    Log.d("ShareScreenUiInteractor", "App content projection session stopped by remote app.");
                    try {
                        IMediaProjection iMediaProjection = this.this$0.projection;
                        if (iMediaProjection != null) {
                            iMediaProjection.stop(1);
                        }
                    } catch (RemoteException e) {
                        Log.e("ShareScreenUiInteractor", "Failed to stop projection on session stop", e);
                    }
                    this.this$0._sharingState.setValue(ShareScreenUiInteractor.SharingState.Denied.INSTANCE);
                }
            }, i, z, iAppContentProjectionCallback);
            iMediaProjectionCreateProjectionForAppContent.getClass();
            this.projection = iMediaProjectionCreateProjectionForAppContent;
            this.authorizedDisplayId = Integer.valueOf(this.initialDisplayId);
            this.mediaProjectionHelper.setReviewedConsentIfNeeded(2, this.reviewGrantedConsentRequired, iMediaProjectionCreateProjectionForAppContent);
            this._sharingState.setValue(new SharingState.Approved(iMediaProjectionCreateProjectionForAppContent));
        } catch (Exception e) {
            Log.e(TAG, "Error granting projection permission for app content", e);
            this._sharingState.setValue(SharingState.Denied.INSTANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onAppSharingApproved(int r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.sharescreen.domain.interactor.ShareScreenUiInteractor.onAppSharingApproved(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onClose() {
        this.mediaProjectionHelper.setReviewedConsentIfNeeded(0, this.reviewGrantedConsentRequired, this.projection);
        this._sharingState.setValue(SharingState.Denied.INSTANCE);
    }

    public final void onDisplaySharingApproved(int i) {
        try {
            IMediaProjection orCreateProjection = getOrCreateProjection(i);
            this.mediaProjectionHelper.setReviewedConsentIfNeeded(1, this.reviewGrantedConsentRequired, orCreateProjection);
            this._sharingState.setValue(new SharingState.Approved(orCreateProjection));
        } catch (RemoteException e) {
            Log.e(TAG, "Error granting projection permission for display " + i, e);
            this._sharingState.setValue(SharingState.Denied.INSTANCE);
        }
    }
}
