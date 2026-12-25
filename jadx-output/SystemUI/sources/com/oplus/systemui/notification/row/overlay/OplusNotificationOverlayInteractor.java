package com.oplus.systemui.notification.row.overlay;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.aod.notification.NotificationAodTransition;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleCardControl;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationOverlayInteractor implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusNotificationOverlayInteractor";
    private final Lazy aodTransition;
    private final Lazy capsuleCardControl;
    private final Context context;
    private OplusNotificationOverlayController removing;
    private OplusNotificationOverlayController showing;
    private final Set<OplusNotificationOverlayController> cache = new LinkedHashSet();
    private OverlayInfo overlayInfo = new OverlayInfo(null, null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayInteractor$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ OplusNotificationOverlayInteractor this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            OplusNotificationOverlayInteractor.access$updateResource(this.this$0);
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            OplusNotificationOverlayInteractor.access$updateResource(this.this$0);
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            OplusNotificationOverlayInteractor.access$updateResource(this.this$0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OverlayInfo {
        private final ExpandableView expandableView;
        private final CharSequence info;

        public OverlayInfo(ExpandableView expandableView, CharSequence charSequence) {
            this.expandableView = expandableView;
            this.info = charSequence;
        }

        public final ExpandableView component1() {
            return this.expandableView;
        }

        public final CharSequence component2() {
            return this.info;
        }

        public final OverlayInfo copy(ExpandableView expandableView, CharSequence charSequence) {
            return new OverlayInfo(expandableView, charSequence);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OverlayInfo)) {
                return false;
            }
            OverlayInfo overlayInfo = (OverlayInfo) obj;
            return Intrinsics.areEqual(this.expandableView, overlayInfo.expandableView) && Intrinsics.areEqual(this.info, overlayInfo.info);
        }

        public final ExpandableView getExpandableView() {
            return this.expandableView;
        }

        public final CharSequence getInfo() {
            return this.info;
        }

        public final int hashCode() {
            ExpandableView expandableView = this.expandableView;
            int iHashCode = (expandableView == null ? 0 : expandableView.hashCode()) * 31;
            CharSequence charSequence = this.info;
            return iHashCode + (charSequence != null ? charSequence.hashCode() : 0);
        }

        public String toString() {
            return "OverlayInfo(expandableView=" + this.expandableView + ", info=" + ((Object) this.info) + ")";
        }
    }

    public static Unit $r8$lambda$flpFXOetXJUhQZxPdZQJjAlaGPg(OplusNotificationOverlayInteractor oplusNotificationOverlayInteractor, OplusNotificationOverlayController oplusNotificationOverlayController, ExpandableView expandableView, String str) {
        oplusNotificationOverlayInteractor.removing = null;
        ((NotificationAodTransition) oplusNotificationOverlayInteractor.aodTransition.get()).onStackSecondRemoveView(oplusNotificationOverlayController.getOplusNotificationOverlay());
        oplusNotificationOverlayInteractor.cache.add(oplusNotificationOverlayController);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusNotificationOverlayInteractor-->".concat("clearCurrent-" + (expandableView != null ? expandableView.hashCode() : 0) + " end: cause=" + str));
        }
        return Unit.INSTANCE;
    }

    public OplusNotificationOverlayInteractor(Context context, ConfigurationController configurationController, DumpManager dumpManager, Lazy lazy, Lazy lazy2) {
        this.context = context;
        this.aodTransition = lazy;
        this.capsuleCardControl = lazy2;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
        dumpManager.registerNormalDumpable(TAG, this);
    }

    public static final void access$updateResource(OplusNotificationOverlayInteractor oplusNotificationOverlayInteractor) {
        OplusNotificationOverlayController oplusNotificationOverlayController = oplusNotificationOverlayInteractor.showing;
        if (oplusNotificationOverlayController != null) {
            ((OplusNotificationOverlayControllerImpl) oplusNotificationOverlayController).updateResource();
        }
        OplusNotificationOverlayController oplusNotificationOverlayController2 = oplusNotificationOverlayInteractor.removing;
        if (oplusNotificationOverlayController2 != null) {
            ((OplusNotificationOverlayControllerImpl) oplusNotificationOverlayController2).updateResource();
        }
        Iterator<T> it = oplusNotificationOverlayInteractor.cache.iterator();
        while (it.hasNext()) {
            ((OplusNotificationOverlayControllerImpl) ((OplusNotificationOverlayController) it.next())).updateResource();
        }
    }

    public static void applyOverlayInfo$default(OplusNotificationOverlayInteractor oplusNotificationOverlayInteractor, long j, int i) {
        String str;
        long j2 = (i & 1) != 0 ? 0L : j;
        boolean z = (i & 2) != 0;
        OplusNotificationOverlayController oplusNotificationOverlayController = oplusNotificationOverlayInteractor.showing;
        OplusNotificationOverlayController oplusNotificationOverlayController2 = oplusNotificationOverlayInteractor.removing;
        OverlayInfo overlayInfo = oplusNotificationOverlayInteractor.overlayInfo;
        ExpandableView expandableViewComponent1 = overlayInfo.component1();
        CharSequence charSequenceComponent2 = overlayInfo.component2();
        if (charSequenceComponent2 == null) {
            oplusNotificationOverlayInteractor.clearCurrent("info is null", j2, z);
            return;
        }
        if (expandableViewComponent1 == null) {
            oplusNotificationOverlayInteractor.clearCurrent("expandableView is null", j2, z);
            return;
        }
        if (expandableViewComponent1.equals(oplusNotificationOverlayController != null ? oplusNotificationOverlayController.getAuthorView() : null)) {
            oplusNotificationOverlayController.setNotificationOverlayInfo(charSequenceComponent2, j2, z);
            return;
        }
        if (expandableViewComponent1.equals(oplusNotificationOverlayController2 != null ? oplusNotificationOverlayController2.getAuthorView() : null)) {
            ExpandableView authorView = oplusNotificationOverlayController2.getAuthorView();
            String strM = ListPopupWindow$$ExternalSyntheticOutline0.m(authorView != null ? authorView.hashCode() : 0, "showAgain-");
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                StringBuilder sb = new StringBuilder();
                sb.append(strM);
                sb.append(" start: ");
                sb.append(oplusNotificationOverlayController2);
                sb.append(", info=");
                sb.append((Object) charSequenceComponent2);
                DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", delay=", j2, ", animateOverlay=");
                SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusNotificationOverlayInteractor-->", "SystemUi--Notification", sb, z);
            }
            oplusNotificationOverlayInteractor.removing = null;
            oplusNotificationOverlayController2.bindAuthorView(oplusNotificationOverlayController2.getAuthorView());
            oplusNotificationOverlayController2.setNotificationOverlayInfo(charSequenceComponent2, j2, z);
            ((NotificationAodTransition) oplusNotificationOverlayInteractor.aodTransition.get()).onStackSecondAddView(oplusNotificationOverlayController2.getAuthorView());
            oplusNotificationOverlayInteractor.clearCurrent(strM, j2, z);
            oplusNotificationOverlayInteractor.showing = oplusNotificationOverlayController2;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                KeyguardSettingProvider$$ExternalSyntheticOutline0.m(strM, " end", "OplusNotificationOverlayInteractor-->", "SystemUi--Notification");
                return;
            }
            return;
        }
        OplusNotificationOverlayController oplusNotificationOverlayControllerNewInstance = (OplusNotificationOverlayController) CollectionsKt___CollectionsKt.elementAtOrNull(oplusNotificationOverlayInteractor.cache, 0);
        if (oplusNotificationOverlayControllerNewInstance == null) {
            oplusNotificationOverlayControllerNewInstance = OplusNotificationOverlayController.Companion.newInstance(oplusNotificationOverlayInteractor.context, (CapsuleCardControl) oplusNotificationOverlayInteractor.capsuleCardControl.get());
        }
        boolean zRemove = oplusNotificationOverlayInteractor.cache.remove(oplusNotificationOverlayControllerNewInstance);
        String strM2 = ListPopupWindow$$ExternalSyntheticOutline0.m(expandableViewComponent1.hashCode(), "attachNew-");
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strM2);
            str = LogUtil.TAG_NOTIFICATION;
            sb2.append(" start: useCache=");
            sb2.append(zRemove);
            sb2.append(", ");
            sb2.append(oplusNotificationOverlayControllerNewInstance);
            sb2.append(", info=");
            sb2.append((Object) charSequenceComponent2);
            sb2.append(", delay=");
            sb2.append(j2);
            sb2.append(", animateOverlay=");
            sb2.append(z);
            Log.d("SystemUi--Notification", "OplusNotificationOverlayInteractor-->".concat(sb2.toString()));
        } else {
            str = LogUtil.TAG_NOTIFICATION;
        }
        oplusNotificationOverlayInteractor.clearCurrent(strM2, j2, z);
        oplusNotificationOverlayControllerNewInstance.bindAuthorView(expandableViewComponent1);
        oplusNotificationOverlayControllerNewInstance.setNotificationOverlayInfo(charSequenceComponent2, j2, z);
        ((NotificationAodTransition) oplusNotificationOverlayInteractor.aodTransition.get()).onStackSecondAddView(oplusNotificationOverlayControllerNewInstance.getAuthorView());
        oplusNotificationOverlayInteractor.showing = oplusNotificationOverlayControllerNewInstance;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(str)) {
            KeyguardSettingProvider$$ExternalSyntheticOutline0.m(strM2, " end.", "OplusNotificationOverlayInteractor-->", "SystemUi--Notification");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void clearCurrent(java.lang.String r9, long r10, boolean r12) {
        /*
            r8 = this;
            com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayController r0 = r8.showing
            if (r0 != 0) goto L5
            return
        L5:
            r8.removing = r0
            r1 = 0
            r8.showing = r1
            com.android.systemui.statusbar.notification.row.ExpandableView r2 = r0.getAuthorView()
            if (r2 == 0) goto L14
            android.view.ViewGroup r1 = r2.getTransientContainer()
        L14:
            if (r1 == 0) goto L23
            int r1 = r2.getVisibility()
            if (r1 != 0) goto L23
            r3 = 300(0x12c, double:1.48E-321)
            int r1 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r1 >= 0) goto L23
            goto L24
        L23:
            r3 = r10
        L24:
            boolean r1 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r1 == 0) goto L5d
            java.lang.String r1 = "Notification"
            boolean r1 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r1)
            if (r1 == 0) goto L5d
            if (r2 == 0) goto L39
            int r1 = r2.hashCode()
            goto L3a
        L39:
            r1 = 0
        L3a:
            java.lang.String r5 = " start: cause="
            java.lang.String r6 = ", "
            java.lang.String r7 = "clearCurrent-"
            java.lang.StringBuilder r1 = com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r1, r7, r5, r9, r6)
            r1.append(r0)
            java.lang.String r5 = ", delay="
            r1.append(r5)
            r1.append(r10)
            java.lang.String r10 = ", realDelay="
            java.lang.String r11 = ", animateOverlay="
            com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0.m(r1, r10, r3, r11)
            java.lang.String r10 = "OplusNotificationOverlayInteractor-->"
            java.lang.String r11 = "SystemUi--Notification"
            com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(r10, r11, r1, r12)
        L5d:
            com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayInteractor$$ExternalSyntheticLambda0 r10 = new com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayInteractor$$ExternalSyntheticLambda0
            r10.<init>()
            r10.f$0 = r8
            r10.f$1 = r0
            r10.f$2 = r2
            r10.f$3 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.unbindAuthorView(r3, r12, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayInteractor.clearCurrent(java.lang.String, long, boolean):void");
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("overlayInfo=" + this.overlayInfo + ",");
        printWriter.println("showing=" + this.showing + ",");
        printWriter.println("removing=" + this.removing + ",");
        printWriter.println("cache=" + this.cache + ",");
    }

    public final ViewBlurProxy getOverlayBackgroundViewBlurProxy() {
        View oplusNotificationOverlay;
        OplusNotificationOverlayController oplusNotificationOverlayController = this.showing;
        NotificationOverlayBackgroundView notificationOverlayBackgroundView = (oplusNotificationOverlayController == null || (oplusNotificationOverlay = oplusNotificationOverlayController.getOplusNotificationOverlay()) == null) ? null : (NotificationOverlayBackgroundView) oplusNotificationOverlay.findViewById(R.id.oplus_notification_overlay_bg);
        if (notificationOverlayBackgroundView != null) {
            return notificationOverlayBackgroundView.getCurrentBlurProxy();
        }
        return null;
    }

    public final boolean isOverlayShowing(ExpandableView expandableView, boolean z) {
        if (Intrinsics.areEqual(expandableView, this.overlayInfo.getExpandableView())) {
            return true;
        }
        if (!z) {
            return false;
        }
        OplusNotificationOverlayController oplusNotificationOverlayController = this.showing;
        if (!Intrinsics.areEqual(expandableView, oplusNotificationOverlayController != null ? oplusNotificationOverlayController.getAuthorView() : null)) {
            OplusNotificationOverlayController oplusNotificationOverlayController2 = this.removing;
            if (!Intrinsics.areEqual(expandableView, oplusNotificationOverlayController2 != null ? oplusNotificationOverlayController2.getAuthorView() : null)) {
                return false;
            }
        }
        return true;
    }

    public final void setOverlayInfo(ExpandableView expandableView, CharSequence charSequence) {
        if (!Intrinsics.areEqual(this.overlayInfo.getExpandableView(), expandableView) || !Intrinsics.areEqual(this.overlayInfo.getInfo(), charSequence)) {
            ExpandableView expandableView2 = this.overlayInfo.getExpandableView();
            Integer numValueOf = expandableView2 != null ? Integer.valueOf(expandableView2.hashCode()) : null;
            CharSequence info = this.overlayInfo.getInfo();
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "setOverlayInfo, (" + numValueOf + ", " + ((Object) info) + ") -> (" + (expandableView != null ? Integer.valueOf(expandableView.hashCode()) : null) + ", " + ((Object) charSequence) + ")", null, 8);
        }
        this.overlayInfo = new OverlayInfo(expandableView, charSequence);
    }
}
