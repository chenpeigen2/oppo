package com.oplus.systemui.notification.extbutton;

import android.app.PendingIntent;
import android.util.Log;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import com.oplus.systemui.notification.extbutton.debug.ExtButtonDebug;
import com.oplus.systemui.notification.extbutton.group.GroupExtButtonOverlayCoordinator;
import com.oplus.systemui.notification.extbutton.mcs.NotificationExtButtonMcsBridge;
import com.oplus.systemui.notification.extbutton.model.ExtButtonInfo;
import com.oplus.systemui.notification.extbutton.model.NotificationExtButtonEntry;
import com.oplus.systemui.notification.extbutton.policy.ExtButtonVisibilityPolicy;
import com.oplus.systemui.notification.extbutton.ui.ExtButtonsHost;
import com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorPalette;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExtButtonController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ExtButtonController";
    private final ExtButtonsHost extButtonHost;
    private final Lazy mcsBridge;
    private final Lazy notificationActivityStarterLazy;
    private final NotificationMaterialColorEx notificationMaterialColorEx;
    private final NotificationStackScrollLayout nssl;
    private final GroupExtButtonOverlayCoordinator overlayCoordinator;
    private final ExtButtonVisibilityPolicy visibilityPolicy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.extbutton.ExtButtonController$requestAddRemoveHeightAnimation$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ AnimationFilter $filter;
        public /* synthetic */ NotificationStackScrollLayoutExt $nsslExt;
        public /* synthetic */ ExpandableNotificationRow $row;

        @Override // java.lang.Runnable
        public final void run() {
            this.$nsslExt.getExtraAnimationEvents().add(new NotificationStackScrollLayout.AnimationEvent(this.$row, 24, this.$filter));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.extbutton.ExtButtonController$requestHeightUpdate$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ExpandableNotificationRow $row;
        public /* synthetic */ ExtButtonController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (this.$row.isAttachedToWindow()) {
                        ExtButtonController.pinAttachedExtButton(this.$row);
                        break;
                    }
                    break;
                case 1:
                    if (this.$row.isAttachedToWindow() && ExtButtonRowDataKt.extButtonRowData(this.$row).hasAddRemoveHeightExtra()) {
                        this.this$0.finishAddRemove(this.$row);
                        break;
                    }
                    break;
                default:
                    if (ExtButtonRowDataKt.extButtonRowData(this.$row).getExtButtonPendingHide()) {
                        this.this$0.applyPendingHide(this.$row);
                        break;
                    }
                    break;
            }
        }
    }

    /* renamed from: $r8$lambda$T8yVufvf-IwMI212sHpRUByCDLI, reason: not valid java name */
    public static Unit m10290$r8$lambda$T8yVufvfIwMI212sHpRUByCDLI(ExpandableNotificationRow expandableNotificationRow, ExtButtonController extButtonController, NotificationExtButtonView notificationExtButtonView, boolean z) {
        if (notificationExtButtonView != null) {
            notificationExtButtonView.applyMaterialTextColor(NotificationColorPalette.Companion.from((MaterialColorMode) extButtonController.notificationMaterialColorEx.getCurrentMaterialColor().getValue()).getPrimaryColor());
        }
        NotificationExtButtonEntry extButtonEntry = extButtonController.visibilityPolicy.getExtButtonEntry(expandableNotificationRow);
        if (notificationExtButtonView != null && extButtonEntry != null) {
            extButtonController.overlayCoordinator.bindMirror(notificationExtButtonView, extButtonEntry);
            ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow).setMirrorExtButtonView(notificationExtButtonView);
            extButtonController.overlayCoordinator.addHiddenMirror(expandableNotificationRow, notificationExtButtonView);
            if (ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow) != null) {
                extButtonController.onBothExtButtonViewsReady(expandableNotificationRow, extButtonEntry, z);
            } else {
                ExtButtonsHost extButtonsHost = extButtonController.extButtonHost;
                ExtButtonController$$ExternalSyntheticLambda3 extButtonController$$ExternalSyntheticLambda3 = new ExtButtonController$$ExternalSyntheticLambda3(1);
                extButtonController$$ExternalSyntheticLambda3.f$1 = expandableNotificationRow;
                extButtonController$$ExternalSyntheticLambda3.f$0 = extButtonController;
                extButtonController$$ExternalSyntheticLambda3.f$2 = z;
                VarHandle.storeStoreFence();
                extButtonsHost.ensureAttachedAsync(expandableNotificationRow, extButtonController$$ExternalSyntheticLambda3);
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$r2E781flQdnHisKx5bC1AyelLLc(ExpandableNotificationRow expandableNotificationRow, ExtButtonController extButtonController, NotificationExtButtonView notificationExtButtonView, boolean z) {
        int i = 2;
        if (notificationExtButtonView == null || !expandableNotificationRow.isAttachedToWindow()) {
            ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
            ExtButtonController$$ExternalSyntheticLambda0 extButtonController$$ExternalSyntheticLambda0 = new ExtButtonController$$ExternalSyntheticLambda0(i);
            extButtonController$$ExternalSyntheticLambda0.f$0 = expandableNotificationRow;
            VarHandle.storeStoreFence();
            extButtonDebug.logMcsBridge(extButtonController$$ExternalSyntheticLambda0);
            extButtonController.update(expandableNotificationRow);
            return Unit.INSTANCE;
        }
        NotificationExtButtonEntry extButtonEntry = extButtonController.visibilityPolicy.getExtButtonEntry(expandableNotificationRow);
        if (extButtonEntry == null) {
            ExtButtonRowData extButtonRowData = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
            extButtonController.extButtonHost.detach(expandableNotificationRow);
            extButtonController.overlayCoordinator.detachOverlayExtButton(expandableNotificationRow, extButtonRowData);
            extButtonRowData.setMirrorExtButtonView(null);
            return Unit.INSTANCE;
        }
        notificationExtButtonView.applyMaterialTextColor(NotificationColorPalette.Companion.from((MaterialColorMode) extButtonController.notificationMaterialColorEx.getCurrentMaterialColor().getValue()).getPrimaryColor());
        ExtButtonController$$ExternalSyntheticLambda7 extButtonController$$ExternalSyntheticLambda7 = new ExtButtonController$$ExternalSyntheticLambda7(3);
        extButtonController$$ExternalSyntheticLambda7.f$0 = extButtonController;
        extButtonController$$ExternalSyntheticLambda7.f$1 = expandableNotificationRow;
        extButtonController$$ExternalSyntheticLambda7.f$2 = extButtonEntry;
        VarHandle.storeStoreFence();
        NotificationExtButtonView.bind$default(notificationExtButtonView, extButtonEntry, extButtonController$$ExternalSyntheticLambda7, 2);
        extButtonController.onBothExtButtonViewsReady(expandableNotificationRow, extButtonEntry, z);
        return Unit.INSTANCE;
    }

    public ExtButtonController(ExtButtonsHost extButtonsHost, ExtButtonVisibilityPolicy extButtonVisibilityPolicy, GroupExtButtonOverlayCoordinator groupExtButtonOverlayCoordinator, Lazy lazy, Lazy lazy2, NotificationStackScrollLayout notificationStackScrollLayout, NotificationMaterialColorEx notificationMaterialColorEx) {
        this.extButtonHost = extButtonsHost;
        this.visibilityPolicy = extButtonVisibilityPolicy;
        this.overlayCoordinator = groupExtButtonOverlayCoordinator;
        this.notificationActivityStarterLazy = lazy;
        this.mcsBridge = lazy2;
        this.nssl = notificationStackScrollLayout;
        this.notificationMaterialColorEx = notificationMaterialColorEx;
    }

    public static void hideExtButtonKeepMounted(ExpandableNotificationRow expandableNotificationRow) {
        ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow).setGroupPushExposeReported(false);
        NotificationExtButtonView attachedNotificationExtButtonView = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow);
        if (attachedNotificationExtButtonView != null) {
            resetExtButtonContentTransform(attachedNotificationExtButtonView);
            attachedNotificationExtButtonView.unbind();
            attachedNotificationExtButtonView.setVisibility(8);
            attachedNotificationExtButtonView.setAlpha(1.0f);
            attachedNotificationExtButtonView.setTranslationY(0.0f);
            attachedNotificationExtButtonView.setTranslationX(0.0f);
        }
    }

    public static boolean isGroupAnimationBlocking(ExpandableNotificationRow expandableNotificationRow) {
        return ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow).getGroupExpansionHeightExtra() != null || expandableNotificationRow.isGroupExpansionChanging() || ((OplusExpandableNotificationRowExImpl) expandableNotificationRow.mRowEx).isChildrenExpandedAnimating();
    }

    public static void pinAttachedExtButton(ExpandableNotificationRow expandableNotificationRow) {
        NotificationExtButtonView attachedNotificationExtButtonView = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow);
        if (attachedNotificationExtButtonView != null && attachedNotificationExtButtonView.getVisibility() == 0) {
            pinExtButton(expandableNotificationRow, attachedNotificationExtButtonView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025 A[PHI: r5
  0x0025: PHI (r5v6 int) = (r5v0 int), (r5v3 int), (r5v5 int), (r5v12 int) binds: [B:24:0x004d, B:21:0x0046, B:18:0x003f, B:8:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void pinExtButton(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r10, com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView r11) {
        /*
            int r0 = r11.getHeight()
            com.oplus.systemui.notification.extbutton.ExtButtonRowData r1 = com.oplus.systemui.notification.extbutton.ExtButtonRowDataKt.extButtonRowData(r10)
            java.lang.Integer r2 = r1.getGroupExpansionHeightExtra()
            java.lang.Integer r3 = r1.getAddRemoveHeightExtra()
            r4 = 0
            if (r3 == 0) goto L27
            java.lang.Integer r5 = r1.getAddRemoveContentBase()
            if (r5 == 0) goto L1e
            int r4 = r5.intValue()
            goto L4f
        L1e:
            int r5 = r10.getContentIntrinsicHeight()
            if (r5 >= 0) goto L25
            goto L4f
        L25:
            r4 = r5
            goto L4f
        L27:
            if (r2 == 0) goto L49
            java.lang.Integer r5 = r1.getGroupAnimContentBase()
            if (r5 == 0) goto L34
            int r4 = r5.intValue()
            goto L4f
        L34:
            int r5 = r2.intValue()
            if (r5 <= 0) goto L42
            int r5 = r10.getActualHeight()
            int r5 = r5 - r0
            if (r5 >= 0) goto L25
            goto L4f
        L42:
            int r5 = r10.getActualHeight()
            if (r5 >= 0) goto L25
            goto L4f
        L49:
            int r5 = r10.getContentIntrinsicHeight()
            if (r5 >= 0) goto L25
        L4f:
            float r5 = (float) r4
            r11.setTranslationY(r5)
            r5 = 0
            r11.setTranslationX(r5)
            float r6 = r10.getTranslation()
            float r7 = r10.getBottomCornerRadius()
            java.lang.Float r8 = java.lang.Float.valueOf(r7)
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            r9 = 0
            if (r7 <= 0) goto L69
            goto L6a
        L69:
            r8 = r9
        L6a:
            if (r8 == 0) goto L71
            float r7 = r8.floatValue()
            goto L86
        L71:
            float r7 = r10.getMaxRadius()
            java.lang.Float r8 = java.lang.Float.valueOf(r7)
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 <= 0) goto L7e
            r9 = r8
        L7e:
            if (r9 == 0) goto L85
            float r7 = r9.floatValue()
            goto L86
        L85:
            r7 = r5
        L86:
            r11.updateSwipeGeometry(r6, r7)
            if (r3 == 0) goto Lac
            int r8 = r11.getHeight()
            if (r8 > 0) goto L92
            goto Lac
        L92:
            int r9 = r10.getActualHeight()
            int r9 = r9 - r4
            float r9 = (float) r9
            float r8 = (float) r8
            float r9 = r9 / r8
            r8 = 1065353216(0x3f800000, float:1.0)
            float r5 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r9, r5, r8)
            r8 = 2131364190(0x7f0a095e, float:1.834821E38)
            android.view.View r11 = r11.findViewById(r8)
            if (r11 == 0) goto Lac
            r11.setAlpha(r5)
        Lac:
            com.oplus.systemui.notification.extbutton.debug.ExtButtonDebug r11 = com.oplus.systemui.notification.extbutton.debug.ExtButtonDebug.INSTANCE
            com.oplus.systemui.notification.extbutton.ExtButtonController$$ExternalSyntheticLambda8 r5 = new com.oplus.systemui.notification.extbutton.ExtButtonController$$ExternalSyntheticLambda8
            r5.<init>()
            r5.f$0 = r10
            r5.f$1 = r4
            r5.f$2 = r0
            r5.f$3 = r2
            r5.f$4 = r3
            r5.f$5 = r1
            r5.f$6 = r6
            r5.f$7 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.logExtButtonAnchor(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.extbutton.ExtButtonController.pinExtButton(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow, com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView):void");
    }

    public static void resetExtButtonContentTransform(NotificationExtButtonView notificationExtButtonView) {
        View viewFindViewById = notificationExtButtonView.findViewById(R.id.notification_ext_button_content);
        if (viewFindViewById != null) {
            viewFindViewById.setAlpha(1.0f);
            viewFindViewById.setScaleX(1.0f);
            viewFindViewById.setScaleY(1.0f);
            viewFindViewById.setTranslationX(0.0f);
            viewFindViewById.setTranslationY(0.0f);
        }
    }

    public final void applyPendingHide(ExpandableNotificationRow expandableNotificationRow) {
        NotificationExtButtonView attachedNotificationExtButtonView;
        NotificationExtButtonEntry extButtonEntry;
        ExtButtonRowData extButtonRowData = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        int i = 0;
        extButtonRowData.setExtButtonPendingHide(false);
        ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
        ExtButtonController$$ExternalSyntheticLambda0 extButtonController$$ExternalSyntheticLambda0 = new ExtButtonController$$ExternalSyntheticLambda0(5);
        extButtonController$$ExternalSyntheticLambda0.f$0 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        extButtonDebug.logMcsBridge(extButtonController$$ExternalSyntheticLambda0);
        this.overlayCoordinator.detachOverlayExtButton(expandableNotificationRow, extButtonRowData);
        if (!expandableNotificationRow.mChildrenExpanded && (attachedNotificationExtButtonView = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow)) != null && (extButtonEntry = this.visibilityPolicy.getExtButtonEntry(expandableNotificationRow)) != null && (attachedNotificationExtButtonView.getVisibility() != 0 || attachedNotificationExtButtonView.getHeight() <= 0)) {
            ensureMountedVisible(expandableNotificationRow, extButtonEntry);
            if (attachedNotificationExtButtonView.getHeight() <= 0) {
                int iMeasureExtButtonHeight = measureExtButtonHeight(expandableNotificationRow, attachedNotificationExtButtonView);
                int width = expandableNotificationRow.getWidth();
                Integer numValueOf = Integer.valueOf(width);
                if (width <= 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : attachedNotificationExtButtonView.getMeasuredWidth();
                if (iMeasureExtButtonHeight > 0 && iIntValue > 0) {
                    attachedNotificationExtButtonView.layout(0, 0, iIntValue, iMeasureExtButtonHeight);
                    ExtButtonController$$ExternalSyntheticLambda13 extButtonController$$ExternalSyntheticLambda13 = new ExtButtonController$$ExternalSyntheticLambda13(i);
                    extButtonController$$ExternalSyntheticLambda13.f$0 = expandableNotificationRow;
                    extButtonController$$ExternalSyntheticLambda13.f$1 = attachedNotificationExtButtonView;
                    VarHandle.storeStoreFence();
                    extButtonDebug.logMcsBridge(extButtonController$$ExternalSyntheticLambda13);
                }
            }
        }
        NotificationExtButtonView attachedNotificationExtButtonView2 = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow);
        if (attachedNotificationExtButtonView2 == null || attachedNotificationExtButtonView2.getVisibility() != 0) {
            clearGroupExtButtonEntry(expandableNotificationRow);
            detachExtButton(expandableNotificationRow);
            requestHeightUpdate(expandableNotificationRow);
            return;
        }
        ExtButtonRowData extButtonRowData2 = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        int i2 = 1;
        extButtonRowData2.setAddRemovePendingDetach(true);
        int translationY = (int) attachedNotificationExtButtonView2.getTranslationY();
        if (translationY < 0) {
            translationY = 0;
        }
        Integer numValueOf2 = translationY > 0 ? Integer.valueOf(translationY) : null;
        if (numValueOf2 == null) {
            int contentIntrinsicHeight = expandableNotificationRow.getContentIntrinsicHeight();
            if (contentIntrinsicHeight < 0) {
                contentIntrinsicHeight = 0;
            }
            numValueOf2 = Integer.valueOf(contentIntrinsicHeight);
        }
        extButtonRowData2.setAddRemoveContentBase(numValueOf2);
        extButtonRowData2.setAddRemoveHeightExtra(0);
        pinExtButton(expandableNotificationRow, attachedNotificationExtButtonView2);
        ExtButtonController$$ExternalSyntheticLambda13 extButtonController$$ExternalSyntheticLambda132 = new ExtButtonController$$ExternalSyntheticLambda13(i2);
        extButtonController$$ExternalSyntheticLambda132.f$0 = expandableNotificationRow;
        extButtonController$$ExternalSyntheticLambda132.f$1 = extButtonRowData2;
        VarHandle.storeStoreFence();
        extButtonDebug.logMcsBridge(extButtonController$$ExternalSyntheticLambda132);
        requestAddRemoveHeightAnimation(expandableNotificationRow);
    }

    public final void cancelPendingHide(ExpandableNotificationRow expandableNotificationRow) {
        ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow).setExtButtonPendingHide(false);
    }

    public final void clearGroupExtButtonEntry(ExpandableNotificationRow expandableNotificationRow) {
        NotificationEntry entry = expandableNotificationRow.getEntry();
        OplusNotificationEntryEx ex = entry.getEx();
        OplusNotificationEntryExImpl oplusNotificationEntryExImpl = ex instanceof OplusNotificationEntryExImpl ? (OplusNotificationEntryExImpl) ex : null;
        if (oplusNotificationEntryExImpl == null) {
            return;
        }
        ((NotificationExtButtonMcsBridge) this.mcsBridge.get()).removeListedGroupExtButton(entry.getKey());
        oplusNotificationEntryExImpl.setNotificationExtButtonEntry(null);
    }

    public final void detachExtButton(ExpandableNotificationRow expandableNotificationRow) {
        ExtButtonRowData extButtonRowData = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        extButtonRowData.setGroupPushExposeReported(false);
        extButtonRowData.clearAddRemove();
        this.extButtonHost.detach(expandableNotificationRow);
        this.overlayCoordinator.detachOverlayExtButton(expandableNotificationRow, extButtonRowData);
        extButtonRowData.setMirrorExtButtonView(null);
    }

    public final void ensureMountedVisible(ExpandableNotificationRow expandableNotificationRow, NotificationExtButtonEntry notificationExtButtonEntry) {
        NotificationExtButtonView attachedNotificationExtButtonView = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow);
        if (attachedNotificationExtButtonView == null) {
            return;
        }
        resetExtButtonContentTransform(attachedNotificationExtButtonView);
        attachedNotificationExtButtonView.setVisibility(0);
        attachedNotificationExtButtonView.setAlpha(1.0f);
        ExtButtonController$$ExternalSyntheticLambda7 extButtonController$$ExternalSyntheticLambda7 = new ExtButtonController$$ExternalSyntheticLambda7(0);
        extButtonController$$ExternalSyntheticLambda7.f$0 = this;
        extButtonController$$ExternalSyntheticLambda7.f$1 = expandableNotificationRow;
        extButtonController$$ExternalSyntheticLambda7.f$2 = notificationExtButtonEntry;
        VarHandle.storeStoreFence();
        NotificationExtButtonView.bind$default(attachedNotificationExtButtonView, notificationExtButtonEntry, extButtonController$$ExternalSyntheticLambda7, 2);
        attachedNotificationExtButtonView.bringToFront();
    }

    public final void finishAddRemove(ExpandableNotificationRow expandableNotificationRow) {
        View viewFindViewById;
        ExtButtonRowData extButtonRowData = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        if (extButtonRowData.hasAddRemoveHeightExtra()) {
            boolean addRemovePendingDetach = extButtonRowData.getAddRemovePendingDetach();
            extButtonRowData.clearAddRemove();
            if (addRemovePendingDetach) {
                clearGroupExtButtonEntry(expandableNotificationRow);
                this.overlayCoordinator.hideOverlayExtButton(expandableNotificationRow, extButtonRowData);
                detachExtButton(expandableNotificationRow);
                requestHeightUpdate(expandableNotificationRow);
            } else {
                NotificationExtButtonView attachedNotificationExtButtonView = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow);
                if (attachedNotificationExtButtonView != null && (viewFindViewById = attachedNotificationExtButtonView.findViewById(R.id.notification_ext_button_content)) != null) {
                    viewFindViewById.setAlpha(1.0f);
                }
                pinAttachedExtButton(expandableNotificationRow);
            }
            ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
            ExtButtonController$$ExternalSyntheticLambda1 extButtonController$$ExternalSyntheticLambda1 = new ExtButtonController$$ExternalSyntheticLambda1(3);
            extButtonController$$ExternalSyntheticLambda1.f$0 = expandableNotificationRow;
            extButtonController$$ExternalSyntheticLambda1.f$1 = addRemovePendingDetach;
            VarHandle.storeStoreFence();
            extButtonDebug.logMcsBridge(extButtonController$$ExternalSyntheticLambda1);
        }
    }

    public final void finishGroupExpansion(ExpandableNotificationRow expandableNotificationRow) {
        ExtButtonRowData extButtonRowData = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        extButtonRowData.clearGroupExpansion();
        if (extButtonRowData.getExtButtonPendingHide()) {
            applyPendingHide(expandableNotificationRow);
        } else {
            this.overlayCoordinator.hideOverlayExtButton(expandableNotificationRow, extButtonRowData);
            update(expandableNotificationRow);
        }
        ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
        ExtButtonController$$ExternalSyntheticLambda0 extButtonController$$ExternalSyntheticLambda0 = new ExtButtonController$$ExternalSyntheticLambda0(0);
        extButtonController$$ExternalSyntheticLambda0.f$0 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        extButtonDebug.logMcsBridge(extButtonController$$ExternalSyntheticLambda0);
    }

    public final int getExtraHeight(ExpandableNotificationRow expandableNotificationRow) {
        Integer groupExpansionHeightExtra = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow).getGroupExpansionHeightExtra();
        if (groupExpansionHeightExtra != null) {
            int iIntValue = groupExpansionHeightExtra.intValue();
            if (iIntValue < 0) {
                return 0;
            }
            return iIntValue;
        }
        Integer addRemoveHeightExtra = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow).getAddRemoveHeightExtra();
        if (addRemoveHeightExtra != null) {
            int iIntValue2 = addRemoveHeightExtra.intValue();
            if (iIntValue2 < 0) {
                return 0;
            }
            return iIntValue2;
        }
        NotificationExtButtonView attachedNotificationExtButtonView = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow);
        if (attachedNotificationExtButtonView != null && attachedNotificationExtButtonView.getVisibility() == 0 && this.visibilityPolicy.shouldShow(expandableNotificationRow)) {
            return attachedNotificationExtButtonView.getHeight();
        }
        return 0;
    }

    public final void handleButtonClick(ExpandableNotificationRow expandableNotificationRow, ExtButtonInfo extButtonInfo, NotificationExtButtonEntry notificationExtButtonEntry) throws PendingIntent.CanceledException {
        ExpandableNotificationRow expandableNotificationRow2;
        PendingIntent pendingIntent = extButtonInfo.getPendingIntent();
        if (pendingIntent != null) {
            NotificationEntry entry = expandableNotificationRow.getEntry();
            Object obj = this.notificationActivityStarterLazy.get();
            StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = obj instanceof StatusBarNotificationActivityStarter ? (StatusBarNotificationActivityStarter) obj : null;
            if (!pendingIntent.isActivity() || statusBarNotificationActivityStarter == null) {
                expandableNotificationRow2 = expandableNotificationRow;
                try {
                    pendingIntent.send();
                } catch (PendingIntent.CanceledException e) {
                    Log.w(TAG, "send pending intent canceled", e);
                }
            } else {
                expandableNotificationRow2 = expandableNotificationRow;
                statusBarNotificationActivityStarter.startNotificationIntent(pendingIntent, null, entry, expandableNotificationRow2, true, true, false);
            }
            int iIndexOf = notificationExtButtonEntry.getButtons().indexOf(extButtonInfo);
            if (iIndexOf == 0) {
                ExtButtonControllerKt.reportSilentPopupWindowAction(expandableNotificationRow2, "set_silent", "1");
            } else if (iIndexOf == 1) {
                ExtButtonControllerKt.reportSilentPopupWindowAction(expandableNotificationRow2, "keep", "0");
            }
            ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
            ExtButtonController$$ExternalSyntheticLambda18 extButtonController$$ExternalSyntheticLambda18 = new ExtButtonController$$ExternalSyntheticLambda18(0);
            extButtonController$$ExternalSyntheticLambda18.f$0 = expandableNotificationRow2;
            extButtonController$$ExternalSyntheticLambda18.f$1 = extButtonInfo;
            extButtonController$$ExternalSyntheticLambda18.f$2 = iIndexOf;
            VarHandle.storeStoreFence();
            extButtonDebug.logMcsBridge(extButtonController$$ExternalSyntheticLambda18);
            return;
        }
        expandableNotificationRow2 = expandableNotificationRow;
        ExtButtonDebug extButtonDebug2 = ExtButtonDebug.INSTANCE;
        ExtButtonController$$ExternalSyntheticLambda13 extButtonController$$ExternalSyntheticLambda13 = new ExtButtonController$$ExternalSyntheticLambda13(2);
        extButtonController$$ExternalSyntheticLambda13.f$0 = expandableNotificationRow2;
        extButtonController$$ExternalSyntheticLambda13.f$1 = extButtonInfo;
        VarHandle.storeStoreFence();
        extButtonDebug2.logMcsBridge(extButtonController$$ExternalSyntheticLambda13);
    }

    public final int measureExtButtonHeight(ExpandableNotificationRow expandableNotificationRow, NotificationExtButtonView notificationExtButtonView) {
        int width = expandableNotificationRow.getWidth();
        Integer numValueOf = Integer.valueOf(width);
        Integer num = null;
        if (width <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : expandableNotificationRow.getMeasuredWidth();
        if (iIntValue > 0) {
            notificationExtButtonView.measure(View.MeasureSpec.makeMeasureSpec(iIntValue, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        int measuredHeight = notificationExtButtonView.getMeasuredHeight();
        Integer numValueOf2 = Integer.valueOf(measuredHeight);
        if (measuredHeight <= 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            return numValueOf2.intValue();
        }
        int height = notificationExtButtonView.getHeight();
        Integer numValueOf3 = Integer.valueOf(height);
        if (height <= 0) {
            numValueOf3 = null;
        }
        if (numValueOf3 != null) {
            return numValueOf3.intValue();
        }
        NotificationExtButtonView overlayExtButtonView = this.overlayCoordinator.getOverlayExtButtonView(expandableNotificationRow);
        if (overlayExtButtonView != null) {
            int measuredHeight2 = overlayExtButtonView.getMeasuredHeight();
            Integer numValueOf4 = Integer.valueOf(measuredHeight2);
            if (measuredHeight2 > 0) {
                num = numValueOf4;
            }
        }
        return num != null ? num.intValue() : expandableNotificationRow.getResources().getDimensionPixelSize(R.dimen.notification_ext_button_height);
    }

    public final void onActualHeightChanged(ExpandableNotificationRow expandableNotificationRow) {
        ExtButtonRowData extButtonRowData = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        if (extButtonRowData.getGroupExpansionHeightExtra() == null && extButtonRowData.getAddRemoveHeightExtra() == null) {
            return;
        }
        pinAttachedExtButton(expandableNotificationRow);
        if (ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow).hasAddRemoveHeightExtra() && Math.abs(expandableNotificationRow.getActualHeight() - expandableNotificationRow.getIntrinsicHeight()) <= 1) {
            finishAddRemove(expandableNotificationRow);
        }
    }

    public final void onBothExtButtonViewsReady(ExpandableNotificationRow expandableNotificationRow, NotificationExtButtonEntry notificationExtButtonEntry, boolean z) {
        NotificationExtButtonView attachedNotificationExtButtonView;
        if (!z) {
            update(expandableNotificationRow);
            requestHeightUpdate(expandableNotificationRow);
            return;
        }
        ExtButtonRowData extButtonRowData = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        int i = 1;
        if (extButtonRowData.getExtButtonPendingHide() || !this.visibilityPolicy.shouldShow(expandableNotificationRow)) {
            ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
            ExtButtonController$$ExternalSyntheticLambda0 extButtonController$$ExternalSyntheticLambda0 = new ExtButtonController$$ExternalSyntheticLambda0(i);
            extButtonController$$ExternalSyntheticLambda0.f$0 = expandableNotificationRow;
            VarHandle.storeStoreFence();
            extButtonDebug.logMcsBridge(extButtonController$$ExternalSyntheticLambda0);
            hideExtButtonKeepMounted(expandableNotificationRow);
            return;
        }
        if (isGroupAnimationBlocking(expandableNotificationRow) || extButtonRowData.hasAddRemoveHeightExtra() || (attachedNotificationExtButtonView = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow)) == null) {
            return;
        }
        resetExtButtonContentTransform(attachedNotificationExtButtonView);
        attachedNotificationExtButtonView.setVisibility(0);
        attachedNotificationExtButtonView.setAlpha(1.0f);
        ExtButtonController$$ExternalSyntheticLambda7 extButtonController$$ExternalSyntheticLambda7 = new ExtButtonController$$ExternalSyntheticLambda7(2);
        extButtonController$$ExternalSyntheticLambda7.f$0 = this;
        extButtonController$$ExternalSyntheticLambda7.f$1 = expandableNotificationRow;
        extButtonController$$ExternalSyntheticLambda7.f$2 = notificationExtButtonEntry;
        VarHandle.storeStoreFence();
        NotificationExtButtonView.bind$default(attachedNotificationExtButtonView, notificationExtButtonEntry, extButtonController$$ExternalSyntheticLambda7, 2);
        attachedNotificationExtButtonView.bringToFront();
        ExtButtonRowData extButtonRowData2 = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        if (!extButtonRowData2.getGroupPushExposeReported()) {
            extButtonRowData2.setGroupPushExposeReported(true);
            ExtButtonControllerKt.reportGroupPushExpose(expandableNotificationRow);
        }
        ExtButtonRowData extButtonRowData3 = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        int iMeasureExtButtonHeight = measureExtButtonHeight(expandableNotificationRow, attachedNotificationExtButtonView);
        extButtonRowData3.setAddRemovePendingDetach(false);
        int contentIntrinsicHeight = expandableNotificationRow.getContentIntrinsicHeight();
        extButtonRowData3.setAddRemoveContentBase(Integer.valueOf(contentIntrinsicHeight >= 0 ? contentIntrinsicHeight : 0));
        extButtonRowData3.setAddRemoveHeightExtra(Integer.valueOf(iMeasureExtButtonHeight));
        pinExtButton(expandableNotificationRow, attachedNotificationExtButtonView);
        ExtButtonDebug extButtonDebug2 = ExtButtonDebug.INSTANCE;
        ExtButtonController$$ExternalSyntheticLambda18 extButtonController$$ExternalSyntheticLambda18 = new ExtButtonController$$ExternalSyntheticLambda18(i);
        extButtonController$$ExternalSyntheticLambda18.f$0 = expandableNotificationRow;
        extButtonController$$ExternalSyntheticLambda18.f$2 = iMeasureExtButtonHeight;
        extButtonController$$ExternalSyntheticLambda18.f$1 = extButtonRowData3;
        VarHandle.storeStoreFence();
        extButtonDebug2.logMcsBridge(extButtonController$$ExternalSyntheticLambda18);
        requestAddRemoveHeightAnimation(expandableNotificationRow);
    }

    public final void onExtButtonAdded(ExpandableNotificationRow expandableNotificationRow) {
        startInflate(expandableNotificationRow, true);
    }

    public final void onExtButtonRemoved(ExpandableNotificationRow expandableNotificationRow) {
        ExtButtonRowData extButtonRowData = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        extButtonRowData.clearAddRemove();
        if (!isGroupAnimationBlocking(expandableNotificationRow)) {
            applyPendingHide(expandableNotificationRow);
            return;
        }
        extButtonRowData.setExtButtonPendingHide(true);
        ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
        ExtButtonController$$ExternalSyntheticLambda0 extButtonController$$ExternalSyntheticLambda0 = new ExtButtonController$$ExternalSyntheticLambda0(6);
        extButtonController$$ExternalSyntheticLambda0.f$0 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        extButtonDebug.logMcsBridge(extButtonController$$ExternalSyntheticLambda0);
        NotificationStackScrollLayout notificationStackScrollLayout = this.nssl;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.$row = expandableNotificationRow;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout.runAfterAnimationFinished$1(anonymousClass1);
    }

    public final void onKeyguardChanged(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        NotificationExtButtonEntry extButtonEntry = this.visibilityPolicy.getExtButtonEntry(expandableNotificationRow);
        if (extButtonEntry == null) {
            return;
        }
        if (z) {
            hideExtButtonKeepMounted(expandableNotificationRow);
            this.overlayCoordinator.hideOverlayExtButton(expandableNotificationRow, ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow));
            if (ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow) != null) {
                requestHeightUpdate(expandableNotificationRow);
                return;
            }
            return;
        }
        if (ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow) == null) {
            startInflate(expandableNotificationRow, true);
        } else if (this.visibilityPolicy.shouldShow(expandableNotificationRow)) {
            ensureMountedVisible(expandableNotificationRow, extButtonEntry);
            pinAttachedExtButton(expandableNotificationRow);
            requestHeightUpdate(expandableNotificationRow);
        }
    }

    public final void prepareGroupExpansion(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        View viewFindViewById;
        ExpandableNotificationRow expandableNotificationRow2;
        ExtButtonRowData extButtonRowData = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        if (extButtonRowData.hasAddRemoveHeightExtra() || extButtonRowData.getAddRemovePendingDetach()) {
            boolean addRemovePendingDetach = extButtonRowData.getAddRemovePendingDetach();
            extButtonRowData.clearAddRemove();
            if (addRemovePendingDetach) {
                clearGroupExtButtonEntry(expandableNotificationRow);
                detachExtButton(expandableNotificationRow);
                requestHeightUpdate(expandableNotificationRow);
            } else {
                NotificationExtButtonView attachedNotificationExtButtonView = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow);
                if (attachedNotificationExtButtonView != null && (viewFindViewById = attachedNotificationExtButtonView.findViewById(R.id.notification_ext_button_content)) != null) {
                    viewFindViewById.setAlpha(1.0f);
                }
            }
            ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
            ExtButtonController$$ExternalSyntheticLambda1 extButtonController$$ExternalSyntheticLambda1 = new ExtButtonController$$ExternalSyntheticLambda1(1);
            extButtonController$$ExternalSyntheticLambda1.f$0 = expandableNotificationRow;
            extButtonController$$ExternalSyntheticLambda1.f$1 = addRemovePendingDetach;
            VarHandle.storeStoreFence();
            extButtonDebug.logMcsBridge(extButtonController$$ExternalSyntheticLambda1);
        }
        ExtButtonRowData extButtonRowData2 = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        NotificationExtButtonView attachedNotificationExtButtonView2 = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow);
        NotificationExtButtonEntry extButtonEntry = this.visibilityPolicy.getExtButtonEntry(expandableNotificationRow);
        if (extButtonRowData2.getExtButtonPendingHide() || attachedNotificationExtButtonView2 == null || extButtonEntry == null) {
            this.overlayCoordinator.detachOverlayExtButton(expandableNotificationRow, extButtonRowData2);
            extButtonRowData2.clearGroupExpansion();
            return;
        }
        int contentIntrinsicHeight = expandableNotificationRow.getContentIntrinsicHeight();
        if (contentIntrinsicHeight < 0) {
            contentIntrinsicHeight = 0;
        }
        extButtonRowData2.setGroupAnimContentBase(Integer.valueOf(contentIntrinsicHeight));
        int height = attachedNotificationExtButtonView2.getHeight();
        extButtonRowData2.setGroupExpansionHeightExtra(Integer.valueOf(z ? 0 : height));
        NotificationChildrenContainer childrenContainer = expandableNotificationRow.getChildrenContainer();
        if ((childrenContainer != null ? childrenContainer.mOverlayEx : null) != null) {
            ExtButtonRowData extButtonRowData3 = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
            hideExtButtonKeepMounted(expandableNotificationRow);
            NotificationExtButtonView overlayExtButtonView = this.overlayCoordinator.getOverlayExtButtonView(expandableNotificationRow);
            if (overlayExtButtonView != null || (overlayExtButtonView = extButtonRowData3.getMirrorExtButtonView()) != null) {
                expandableNotificationRow2 = expandableNotificationRow;
                this.overlayCoordinator.showOverlayExtButton(expandableNotificationRow2, overlayExtButtonView, height, z ? height : 0, extButtonRowData3);
                ExtButtonDebug extButtonDebug2 = ExtButtonDebug.INSTANCE;
                ExtButtonController$$ExternalSyntheticLambda12 extButtonController$$ExternalSyntheticLambda12 = new ExtButtonController$$ExternalSyntheticLambda12();
                extButtonController$$ExternalSyntheticLambda12.f$0 = expandableNotificationRow2;
                extButtonController$$ExternalSyntheticLambda12.f$1 = z;
                extButtonController$$ExternalSyntheticLambda12.f$2 = height;
                VarHandle.storeStoreFence();
                extButtonDebug2.logMcsBridge(extButtonController$$ExternalSyntheticLambda12);
            }
            ((OplusExpandableViewExImpl) expandableNotificationRow2.mExpandableViewEx).invalidateResetPassCache(false);
            ExtButtonDebug extButtonDebug3 = ExtButtonDebug.INSTANCE;
            ExtButtonController$$ExternalSyntheticLambda1 extButtonController$$ExternalSyntheticLambda13 = new ExtButtonController$$ExternalSyntheticLambda1(2);
            extButtonController$$ExternalSyntheticLambda13.f$0 = expandableNotificationRow2;
            extButtonController$$ExternalSyntheticLambda13.f$1 = z;
            VarHandle.storeStoreFence();
            extButtonDebug3.logMcsBridge(extButtonController$$ExternalSyntheticLambda13);
        }
        ensureMountedVisible(expandableNotificationRow, extButtonEntry);
        pinAttachedExtButton(expandableNotificationRow);
        expandableNotificationRow2 = expandableNotificationRow;
        ((OplusExpandableViewExImpl) expandableNotificationRow2.mExpandableViewEx).invalidateResetPassCache(false);
        ExtButtonDebug extButtonDebug32 = ExtButtonDebug.INSTANCE;
        ExtButtonController$$ExternalSyntheticLambda1 extButtonController$$ExternalSyntheticLambda132 = new ExtButtonController$$ExternalSyntheticLambda1(2);
        extButtonController$$ExternalSyntheticLambda132.f$0 = expandableNotificationRow2;
        extButtonController$$ExternalSyntheticLambda132.f$1 = z;
        VarHandle.storeStoreFence();
        extButtonDebug32.logMcsBridge(extButtonController$$ExternalSyntheticLambda132);
    }

    public final void reinflateForConfigurationChange(ExpandableNotificationRow expandableNotificationRow) {
        ExtButtonRowData extButtonRowData = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        this.extButtonHost.detach(expandableNotificationRow);
        this.overlayCoordinator.detachOverlayExtButton(expandableNotificationRow, extButtonRowData);
        extButtonRowData.setMirrorExtButtonView(null);
        startInflate(expandableNotificationRow, false);
    }

    public final void requestAddRemoveHeightAnimation(ExpandableNotificationRow expandableNotificationRow) {
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = this.nssl.mExt;
        if (notificationStackScrollLayoutExt == null) {
            ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
            ExtButtonController$$ExternalSyntheticLambda0 extButtonController$$ExternalSyntheticLambda0 = new ExtButtonController$$ExternalSyntheticLambda0(3);
            extButtonController$$ExternalSyntheticLambda0.f$0 = expandableNotificationRow;
            VarHandle.storeStoreFence();
            extButtonDebug.logMcsBridge(extButtonController$$ExternalSyntheticLambda0);
            finishAddRemove(expandableNotificationRow);
            return;
        }
        AnimationFilter animationFilter = new AnimationFilter();
        animationFilter.animateHeight = true;
        animationFilter.animateTopInset = true;
        animationFilter.animateY = true;
        animationFilter.animateZ = true;
        NotificationStackScrollLayout notificationStackScrollLayout = this.nssl;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$nsslExt = notificationStackScrollLayoutExt;
        anonymousClass2.$row = expandableNotificationRow;
        anonymousClass2.$filter = animationFilter;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout.requestChildUpdateWithAnimation(anonymousClass2);
        ((OplusExpandableViewExImpl) expandableNotificationRow.mExpandableViewEx).invalidateResetPassCache(false);
        expandableNotificationRow.notifyHeightChanged("ExtButtonAddRemove", true);
        NotificationStackScrollLayout notificationStackScrollLayout2 = this.nssl;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.$row = expandableNotificationRow;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout2.runAfterAnimationFinished$1(anonymousClass1);
    }

    public final void requestHeightUpdate(ExpandableNotificationRow expandableNotificationRow) {
        ((OplusExpandableViewExImpl) expandableNotificationRow.mExpandableViewEx).invalidateResetPassCache(false);
        expandableNotificationRow.notifyHeightChanged(TAG, false);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$row = expandableNotificationRow;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        expandableNotificationRow.post(anonymousClass1);
    }

    public final void startInflate(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
        int i = 0;
        ExtButtonController$$ExternalSyntheticLambda1 extButtonController$$ExternalSyntheticLambda1 = new ExtButtonController$$ExternalSyntheticLambda1(i);
        extButtonController$$ExternalSyntheticLambda1.f$0 = expandableNotificationRow;
        extButtonController$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        extButtonDebug.logMcsBridge(extButtonController$$ExternalSyntheticLambda1);
        if (!this.visibilityPolicy.shouldShow(expandableNotificationRow) || !expandableNotificationRow.isAttachedToWindow()) {
            ExtButtonController$$ExternalSyntheticLambda0 extButtonController$$ExternalSyntheticLambda0 = new ExtButtonController$$ExternalSyntheticLambda0(4);
            extButtonController$$ExternalSyntheticLambda0.f$0 = expandableNotificationRow;
            VarHandle.storeStoreFence();
            extButtonDebug.logMcsBridge(extButtonController$$ExternalSyntheticLambda0);
            return;
        }
        if (ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow) != null && ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow).getMirrorExtButtonView() != null) {
            NotificationExtButtonEntry extButtonEntry = this.visibilityPolicy.getExtButtonEntry(expandableNotificationRow);
            if (extButtonEntry == null) {
                return;
            }
            onBothExtButtonViewsReady(expandableNotificationRow, extButtonEntry, z);
            return;
        }
        GroupExtButtonOverlayCoordinator groupExtButtonOverlayCoordinator = this.overlayCoordinator;
        ExtButtonController$$ExternalSyntheticLambda3 extButtonController$$ExternalSyntheticLambda3 = new ExtButtonController$$ExternalSyntheticLambda3(i);
        extButtonController$$ExternalSyntheticLambda3.f$0 = this;
        extButtonController$$ExternalSyntheticLambda3.f$1 = expandableNotificationRow;
        extButtonController$$ExternalSyntheticLambda3.f$2 = z;
        VarHandle.storeStoreFence();
        groupExtButtonOverlayCoordinator.inflateMirror(expandableNotificationRow, extButtonController$$ExternalSyntheticLambda3);
    }

    public final void update(ExpandableNotificationRow expandableNotificationRow) {
        ExtButtonRowData extButtonRowData = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        NotificationExtButtonEntry extButtonEntry = this.visibilityPolicy.getExtButtonEntry(expandableNotificationRow);
        NotificationExtButtonView attachedNotificationExtButtonView = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow);
        if (extButtonRowData.hasAddRemoveHeightExtra() && attachedNotificationExtButtonView == null) {
            boolean addRemovePendingDetach = extButtonRowData.getAddRemovePendingDetach();
            extButtonRowData.clearAddRemove();
            if (addRemovePendingDetach) {
                applyPendingHide(expandableNotificationRow);
            }
        }
        if (extButtonEntry == null && attachedNotificationExtButtonView == null) {
            this.overlayCoordinator.detachOverlayExtButton(expandableNotificationRow, ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow));
            return;
        }
        if (isGroupAnimationBlocking(expandableNotificationRow) || extButtonRowData.hasAddRemoveHeightExtra()) {
            pinAttachedExtButton(expandableNotificationRow);
            return;
        }
        if (extButtonEntry != null && attachedNotificationExtButtonView != null && this.visibilityPolicy.shouldShow(expandableNotificationRow)) {
            ensureMountedVisible(expandableNotificationRow, extButtonEntry);
            pinAttachedExtButton(expandableNotificationRow);
        } else if (extButtonEntry != null && attachedNotificationExtButtonView != null) {
            hideExtButtonKeepMounted(expandableNotificationRow);
        } else if (extButtonEntry != null) {
            return;
        } else {
            detachExtButton(expandableNotificationRow);
        }
        requestHeightUpdate(expandableNotificationRow);
    }

    public final void updateExtButtonEntry(ExpandableNotificationRow expandableNotificationRow, NotificationExtButtonEntry notificationExtButtonEntry) {
        NotificationExtButtonView attachedNotificationExtButtonView = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow);
        if (attachedNotificationExtButtonView != null) {
            ExtButtonController$$ExternalSyntheticLambda7 extButtonController$$ExternalSyntheticLambda7 = new ExtButtonController$$ExternalSyntheticLambda7(1);
            extButtonController$$ExternalSyntheticLambda7.f$0 = this;
            extButtonController$$ExternalSyntheticLambda7.f$1 = expandableNotificationRow;
            extButtonController$$ExternalSyntheticLambda7.f$2 = notificationExtButtonEntry;
            VarHandle.storeStoreFence();
            NotificationExtButtonView.bind$default(attachedNotificationExtButtonView, notificationExtButtonEntry, extButtonController$$ExternalSyntheticLambda7, 2);
        }
        NotificationExtButtonView overlayExtButtonView = this.overlayCoordinator.getOverlayExtButtonView(expandableNotificationRow);
        if (overlayExtButtonView == null) {
            overlayExtButtonView = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow).getMirrorExtButtonView();
        }
        if (overlayExtButtonView != null) {
            this.overlayCoordinator.bindMirror(overlayExtButtonView, notificationExtButtonEntry);
        }
        NotificationExtButtonView overlayExtButtonView2 = this.overlayCoordinator.getOverlayExtButtonView(expandableNotificationRow);
        if (overlayExtButtonView2 != null) {
            this.overlayCoordinator.bindMirror(overlayExtButtonView2, notificationExtButtonEntry);
        }
    }
}
