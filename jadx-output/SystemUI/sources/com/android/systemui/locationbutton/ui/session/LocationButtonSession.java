package com.android.systemui.locationbutton.ui.session;

import android.app.PendingIntent;
import android.app.permissionui.ILocationButtonClient;
import android.app.permissionui.ILocationButtonSession;
import android.app.permissionui.LocationButtonRequest;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.ParcelableException;
import android.os.RemoteCallback;
import android.os.RemoteException;
import android.os.Trace;
import android.os.UserHandle;
import android.util.Log;
import android.util.Slog;
import android.util.StatsEvent;
import android.util.StatsLog;
import android.view.Display;
import android.view.SurfaceControlViewHost;
import android.view.WindowManager;
import android.window.TrustedPresentationThresholds;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.locationbutton.LocationButtonRenderService$onLocationButtonSessionCloseListener$1;
import com.android.systemui.locationbutton.domain.interactor.LocationButtonInteractor;
import com.android.systemui.locationbutton.shared.model.ButtonModel;
import com.android.systemui.locationbutton.ui.view.LocationButtonRootView;
import com.android.systemui.locationbutton.ui.viewmodel.LocationButtonViewModel;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.Unit;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocationButtonSession extends ILocationButtonSession.Stub implements IBinder.DeathRecipient {
    public static final int $stable = 8;
    public static final Companion Companion = new Companion();
    private static final boolean DEBUG;
    private static final String LOG_TAG = "LocationButtonSession";
    private static final float MIN_ALPHA_FOR_TRUSTED_PRESENTATION = 0.95f;
    private static final float MIN_FRACTION_RENDERED_FOR_TRUSTED_PRESENTATION = 0.95f;
    private static final int TRUSTED_PRESENTATION_STABILITY_MS = 200;
    private final Context context;
    private final int displayId;
    private final DisplayManager displayManager;
    private final Executor executor;
    private final LocationButtonInteractor interactor;
    private boolean isActive;
    private boolean isButtonUiInTrustedState;
    private final ILocationButtonClient locationButtonClient;
    private OnLocationButtonSessionCloseListener onLocationButtonSessionCloseListener;
    private final String packageName;
    private final int packageUid;
    private final int sessionId;
    private final SurfaceControlViewHost surfaceControlViewHost;
    private final SurfaceControlViewHost.SurfacePackage surfacePackage;
    private final Consumer<Boolean> trustedPresentationListener;
    private final LocationButtonViewModel.Factory viewModelFactory;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnLocationButtonSessionCloseListener {
        void onSessionClose(LocationButtonSession locationButtonSession);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.locationbutton.ui.session.LocationButtonSession$changeConfiguration$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Configuration $newConfig;
        public /* synthetic */ LocationButtonSession this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Trace.beginSection("LocationButtonSession#changeConfiguration");
            try {
                if (LocationButtonSession.DEBUG) {
                    Slog.d(LocationButtonSession.LOG_TAG, "changeConfiguration() for session " + this.this$0.sessionId + IssueRecordingState.TAG_TITLE_DELIMITER + this.$newConfig);
                }
                if (this.this$0.ensureActiveSession()) {
                    this.this$0.interactor.setConfiguration(this.this$0.sessionId, this.$newConfig, this.this$0.getContext().createDisplayContext(this.this$0.getDisplayManager().getDisplay(this.this$0.getDisplayId())).getResources().getDisplayMetrics().density);
                    LocationButtonSession.logAtom$default(this.this$0, 6, 0, 2, null);
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.locationbutton.ui.session.LocationButtonSession$close$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC14301 implements Runnable {
        public /* synthetic */ LocationButtonSession this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Trace.beginSection("LocationButtonSession#close");
            try {
                if (this.this$0.isActive()) {
                    LocationButtonSession.logAtom$default(this.this$0, 2, 0, 2, null);
                    this.this$0.setActive(false);
                    this.this$0.windowManager.unregisterTrustedPresentationListener(this.this$0.trustedPresentationListener);
                    this.this$0.surfaceControlViewHost.release();
                    try {
                        this.this$0.getLocationButtonClient().asBinder().unlinkToDeath(this.this$0, 0);
                    } catch (NoSuchElementException unused) {
                    }
                    this.this$0.interactor.removeButtonState(this.this$0.sessionId);
                    OnLocationButtonSessionCloseListener onLocationButtonSessionCloseListener = this.this$0.onLocationButtonSessionCloseListener;
                    if (onLocationButtonSessionCloseListener != null) {
                        ((LocationButtonRenderService$onLocationButtonSessionCloseListener$1) onLocationButtonSessionCloseListener).onSessionClose(this.this$0);
                    }
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.locationbutton.ui.session.LocationButtonSession$resize$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC14311 implements Runnable {
        public /* synthetic */ int $height;
        public /* synthetic */ int $width;
        public /* synthetic */ LocationButtonSession this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Trace.beginSection("LocationButtonSession#resize");
            try {
                if (LocationButtonSession.DEBUG) {
                    Slog.d(LocationButtonSession.LOG_TAG, "resize() called for session " + this.this$0.sessionId + IssueRecordingState.TAG_TITLE_DELIMITER + this.$width + " x " + this.$height);
                }
                if (this.this$0.ensureActiveSession()) {
                    this.this$0.interactor.setSize(this.this$0.sessionId, this.$width, this.$height);
                    ButtonModel buttonState = this.this$0.interactor.getButtonState(this.this$0.sessionId);
                    if (buttonState == null) {
                        return;
                    }
                    if (LocationButtonSession.DEBUG) {
                        Slog.d(LocationButtonSession.LOG_TAG, "relayout() session " + this.this$0.sessionId + " to validated size: " + buttonState.getWidth() + " x " + buttonState.getHeight());
                    }
                    this.this$0.surfaceControlViewHost.relayout(buttonState.getWidth(), buttonState.getHeight());
                    LocationButtonSession.logAtom$default(this.this$0, 4, 0, 2, null);
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.locationbutton.ui.session.LocationButtonSession$setCornerRadius$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC14321 implements Runnable {
        public /* synthetic */ float $cornerRadius;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ LocationButtonSession this$0;

        public /* synthetic */ RunnableC14321(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (LocationButtonSession.DEBUG) {
                        Slog.d(LocationButtonSession.LOG_TAG, "setCornerRadius() for session " + this.this$0.sessionId + IssueRecordingState.TAG_TITLE_DELIMITER + this.$cornerRadius);
                    }
                    if (this.this$0.ensureActiveSession()) {
                        this.this$0.interactor.setCornerRadius(this.$cornerRadius, this.this$0.sessionId);
                        LocationButtonSession.logAtom$default(this.this$0, 7, 0, 2, null);
                        break;
                    }
                    break;
                default:
                    if (LocationButtonSession.DEBUG) {
                        Slog.d(LocationButtonSession.LOG_TAG, "setPressedCornerRadius() for session " + this.this$0.sessionId + IssueRecordingState.TAG_TITLE_DELIMITER + this.$cornerRadius);
                    }
                    if (this.this$0.ensureActiveSession()) {
                        this.this$0.interactor.setPressedCornerRadius(this.$cornerRadius, this.this$0.sessionId);
                        LocationButtonSession.logAtom$default(this.this$0, 8, 0, 2, null);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.locationbutton.ui.session.LocationButtonSession$setIconTint$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC14331 implements Runnable {
        public /* synthetic */ int $color;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ LocationButtonSession this$0;

        public /* synthetic */ RunnableC14331(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (LocationButtonSession.DEBUG) {
                        Slog.d(LocationButtonSession.LOG_TAG, "setIconTint() for session " + this.this$0.sessionId + ": #" + Integer.toHexString(this.$color));
                    }
                    if (this.this$0.ensureActiveSession()) {
                        this.this$0.interactor.setIconTint(this.this$0.sessionId, this.$color);
                        LocationButtonSession.logAtom$default(this.this$0, 11, 0, 2, null);
                        break;
                    }
                    break;
                case 1:
                    if (this.this$0.ensureActiveSession()) {
                        this.this$0.interactor.setBackgroundColor(this.this$0.sessionId, ColorUtils.setAlphaComponent(this.$color, 255));
                        LocationButtonSession.logAtom$default(this.this$0, 10, 0, 2, null);
                        break;
                    }
                    break;
                case 2:
                    if (LocationButtonSession.DEBUG) {
                        Slog.d(LocationButtonSession.LOG_TAG, "setStrokeColor() for session " + this.this$0.sessionId + ": #" + Integer.toHexString(this.$color));
                    }
                    if (this.this$0.ensureActiveSession()) {
                        this.this$0.interactor.setStrokeColor(this.this$0.sessionId, this.$color);
                        LocationButtonSession.logAtom$default(this.this$0, 13, 0, 2, null);
                        break;
                    }
                    break;
                case 3:
                    if (LocationButtonSession.DEBUG) {
                        Slog.d(LocationButtonSession.LOG_TAG, "setStrokeWidth() for session " + this.this$0.sessionId + IssueRecordingState.TAG_TITLE_DELIMITER + this.$color);
                    }
                    if (this.this$0.ensureActiveSession()) {
                        this.this$0.interactor.setStrokeWidth(this.this$0.sessionId, this.$color);
                        LocationButtonSession.logAtom$default(this.this$0, 14, 0, 2, null);
                        break;
                    }
                    break;
                case 4:
                    if (LocationButtonSession.DEBUG) {
                        Slog.d(LocationButtonSession.LOG_TAG, "setTextColor() for session " + this.this$0.sessionId + ": #" + Integer.toHexString(this.$color));
                    }
                    if (this.this$0.ensureActiveSession()) {
                        this.this$0.interactor.setTextColor(this.this$0.sessionId, this.$color);
                        LocationButtonSession.logAtom$default(this.this$0, 9, 0, 2, null);
                        break;
                    }
                    break;
                default:
                    if (LocationButtonSession.DEBUG) {
                        Slog.d(LocationButtonSession.LOG_TAG, "setTextType() for session " + this.this$0.sessionId + IssueRecordingState.TAG_TITLE_DELIMITER + this.$color);
                    }
                    if (this.this$0.ensureActiveSession()) {
                        this.this$0.interactor.setTextType(this.this$0.sessionId, this.$color);
                        LocationButtonSession.logAtom$default(this.this$0, 12, 0, 2, null);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC14341 implements Runnable {
        public /* synthetic */ int $bottom;
        public /* synthetic */ int $left;
        public /* synthetic */ int $right;
        public /* synthetic */ int $top;
        public /* synthetic */ LocationButtonSession this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (LocationButtonSession.DEBUG) {
                int i = this.this$0.sessionId;
                int i2 = this.$left;
                int i3 = this.$top;
                int i4 = this.$right;
                int i5 = this.$bottom;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("setPadding() for session ", i, i2, IssueRecordingState.TAG_TITLE_DELIMITER, ", ");
                RectList$$ExternalSyntheticOutline0.m(i3, i4, ", ", ", ", sbM);
                LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(i5, LocationButtonSession.LOG_TAG, sbM);
            }
            if (this.this$0.ensureActiveSession()) {
                this.this$0.interactor.setPadding(this.this$0.sessionId, this.$left, this.$top, this.$right, this.$bottom);
                LocationButtonSession.logAtom$default(this.this$0, 5, 0, 2, null);
            }
        }
    }

    static {
        DEBUG = Build.IS_DEBUGGABLE || Log.isLoggable(LOG_TAG, 3);
    }

    public LocationButtonSession(Context context, IBinder iBinder, int i, String str, int i2, LocationButtonRequest locationButtonRequest, ILocationButtonClient iLocationButtonClient, Executor executor, LocationButtonInteractor locationButtonInteractor, LocationButtonViewModel.Factory factory, int i3) throws RemoteException {
        this.context = context;
        this.displayId = i;
        this.packageName = str;
        this.packageUid = i2;
        this.locationButtonClient = iLocationButtonClient;
        this.executor = executor;
        this.interactor = locationButtonInteractor;
        this.viewModelFactory = factory;
        this.sessionId = i3;
        Object systemService = context.getSystemService((Class<Object>) DisplayManager.class);
        systemService.getClass();
        DisplayManager displayManager = (DisplayManager) systemService;
        this.displayManager = displayManager;
        Object systemService2 = context.getSystemService((Class<Object>) WindowManager.class);
        systemService2.getClass();
        this.windowManager = (WindowManager) systemService2;
        LocationButtonSession$trustedPresentationListener$1 locationButtonSession$trustedPresentationListener$1 = new LocationButtonSession$trustedPresentationListener$1();
        locationButtonSession$trustedPresentationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.trustedPresentationListener = locationButtonSession$trustedPresentationListener$1;
        if (DEBUG) {
            Slog.d(LOG_TAG, "Creating new location button session " + i3 + " for request: " + locationButtonRequest);
        }
        Display display = displayManager.getDisplay(i);
        if (display == null) {
            Path$$ExternalSyntheticBUOutline0.m("Invalid display Id, display must not be null.");
            throw null;
        }
        locationButtonInteractor.setButtonState(i3, locationButtonRequest, context.createDisplayContext(display).getResources().getDisplayMetrics().density);
        SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(context, display, iBinder);
        this.surfaceControlViewHost = surfaceControlViewHost;
        setupComposeView();
        registerTrustedPresentationListener();
        linkToDeath();
        logAtom$default(this, 1, 0, 2, null);
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isExpRegion()) {
            OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusLocationButtonStatisticUtil().trackButtonShow(context, str);
        }
        SurfaceControlViewHost.SurfacePackage surfacePackage = surfaceControlViewHost.getSurfacePackage();
        surfacePackage.getClass();
        this.surfacePackage = surfacePackage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ensureActiveSession() {
        if (this.isActive) {
            return true;
        }
        Slog.w(LOG_TAG, "Session is already closed, can't use a closed session.");
        try {
            this.locationButtonClient.onSessionError(new ParcelableException(new IllegalStateException("Attempted to use a session that has already been closed.")));
            return false;
        } catch (RemoteException e) {
            Slog.w(LOG_TAG, "ensureActiveSession: Failed to notify client of closed session.", e);
            return false;
        }
    }

    private final void handleLocationButtonClick() {
        Trace.beginSection("LocationButtonSession#handleLocationButtonClick");
        try {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isExpRegion()) {
                OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusLocationButtonStatisticUtil().trackButtonClick(this.context, this.packageName);
            }
        } finally {
        }
        if (!this.isButtonUiInTrustedState) {
            Slog.w(LOG_TAG, "Location button clicked, but ui state not trusted.");
            logAtom(3, 2);
            return;
        }
        if (DEBUG) {
            Slog.d(LOG_TAG, "Location button clicked...");
        }
        if (this.context.checkPermission("android.permission.ACCESS_FINE_LOCATION", -1, this.packageUid) == 0) {
            logAtom(3, 3);
            try {
                this.locationButtonClient.onPermissionsResult(true);
            } catch (RemoteException e) {
                Slog.e(LOG_TAG, "Client died or failed to send permission result, close session.", e);
                close();
            }
            return;
        }
        logAtom(3, 1);
        LocationButtonSession$handleLocationButtonClick$remoteCallback$1 locationButtonSession$handleLocationButtonClick$remoteCallback$1 = new LocationButtonSession$handleLocationButtonClick$remoteCallback$1();
        locationButtonSession$handleLocationButtonClick$remoteCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        Parcelable remoteCallback = new RemoteCallback(locationButtonSession$handleLocationButtonClick$remoteCallback$1);
        Context contextCreateContextAsUser = this.context.createContextAsUser(UserHandle.getUserHandleForUid(this.packageUid), 0);
        Intent intent = new Intent("android.app.permissionui.action.REQUEST_LOCATION_BUTTON_PERMISSIONS");
        intent.setPackage(this.context.getPackageManager().getPermissionControllerPackageName());
        intent.putExtra("android.intent.extra.PACKAGE_NAME", this.packageName);
        intent.putExtra("android.intent.extra.REMOTE_CALLBACK", remoteCallback);
        try {
            this.locationButtonClient.onRequestPermissions(PendingIntent.getActivity(contextCreateContextAsUser, 0, intent, 1140850688));
        } catch (RemoteException e2) {
            Slog.e(LOG_TAG, "Client died or failed to respond on button click, close session.", e2);
            close();
        }
        return;
        Trace.endSection();
    }

    private final void linkToDeath() throws RemoteException {
        try {
            this.locationButtonClient.asBinder().linkToDeath(this, 0);
            this.isActive = true;
        } catch (RemoteException e) {
            Slog.e(LOG_TAG, "Client died, closing new session.", e);
            close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logAtom(int i, int i2) {
        ButtonModel buttonState = this.interactor.getButtonState(this.sessionId);
        if (buttonState == null) {
            Slog.w(LOG_TAG, "model not found for session " + this.sessionId);
            return;
        }
        int i3 = this.packageUid;
        int i4 = this.sessionId;
        int textType = buttonState.getTextType();
        int validationFlags = buttonState.getValidationFlags();
        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
        builderNewBuilder.setAtomId(1319);
        builderNewBuilder.writeInt(i3);
        builderNewBuilder.addBooleanAnnotation((byte) 1, true);
        builderNewBuilder.writeInt(i4);
        builderNewBuilder.writeInt(i);
        builderNewBuilder.writeInt(i2);
        builderNewBuilder.writeInt(textType);
        builderNewBuilder.writeInt(validationFlags);
        builderNewBuilder.usePooledBuffer();
        StatsLog.write(builderNewBuilder.build());
    }

    public static /* synthetic */ void logAtom$default(LocationButtonSession locationButtonSession, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        locationButtonSession.logAtom(i, i2);
    }

    private final void registerTrustedPresentationListener() {
        this.windowManager.registerTrustedPresentationListener(this.surfaceControlViewHost.getWindowToken().asBinder(), new TrustedPresentationThresholds(0.95f, 0.95f, 200), this.executor, this.trustedPresentationListener);
    }

    private final void setupComposeView() {
        Trace.beginSection("LocationButtonSession#setupComposeView");
        try {
            ButtonModel buttonState = this.interactor.getButtonState(this.sessionId);
            if (buttonState == null) {
                return;
            }
            LocationButtonRootView locationButtonRootView = new LocationButtonRootView(this.context);
            ComposeView composeView = new ComposeView(this.context, null, 0, 6, null);
            locationButtonRootView.addView(composeView);
            LocationButtonSession$$ExternalSyntheticLambda1 locationButtonSession$$ExternalSyntheticLambda1 = new LocationButtonSession$$ExternalSyntheticLambda1();
            locationButtonSession$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-693712618, true, locationButtonSession$$ExternalSyntheticLambda1));
            this.surfaceControlViewHost.setView(locationButtonRootView, buttonState.getWidth(), buttonState.getHeight());
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit setupComposeView$lambda$4(com.android.systemui.locationbutton.ui.session.LocationButtonSession r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            r0 = r12 & 3
            r1 = 2
            if (r0 == r1) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            r1 = r12 & 1
            boolean r0 = r11.shouldExecute(r0, r1)
            if (r0 == 0) goto L57
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1f
            r0 = -1
            java.lang.String r1 = "com.android.systemui.locationbutton.ui.session.LocationButtonSession.setupComposeView.<anonymous> (LocationButtonSession.kt:170)"
            r2 = -693712618(0xffffffffd6a6c916, float:-9.169129E13)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r12, r0, r1)
        L1f:
            com.android.systemui.locationbutton.ui.viewmodel.LocationButtonViewModel$Factory r3 = r10.viewModelFactory
            int r4 = r10.sessionId
            boolean r12 = r11.changedInstance(r10)
            java.lang.Object r0 = r11.rememberedValue()
            if (r12 != 0) goto L35
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r0 != r12) goto L42
        L35:
            com.android.systemui.locationbutton.ui.session.LocationButtonSession$$ExternalSyntheticLambda0 r0 = new com.android.systemui.locationbutton.ui.session.LocationButtonSession$$ExternalSyntheticLambda0
            r0.<init>()
            r0.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r0)
        L42:
            r5 = r0
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r8 = 0
            r9 = 8
            r6 = 0
            r7 = r11
            com.android.systemui.locationbutton.ui.compose.LocationButtonKt.LocationButton(r3, r4, r5, r6, r7, r8, r9)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L5b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L5b
        L57:
            r7 = r11
            r7.skipToGroupEnd()
        L5b:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.locationbutton.ui.session.LocationButtonSession.setupComposeView$lambda$4(com.android.systemui.locationbutton.ui.session.LocationButtonSession, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComposeView$lambda$4$lambda$3$lambda$2(LocationButtonSession locationButtonSession) {
        locationButtonSession.handleLocationButtonClick();
        return Unit.INSTANCE;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        close();
    }

    public void changeConfiguration(Configuration configuration) {
        Executor executor = this.executor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$newConfig = configuration;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public void close() {
        Executor executor = this.executor;
        RunnableC14301 runnableC14301 = new RunnableC14301();
        runnableC14301.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14301);
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final DisplayManager getDisplayManager() {
        return this.displayManager;
    }

    public final Executor getExecutor() {
        return this.executor;
    }

    public final ILocationButtonClient getLocationButtonClient() {
        return this.locationButtonClient;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getPackageUid() {
        return this.packageUid;
    }

    public final SurfaceControlViewHost.SurfacePackage getSurfacePackage() {
        return this.surfacePackage;
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public void resize(int i, int i2) {
        Executor executor = this.executor;
        RunnableC14311 runnableC14311 = new RunnableC14311();
        runnableC14311.this$0 = this;
        runnableC14311.$width = i;
        runnableC14311.$height = i2;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14311);
    }

    public final void setActive(boolean z) {
        this.isActive = z;
    }

    public void setBackgroundColor(int i) {
        if (DEBUG) {
            Slog.d(LOG_TAG, "setBackgroundColor() for session " + this.sessionId + ": #" + Integer.toHexString(i));
        }
        Executor executor = this.executor;
        RunnableC14331 runnableC14331 = new RunnableC14331(1);
        runnableC14331.this$0 = this;
        runnableC14331.$color = i;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14331);
    }

    public void setCornerRadius(float f) {
        Executor executor = this.executor;
        RunnableC14321 runnableC14321 = new RunnableC14321(0);
        runnableC14321.this$0 = this;
        runnableC14321.$cornerRadius = f;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14321);
    }

    public void setIconTint(int i) {
        Executor executor = this.executor;
        RunnableC14331 runnableC14331 = new RunnableC14331(0);
        runnableC14331.this$0 = this;
        runnableC14331.$color = i;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14331);
    }

    public final void setOnLocationButtonSessionCloseListener(OnLocationButtonSessionCloseListener onLocationButtonSessionCloseListener) {
        this.onLocationButtonSessionCloseListener = onLocationButtonSessionCloseListener;
    }

    public void setPadding(int i, int i2, int i3, int i4) {
        Executor executor = this.executor;
        RunnableC14341 runnableC14341 = new RunnableC14341();
        runnableC14341.this$0 = this;
        runnableC14341.$left = i;
        runnableC14341.$top = i2;
        runnableC14341.$right = i3;
        runnableC14341.$bottom = i4;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14341);
    }

    public void setPressedCornerRadius(float f) {
        Executor executor = this.executor;
        RunnableC14321 runnableC14321 = new RunnableC14321(1);
        runnableC14321.this$0 = this;
        runnableC14321.$cornerRadius = f;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14321);
    }

    public void setStrokeColor(int i) {
        Executor executor = this.executor;
        RunnableC14331 runnableC14331 = new RunnableC14331(2);
        runnableC14331.this$0 = this;
        runnableC14331.$color = i;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14331);
    }

    public void setStrokeWidth(int i) {
        Executor executor = this.executor;
        RunnableC14331 runnableC14331 = new RunnableC14331(3);
        runnableC14331.this$0 = this;
        runnableC14331.$color = i;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14331);
    }

    public void setTextColor(int i) {
        Executor executor = this.executor;
        RunnableC14331 runnableC14331 = new RunnableC14331(4);
        runnableC14331.this$0 = this;
        runnableC14331.$color = i;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14331);
    }

    public void setTextType(int i) {
        Executor executor = this.executor;
        RunnableC14331 runnableC14331 = new RunnableC14331(5);
        runnableC14331.this$0 = this;
        runnableC14331.$color = i;
        VarHandle.storeStoreFence();
        executor.execute(runnableC14331);
    }
}
