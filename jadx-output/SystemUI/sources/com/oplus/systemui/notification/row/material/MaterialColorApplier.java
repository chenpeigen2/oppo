package com.oplus.systemui.notification.row.material;

import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.android.internal.widget.NotificationExpandButton;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationDecoratedCustomViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.policy.RemoteInputView;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.aod.notification.NotificationDetailColorChanger;
import com.oplus.systemui.notification.row.material.NotificationColorPalette;
import com.oplus.systemui.notification.row.material.wrapper.ButtonMaterialWrapper;
import com.oplus.systemui.notification.row.material.wrapper.EditTextMaterialWrapper;
import com.oplus.systemui.notification.row.material.wrapper.ExpandButtonMaterialWrapper;
import com.oplus.systemui.notification.row.material.wrapper.ExpandGroupHeaderMaterialWrapper;
import com.oplus.systemui.notification.row.material.wrapper.ExpandGroupHeaderReverseWrapper;
import com.oplus.systemui.notification.row.material.wrapper.ImageViewMaterialWrapper;
import com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper;
import com.oplus.systemui.notification.row.material.wrapper.NotificationDateTimeMaterialWrapper;
import com.oplus.systemui.notification.row.material.wrapper.NotificationIconMaterialWrapper;
import com.oplus.systemui.notification.row.material.wrapper.ProgressBarMaterialWrapper;
import com.oplus.systemui.notification.row.material.wrapper.TextViewMaterialWrapper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MaterialColorApplier {
    public static final Companion Companion = new Companion();
    private static final Set<Integer> EXCLUDE_IDS;
    public static final String PROGRESS_STYLE_NAME;
    private static final String TAG = "MaterialColorApplier";
    private final List<MaterialViewWrapper> wrappers;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$2gMem6z-Xgzfe7FBgSDAt7BLX_k, reason: not valid java name */
    public static Unit m10332$r8$lambda$2gMem6zXgzfe7FBgSDAt7BLX_k(MaterialColorApplier materialColorApplier, NotificationColorTransitionPalette notificationColorTransitionPalette, Context context, View view, ExpandableNotificationRow expandableNotificationRow) {
        Object next;
        Iterator<T> it = materialColorApplier.wrappers.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((MaterialViewWrapper) next).accept(view)) {
                break;
            }
        }
        MaterialViewWrapper materialViewWrapper = (MaterialViewWrapper) next;
        if (materialViewWrapper != null) {
            materialViewWrapper.applyColorTransition(context, view, expandableNotificationRow, notificationColorTransitionPalette);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$GvqBHeGc7m4_A86jEuT10qwRePk(MaterialColorApplier materialColorApplier, MaterialColorMode materialColorMode, Context context, View view, ExpandableNotificationRow expandableNotificationRow) {
        Object next;
        Iterator<T> it = materialColorApplier.wrappers.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((MaterialViewWrapper) next).accept(view)) {
                break;
            }
        }
        MaterialViewWrapper materialViewWrapper = (MaterialViewWrapper) next;
        if (materialViewWrapper != null) {
            materialViewWrapper.applyMaterial(context, view, expandableNotificationRow, materialColorMode);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$S1etHQbHv9hF2Z3fA-C_b22dkYk, reason: not valid java name */
    public static Unit m10333$r8$lambda$S1etHQbHv9hF2Z3fAC_b22dkYk(MaterialColorApplier materialColorApplier, MaterialColorMode materialColorMode, Context context, View view, ExpandableNotificationRow expandableNotificationRow) {
        Object next;
        Iterator<T> it = materialColorApplier.wrappers.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((MaterialViewWrapper) next).accept(view)) {
                break;
            }
        }
        MaterialViewWrapper materialViewWrapper = (MaterialViewWrapper) next;
        if (materialViewWrapper != null) {
            materialViewWrapper.applyNormal(context, view, expandableNotificationRow, materialColorMode);
        }
        return Unit.INSTANCE;
    }

    static {
        Integer numValueOf = Integer.valueOf(R.id.backgroundNormal);
        EXCLUDE_IDS = SetsKt__SetsKt.setOf((Object[]) new Integer[]{numValueOf, numValueOf, Integer.valueOf(android.R.id.new_app_description), Integer.valueOf(android.R.id.stateHidden), Integer.valueOf(R.id.oplus_expand_button_pill)});
        PROGRESS_STYLE_NAME = Notification.ProgressStyle.class.getSimpleName();
    }

    public MaterialColorApplier(ExpandGroupHeaderReverseWrapper expandGroupHeaderReverseWrapper, ExpandGroupHeaderMaterialWrapper expandGroupHeaderMaterialWrapper, ExpandButtonMaterialWrapper expandButtonMaterialWrapper, NotificationDateTimeMaterialWrapper notificationDateTimeMaterialWrapper, NotificationIconMaterialWrapper notificationIconMaterialWrapper, EditTextMaterialWrapper editTextMaterialWrapper, ButtonMaterialWrapper buttonMaterialWrapper, TextViewMaterialWrapper textViewMaterialWrapper, ProgressBarMaterialWrapper progressBarMaterialWrapper, ImageViewMaterialWrapper imageViewMaterialWrapper) {
        this.wrappers = CollectionsKt__CollectionsKt.listOf((Object[]) new MaterialViewWrapper[]{expandGroupHeaderReverseWrapper, expandGroupHeaderMaterialWrapper, expandButtonMaterialWrapper, notificationDateTimeMaterialWrapper, notificationIconMaterialWrapper, editTextMaterialWrapper, buttonMaterialWrapper, textViewMaterialWrapper, progressBarMaterialWrapper, imageViewMaterialWrapper});
    }

    public static View getWrappedCustomViewFromMainColumn(ViewGroup viewGroup) {
        int iIntValue;
        if (viewGroup != null) {
            Object tag = viewGroup.getTag(android.R.id.progress_number);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null && (iIntValue = num.intValue()) != -1) {
                return viewGroup.getChildAt(iIntValue);
            }
        }
        return null;
    }

    public static boolean isSkipCustomNotification(View view) {
        Drawable background;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            View childAt = viewGroup.getChildAt(0);
            if (((childAt == null || (background = childAt.getBackground()) == null) ? 0 : background.getAlpha()) > 0) {
                return true;
            }
        }
        return false;
    }

    public static void traverse(Context context, boolean z, View view, ExpandableNotificationRow expandableNotificationRow, int i, Function3 function3) {
        NotificationEntry entry;
        StatusBarNotification sbn;
        Notification notification;
        Bundle bundle;
        int iResolveViewType = NotificationDetailColorChanger.Companion.resolveViewType(view, i);
        if (!(view instanceof ViewGroup)) {
            if (view instanceof ProgressBar) {
                NotificationEntry entry2 = expandableNotificationRow.getEntry();
                if (Intrinsics.areEqual(entry2 != null ? entry2.getNotificationStyle() : null, PROGRESS_STYLE_NAME)) {
                    return;
                }
                NotificationViewWrapper notificationViewWrapper = expandableNotificationRow.getNotificationViewWrapper();
                if (NotificationDecoratedCustomViewWrapper.hasCustomView(notificationViewWrapper != null ? notificationViewWrapper.mView : null)) {
                    return;
                }
            }
            function3.invoke(context, view, expandableNotificationRow);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        boolean zIsSkipCustomNotification = true;
        if (!EXCLUDE_IDS.contains(Integer.valueOf(viewGroup.getId())) && !(viewGroup instanceof RemoteInputView)) {
            if (z && viewGroup.getId() == 16909425) {
                zIsSkipCustomNotification = isSkipCustomNotification(getWrappedCustomViewFromMainColumn(viewGroup));
            } else if (z || viewGroup != expandableNotificationRow || (entry = expandableNotificationRow.getEntry()) == null || (sbn = entry.getSbn()) == null || (notification = sbn.getNotification()) == null || (bundle = notification.extras) == null || !bundle.getBoolean("android.contains.customView", false)) {
                zIsSkipCustomNotification = false;
            } else {
                zIsSkipCustomNotification = isSkipCustomNotification(viewGroup);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("traverse skip fully custom view notification: ", ", key=", expandableNotificationRow.getKey(), zIsSkipCustomNotification, "MaterialColorApplier-->"));
                }
            }
        }
        if (zIsSkipCustomNotification) {
            return;
        }
        if (viewGroup.getId() != R.id.oplus_notification_expand_group_header) {
            if (view instanceof NotificationExpandButton) {
                function3.invoke(context, view, expandableNotificationRow);
            }
            View wrappedCustomViewFromMainColumn = viewGroup.getId() == 16909425 ? getWrappedCustomViewFromMainColumn(viewGroup) : null;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                int i3 = (wrappedCustomViewFromMainColumn == null || childAt != wrappedCustomViewFromMainColumn) ? iResolveViewType : 7;
                childAt.getClass();
                traverse(context, z, childAt, expandableNotificationRow, i3, function3);
            }
            return;
        }
        if (iResolveViewType != 7 && iResolveViewType != 8 && iResolveViewType != 9) {
            function3.invoke(context, view, expandableNotificationRow);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "MaterialColorApplier-->".concat("intercept expand_group_header under custom type=" + iResolveViewType + ", key=" + expandableNotificationRow.getKey()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void applyColorMode(Context context, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "MaterialColorApplier-->".concat("applyColorMode key=" + expandableNotificationRow.getKey() + ", mode=" + materialColorMode));
        }
        int iOrdinal = materialColorMode.ordinal();
        Object[] objArr = 0;
        int i = 1;
        if (iOrdinal == 1 || iOrdinal == 2) {
            NotificationContentView showingLayout = expandableNotificationRow.getShowingLayout();
            boolean z = (showingLayout != null ? showingLayout.findViewById(android.R.id.qwerty) : null) != null;
            int iResolveRowRootType = NotificationDetailColorChanger.Companion.resolveRowRootType(expandableNotificationRow.getNotificationViewWrapper());
            MaterialColorApplier$$ExternalSyntheticLambda1 materialColorApplier$$ExternalSyntheticLambda1 = new MaterialColorApplier$$ExternalSyntheticLambda1(i);
            materialColorApplier$$ExternalSyntheticLambda1.f$0 = this;
            materialColorApplier$$ExternalSyntheticLambda1.f$1 = materialColorMode;
            VarHandle.storeStoreFence();
            traverse(context, z, expandableNotificationRow, expandableNotificationRow, iResolveRowRootType, materialColorApplier$$ExternalSyntheticLambda1);
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        NotificationContentView showingLayout2 = expandableNotificationRow.getShowingLayout();
        boolean z2 = (showingLayout2 != null ? showingLayout2.findViewById(android.R.id.qwerty) : null) != null;
        int iResolveRowRootType2 = NotificationDetailColorChanger.Companion.resolveRowRootType(expandableNotificationRow.getNotificationViewWrapper());
        MaterialColorApplier$$ExternalSyntheticLambda1 materialColorApplier$$ExternalSyntheticLambda12 = new MaterialColorApplier$$ExternalSyntheticLambda1(objArr == true ? 1 : 0);
        materialColorApplier$$ExternalSyntheticLambda12.f$0 = this;
        materialColorApplier$$ExternalSyntheticLambda12.f$1 = materialColorMode;
        VarHandle.storeStoreFence();
        traverse(context, z2, expandableNotificationRow, expandableNotificationRow, iResolveRowRootType2, materialColorApplier$$ExternalSyntheticLambda12);
    }

    public final void applyColorTransition(Context context, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode, MaterialColorMode materialColorMode2, float f) {
        if (materialColorMode.isNeedChangeColor() && materialColorMode2.isNeedChangeColor()) {
            float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
            MaterialColorMode materialColorMode3 = (materialColorMode == materialColorMode2 || fCoerceIn <= 0.001f) ? materialColorMode : fCoerceIn >= 0.999f ? materialColorMode2 : null;
            if (materialColorMode3 != null) {
                applyColorMode(context, expandableNotificationRow, materialColorMode3);
                return;
            }
            NotificationColorTransitionPalette transitionPalette = NotificationColorTransitionPalette.Companion.getTransitionPalette();
            NotificationColorPalette.Companion companion = NotificationColorPalette.Companion;
            transitionPalette.update(materialColorMode, materialColorMode2, companion.from(materialColorMode), companion.from(materialColorMode2), fCoerceIn);
            NotificationContentView showingLayout = expandableNotificationRow.getShowingLayout();
            boolean z = (showingLayout != null ? showingLayout.findViewById(android.R.id.qwerty) : null) != null;
            int iResolveRowRootType = NotificationDetailColorChanger.Companion.resolveRowRootType(expandableNotificationRow.getNotificationViewWrapper());
            MaterialColorApplier$$ExternalSyntheticLambda1 materialColorApplier$$ExternalSyntheticLambda1 = new MaterialColorApplier$$ExternalSyntheticLambda1(2);
            materialColorApplier$$ExternalSyntheticLambda1.f$0 = this;
            materialColorApplier$$ExternalSyntheticLambda1.f$1 = transitionPalette;
            VarHandle.storeStoreFence();
            traverse(context, z, expandableNotificationRow, expandableNotificationRow, iResolveRowRootType, materialColorApplier$$ExternalSyntheticLambda1);
        }
    }
}
