package com.oplus.systemui.notification.row.menupanel.session;

import android.util.Log;
import android.view.View;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacement;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuShowRequest;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManager;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OverlayMenuSessionController {
    private static final String CAUSE_ALREADY_SHOWING = "already_showing";
    private static final String CAUSE_SHOW_ABANDONED = "show_abandoned";
    private static final String CAUSE_WINDOW_INSET = "window_inset";
    public static final Companion Companion = new Companion();
    private static final String TAG = "OverlayMenuSession";
    private OverlayMenuTrack activeTrack;
    public boolean closing;
    private OverlayMenuPrepare currentPrepare;
    private OverlayMenuSessionRequest currentRequest;
    private OverlayMenuViewManager currentView;
    private final Lazy customView;
    private Function0 hideEndCallbacks;
    private final Lazy notificationView;
    private final Set<OverlayMenuPolicy> policies;
    private OverlayMenuSessionRequest replayAfterClose;
    public int showGeneration;
    private SessionPhase sessionPhase = SessionPhase.IDLE;
    private List<? extends OverlayMenuPolicy> watchingPolicies = CollectionsKt__CollectionsKt.emptyList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class SessionPhase {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SessionPhase[] $VALUES;
        public static final SessionPhase IDLE;
        public static final SessionPhase PENDING;
        public static final SessionPhase SHOWING;

        static {
            SessionPhase sessionPhase = new SessionPhase("IDLE", 0);
            IDLE = sessionPhase;
            SessionPhase sessionPhase2 = new SessionPhase("PENDING", 1);
            PENDING = sessionPhase2;
            SessionPhase sessionPhase3 = new SessionPhase("SHOWING", 2);
            SHOWING = sessionPhase3;
            SessionPhase[] sessionPhaseArr = {sessionPhase, sessionPhase2, sessionPhase3};
            $VALUES = sessionPhaseArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sessionPhaseArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SessionPhase valueOf(String str) {
            return (SessionPhase) Enum.valueOf(SessionPhase.class, str);
        }

        public static SessionPhase[] values() {
            return (SessionPhase[]) $VALUES.clone();
        }
    }

    public static Unit $r8$lambda$7U1gVxOEVacgm2baTdWRlBDJklw(OverlayMenuSessionController overlayMenuSessionController, OverlayMenuSessionRequest overlayMenuSessionRequest, OverlayMenuViewManager overlayMenuViewManager, int i) {
        if (overlayMenuSessionController.currentView != overlayMenuViewManager) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OverlayMenuSession-->".concat("view closed after session changed generation=" + i + " request=" + requestSummary(overlayMenuSessionRequest)));
            }
            overlayMenuSessionRequest.getOnOverlayClosed().invoke();
        } else {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OverlayMenuSession-->".concat("view closed generation=" + i + " request=" + requestSummary(overlayMenuSessionRequest)));
            }
            overlayMenuSessionController.finishClosed(overlayMenuSessionRequest);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$w-FgiJNMwJsa4PTWCcPlNIDspo0, reason: not valid java name */
    public static Unit m10340$r8$lambda$wFgiJNMwJsa4PTWCcPlNIDspo0(OverlayMenuSessionController overlayMenuSessionController, OverlayMenuSessionRequest overlayMenuSessionRequest, int i) {
        if (i == overlayMenuSessionController.showGeneration) {
            overlayMenuSessionController.sessionPhase = SessionPhase.SHOWING;
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("view shown generation=", i, " request=", requestSummary(overlayMenuSessionRequest)), null, 8);
            overlayMenuSessionRequest.getOnShown().invoke();
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("view shown ignored generation=", i, overlayMenuSessionController.showGeneration, " currentGeneration=", "OverlayMenuSession-->"));
        }
        return Unit.INSTANCE;
    }

    public OverlayMenuSessionController(Lazy lazy, Lazy lazy2, Set<OverlayMenuPolicy> set) {
        this.notificationView = lazy;
        this.customView = lazy2;
        this.policies = set;
    }

    public static final void access$onPrepareFailed(OverlayMenuSessionController overlayMenuSessionController, OverlayMenuSessionRequest overlayMenuSessionRequest, int i, String str) {
        if (i == overlayMenuSessionController.showGeneration && overlayMenuSessionController.sessionPhase != SessionPhase.IDLE) {
            String strRequestSummary = requestSummary(overlayMenuSessionRequest);
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "prepare failed cause=", str, " generation=", " request=");
            sbM4621m.append(strRequestSummary);
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM4621m.toString(), null, 8);
            overlayMenuSessionController.requestHide(str, false, null);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            int i2 = overlayMenuSessionController.showGeneration;
            SessionPhase sessionPhase = overlayMenuSessionController.sessionPhase;
            StringBuilder sbM4621m2 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "prepare failed ignored cause=", str, " generation=", " currentGeneration=");
            sbM4621m2.append(i2);
            sbM4621m2.append(" sessionPhase=");
            sbM4621m2.append(sessionPhase);
            Log.d("SystemUi--Notification", "OverlayMenuSession-->".concat(sbM4621m2.toString()));
        }
    }

    public static final void access$onPrepareReady(OverlayMenuSessionController overlayMenuSessionController, OverlayMenuSessionRequest overlayMenuSessionRequest, int i) {
        OverlayMenuViewManager overlayMenuViewManager;
        if (i != overlayMenuSessionController.showGeneration || overlayMenuSessionController.sessionPhase != SessionPhase.PENDING) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                int i2 = overlayMenuSessionController.showGeneration;
                SessionPhase sessionPhase = overlayMenuSessionController.sessionPhase;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("prepare ready ignored generation=", i, i2, " currentGeneration=", " sessionPhase=");
                sbM.append(sessionPhase);
                Log.d("SystemUi--Notification", "OverlayMenuSession-->".concat(sbM.toString()));
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OverlayMenuSession-->".concat("prepare ready generation=" + i + " request=" + requestSummary(overlayMenuSessionRequest)));
        }
        OverlayMenuPhase overlayMenuPhase = OverlayMenuPhase.AFTER_WAIT;
        String strDenyReason = overlayMenuSessionController.denyReason(sessionContext(overlayMenuSessionRequest, overlayMenuPhase));
        int i3 = 0;
        if (strDenyReason != null) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "requestShow deny phase=" + overlayMenuPhase + " cause=" + strDenyReason + " generation=" + i, null, 8);
            overlayMenuSessionController.requestHide(strDenyReason, false, null);
            return;
        }
        int iOrdinal = overlayMenuSessionRequest.getTrack().ordinal();
        int i4 = 1;
        if (iOrdinal == 0) {
            overlayMenuViewManager = (OverlayMenuViewManager) overlayMenuSessionController.notificationView.get();
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            overlayMenuViewManager = (OverlayMenuViewManager) overlayMenuSessionController.customView.get();
        }
        overlayMenuSessionController.currentView = overlayMenuViewManager;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(requestSummary(overlayMenuSessionRequest), "OverlayMenuSession-->", "SystemUi--Notification", KeyguardLogger$$ExternalSyntheticOutline0.m(i, "attachView generation=", " view=", overlayMenuViewManager.getClass().getSimpleName(), " request="));
        }
        View originView = overlayMenuSessionRequest.getOriginView();
        OverlayMenuPlacement placement = overlayMenuSessionRequest.getPlacement();
        List<PopupListItem> items = overlayMenuSessionRequest.getItems();
        Function1 onItemClick = overlayMenuSessionRequest.getOnItemClick();
        Function0 onOutsideClick = overlayMenuSessionRequest.getOnOutsideClick();
        OverlayMenuSessionController$$ExternalSyntheticLambda3 overlayMenuSessionController$$ExternalSyntheticLambda3 = new OverlayMenuSessionController$$ExternalSyntheticLambda3();
        overlayMenuSessionController$$ExternalSyntheticLambda3.f$0 = overlayMenuSessionController;
        VarHandle.storeStoreFence();
        OverlayMenuSessionController$$ExternalSyntheticLambda4 overlayMenuSessionController$$ExternalSyntheticLambda4 = new OverlayMenuSessionController$$ExternalSyntheticLambda4(i3);
        overlayMenuSessionController$$ExternalSyntheticLambda4.f$0 = overlayMenuSessionController;
        overlayMenuSessionController$$ExternalSyntheticLambda4.f$1 = overlayMenuSessionRequest;
        overlayMenuSessionController$$ExternalSyntheticLambda4.f$2 = i;
        VarHandle.storeStoreFence();
        OverlayMenuSessionController$$ExternalSyntheticLambda4 overlayMenuSessionController$$ExternalSyntheticLambda42 = new OverlayMenuSessionController$$ExternalSyntheticLambda4(i4);
        overlayMenuSessionController$$ExternalSyntheticLambda42.f$0 = overlayMenuSessionController;
        overlayMenuSessionController$$ExternalSyntheticLambda42.f$1 = overlayMenuSessionRequest;
        overlayMenuSessionController$$ExternalSyntheticLambda42.f$2 = i;
        VarHandle.storeStoreFence();
        boolean hapticFeedbackOnShown = overlayMenuSessionRequest.getHapticFeedbackOnShown();
        OverlayMenuSessionController$$ExternalSyntheticLambda4 overlayMenuSessionController$$ExternalSyntheticLambda43 = new OverlayMenuSessionController$$ExternalSyntheticLambda4(2);
        overlayMenuSessionController$$ExternalSyntheticLambda43.f$0 = overlayMenuSessionController;
        overlayMenuSessionController$$ExternalSyntheticLambda43.f$1 = overlayMenuSessionRequest;
        overlayMenuSessionController$$ExternalSyntheticLambda43.f$2 = i;
        VarHandle.storeStoreFence();
        OverlayMenuSessionController$$ExternalSyntheticLambda7 overlayMenuSessionController$$ExternalSyntheticLambda7 = new OverlayMenuSessionController$$ExternalSyntheticLambda7();
        overlayMenuSessionController$$ExternalSyntheticLambda7.f$0 = overlayMenuSessionController;
        overlayMenuSessionController$$ExternalSyntheticLambda7.f$1 = overlayMenuSessionRequest;
        overlayMenuSessionController$$ExternalSyntheticLambda7.f$2 = overlayMenuViewManager;
        overlayMenuSessionController$$ExternalSyntheticLambda7.f$3 = i;
        VarHandle.storeStoreFence();
        overlayMenuViewManager.show(new OverlayMenuShowRequest(originView, placement, items, onItemClick, onOutsideClick, overlayMenuSessionController$$ExternalSyntheticLambda3, overlayMenuSessionController$$ExternalSyntheticLambda4, overlayMenuSessionController$$ExternalSyntheticLambda42, hapticFeedbackOnShown, overlayMenuSessionController$$ExternalSyntheticLambda43, overlayMenuSessionController$$ExternalSyntheticLambda7));
    }

    public static String requestSummary(OverlayMenuSessionRequest overlayMenuSessionRequest) {
        if (overlayMenuSessionRequest == null) {
            return PersonalityData.NONE_LIVE_CLOCK;
        }
        return "track=" + overlayMenuSessionRequest.getTrack() + ",placement=" + overlayMenuSessionRequest.getPlacement() + ",host=" + overlayMenuSessionRequest.getHostHint() + ",items=" + overlayMenuSessionRequest.getItems().size();
    }

    public static OverlayMenuSessionContext sessionContext(OverlayMenuSessionRequest overlayMenuSessionRequest, OverlayMenuPhase overlayMenuPhase) {
        return new OverlayMenuSessionContext(overlayMenuSessionRequest.getTrack(), overlayMenuSessionRequest.getPlacement(), overlayMenuSessionRequest.getHostHint(), overlayMenuSessionRequest.getOriginView(), overlayMenuSessionRequest.getItems(), overlayMenuPhase);
    }

    public final String denyReason(OverlayMenuSessionContext overlayMenuSessionContext) {
        for (OverlayMenuPolicy overlayMenuPolicy : this.policies) {
            if (overlayMenuPolicy.appliesTo(overlayMenuSessionContext)) {
                OverlayMenuGateResult overlayMenuGateResultCanAllowShow = overlayMenuPolicy.canAllowShow(overlayMenuSessionContext);
                if (overlayMenuGateResultCanAllowShow instanceof OverlayMenuGateResult.Deny) {
                    return ((OverlayMenuGateResult.Deny) overlayMenuGateResultCanAllowShow).getReason();
                }
            }
        }
        return null;
    }

    public final void finishClosed(OverlayMenuSessionRequest overlayMenuSessionRequest) {
        if (this.currentRequest != overlayMenuSessionRequest && this.sessionPhase != SessionPhase.IDLE) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                String strRequestSummary = requestSummary(overlayMenuSessionRequest);
                String strRequestSummary2 = requestSummary(this.currentRequest);
                SessionPhase sessionPhase = this.sessionPhase;
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("finishClosed ignored stale request=", strRequestSummary, " current=", strRequestSummary2, " sessionPhase=");
                sbM.append(sessionPhase);
                Log.d("SystemUi--Notification", "OverlayMenuSession-->".concat(sbM.toString()));
            }
            if (overlayMenuSessionRequest != null) {
                overlayMenuSessionRequest.getOnOverlayClosed().invoke();
                return;
            }
            return;
        }
        SessionPhase sessionPhase2 = this.sessionPhase;
        SessionPhase sessionPhase3 = SessionPhase.IDLE;
        if (sessionPhase2 == sessionPhase3 && this.currentView == null && !this.closing) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OverlayMenuSession-->finishClosed ignored already idle");
                return;
            }
            return;
        }
        String strRequestSummary3 = requestSummary(overlayMenuSessionRequest);
        int i = this.showGeneration;
        boolean z = this.replayAfterClose != null;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "session closed request=", strRequestSummary3, " generation=", " replay=");
        sbM4621m.append(z);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM4621m.toString(), null, 8);
        stopWatching();
        this.currentView = null;
        this.currentRequest = null;
        this.currentPrepare = null;
        this.activeTrack = null;
        this.sessionPhase = sessionPhase3;
        this.closing = false;
        OverlayMenuSessionRequest overlayMenuSessionRequest2 = this.replayAfterClose;
        this.replayAfterClose = null;
        if (overlayMenuSessionRequest2 == null) {
            if (overlayMenuSessionRequest != null) {
                overlayMenuSessionRequest.getOnOverlayClosed().invoke();
            }
            Function0 function0 = this.hideEndCallbacks;
            this.hideEndCallbacks = null;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OverlayMenuSession-->".concat("session replay request=".concat(requestSummary(overlayMenuSessionRequest2))));
        }
        Function0 function02 = this.hideEndCallbacks;
        this.hideEndCallbacks = null;
        if (function02 != null) {
            function02.invoke();
        }
        if (requestShow(overlayMenuSessionRequest2, NoopPrepare.INSTANCE)) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "session replay denied request=".concat(requestSummary(overlayMenuSessionRequest2)), null, 8);
        overlayMenuSessionRequest2.getOnOverlayClosed().invoke();
    }

    public final boolean isShowing(OverlayMenuTrack overlayMenuTrack) {
        return isShowing() && this.activeTrack == overlayMenuTrack;
    }

    public final void requestHide(String str, boolean z, Function0 function0) {
        SessionPhase sessionPhase = this.sessionPhase;
        SessionPhase sessionPhase2 = SessionPhase.IDLE;
        if (sessionPhase == sessionPhase2) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (function0 != null) {
            Function0 function02 = this.hideEndCallbacks;
            OverlayMenuSessionController$$ExternalSyntheticLambda1 overlayMenuSessionController$$ExternalSyntheticLambda1 = new OverlayMenuSessionController$$ExternalSyntheticLambda1();
            overlayMenuSessionController$$ExternalSyntheticLambda1.f$0 = function02;
            overlayMenuSessionController$$ExternalSyntheticLambda1.f$1 = function0;
            VarHandle.storeStoreFence();
            this.hideEndCallbacks = overlayMenuSessionController$$ExternalSyntheticLambda1;
        }
        if (this.closing) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                String strRequestSummary = requestSummary(this.currentRequest);
                SessionPhase sessionPhase3 = this.sessionPhase;
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("requestHide joined cause=", str, " animated=", z, " request=");
                sbM.append(strRequestSummary);
                sbM.append(" sessionPhase=");
                sbM.append(sessionPhase3);
                Log.d("SystemUi--Notification", "OverlayMenuSession-->".concat(sbM.toString()));
                return;
            }
            return;
        }
        String strRequestSummary2 = requestSummary(this.currentRequest);
        SessionPhase sessionPhase4 = this.sessionPhase;
        int i = this.showGeneration;
        StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("requestHide cause=", str, " animated=", z, " request=");
        sbM2.append(strRequestSummary2);
        sbM2.append(" sessionPhase=");
        sbM2.append(sessionPhase4);
        sbM2.append(" generation=");
        sbM2.append(i);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM2.toString(), null, 8);
        this.showGeneration++;
        OverlayMenuPrepare overlayMenuPrepare = this.currentPrepare;
        if (overlayMenuPrepare != null) {
            overlayMenuPrepare.cancel();
        }
        this.currentPrepare = null;
        stopWatching();
        boolean z2 = this.sessionPhase == SessionPhase.PENDING;
        this.replayAfterClose = (Intrinsics.areEqual(str, CAUSE_WINDOW_INSET) && this.activeTrack == OverlayMenuTrack.NOTIFICATION && this.sessionPhase == SessionPhase.SHOWING) ? this.currentRequest : null;
        if (!z2) {
            this.closing = true;
            OverlayMenuViewManager overlayMenuViewManager = this.currentView;
            OverlayMenuSessionRequest overlayMenuSessionRequest = this.currentRequest;
            if (overlayMenuViewManager != null) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OverlayMenuSession-->", "SystemUi--Notification", ExifInterface$$ExternalSyntheticOutline1.m("requestHide dismiss view=", overlayMenuViewManager.getClass().getSimpleName(), " cause=", str, " animated="), z);
                }
                overlayMenuViewManager.hide(z, null);
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("requestHide close without view cause=", str, " request=", requestSummary(overlayMenuSessionRequest), "OverlayMenuSession-->"));
            }
            finishClosed(overlayMenuSessionRequest);
            return;
        }
        OverlayMenuSessionRequest overlayMenuSessionRequest2 = this.currentRequest;
        OverlayMenuViewManager overlayMenuViewManager2 = this.currentView;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OverlayMenuSession-->".concat("requestHide abort pending cause=" + str + " generation=" + this.showGeneration));
        }
        this.closing = true;
        if (overlayMenuViewManager2 != null) {
            overlayMenuViewManager2.hide(false, null);
        }
        String strRequestSummary3 = requestSummary(overlayMenuSessionRequest2);
        int i2 = this.showGeneration;
        StringBuilder sbM3 = ExifInterface$$ExternalSyntheticOutline1.m("session aborted cause=", str, " request=", strRequestSummary3, " generation=");
        sbM3.append(i2);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM3.toString(), null, 8);
        stopWatching();
        this.currentView = null;
        this.currentRequest = null;
        this.currentPrepare = null;
        this.activeTrack = null;
        this.sessionPhase = sessionPhase2;
        this.closing = false;
        if (overlayMenuSessionRequest2 != null) {
            overlayMenuSessionRequest2.getOnAborted().invoke(str);
        }
        Function0 function03 = this.hideEndCallbacks;
        this.hideEndCallbacks = null;
        if (function03 != null) {
            function03.invoke();
        }
    }

    public final boolean requestShow(OverlayMenuSessionRequest overlayMenuSessionRequest, OverlayMenuPrepare overlayMenuPrepare) {
        boolean z;
        String str;
        boolean z2;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "requestShow request=" + requestSummary(overlayMenuSessionRequest) + " sessionPhase=" + this.sessionPhase + " activeTrack=" + this.activeTrack + " generation=" + this.showGeneration, null, 8);
        if (this.sessionPhase != SessionPhase.IDLE) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "requestShow deny cause=already_showing request=" + requestSummary(overlayMenuSessionRequest) + " sessionPhase=" + this.sessionPhase + " activeTrack=" + this.activeTrack, null, 8);
            return false;
        }
        OverlayMenuPhase overlayMenuPhase = OverlayMenuPhase.REQUEST;
        String strDenyReason = denyReason(sessionContext(overlayMenuSessionRequest, overlayMenuPhase));
        if (strDenyReason != null) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "requestShow deny phase=" + overlayMenuPhase + " cause=" + strDenyReason + " request=" + requestSummary(overlayMenuSessionRequest), null, 8);
            return false;
        }
        this.sessionPhase = SessionPhase.PENDING;
        this.currentRequest = overlayMenuSessionRequest;
        this.currentPrepare = overlayMenuPrepare;
        this.activeTrack = overlayMenuSessionRequest.getTrack();
        int i = this.showGeneration + 1;
        this.showGeneration = i;
        OverlayMenuSessionContext overlayMenuSessionContextSessionContext = sessionContext(overlayMenuSessionRequest, OverlayMenuPhase.PENDING);
        stopWatching();
        OverlayMenuSessionController$startWatching$sink$1 overlayMenuSessionController$startWatching$sink$1 = new OverlayMenuSessionController$startWatching$sink$1();
        overlayMenuSessionController$startWatching$sink$1.this$0 = this;
        VarHandle.storeStoreFence();
        Set<OverlayMenuPolicy> set = this.policies;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (((OverlayMenuPolicy) obj).appliesTo(overlayMenuSessionContextSessionContext)) {
                arrayList.add(obj);
            }
        }
        this.watchingPolicies = arrayList;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OverlayMenuPhase phase = overlayMenuSessionContextSessionContext.getPhase();
            OverlayMenuTrack track = overlayMenuSessionContextSessionContext.getTrack();
            OverlayMenuPlacement placement = overlayMenuSessionContextSessionContext.getPlacement();
            z = true;
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(this.watchingPolicies, null, null, null, new OverlayMenuSessionController$$ExternalSyntheticLambda0(0), 31);
            z2 = false;
            str = LogUtil.TAG_NOTIFICATION;
            Log.d("SystemUi--Notification", "OverlayMenuSession-->".concat("watch start phase=" + phase + " track=" + track + " placement=" + placement + " policies=" + strJoinToString$default));
        } else {
            z = true;
            str = LogUtil.TAG_NOTIFICATION;
            z2 = false;
        }
        Iterator<T> it = this.watchingPolicies.iterator();
        while (it.hasNext()) {
            ((OverlayMenuPolicy) it.next()).startWatching(overlayMenuSessionContextSessionContext, overlayMenuSessionController$startWatching$sink$1);
        }
        if (i != this.showGeneration || this.sessionPhase != SessionPhase.PENDING) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(str)) {
                int i2 = this.showGeneration;
                SessionPhase sessionPhase = this.sessionPhase;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("requestShow canceled while starting watchers generation=", i, i2, " currentGeneration=", " sessionPhase=");
                sbM.append(sessionPhase);
                Log.d("SystemUi--Notification", "OverlayMenuSession-->".concat(sbM.toString()));
            }
            return z2;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(str)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(overlayMenuPrepare.getClass().getSimpleName(), "OverlayMenuSession-->", "SystemUi--Notification", KeyguardLogger$$ExternalSyntheticOutline0.m(i, "requestShow pending generation=", " request=", requestSummary(overlayMenuSessionRequest), " prepare="));
        }
        OverlayMenuSessionController$createPrepareCallback$1 overlayMenuSessionController$createPrepareCallback$1 = new OverlayMenuSessionController$createPrepareCallback$1();
        overlayMenuSessionController$createPrepareCallback$1.this$0 = this;
        overlayMenuSessionController$createPrepareCallback$1.$request = overlayMenuSessionRequest;
        overlayMenuSessionController$createPrepareCallback$1.$generation = i;
        VarHandle.storeStoreFence();
        overlayMenuPrepare.start(overlayMenuSessionController$createPrepareCallback$1);
        return z;
    }

    public final void stopWatching() {
        if (!this.watchingPolicies.isEmpty() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("watch stop policies=", CollectionsKt___CollectionsKt.joinToString$default(this.watchingPolicies, null, null, null, new OverlayMenuSessionController$$ExternalSyntheticLambda0(1), 31), "OverlayMenuSession-->", "SystemUi--Notification");
        }
        Iterator<T> it = this.watchingPolicies.iterator();
        while (it.hasNext()) {
            ((OverlayMenuPolicy) it.next()).stopWatching();
        }
        this.watchingPolicies = CollectionsKt__CollectionsKt.emptyList();
    }

    public final boolean isShowing() {
        return this.sessionPhase != SessionPhase.IDLE;
    }
}
